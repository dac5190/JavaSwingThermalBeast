import oshi.SystemInfo;
import oshi.hardware.GraphicsCard;
import oshi.hardware.HardwareAbstractionLayer;
import javax.swing.*;
import java.awt.*;
import java.util.List;

@SuppressWarnings("serial")
public class JlamaGpuBeast extends JFrame {
    private JComboBox<GraphicsCardWrapper> gpuDropdown;
    private JLabel nameLabel, tempLabel, fahrenheitLabel, vramLabel;
    private final SystemInfo si = new SystemInfo();

    public JlamaGpuBeast() {
        super("JavaSwingThermalBeast - Java 25");
        setLayout(new BorderLayout(15, 15));

        // --- TOP SECTION (Selector) ---
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JLabel selectorLabel = new JLabel("Select Hardware Source:", SwingConstants.CENTER);
        selectorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        HardwareAbstractionLayer hal = si.getHardware();
        List<GraphicsCard> cards = hal.getGraphicsCards();
        gpuDropdown = new JComboBox<>();
        gpuDropdown.setMaximumSize(new Dimension(350, 30));

        for (GraphicsCard card : cards) {
            gpuDropdown.addItem(new GraphicsCardWrapper(card));
        }

        topPanel.add(selectorLabel);
        topPanel.add(Box.createVerticalStrut(8));
        topPanel.add(gpuDropdown);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER SECTION (Telemetry) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        nameLabel = new JLabel("---", SwingConstants.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        tempLabel = new JLabel("--°C", SwingConstants.CENTER);
        tempLabel.setFont(new Font("Monospaced", Font.BOLD, 48));
        tempLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        fahrenheitLabel = new JLabel("--°F", SwingConstants.CENTER);
        fahrenheitLabel.setFont(new Font("Monospaced", Font.BOLD, 32));
        fahrenheitLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        vramLabel = new JLabel("VRAM: -- MB", SwingConstants.CENTER);
        vramLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        vramLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(nameLabel);
        centerPanel.add(tempLabel);
        centerPanel.add(fahrenheitLabel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(vramLabel);
        centerPanel.add(Box.createVerticalGlue());
        add(centerPanel, BorderLayout.CENTER);

        // --- EVENTS & HEARTBEAT ---
        gpuDropdown.addActionListener(e -> {
            GraphicsCardWrapper selected = (GraphicsCardWrapper) gpuDropdown.getSelectedItem();
            if (selected != null) nameLabel.setText(selected.getCard().getName());
        });

        // Initialize name if cards exist
        if (!cards.isEmpty()) nameLabel.setText(cards.get(0).getName());

        new Timer(1000, e -> updateTelemetry()).start();

        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void updateTelemetry() {
        double celsius = si.getHardware().getSensors().getCpuTemperature();
        double fahrenheit = (celsius * 9 / 5) + 32;
        GraphicsCardWrapper selected = (GraphicsCardWrapper) gpuDropdown.getSelectedItem();

        SwingUtilities.invokeLater(() -> {
            tempLabel.setText(String.format("%.1f°C", celsius));
            fahrenheitLabel.setText(String.format("%.1f°F", fahrenheit));
            
            if (selected != null) {
                long vramMb = selected.getCard().getVRam() / (1024 * 1024);
                vramLabel.setText("VRAM Capacity: " + vramMb + " MB");
            }

            Color statusColor = (celsius > 75) ? Color.RED : new Color(0, 150, 0);
            tempLabel.setForeground(statusColor);
            fahrenheitLabel.setForeground(statusColor);
        });
    }

    class GraphicsCardWrapper {
        private final GraphicsCard card;
        public GraphicsCardWrapper(GraphicsCard card) { this.card = card; }
        public GraphicsCard getCard() { return card; }
        @Override public String toString() { return card.getName(); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(JlamaGpuBeast::new);
    }
}