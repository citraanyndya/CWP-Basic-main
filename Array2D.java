// package array2;

// import static org.junit.Assert.assertEquals;
// import org.junit.Test;

// public class Array2DTest {

//     @Test
//     public void testMatrix3x3() {
//         // Code input
//         int[][] codeInput = {
//                 { 1, 2, 3 },
//                 { 4, 5, 6 },
//                 { 7, 8, 9 }
//         };

//         // Execution / code output
//         Array2D array2d = new Array2D();
//         String codeOutput = array2d.getMatrixInfo(codeInput);

//         // Expected output
//         String expectedOutput = "Row 1: 1O 2E 3O \n" +
//                 "Row 2: 4E 5O 6E \n" +
//                 "Row 3: 7O 8E 9O \n" +
//                 "Total: 45\n" +
//                 "Average: 5.0";

//         try {
//             assertEquals("Array 2D 3x3 test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testMatrix2x2() {
//         // Code input
//         int[][] codeInput = {
//                 { 2, 3 },
//                 { 4, 5 }
//         };

//         // Execution / code output
//         Array2D array2d = new Array2D();
//         String codeOutput = array2d.getMatrixInfo(codeInput);

//         // Expected output
//         String expectedOutput = "Row 1: 2E 3O \n" +
//                 "Row 2: 4E 5O \n" +
//                 "Total: 14\n" +
//                 "Average: 3.5";

//         try {
//             assertEquals("Array 2D 2x2 test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }
// }

package array2;

public class Array2D {

    public String getMatrixInfo(int[][] matrix) {
        StringBuilder result = new StringBuilder();
        int total = 0;
        int rowCount = matrix.length;
        int colCount = matrix[0].length;

        for (int i = 0; i < rowCount; i++) {
            result.append("Row ").append(i + 1).append(": ");
            for (int j = 0; j < colCount; j++) {
                int value = matrix[i][j];
                total += value;

                if (value % 2 == 0) {
                    result.append(value).append("E ");
                } else {
                    result.append(value).append("O ");
                }
            }
            result.append("\n");
        }

        double average = (double) total / (rowCount * colCount);

        result.append("Total: ").append(total).append("\n");
        result.append("Average: ").append(average);

        return result.toString();
    }

    public static void main(String[] args) {
        Array2D array2d = new Array2D();

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        String result = array2d.getMatrixInfo(matrix);
        System.out.println(result);
    }
}
