/**
 * YOUR FILE. Fill in one method per job, save, then click "Check my work".
 * Keep the method names and parameters exactly as they are.
 * Every array is rectangular with at least one row and one column.
 */
public class Levels {

    /** Job 1: return the total of one column. */
    public static int columnTotal(int[][] field, int col) {
        int sum = 0;
        for(int[] row : field) {
            sum += row[col];
        }
        return sum;
    }

    /** Job 2: return the average of all the values, including the decimal part. */
    public static double averageYield(int[][] field) {
        int sum = 0;
        int count = 0;
        for(int[] row : field) {
            for(int col : row) {
                count ++;
                sum += col;
            }
        }
        return (double)sum / count;
    }

    /** Job 3: return the largest temperature. Temperatures can be negative. */
    public static int warmest(int[][] temps) {
        int largest = temps[0][0];
        for(int[] row : temps) {
            for(int temp : row) {
                if(temp > largest) largest = temp;
            }
        }
        return largest;
    }

    /**
     * Job 4: count the spots holding crop, only in rows r1 through r2
     * and columns c1 through c2 (all four ends included).
     */
    public static int countInPlot(int[][] field, int crop, int r1, int r2, int c1, int c2) {
        int count = 0;
        for(int row=r1; row<=r2; row++) {
            for(int col=c1; col<=c2; col++) {
                if(field[row][col] == crop) count++;
            }
        }
        return count;
    }

    /** Job 5: return true only if every plant is at least 5 tall. */
    public static boolean allRipe(int[][] heights) {
        for(int[] row : heights) {
            for(int height : row) {
                if(height < 5) return false;
            }
        }
        return true;
    }

    /** Job 6: return true if two equal values sit side by side in the same row. */
    public static boolean hasNeighborPair(int[][] field) {
        for(int[] row : field) {
            int val = row[0];
            for(int col=1; col<row.length; col++) {
                if(val == row[col]) return true;
                val = row[col];
            }
        }
        return false;
    }

    /** Job 7: return true if any value appears more than once anywhere. */
    public static boolean hasDuplicate(int[][] tags) {
        int[] all = new int[tags.length * tags[0].length];
        int index = 0;
        for(int[] row : tags) {
            for(int tag : row) {
                all[index] = tag;
                index++;
            }
        }

        int starting = 1;
        for(int tag : all) {
            for(int position=starting; position<all.length; position++) {
                if(tag == all[position]) return true;
            }
            starting++;
        }

        return false;
    }

    /** Job 8: reverse the order of the values in one row. */
    public static void reverseRow(int[][] field, int row) {
        int[] workRow = field[row];
        for(int i=0; i<workRow.length/2;i++) {
            int temp=workRow[i];
            workRow[i] = workRow[workRow.length-(i+1)];
            workRow[workRow.length-(i+1)] = temp;
        }
    }

    /** Job 9: move every value in one row right by one. The last value wraps to the front. */
    public static void rotateRowRight(int[][] field, int row) {
        int[] workRow = field[row];
        int newFirst = workRow[workRow.length-1];
        for(int i=workRow.length-1; i>0; i--) {
            workRow[i] = workRow[i-1];
        }
        workRow[0] = newFirst;
    }
}
