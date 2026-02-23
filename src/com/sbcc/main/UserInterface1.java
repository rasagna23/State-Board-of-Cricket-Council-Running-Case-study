package com.sbcc.main;

import java.util.Scanner;
import com.sbcc.model.Player;
import com.sbcc.utility.SBCCUtility;

public class UserInterface1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SBCCUtility utility = new SBCCUtility();

        while (true) {
            System.out.println("1.Validate player details");
            System.out.println("2. Exit");
            System.out.println("Enter your choice");

            int choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) {
                System.out.println("Enter the player details");
                String input = sc.nextLine();

                Player player = utility.parsePlayerDetails(input);
                if(player == null) {
                	System.out.println("please provide the valid details");
                }
                else {
                System.out.println("Player id: " + player.getPlayerId());
                System.out.println("Player name: " + player.getPlayerName());
                System.out.println("Matches played: " + player.getMatchesPlayed());
                System.out.println("Total runs scored: " + player.getRunScored());
                System.out.println("Playing zone: " + player.getPlayingZone());
                }
                break;
                
            } else if (choice == 2) {
                System.out.println("Thank you for using SBCC application");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
      
    }
}