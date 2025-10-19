// package condition1;

// import static org.junit.Assert.assertEquals;
// import org.junit.Test;

// /*
//  * Note for students:
//  * - Please implement using switch-case statement.
//  */
// public class DayOfWeekTest {

//     @Test
//     public void testDayWednesday() {
//         // Code input
//         int codeInputDay = 3;

//         // Execution / code output
//         DayOfWeek dayOfWeek = new DayOfWeek();
//         String codeOutput = dayOfWeek.getDayName(codeInputDay);

//         // Expected output
//         String expectedOutput = "Day: Wednesday";

//         // Assertion simple try-catch
//         try {
//             assertEquals("Day output test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testDayUnknown() {
//         int codeInputDay = 10;
//         DayOfWeek dayOfWeek = new DayOfWeek();
//         String codeOutput = dayOfWeek.getDayName(codeInputDay);
//         String expectedOutput = "Day: Unknown";

//         try {
//             assertEquals("Unknown day output test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }
// }

package condition1;

public class DayOfWeek {

    public String getDayName(int dayNumber) {
        String dayName;

        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Unknown";
                break;
        }

        return "Day: " + dayName;
    }

    public static void main(String[] args) {
        DayOfWeek day = new DayOfWeek();

        System.out.println(day.getDayName(3)); 
        System.out.println(day.getDayName(10));
    }
}
