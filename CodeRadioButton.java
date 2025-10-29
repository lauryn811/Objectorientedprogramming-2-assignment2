import javax.swing.*;
import java.awt.*;

public class CodeRadioButton extends JFrame {
    private final JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private final JLabel imageLabel;
    private final ButtonGroup petGroup;

    public CodeRadioButton() {
        setTitle("CodeRadioButton");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel radioPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("pig");
        pigButton = new JRadioButton("rabbit", true);

        petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(pigButton);
        petGroup.add(rabbitButton);

        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(pigButton);
        radioPanel.add(rabbitButton);

        imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(300, 300));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Add action listeners showing message box and updating image
        birdButton.addActionListener(e -> showPet("bird"));
        catButton.addActionListener(e -> showPet("cat"));
        dogButton.addActionListener(e -> showPet("dog"));
        rabbitButton.addActionListener(e -> showPet("pig"));
        pigButton.addActionListener(e -> showPet("rabbit"));

        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        showPet("pig"); // initial

        pack(); // Packs to fit preferred sizes and layouts exactly
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void showPet(String petName) {
        String imagePath = petName + ".jpg";
        ImageIcon icon = new ImageIcon(imagePath);
        if (icon.getIconWidth() > 0) {
            Image scaled = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText(capitalize(petName));
            imageLabel.setFont(new Font("Arial", Font.BOLD, 24));
        }
        JOptionPane.showMessageDialog(this, "You selected: " + capitalize(petName), "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    private String capitalize(String text) {
        if(text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater( CodeRadioButton::new);
    }
}
