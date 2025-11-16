import java.util.Scanner;
import java.io.File;

public class Main {

    public static void main(String[] args) {
        // User Input and Validation: prompt user to enter
        System.out.println("Please enter the directory path to analyze: ");
        Scanner scanner = new Scanner(System.in);
        String path = scanner.nextLine();
        scanner.close();

        // Create a File object from the user's path string
        File directory = new File(path);

        // Check the validity of entered directory path
        if (!directory.exists()) {
            System.out.println("ERROR: The specified path does not exist");
            return;
        }

        // Check if the path is a directory (not a file)
        if (!directory.isDirectory()) {
            System.out.println("ERROR: The specified path is not a directory");
            return;
        }

        // Call Analyzer when it is valid
        System.out.println("Analyzing files in directory: " + path);
        Analyzer analyzer = new Analyzer(path);
        analyzer.startAnalyzer();

        int javaCount = analyzer.getJavaFileCount();
        int issueCount = analyzer.getSolvedIssueCount();

        // Print results to user
        System.out.println("Analysis Completed. ");
        System.out.println("Total number of .java Files: " + javaCount);
        System.out.println("Total number of solved issues Files: " + issueCount);
    }
}
