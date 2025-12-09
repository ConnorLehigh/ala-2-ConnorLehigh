import java.io.*;
import java.util.Scanner;

/**
 * Airplane class for managing seat reservations
 */
public class Airplane {
    private char[][] seatMap;

    /**
     * Default constructor - initializes empty seat map
     */
    public Airplane() {
        seatMap = new char[9][8];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 8; j++) {
                seatMap[i][j] = '.';
            }
        }
    }

    /**
     * Constructor that loads seat map from file
     * 
     * @param filename the file to read from
     */
    public Airplane(String filename) {
        seatMap = new char[9][8];
        readMap(filename);
    }

    /**
     * Reads seat map from file
     * 
     * @param filename the file to read from
     */
    private void readMap(String filename) {
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);
            scanner.nextLine(); // skip header line
            for (int i = 0; i < 9; i++) {
                String line = scanner.nextLine();
                String[] parts = line.trim().split("\\s+");
                for (int j = 0; j < 8; j++) {
                    seatMap[i][j] = parts[j + 1].charAt(0);
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    seatMap[i][j] = '.';
                }
            }
        }
    }

    /**
     * Checks if seat number is valid
     * 
     * @param seatNumber the seat number to check
     * @return true if valid
     * @throws InvalidSeatException if seat number is invalid
     */
    private boolean checkSeatNumber(String seatNumber) throws InvalidSeatException {
        if (seatNumber.matches("[1-9][A-H]")) {
            return true;
        }
        throw new InvalidSeatException("Invalid seat number (row[1-9]column[A-H]). Please try again.");
    }

    /**
     * Reserves a seat
     * 
     * @param seatNumber the seat to reserve
     * @return true if reserved successfully, false if already reserved
     * @throws InvalidSeatException if seat number is invalid
     */
    public boolean reserveSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';
        if (seatMap[row][col] == 'X') {
            return false;
        }
        seatMap[row][col] = 'X';
        return true;
    }

    /**
     * Frees a seat
     * 
     * @param seatNumber the seat to free
     * @return true if freed successfully, false if already free
     * @throws InvalidSeatException if seat number is invalid
     */
    public boolean freeSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';
        if (seatMap[row][col] == '.') {
            return false;
        }
        seatMap[row][col] = '.';
        return true;
    }

    /**
     * Saves seat map to file
     * 
     * @param filename the file to write to
     */
    public void saveMap(String filename) {
        try {
            PrintWriter writer = new PrintWriter(filename);
            writer.println(toString());
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error in writing to file.");
        }
    }

    /**
     * Returns string representation of seat map
     * 
     * @return formatted seat map
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("  A B C D E F G H\n");
        for (int i = 0; i < 9; i++) {
            sb.append((i + 1) + " ");
            for (int j = 0; j < 8; j++) {
                sb.append(seatMap[i][j] + " ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}