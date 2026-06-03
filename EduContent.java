//EduContent.java class
//Author: Darren Huang Huat Yao (102511)
//Date Created : 29/5/2026
//Description: Class for displaying educational content in the EduContent panel
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class EduContent extends JPanel implements Display {
    private JTextArea contentArea;
    private JPanel chapterButtonPanel;
    private static final int MAX_CHAPTERS = 10;
    private static final String FILE_PATH = "EducationalContent/";

    public EduContent(){
        setLayout(new BorderLayout());
        buildChapterButtons();
        buildContentArea();
        loadChapter("Mission1.txt"); // Load default chapter
    }

    public void buildChapterButtons(){
        chapterButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        for (int i = 1; i <= MAX_CHAPTERS; i++) {
            String chapterName = "Mission" + i + ".txt";
            JButton chapterButton = new JButton("Mission " + i);
            chapterButton.addActionListener(e -> loadChapter(chapterName));
            chapterButtonPanel.add(chapterButton);
        }

        JScrollPane ChapterScroll = new JScrollPane(chapterButtonPanel);
        ChapterScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        ChapterScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        ChapterScroll.setPreferredSize(new Dimension(0, 45));
        add(ChapterScroll, BorderLayout.NORTH);
    }

    public void buildContentArea(){
        contentArea = new JTextArea();
        contentArea.setEditable(false);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setFont(new Font("Serif", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(contentArea);
        add(scrollPane, BorderLayout.CENTER);
    }

    @Override
    public void displayContent(String content) {
        contentArea.setText(content);
        contentArea.setCaretPosition(0); 
    }

    @Override
    public void loadChapter(String chapterName) {
        String filePath = FILE_PATH + chapterName;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            StringBuilder content = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

            displayContent(content.toString());

    } catch (IOException e) {
        displayContent("Error loading chapter: " + e.getMessage());
    }
}

    @Override
    public void clearDisplay() {
        contentArea.setText("");
    }

    //For testing purposes
    public String getContentText(){
        return contentArea.getText();
    }
}
