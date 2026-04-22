package com.pluralsight;
import java.util.Scanner;
import java.util.regex.Pattern;

public class highScoreWins {
    public static void main(){


        //prmpting user to enter team prompting user to enter score information of an event in a string

        Scanner scanner = new Scanner(System.in);
        //based on the user input, you should deteremine which team had the higher score and display the name of the winning team


        System.out.println("Please enter your game name and game score in the following format Home:Visitor|21:9 ");
        String gameScore = scanner.nextLine();


        //These three will be splitting the string between the | and also further between the :
        String[] splitted = gameScore.split(Pattern.quote("|")); // Home:Visitor    |   21:29
        String [] split2 = splitted[1].split(Pattern.quote(":"));  // 21   29
        String [] wordSplitter = splitted[0].split(Pattern.quote(":"));  //This will split the HOME and Visitor


        //this returns the winning team:
        String winner = winningTeam(wordSplitter, split2);
        System.out.println("Winner: " + winner);



    }
    public static String winningTeam(String [] wordSplitter, String[] split2){
        //This will keep track of the winning team
        int winningTeamIndex;
        String winningTeam;

        //I converted the Strings into integers using parseInt
        int firstInteger = Integer.parseInt(split2[0]);
        int secondInteger = Integer.parseInt(split2[1]);

        int largerScore = firstInteger; //This is how you turn string into an integer

        if( secondInteger > largerScore){
            largerScore = secondInteger;
            winningTeamIndex = 1;
        }
        else{
            winningTeamIndex = 0;
        }
        //This will display the winner
        winningTeam = wordSplitter[winningTeamIndex];

        return winningTeam;

    }

}
