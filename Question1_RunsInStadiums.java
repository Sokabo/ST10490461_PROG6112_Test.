
import java.util.Scanner;

public class Question1_RunsInStadiums {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            // Single arrays (1D arrays) for the 3 stadiums
            String[] stadiums = {"KINGSMEADKingsmead", "ST GEORGES", "WANDERERS"};
            int[] stadiumTotals = new int[3];

            // Two-dimensional array for the runs made by the 3 runners [stadiums][Runners A, B, C]
            // [0] = Runner Jacques Kallis, [1] = Runner Hashim Amla, [2] = Runner AB de Villiers
            int[][] runs = new int[3][3];

            System.out.println("SA CRICKETER APPLICATION");
            System.out.println("----------------------------------------------------------------------");
            // Input data for each stadium
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter the number of runs scored by Jacques Kallis at " + stadiums[i] + ": ");
                runs[i][0] = scanner.nextInt();

                System.out.print("Enter the number of runs scored by Hashim Amla at " + stadiums[i] + ": ");
                runs[i][1] = scanner.nextInt();

                System.out.print("Enter the number of runs scored by AB de Villiers at " + stadiums[i] + ": ");
                runs[i][2] = scanner.nextInt();

                // Calculate total for each stadium
                stadiumTotals[i] = runs[i][0] + runs[i][1] + runs[i][2];
            }

            // Create 2D array  of every runner's total runs at each DIFFERENT stadium 
            String[][] reportData = new String[3][3];
            // Sort it out by placing all records of each runner in a row with his runs at each stadium in a straight line
            for (int i = 0; i < 3; i++) {
                reportData[0][i] = "Jacques Kallis run scored at " + stadiums[i] + ": " + runs[i][0] + "\n";
                reportData[1][i] = "Hashim Amla run scored at " + stadiums[i] + ": " + runs[i][1] + "\n";
                reportData[2][i] = "AB de Villiers run scored at " + stadiums[i] + ": " + runs[i][2] + "\n";
            }

            // Display the report
            System.out.println("----------------------------------------------------------------------");
            System.out.println("RUNS SCORED REPORT");
            System.out.println("----------------------------------------------------------------------");

            // Print report using 2D array
            for (int i = 0; i < 3; i++) {
                System.out.printf("%-45s %-45s %-45s%n",
                        reportData[0][i], reportData[1][i], reportData[2][i]);
            }

            System.out.println();
            System.out.println("----------------------------------------------------------------------");
            System.out.println("TOTAL RUNS AT STADIUMS");
            System.out.println("----------------------------------------------------------------------");

            // Find stadium with highest runs and display totals
            int highestIndex = 0;
            for (int i = 0; i < 3; i++) {
                System.out.printf("%-15s %15d%n", stadiums[i], stadiumTotals[i]);

                if (stadiumTotals[i] > stadiumTotals[highestIndex]) {
                    highestIndex = i;
                }
            }

            System.out.println();
            System.out.println("STADIUM WITH THE MOST RUNS: " + stadiums[highestIndex]);
            System.out.println("----------------------------------------------------------------------");

            // scanner is auto-closed by try-with-resources
        }
    }
}
