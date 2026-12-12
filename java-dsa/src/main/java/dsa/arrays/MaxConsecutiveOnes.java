package dsa.arrays;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class MaxConsecutiveOnes {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) {
            runFunctionalTests();
            return;
        }

        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];      
        for(int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int max = 0;
        int cnt = 0;

        for(int i = 0; i < size; i++) {
            if(arr[i] == 1) {
                cnt += 1;
                max = Math.max(max, cnt); 
            } else {
                cnt = 0;
            }
        }

        System.out.println(max);

        scanner.close();
    }

    private static void runFunctionalTests() {
        String[][] testCases = {
            {"5", "1 1 0 1 1", "2"},
            {"6", "1 1 1 1 1 1", "6"},
            {"5", "0 0 0 0 0", "0"},
            {"7", "1 0 1 1 1 0 1", "3"},
            {"1", "1", "1"},
            {"1", "0", "0"}
        };

        for (String[] testCase : testCases) {
            String input = testCase[0] + "\n" + testCase[1] + "\n";
            String expected = testCase[2];

            InputStream originalIn = System.in;
            PrintStream originalOut = System.out;
            ByteArrayOutputStream output = new ByteArrayOutputStream();

            try {
                System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
                System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
                main(new String[0]);

                String actual = output.toString(StandardCharsets.UTF_8).trim();
                if (!actual.equals(expected)) {
                    throw new AssertionError("Expected " + expected + ", but got " + actual);
                }
            } catch (Exception exception) {
                System.setOut(originalOut);
                System.out.println("FAIL: " + exception.getMessage());
                return;
            } finally {
                System.setIn(originalIn);
                System.setOut(originalOut);
            }
        }

        System.out.println("All functional tests passed.");
    }
}
