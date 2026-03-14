import oshi.SystemInfo;
import oshi.hardware.GraphicsCard;
import oshi.hardware.HardwareAbstractionLayer;
import javax.swing.*;
import java.awt.*;
import java.util.List;
/**
 * Danger, completely vibe coded with Gemini, just got too excited while reading about Java chaos
 */


@SuppressWarnings("serial")
public class JlamaGpuBeast extends JFrame {
    private JComboBox<GraphicsCardWrapper> gpuDropdown;
    private JLabel nameLabel;
    private JLabel tempLabel;
    private JLabel fahrenheitLabel;
    private SystemInfo si = new SystemInfo();

    public JlamaGpuBeast() {
        super("Jlama Hardware Beast - Java");
        setLayout(new BorderLayout(10, 10));
        
        // Create a panel to hold the "Select a GPU" text AND the dropdown
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS)); // Stack them vertically
        
        nameLabel = new JLabel("Select a GPU Hardware Source:", SwingConstants.CENTER);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Center it in the BoxLayout
        
        // Populate DropDown with detected GPUs
        HardwareAbstractionLayer hal = si.getHardware();
        List<GraphicsCard> cards = hal.getGraphicsCards();
        gpuDropdown = new JComboBox<>();
        
        for (GraphicsCard card : cards) {
            gpuDropdown.addItem(new GraphicsCardWrapper(card));
        }
        gpuDropdown.setMaximumSize(new Dimension(350, 30)); // Keep it from stretching too far
        
        topPanel.add(nameLabel);
        topPanel.add(Box.createVerticalStrut(5)); // Add a 5px tiny gap between them
        topPanel.add(gpuDropdown);
        
     // Add the WHOLE panel to the North
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER SECTION ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        tempLabel = new JLabel("--°C", SwingConstants.CENTER);
        tempLabel.setFont(new Font("Monospaced", Font.BOLD, 42));
        tempLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        fahrenheitLabel = new JLabel("--°F", SwingConstants.CENTER);
        fahrenheitLabel.setFont(new Font("Monospaced", Font.BOLD, 42)); 
        fahrenheitLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalGlue()); // Push content to middle
        centerPanel.add(tempLabel);
        centerPanel.add(fahrenheitLabel);
        centerPanel.add(Box.createVerticalGlue()); // Push content to middle

        add(centerPanel, BorderLayout.CENTER);
        
        

        

        // The Event: When selection changes, update the name immediately
        gpuDropdown.addActionListener(e -> {
            GraphicsCardWrapper selected = (GraphicsCardWrapper) gpuDropdown.getSelectedItem();
            if (selected != null) {
                nameLabel.setText(selected.getCard().getName());
            }
        });

        // 4. The Background HeartBeat
        new Timer(1000, e -> updateTelemetry()).start();

        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    
    private void updateTelemetry() {
        double celsius = si.getHardware().getSensors().getCpuTemperature();
        
        // The Conversion
        double fahrenheit = (celsius * 9 / 5) + 32;

        SwingUtilities.invokeLater(() -> {
            // Update Celsius
            tempLabel.setText(String.format("%.1f°C", celsius));
            
            // Update Fahrenheit
            fahrenheitLabel.setText(String.format("%.1f°F", fahrenheit));
            
            // Dynamic Coloring for both
            Color statusColor = (celsius > 75) ? Color.RED : new Color(0, 150, 0);
            tempLabel.setForeground(statusColor);
            fahrenheitLabel.setForeground(statusColor);
        });
    }

    // Wrapper class so the JComboBox shows the Name instead of memory address
    class GraphicsCardWrapper {
        private final GraphicsCard card;
        public GraphicsCardWrapper(GraphicsCard card) { this.card = card; }
        public GraphicsCard getCard() { return card; }
        @Override
        public String toString() { return card.getName(); }
    }
    
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(JlamaGpuBeast::new);
    }
}