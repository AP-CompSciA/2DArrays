/**
 * YOUR FILE. Fill in one method per mission, save, then click "Run diagnostics".
 * Keep the method names and parameters exactly as they are.
 * Every mission needs a loop inside a loop.
 */
public class Levels {

    /** Mission 1: set every panel to 1. */
    public static void powerUp(int[][] panels) {
        for(int row=0; row < panels.length; row++) {
            for(int col=0; col < panels[row].length; col++) {
                panels[row][col] = 1;

            }
        }
    }

    /** Mission 2: join all the letters, left to right across each row, top row first. */
    public static String readRows(String[][] signal) {
        String result = "";
        for(String[] row : signal) {
            for(String col : row) {
                result += col;
            }
        }
        return result;
    }

    /** Mission 3: join all the letters, top to bottom down each column, left column first. */
    public static String readColumns(String[][] signal) {
        String result = "";
        for(int col=0; col<signal[0].length; col++) {
            for(int row=0; row<signal.length; row++) {
                result += signal[row][col];
            }
        }
        return result;
    }

    /** Mission 4: return the total of all the energy cells. Try enhanced for loops. */
    public static int totalEnergy(int[][] cells) {
        int sum = 0;
        for(int[] row : cells) {
            for(int cell : row) {
                sum += cell;
            }
        }
        return sum;
    }

    /** Mission 5: return how many spots in the scan hold the given code. */
    public static int countCode(int[][] scan, int code) {
        int count = 0;
        for(int[] row : scan) {
            for(int cell : row) {
                if(cell == code) count++;
            }
        }
        return count;
    }

    /**
     * Mission 6: give every bay the label  10 * row + column.
     * For example, the bay at row 2, column 3 gets 23.
     */
    public static void labelBays(int[][] bays) {
        for(int row=0; row<bays.length; row++) {
            for(int col=0; col<bays[row].length; col++) {
                bays[row][col] = row*10 + col;
            }
        }
    }

    /** Mission 7: recharge every drone whose battery is below 50. Leave the others alone. */
    public static void rechargeLow(Drone[][] hangar) {
        for(int row=0; row<hangar.length; row++) {
            for(int col=0; col<hangar[row].length; col++) {
                if(hangar[row][col].getBattery() < 50) hangar[row][col].recharge();
            }
        }
    }
}
