import javax.swing.SwingUtilities;

public class ApplicationStart {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @SuppressWarnings("override")
            public void run() {
                MainFrame myFrame = new MainFrame();
                myFrame.setVisible(true);
            }
        });
    }
}