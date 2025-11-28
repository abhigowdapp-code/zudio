package com.zudio;
import java.util.Scanner;

public class Login {
    private static final String USERNAME = "abhi";
    private static final String PASSWORD = "5454";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 3; i > 0; i--) {
            System.out.print("Username: ");
            String u = sc.nextLine().trim();

            System.out.print("Password: ");
            String p = sc.nextLine().trim();

            System.out.println("DEBUG: u='" + u + "', p='" + p + "'");

            if (u.equals(USERNAME) && p.equals(PASSWORD)) {
                System.out.println("✔ Login Successful!");
                return;
            } else {
                System.out.println("❌ Wrong Credentials! Attempts left: " + (i - 1));
            }
        }
        System.out.println("❌ Login failed after 3 attempts");
    }
}
