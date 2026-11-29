package JavaPractice.Interview.B21thNov26;

import org.testng.annotations.*;

import java.util.Stack; // Import Stack class

public class balancedparenthesis { // Main class
    @Test(description = "Balancing parenthesis", groups = "regression")
    public void Main() { // Main method

        String str = "{[(<>)]}"; // Input string

        Stack<Character> stack = new Stack<>();
        // Create Stack to store opening brackets

        for (int i = 0; i < str.length(); i++) {
            // Loop through each character

            char ch = str.charAt(i);
            // Get current character

            if (ch == '(' || ch == '{' || ch == '[' || ch == '<') {
                // Check whether character is an opening bracket

                stack.push(ch);
                // Push opening bracket into Stack

            } else {
                // If character is a closing bracket

                if (stack.isEmpty()) {
                    // Check whether Stack is empty

                    System.out.println("Not Balanced");
                    return; // Stop program
                }

                char top = stack.pop();
                // Remove the last opening bracket

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[') ||
                        (ch == '>' && top != '<')) {
                    // Check whether opening and closing brackets match

                    System.out.println("Not Balanced");
                    return; // Stop if brackets do not match
                }
            }
        }

        if (stack.isEmpty()) {
            // Check whether all opening brackets are matched

            System.out.println("Balanced");

        } else {

            System.out.println("Not Balanced");
            // Opening brackets are still remaining
        }
    }


    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method");
    }

    @Test
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test
    public void balanceTest() {
        System.out.println("Balance Test");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite");
    }
}

