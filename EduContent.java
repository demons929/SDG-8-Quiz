//EduContent.java class
//Author: Darren Huang Huat Yao (102511)
//Date Created : 28/5/2026
//Description: Class for displaying educational content in the EduContent panel
//Tested by: Chan Huan Yee (103615)

import java.awt.*;
import java.io.*;
import javax.swing.*;

public class EduContent extends JPanel implements EduContentInt {
    private JPanel eduContentPanel;
    private CardLayout eduContentCardLayout;
    private JPanel missionButtonPanel;
    private static final int chapters_max = 10;
    private static final String file_path = "EducationalContent/";

    //Constructor
    public EduContent(){
        setLayout(new BorderLayout());
        buildMissionButtons();
        buildEduContentArea();
        initializeMissions();
    }

    //Methods to build the mission buttons
    public void buildMissionButtons(){
        missionButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        for (int i = 1; i <= chapters_max; i++) {
            String chapterName = "Chapters/Mission" + i + ".txt";
            JButton chapterButton = new JButton("Mission " + i);
            chapterButton.setPreferredSize(new Dimension(100, 30));
            chapterButton.addActionListener(e -> showMission(chapterName));
            missionButtonPanel.add(chapterButton);
        }

        JScrollPane missionPanelScroll = new JScrollPane(missionButtonPanel);
        missionPanelScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        missionPanelScroll.setPreferredSize(new Dimension(0, 60));
        add(missionPanelScroll, BorderLayout.NORTH);
    }

    //Methods to build the educational content area
    public void buildEduContentArea(){
        eduContentCardLayout = new CardLayout();
        eduContentPanel = new JPanel(eduContentCardLayout);
        add(eduContentPanel, BorderLayout.CENTER);
    }
    
    //Method to initialize the missions by reading the content from the text files and displaying them in the EduContent panel
    public void initializeMissions(){
        for (int i = 1; i <= chapters_max; i++) {
            String chapterName = "Chapters/Mission" + i + ".txt";
            File file = new File(file_path + chapterName);

            if (file.exists()){
                displayContent(chapterName);
            }
        }
        eduContentCardLayout.show(eduContentPanel, "Mission1.txt"); 
    }

    //Method to create a rendered panel for each chapter by reading the content from their text files
    public JPanel createRenderedPanel(String chapterName) { 
        JPanel Panel = new JPanel(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        try(BufferedReader reader = new BufferedReader(new FileReader(file_path + chapterName))){
            String line;
            while ((line = reader.readLine()) != null){

                if (line.startsWith("HEADER1=")){
                    JTextArea header1 = new JTextArea(line.substring(8));
                    header1.setEditable(false);
                    header1.setLineWrap(true);
                    header1.setWrapStyleWord(true);
                    header1.setOpaque(false);
                    header1.setMaximumSize(new Dimension(390, header1.getPreferredSize().height));
                    header1.setFont(new Font("Serif", Font.BOLD, 20));
                    header1.setAlignmentX(Component.LEFT_ALIGNMENT);

                    contentPanel.add(header1);

                }else if(line.startsWith("HEADER2=")){
                    JTextArea header2 = new JTextArea(line.substring(8));
                    header2.setEditable(false);
                    header2.setLineWrap(true);
                    header2.setWrapStyleWord(true);
                    header2.setOpaque(false);
                    header2.setFont(new Font("Serif", Font.BOLD, 18));
                    header2.setAlignmentX(Component.LEFT_ALIGNMENT);

                    contentPanel.add(header2);
                    contentPanel.add(Box.createVerticalStrut(10));
                }else if(line.startsWith("HEADER3=")){
                    JTextArea header3 = new JTextArea(line.substring(8));
                    header3.setEditable(false);
                    header3.setLineWrap(true);
                    header3.setWrapStyleWord(true);
                    header3.setOpaque(false);
                    header3.setFont(new Font("Serif", Font.BOLD, 16));
                    header3.setAlignmentX(Component.LEFT_ALIGNMENT);

                    contentPanel.add(header3);
                    contentPanel.add(Box.createVerticalStrut(5));

                }else if(line.startsWith("TEXT=")){
                    String text = line.substring(5);
                    JTextArea textArea = new JTextArea(text);

                    textArea.setEditable(false);
                    textArea.setLineWrap(true);
                    textArea.setColumns(40);
                    textArea.setOpaque(false);
                    textArea.setBorder(null);
                    textArea.setWrapStyleWord(true);
                    textArea.setMaximumSize(new Dimension(390, textArea.getPreferredSize().height));
                    textArea.setFont(new Font("Serif", Font.PLAIN, 16));
                    textArea.setAlignmentX(Component.LEFT_ALIGNMENT);

                    contentPanel.add(textArea);
                    contentPanel.add(Box.createVerticalStrut(10));

                } else if (line.startsWith("IMAGE=")){
                    String imagePath = file_path + "Images/" + line.substring(6);
                    ImageIcon imageIcon = new ImageIcon(imagePath);

                    ImageIcon scaledIcon = new ImageIcon(imageIcon.getImage().getScaledInstance(390, -1, Image.SCALE_SMOOTH));
                    JLabel imageLabel = new JLabel();
                    imageLabel.setIcon(scaledIcon);
                    imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

                    contentPanel.add(imageLabel);
                    contentPanel.add(Box.createVerticalStrut(10));


                }else if(line.startsWith("AUDIO=")){
                    String audioPath = file_path + "Audio/" + line.substring(6);
                    try{
                        javax.sound.sampled.AudioInputStream audioStream = javax.sound.sampled.AudioSystem.getAudioInputStream(new File(audioPath));

                        javax.sound.sampled.Clip audioClip = javax.sound.sampled.AudioSystem.getClip();

                        audioClip.open(audioStream);

                        JPanel audioPanel = new JPanel();
                        audioPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

                        JButton playButton = new JButton("Play");
                        playButton.setPreferredSize(new Dimension(80, 30));

                        JSlider slider = new JSlider (0, (int)audioClip.getMicrosecondLength(), 0);
                        slider.setPreferredSize(new Dimension(300, 40));

                        playButton.addActionListener(e ->{
                            if (audioClip.isRunning()){
                                audioClip.stop();
                                playButton.setText("Play");
                            }else{
                                audioClip.start();
                                playButton.setText("Pause");
                            }
                        });
                    
                    slider.addChangeListener(e -> {
                        if (slider.getValueIsAdjusting()){
                            audioClip.setMicrosecondPosition(slider.getValue());
                        }
                    });

                    Timer timer = new Timer(100, e -> slider.setValue((int)audioClip.getMicrosecondPosition()));
                    timer.start();

                    audioPanel.add(playButton);
                    audioPanel.add(slider);
                    audioPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

                    contentPanel.add(audioPanel);
                    contentPanel.add(Box.createVerticalStrut(10));

                    } catch (Exception ex){
                        JLabel errorLabel = new JLabel("Error loading audio: " + audioPath);
                        errorLabel.setFont(new Font("Serif", Font.ITALIC, 14));
                        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                        contentPanel.add(errorLabel);
                    }

                }
            }

        } catch(IOException e){
            contentPanel.add(new JLabel("Error Loading File"));
        }
        JScrollPane contentScrollPane = new JScrollPane(contentPanel);
        contentScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contentScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        Panel.add(contentScrollPane, BorderLayout.CENTER);
        return Panel;
}

    @Override
    public void displayContent(String content) {
        JPanel chapterPanel = createRenderedPanel(content);
        eduContentPanel.add(chapterPanel, content);
    }

    @Override
    public void showMission(String chapterName) {
        eduContentCardLayout.show(eduContentPanel, chapterName);
}

    @Override
    public void clearDisplay() {
        eduContentPanel.removeAll();
        eduContentPanel.revalidate();
    }

}
