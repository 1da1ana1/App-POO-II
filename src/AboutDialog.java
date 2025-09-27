import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AboutDialog extends JDialog implements ActionListener {
    public AboutDialog(JFrame parent) {
        super(parent, "About", true);
        this.setSize(350, 200);
        this.setLocationRelativeTo(parent);
        this.setLayout(new BorderLayout(0, 10));
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Java Application");
        title.setFont(new Font("Serif", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel version = new JLabel("Version: 9.0");
        version.setFont(new Font("Serif", Font.PLAIN, 14));
        version.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel author = new JLabel("Authors: Group 04");
        author.setFont(new Font("Serif", Font.PLAIN, 14));
        author.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        contentPanel.add(title);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(version);
        contentPanel.add(author);
        
        JPanel buttonPanel = new JPanel();
        JButton okButton = new JButton("OK");
        okButton.addActionListener(this);
        buttonPanel.add(okButton);
        
        this.add(contentPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
    @SuppressWarnings("override")
    public void actionPerformed(ActionEvent e) {
        this.dispose();
    }
}