import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HelpDialog extends JDialog implements ActionListener {

    private JPanel topPanel;
    private final JPanel bottomPanel;
    private final JScrollPane scrollPane;
    private final JTextArea textArea;
    private final JButton closeBtn;
    private JLabel titleLabel;
    private JLabel iconLabel;

    public HelpDialog(JFrame parent) {

        super(parent, "Help", true);
        this.setSize(500, 400);
        this.setLocationRelativeTo(parent);
        this.setLayout(new BorderLayout());

        this.topPanel = new JPanel();
        BorderLayout topLayout = new BorderLayout(10, 0);
        this.topPanel.setLayout(topLayout);
        this.topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        this.titleLabel = new JLabel();
        this.titleLabel.setText("Application Guide");
        Font titleFont = new Font("Arial", Font.BOLD, 18);
        this.titleLabel.setFont(titleFont);

        this.iconLabel = new JLabel();
        try {
            ImageIcon helpIcon = new ImageIcon("../lib/help_icon.png");
            this.iconLabel.setIcon(helpIcon);
        } catch (Exception e) {
            this.iconLabel.setText("[-]");
        }

        this.topPanel.add(this.iconLabel, BorderLayout.WEST);
        this.topPanel.add(this.titleLabel, BorderLayout.CENTER);

        String helpText = "";
        helpText += "This is the help section for the application.\n\n";
        helpText += "1. File Menu\n";
        helpText += "   - Open File: Select a .txt file to display its content.\n";
        helpText += "   - Close File: Clears the text area.\n";
        helpText += "   - Exit: Closes the app.\n\n";
        helpText += "2. Configuration Menu\n";
        helpText += "   - Patterns: Switch between background animations.\n";
        helpText += "   - Speed: Adjust how fast the background runs.\n\n";
        helpText += "3. Help Menu\n";
        helpText += "   - Help: Opens this window.\n";
        helpText += "   - About: Shows info about the app.\n\n";
        helpText += "Extra Notes:\n";
        helpText += "- The animation runs in its own thread.\n";
        helpText += "- The text area is transparent so you can see the animation.\n";

        this.textArea = new JTextArea();
        this.textArea.setText(helpText);
        this.textArea.setEditable(false);
        this.textArea.setLineWrap(true);
        this.textArea.setWrapStyleWord(true);
        Insets textMargin = new Insets(10, 10, 10, 10);
        this.textArea.setMargin(textMargin);

        this.scrollPane = new JScrollPane(this.textArea);
        this.scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        this.bottomPanel = new JPanel();
        FlowLayout bottomLayout = new FlowLayout(FlowLayout.CENTER);
        this.bottomPanel.setLayout(bottomLayout);

        this.closeBtn = new JButton();
        this.closeBtn.setText("Close");
        this.bottomPanel.add(this.closeBtn);

        this.add(this.topPanel, BorderLayout.NORTH);
        this.add(this.scrollPane, BorderLayout.CENTER);
        this.add(this.bottomPanel, BorderLayout.SOUTH);

        this.closeBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == this.closeBtn) {

            this.dispose();
        }
    }
}