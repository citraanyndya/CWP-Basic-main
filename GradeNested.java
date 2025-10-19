// package condition2;

// import static org.junit.Assert.assertEquals;
// import org.junit.Test;

// /*
//  * Note for students:
//  * - Please implement using if-else statement.
//  */

// public class GradeNestedTest {

//     // Math boundaries
//     @Test
//     public void testMath_GradeA() {
//         // Code input
//         String codeInputSubject = "Math";
//         int codeInputScore = 90; // lower limit A Grade
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: Math, Grade: A";
//         try {
//             assertEquals("Math Grade A boundary test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testMath_GradeB() {
//         // Code input
//         String codeInputSubject = "Math";
//         int codeInputScore = 89; // upper limit B Grade
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: Math, Grade: B";
//         try {
//             assertEquals("Math Grade B boundary test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testMath_GradeC() {
//         // Code input
//         String codeInputSubject = "Math";
//         int codeInputScore = 74; // upper limit C Grade
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: Math, Grade: C";
//         try {
//             assertEquals("Math Grade C boundary test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     // English boundaries
//     @Test
//     public void testEnglish_GradeA() {
//         // Code input
//         String codeInputSubject = "English";
//         int codeInputScore = 85; // lower limit A Grade
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: English, Grade: A";
//         try {
//             assertEquals("English Grade A boundary test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testEnglish_GradeB() {
//         // Code input
//         String codeInputSubject = "English";
//         int codeInputScore = 84; // upper limit B Grade
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: English, Grade: B";
//         try {
//             assertEquals("English Grade B boundary test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testEnglish_GradeC() {
//         // Code input
//         String codeInputSubject = "English";
//         int codeInputScore = 69; // upper limit C Grade
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: English, Grade: C";
//         try {
//             assertEquals("English Grade C boundary test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     // Unknown subject
//     @Test
//     public void testUnknownSubject() {
//         // Code input
//         String codeInputSubject = "History"; // subject not in Math/English
//         int codeInputScore = 80;
//         // Execution / code output
//         GradeNested gradeNested = new GradeNested();
//         String codeOutput = gradeNested.getGradeInfo(codeInputSubject, codeInputScore);
//         // Expected output
//         String expectedOutput = "Subject: Unknown, Grade: N/A";
//         try {
//             assertEquals("Unknown subject test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }
// }

package condition2;

public class GradeNested {

    public String getGradeInfo(String subject, int score) {
        String grade;

        if (subject.equalsIgnoreCase("Math")) {
            if (score >= 90) {
                grade = "A";
            } else if (score >= 75) {
                grade = "B";
            } else {
                grade = "C";
            }
            return "Subject: Math, Grade: " + grade;

        } else if (subject.equalsIgnoreCase("English")) {
            if (score >= 85) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else {
                grade = "C";
            }
            return "Subject: English, Grade: " + grade;

        } else {
            return "Subject: Unknown, Grade: N/A";
        }
    }

    public static void main(String[] args) {
        GradeNested g = new GradeNested();
        System.out.println(g.getGradeInfo("Math", 90));     
        System.out.println(g.getGradeInfo("Math", 89));     
        System.out.println(g.getGradeInfo("Math", 74));     
        System.out.println(g.getGradeInfo("English", 85));  
        System.out.println(g.getGradeInfo("English", 84));  
        System.out.println(g.getGradeInfo("English", 69));  
        System.out.println(g.getGradeInfo("History", 80));  
    }
}
