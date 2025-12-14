import driver.SeleniumDriver;
import testcases.ITestCase;
import testcases.LanguageTest;
import testcases.SearchTest;
import testcases.TocTest;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        System.out.print("Which Test case would you like to run?"
                + "\n[1] Search Bar"
                + "\n[2] Language Changing"
                + "\n[3] Table of Contents"
                + "\nSelection: "
        );

        choice = sc.nextInt();
        ITestCase testCase = null;
        if (choice == 1) testCase = new SearchTest();
        else if (choice == 2) testCase = new LanguageTest();
        else if (choice == 3) testCase = new TocTest();
        else {
            System.out.println("Invalid choice");
            System.exit(1);
        }

        try {
            testCase.runTestCase();
            SeleniumDriver.getInstance().tearDown();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
