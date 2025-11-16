import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class AnalyzerGUI {
    // GUI Component
    private JFrame frame;
    private JPanel panel;
    private JButton selectButton;
    private JTextArea resultsArea;
    private JTextField pathTextField;
    private JButton analyzeButton;

    public AnalyzerGUI() {
        // create main window
        frame = new JFrame("Directory Analyzer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        // create panel
        panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        frame.add(panel);
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        panel.add(inputPanel, BorderLayout.NORTH);

        // instruction and button to users
        pathTextField = new JTextField("Please enter or select a path.");
        inputPanel.add(pathTextField, BorderLayout.CENTER);

        selectButton = new JButton("Select...");
        inputPanel.add(selectButton, BorderLayout.EAST);

        analyzeButton = new JButton("Start Analyzing");
        inputPanel.add(analyzeButton, BorderLayout.SOUTH);

        // show results in the center of panel
        resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        // select directory
        selectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseDirectory();
            }
        });

        // get directory from input
        analyzeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String path = pathTextField.getText();
                runAnalysis(path);
            }
        });
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int returnValue = chooser.showOpenDialog(frame);

        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            pathTextField.setText(selectedFile.getAbsolutePath());
        }
    }

    private void runAnalysis(String path) {
        File directory = new File(path);

        // handling error
        if (path.isEmpty() || path.equals("Please enter or select a path. ")) {
            resultsArea.setText("ERROR: Please enter or select a path.");
            return;
        }

        if (!directory.exists()) {
            resultsArea.setText("ERROR: The specified path " + path + " does not exist.");
            return;
        }

        if (!directory.isDirectory()) {
            resultsArea.setText("ERROR: The specified path " + path + " is not a directory.");
            return;
        }
        ///  start analyzing
        resultsArea.setText("Analyzing..." + path + "\n...");

        Analyzer analyzer = new Analyzer(path);
        analyzer.startAnalyzer();

        // get results
        int javaCount = analyzer.getJavaFileCount();
        int issueCount = analyzer.getSolvedIssueCount();

        String results = "Analysis Complete.\n\n" +
                "Total number of .java Files: " + javaCount + "\n" +
                "Total number of solved issues Files: " + issueCount;

        resultsArea.setText(results);
    }

    // launch GUI
    public void launchAnalyzer() {
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                AnalyzerGUI gui = new AnalyzerGUI();
                gui.launchAnalyzer();
            }
        });
    }
}