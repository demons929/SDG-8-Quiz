import javax.swing.JFrame;

public class EduContentTest {

    public static void main(String[] args) {

        JFrame frame = new JFrame("EduContent Manual Test");

        EduContent eduContent = new EduContent();

        frame.add(eduContent);

        frame.setSize(440, 856);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}