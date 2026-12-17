// Program to find missing numbers from 1 to 10

package JavaPractice.Interview.B21thNov26;

class missingNumberInArray {

    public static void main(String[] args) {

        // Declare an array
        int ar[] = {2, 3, 7, 5, 8, 6, 9};

        // Outer loop checks numbers from 1 to 10
        for (int i = 1; i <= 10; i++) {

            // Assume number is not present
            boolean found = false;

            // Inner loop checks array elements
            for (int j = 0; j < ar.length; j++) {

                // Compare current number with array element
                if (i == ar[j]) {

                    // Number is present in the array
                    found = true;

                    // Stop inner loop
                    break;
                }
            }

            // If number is not found, print it
            if (found == false) {

                System.out.println("Missing Number: " + i);
            }
        }
    }
}