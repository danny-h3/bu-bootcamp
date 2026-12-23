import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    // Counts lines that could not be parsed as a score
    static int invalidLines = 0;

    public static void main(String[] args) {
        String filename = "scores.txt";
        if (args.length == 1) {
            filename = args[0];
        } else if (args.length > 1) {
            System.out.println("too many arguments! please use one file only!");
            return;
        }

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores(filename);
        if (scores == null) {
            return;
        }

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);
        for(int i = 0; i < scores.size(); i++) {
            if( scores.get(i) > highest ) {
                highest = scores.get(i);
            }
            if( scores.get(i) < lowest ) {
                lowest = scores.get(i);
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, "report.txt");
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        invalidLines = 0;
        try( BufferedReader reader = new BufferedReader(new FileReader(filename)) ) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    int score = Integer.parseInt(line);
                    if (score < 0 || score > 100) {
                        invalidLines++;
                        System.out.println("Warning: score out of range: " + line);
                        continue;
                    }
                    scores.add(score);
                } catch (NumberFormatException e) {
                    invalidLines++;
                    System.out.println("Warning: skipping invalid score: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file " + filename + ": " + e.getMessage());
            return null;
        }

        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for(int i = 0; i < scores.size(); i++) {
            sum = sum + scores.get(i);
        }
        return sum / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;
        for (int i = 0; i < scores.size(); i++ ) {
            if( scores.get(i) >= 90 ) {
                countA++;
            } else if ( scores.get(i) >= 80) {
                countB++;
            } else if ( scores.get(i) >= 70) {
                countC++;
            } else if ( scores.get(i) >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            printLine(writer, "=== Grade Analysis Report ===");
            printLine(writer, "Total scores processed: " + scores.size());
            printLine(writer, "Invalid lines skipped: " + invalidLines);
            printLine(writer, "");
            if (scores.isEmpty()) {
                printLine(writer, "No valid scores found.");
                return;
            }
            printLine(writer, String.format("Average score: %6.2f", avg));
            printLine(writer, String.format("Highest score: %6d", high));
            printLine(writer, String.format("Lowest score:  %6d", low));
            printLine(writer, "");

            printLine(writer, "Grade distribution:");
            printLine(writer, "  A (90-100):   " + countA);
            printLine(writer, "  B (80-89):    " + countB);
            printLine(writer, "  C (70-79):    " + countC);
            printLine(writer, "  D (60-69):    " + countD);
            printLine(writer, "  F (below 60): " + countF);
        } catch (IOException e) {
            System.out.println("Error writing file " + outputFile + ": " + e.getMessage());
        }
    }

    private static void printLine(BufferedWriter writer, String line) throws IOException {
        System.out.println(line);
        writer.write(line);
        writer.newLine();
    }
}
