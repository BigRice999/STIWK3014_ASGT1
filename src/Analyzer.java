import java.io.File;

public class Analyzer {

    // instance variables of the .java files and solved issue to store data for analysis
    private String rootPath;
    private int javaFileCount = 0;
    private int solvedIssueCount = 0;

    // constructor: call by main to create new Analyzer object and set the starting directory
    public Analyzer(String path){
        this.rootPath = path;
    }

    // method: analyze call by main to start analyzing
    public void startAnalyzer() {
        File directory = new File(rootPath);
        analyzeDirectory(directory);
    }

    //method: loop to read all files
    public void analyzeDirectory(File directory) {
        File[] files = directory.listFiles();

        // check if the directory is not empty
        if (files != null) {
            for (File file : files) {
                // recurse if there is a subdirectory
                if (file.isDirectory()) {
                    analyzeDirectory(file);
                }

                // perform the check if the item is a file
                else if (file.isFile()) {
                    String fileName = file.getName();

                    // check filename ends with .java
                    if (fileName.endsWith(".java")) {
                        this.javaFileCount++;
                    }

                    // check file with "solved" keyword
                    if (fileName.contains("solved")) {
                        this.solvedIssueCount++;
                    }
                }
            }
        }
    }

    public int getJavaFileCount() {
        return this.javaFileCount;
    }

    public int getSolvedIssueCount() {
        return this.solvedIssueCount;
    }


}
