
import java.util.Scanner;

// Interface ICricket
interface ICricket {

    String getBatsman();

    String getStadium();

    int getRunsScored();
}

// Base class Cricket implementing ICricket
class Cricket implements ICricket {

    private String batsman;
    private String stadium;
    private int runsScored;

    public Cricket(String batsman, String stadium, int runsScored) {
        this.batsman = batsman;
        this.stadium = stadium;
        this.runsScored = runsScored;
    }

    public String getBatsman() {
        return batsman;
    }

    public String getStadium() {
        return stadium;
    }

    public int getRunsScored() {
        return runsScored;
    }
}

// Subclass CricketRunsScored extending Cricket
class CricketRunsScored extends Cricket {

    public CricketRunsScored(String batsman, String stadium, int runsScored) {
        super(batsman, stadium, runsScored);
    }

    // printCricketReport method
    public void printCricketReport() {
        System.out.println("                                  ");
        System.out.println("CRICKET RUNS REPORT");
        System.out.println("*************************");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());

    }
}

// RunApplication class to test the implementation
class RunApplication {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Get input from user
            System.out.print("The cricketer name: ");
            String batsman = scanner.nextLine();

            System.out.print("Enter the stadium: ");
            String stadium = scanner.nextLine();

            System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
            int totalruns = scanner.nextInt();

            // Create CricketRunsScored object
            CricketRunsScored report = new CricketRunsScored(batsman, stadium, totalruns);

            // Print the cricket report
            report.printCricketReport();
        }
    }
}
