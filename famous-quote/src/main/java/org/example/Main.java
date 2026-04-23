package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        try {
            Scanner input = new Scanner(System.in);

            String[] quotes = {"it is what it is", "Less is more", "Dream big", "This too shall pass", "Action beats fear",
                    "Make it happen", "Progress over perfection", "Choose joy", "Keep going"};

            System.out.println("Choose a number between 1-10");
            int choice = input.nextInt();

            choice--;

            System.out.println(quotes[choice]);
        } catch (Exception e) {

            System.out.println("Your option is out of range");

        }
    }
}
