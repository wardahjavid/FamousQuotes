package com.pluralsight;

import java.nio.channels.ScatteringByteChannel;
import java.util.Arrays;
import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        String[] quotes = {
                "1 - Be Happy.",
                "2 - Work Hard.",
                "3 - Be Ambitious.",
                "4 - Persevere.",
                "5 - Trust the process.",
                "6 - Trust yourself.",
                "7 - Time Management.",
                "8 - Study after hours.",
                "9 - Work hard now, success will follow.",
                "10 - Do not give up!"
        };

        Scanner potatoscanner = new Scanner(System.in);
        boolean workHard = true;
        while (workHard) {
            int num;
            try {
                System.out.println("Print a number between 1 and 10 to display quote.");
                System.out.println("Quote selected. ");

                int indexFrontUser = potatoscanner.nextInt();

                System.out.println(quotes[indexFrontUser - 1]);
            } catch (Exception e) {
                System.out.println("Improper input. Please select quote from 1 through 10. ");
                potatoscanner.nextLine();
            }
            potatoscanner.close();
        }
    }
}

