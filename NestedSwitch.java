// package condition2;

// import static org.junit.Assert.assertEquals;
// import org.junit.Test;

// /*
//  * Note for students:
//  * - Please implement using switch-case statement.
//  */
// public class NestedSwitchTest {

//     @Test
//     public void testFoodPizza() {
//         // Code input
//         int codeInputCategory = 2;
//         int codeInputChoice = 1;
//         // Execution / code output
//         NestedSwitch nestedSwitch = new NestedSwitch();
//         String codeOutput = nestedSwitch.getSelection(codeInputCategory, codeInputChoice);
//         // Expected output
//         String expectedOutput = "2, You selected: Pizza";

//         try {
//             assertEquals("Food-Pizza test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testDrinkCoffee() {
//         // Code input
//         int codeInputCategory = 1;
//         int codeInputChoice = 2;
//         // Execution / code output
//         NestedSwitch nestedSwitch = new NestedSwitch();
//         String codeOutput = nestedSwitch.getSelection(codeInputCategory, codeInputChoice);
//         // Expected output
//         String expectedOutput = "1, You selected: Coffee";

//         try {
//             assertEquals("Drink-Coffee test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testInvalidChoice() {
//         // Code input
//         int codeInputCategory = 2;
//         int codeInputChoice = 5;
//         // Execution / code output
//         NestedSwitch nestedSwitch = new NestedSwitch();
//         String codeOutput = nestedSwitch.getSelection(codeInputCategory, codeInputChoice);
//         // Expected output
//         String expectedOutput = "2, Invalid food choice";

//         try {
//             assertEquals("Invalid food choice test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }

//     @Test
//     public void testInvalidCategory() {
//         // Code input
//         int codeInputCategory = 3;
//         int codeInputChoice = 1;
//         // Execution / code output
//         NestedSwitch nestedSwitch = new NestedSwitch();
//         String codeOutput = nestedSwitch.getSelection(codeInputCategory, codeInputChoice);
//         // Expected output
//         String expectedOutput = "3, Invalid category";

//         try {
//             assertEquals("Invalid category test:", expectedOutput, codeOutput);
//         } catch (AssertionError ae) {
//             System.out.println(ae);
//         }
//     }
// }

package condition2;

public class NestedSwitch {

    public String getSelection(int category, int choice) {
        String result;

        switch (category) {
            case 1:
                switch (choice) {
                    case 1:
                        result = "1, You selected: Tea";
                        break;
                    case 2:
                        result = "1, You selected: Coffee";
                        break;
                    default:
                        result = "1, Invalid drink choice";
                        break;
                }
                break;

            case 2: 
                switch (choice) {
                    case 1:
                        result = "2, You selected: Pizza";
                        break;
                    case 2:
                        result = "2, You selected: Burger";
                        break;
                    default:
                        result = "2, Invalid food choice";
                        break;
                }
                break;

            default:
                result = category + ", Invalid category";
                break;
        }

        return result;
    }

    public static void main(String[] args) {
        NestedSwitch ns = new NestedSwitch();
        System.out.println(ns.getSelection(1, 2)); 
        System.out.println(ns.getSelection(2, 1)); 
        System.out.println(ns.getSelection(2, 5)); 
        System.out.println(ns.getSelection(3, 1)); 
    }
}
