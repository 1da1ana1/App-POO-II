import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.*;

public class MainFrame extends JFrame implements ActionListener {


    private AnimatedPanel backgroundPanel;
    private JFileChooser fileChooser;
    private JLabel statusBar;
    private WelcomePanel welcomePanel;
    private FileDisplayPanel filePanel;

    // Itens de menu
    private JMenuItem openFile, closeFile, exitApp;
    private JMenuItem speedMenuItem;
    private JMenuItem helpMenuItem, aboutMenuItem;
    private JRadioButtonMenuItem pattern1, pattern2, pattern3, pattern4, pattern5, pattern6, pattern7, pattern8, pattern9;

    private final String[] patternNames = {
        "Padrão 1 (Laranja/Roxo)", "Padrão 2 (Vermelho)", "Padrão 3 (Azul/Laranja)",
        "Padrão 4 (Azul Claro)", "Padrão 5 (Verde)", "Padrão 6 (Amarelo)",
        "Padrão 7 (Arco-íris)", "Padrão 8 (Vintage)", "Padrão 9 (Neon)"
    };
    private final Color[][] palettes = {
        { new Color(0xFD7800), new Color(0x66006D), new Color(0xFE9800), new Color(0xCF0A21) },
        { new Color(0xCD0F20) },
        { new Color(0x3752AE), new Color(0x0090E7), new Color(0x22B4BF), new Color(0xF29D20), new Color(0xE84830) },
        { new Color(0x96EAFC) },
        { new Color(0x55C407) },
        { new Color(0xFED941) },
        { new Color(0xDC4793), new Color(0xEC3E2F), new Color(0xFC8F11), new Color(0xEBD613), new Color(0xC2D830), new Color(0x2F96CC) },
        { new Color(0x318E37), new Color(0xC1AFA5), new Color(0xCD23D6), new Color(0xE849CB), new Color(0xF375CA) },
        { new Color(0x6B23EF), new Color(0x25936C), new Color(0xAE0BF5), new Color(0x04A6C2), new Color(0xA505FB) }
    };

    public MainFrame() {
        super("App POO");
        initFrame();
        createUI();
        addListeners();
    }

    private void initFrame() {
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        try {
            this.setIconImage(new ImageIcon("lib/app_icon.png").getImage());
        } catch (Exception e) {
            System.out.println("Icon not found.");
        }
    }
    
    
    public static Icon createIconFromColors(Color[] colors) {
        BufferedImage image = new BufferedImage(16 * colors.length, 16, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();
        for (int i = 0; i < colors.length; i++) {
            g.setColor(colors[i]);
            g.fillRect(i * 16, 0, 16, 16);
        }
        g.dispose();
        return new ImageIcon(image);
    }

    private void createUI() {
        // --- Barra de Menu ---
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        openFile = new JMenuItem("Open File");
        closeFile = new JMenuItem("Close File");
        exitApp = new JMenuItem("Exit");
        fileMenu.add(openFile);
        fileMenu.add(closeFile);
        fileMenu.add(new JSeparator());
        fileMenu.add(exitApp);
        
        JMenu configMenu = new JMenu("Configuration");
        JMenu patternsMenu = new JMenu("Padrões");
        ButtonGroup bg = new ButtonGroup();
        
        pattern1 = new JRadioButtonMenuItem(patternNames[0], createIconFromColors(palettes[0]), true);
        pattern2 = new JRadioButtonMenuItem(patternNames[1], createIconFromColors(palettes[1]));
        pattern3 = new JRadioButtonMenuItem(patternNames[2], createIconFromColors(palettes[2]));
        pattern4 = new JRadioButtonMenuItem(patternNames[3], createIconFromColors(palettes[3]));
        pattern5 = new JRadioButtonMenuItem(patternNames[4], createIconFromColors(palettes[4]));
        pattern6 = new JRadioButtonMenuItem(patternNames[5], createIconFromColors(palettes[5]));
        pattern7 = new JRadioButtonMenuItem(patternNames[6], createIconFromColors(palettes[6]));
        pattern8 = new JRadioButtonMenuItem(patternNames[7], createIconFromColors(palettes[7]));
        pattern9 = new JRadioButtonMenuItem(patternNames[8], createIconFromColors(palettes[8]));
        
        bg.add(pattern1); patternsMenu.add(pattern1);
        bg.add(pattern2); patternsMenu.add(pattern2);
        bg.add(pattern3); patternsMenu.add(pattern3);
        bg.add(pattern4); patternsMenu.add(pattern4);
        bg.add(pattern5); patternsMenu.add(pattern5);
        bg.add(pattern6); patternsMenu.add(pattern6);
        bg.add(pattern7); patternsMenu.add(pattern7);
        bg.add(pattern8); patternsMenu.add(pattern8);
        bg.add(pattern9); patternsMenu.add(pattern9);

        speedMenuItem = new JMenuItem("Speed...");
        configMenu.add(patternsMenu);
        configMenu.add(speedMenuItem);
        
        JMenu helpMenu = new JMenu("Help");
        helpMenuItem = new JMenuItem("Help");
        aboutMenuItem = new JMenuItem("About");
        helpMenu.add(helpMenuItem);
        helpMenu.add(aboutMenuItem);
        
        menuBar.add(fileMenu);
        menuBar.add(configMenu);
        menuBar.add(helpMenu);
        this.setJMenuBar(menuBar);
        
        
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new BorderLayout());

        backgroundPanel = new AnimatedPanel();
        backgroundPanel.setLayout(new GridBagLayout());

        welcomePanel = new WelcomePanel("Bem-vindo!");
        filePanel = new FileDisplayPanel();
        backgroundPanel.add(welcomePanel);
        filePanel.setVisible(false);
        backgroundPanel.add(filePanel);

        statusBar = new JLabel("Ready");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        
        contentPane.add(backgroundPanel, BorderLayout.CENTER);
        contentPane.add(statusBar, BorderLayout.SOUTH);
        
        fileChooser = new JFileChooser(".");
    }

    private void addListeners() {
        openFile.addActionListener(this);
        closeFile.addActionListener(this);
        exitApp.addActionListener(this);
        
        pattern1.addActionListener(this);
        pattern2.addActionListener(this);
        pattern3.addActionListener(this);
        pattern4.addActionListener(this);
        pattern5.addActionListener(this);
        pattern6.addActionListener(this);
        pattern7.addActionListener(this);
        pattern8.addActionListener(this);
        pattern9.addActionListener(this);
        
        speedMenuItem.addActionListener(this);
        helpMenuItem.addActionListener(this);
        aboutMenuItem.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == openFile) {
            if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fileChooser.getSelectedFile();
                BufferedReader reader = null;
                try {
                    reader = new BufferedReader(new FileReader(f));
                    String fileContent = "";
                    String line = reader.readLine();
                    while (line != null) {
                        fileContent += line + "\n";
                        line = reader.readLine();
                    }
                    filePanel.setText(fileContent);
                    filePanel.setVisible(true);
                    welcomePanel.setVisible(false);
                    statusBar.setText("File opened: " + f.getName());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error reading file.");
                } finally {
                    try {
                        if (reader != null) reader.close();
                    } catch (IOException ioException) {}
                }
            }
        } else if (source == closeFile) {
            filePanel.setText(null);
            filePanel.setVisible(false);
            welcomePanel.setVisible(true);
            statusBar.setText("Ready");
        } else if (source == exitApp) {
            System.exit(0);
        } else if (source == speedMenuItem) {
            JSlider speedSlider = new JSlider(10, 200, backgroundPanel.getDelay());
            speedSlider.setMajorTickSpacing(50);
            speedSlider.setPaintTicks(true);
            speedSlider.setPaintLabels(true);
            int choice = JOptionPane.showConfirmDialog(this, speedSlider, "Adjust Speed", JOptionPane.OK_CANCEL_OPTION);
            if (choice == JOptionPane.OK_OPTION) {
                backgroundPanel.setSpeed(speedSlider.getValue());
                statusBar.setText("Speed set to " + speedSlider.getValue() + "ms");
            }
        } else if (source == helpMenuItem) {
            new HelpDialog(this).setVisible(true);
        } else if (source == aboutMenuItem) {
            new AboutDialog(this).setVisible(true);
        } 
        
        
        else if (source == pattern1) { backgroundPanel.setPattern(0); statusBar.setText("Pattern changed to: " + patternNames[0]); }
        else if (source == pattern2) { backgroundPanel.setPattern(1); statusBar.setText("Pattern changed to: " + patternNames[1]); }
        else if (source == pattern3) { backgroundPanel.setPattern(2); statusBar.setText("Pattern changed to: " + patternNames[2]); }
        else if (source == pattern4) { backgroundPanel.setPattern(3); statusBar.setText("Pattern changed to: " + patternNames[3]); }
        else if (source == pattern5) { backgroundPanel.setPattern(4); statusBar.setText("Pattern changed to: " + patternNames[4]); }
        else if (source == pattern6) { backgroundPanel.setPattern(5); statusBar.setText("Pattern changed to: " + patternNames[5]); }
        else if (source == pattern7) { backgroundPanel.setPattern(6); statusBar.setText("Pattern changed to: " + patternNames[6]); }
        else if (source == pattern8) { backgroundPanel.setPattern(7); statusBar.setText("Pattern changed to: " + patternNames[7]); }
        else if (source == pattern9) { backgroundPanel.setPattern(8); statusBar.setText("Pattern changed to: " + patternNames[8]); }
    }
}


class WelcomePanel extends JPanel {
    private final String text;
    public WelcomePanel(String text) {
        this.text = text;
        this.setOpaque(false);
        this.setPreferredSize(new Dimension(500, 150)); 
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(255, 255, 255, 180));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setFont(new Font("SansSerif", Font.BOLD, 48));
        FontMetrics metrics = g2.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth(this.text)) / 2;
        int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
        g2.setColor(Color.GRAY);
        g2.drawString(text, x + 2, y + 2);
        g2.setColor(Color.BLACK);
        g2.drawString(text, x, y);
        g2.dispose();
    }
}


class FileDisplayPanel extends JPanel {
    private final JTextArea textArea;
    public FileDisplayPanel() {
        this.setOpaque(false);
        this.setLayout(new BorderLayout()); 
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setOpaque(false);
        textArea.setForeground(Color.BLACK);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setMargin(new Insets(15, 20, 15, 20));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        this.add(scrollPane, BorderLayout.CENTER);
    }
    public void setText(String text) {
        textArea.setText(text);
        textArea.setCaretPosition(0); 
        this.revalidate();
        this.repaint();
    }
    @Override
    public Dimension getPreferredSize() {
        Dimension d = textArea.getPreferredSize();
        int maxWidth = 600; 
        int maxHeight = 400;
        d.width = Math.min(d.width, maxWidth) + 20;
        d.height = Math.min(d.height, maxHeight) + 20;
        return d;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(255, 255, 255, 180));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}