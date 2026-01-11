/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dicegame;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;
/**
 *
 * 
 * 
 * 
 * 
 * @author Jay Yang
 * 
 * @id M01006234
 */
public class DiceGame {

    /**
     * @return 
     */
    
    // -------------- METHODS ---------------
    // Random Number between 1-6 for each die
    public static int rollDie(){
        int maxRoll = 6;
        int minRoll = 1;
        int rollrange = maxRoll - minRoll + 1;
        int roll = (int)(Math.random() * rollrange) + minRoll;
        return roll;
    }
    // Simply checks the arg and then displays a die accordingly.
    public static void displayDie(int roll){
        switch(roll){
            case 1:
                System.out.println(" ------- ");
                System.out.println("|       |");
                System.out.println("|   *   |");
                System.out.println("|       |");
                System.out.println(" ------- ");
                break;
            case 2:
                System.out.println(" ------- ");
                System.out.println("|       |");
                System.out.println("|  * *  |");
                System.out.println("|       |");
                System.out.println(" ------- ");
                break;
            case 3:
                System.out.println(" ------- ");
                System.out.println("|   *   |");
                System.out.println("|   *   |");
                System.out.println("|   *   |");
                System.out.println(" ------- ");
                break;
            case 4:
                System.out.println(" ------- ");
                System.out.println("| *   * |");
                System.out.println("|       |");
                System.out.println("| *   * |");
                System.out.println(" ------- ");
                break;
            case 5:
                System.out.println(" ------- ");
                System.out.println("| *   * |");
                System.out.println("|   *   |");
                System.out.println("| *   * |");
                System.out.println(" ------- ");
                break;
            case 6:
                System.out.println(" ------- ");
                System.out.println("| *   * |");
                System.out.println("| *   * |");
                System.out.println("| *   * |");
                System.out.println(" ------- ");
                break;
        }
        System.out.println();
    }
    // Compares values in columns and generates scores accordingly.
    // Originally updated per entry, but now waits for all three cells to be filled in a column.
    public static int[] calculateScores(String[] users, int[][] scores, int[] columns){
        int[][] copy = scores;
        int sum1 = 0;
        int sum2 = 0;
        int sum3 = 0;
        int[] sums = new int[3];
        String[] copyUsers = Arrays.copyOf(users, 3);
        // Go through each column of scores.
        for(int i = 0; i < 11; i++){
            // Only perform when all three cells have been filled.
            // Throughout code, 0 = " " and -1 = "*"
            // So if any cell is 0, it has not been filled. 
            // If any cell is -1, it has been beaten. 
            if(copy[0][i] != 0 || copy[1][i] != 0 || copy[2][i] != 0){
                //Just a series of if statements to compare all three cells
                // Checks if they aren't empty first
                if(copy[0][i] != 0){
                    if(copy[1][i] != 0){
                        if(copy[0][i] > copy[1][i]){
                            copy[1][i] = -1;
                        }
                        if(copy[0][i] < copy[1][i]){
                            copy[0][i] = -1;
                        }
                    }

                    if(copy[2][i] != 0){
                        if(copy[0][i] > copy[2][i]){
                            copy[2][i] = -1;
                        }
                        if(copy[0][i] < copy[2][i]){
                            copy[0][i] = -1;
                        }
                    }
                }
                
                if(copy[1][i] != 0){
                    if(copy[2][i] != 0){
                        if(copy[2][i] > copy[1][i]){
                            copy[1][i] = -1;
                        }
                        if(copy[2][i] < copy[1][i]){
                            copy[2][i] = -1;
                        }
                    }
                }
                
                
                // Matching checks
                // Previous if statements should have altered at least 1 of these to -1 (unless all three are the same value)
                if(copy[0][i] != 0 && copy[1][i] != 0 && copy[2][i] != 0){
                    if(copy[0][i] == copy[1][i] && copy [0][i] == copy[2][i]){
                        copy[0][i] = -1;
                        copy[1][i] = -1;
                        copy[2][i] = -1;
                    }
                    if(copy[2][i] == -1){
                        if(copy[0][i] == copy[1][i]){
                            copy[0][i] = -1;
                            copy[1][i] = -1;
                        }
                    }
                    if(copy[1][i] == -1){
                        if(copy[0][i] == copy[2][i]){
                            copy[0][i] = -1;
                            copy[2][i] = -1;
                        }
                    }
                    if(copy[0][i] == -1){
                        if(copy[1][i] == copy[2][i]){
                            copy[1][i] = -1;
                            copy[2][i] = -1;
                        }
                    }
                    
                }
            }
        }
        
        // Fixing strings for non-table stuff (I understand that I did this to myself.)
        for(int i = 0; i < 3; i++){
            copyUsers[i] = copyUsers[i].replaceAll("\\s", "");
        }
        
        for(int i =0; i < 3; i++){
            for(int j = 0; j < 11; j++){
                //Only calculate a score when all three cells of a column have been filled. 
                if(copy[0][j] != 0 && copy[1][j] != 0 && copy[2][j] != 0){
                    switch(i){
                        case 0: // 0 for Row 1
                            if(copy[i][j] != -1){ // -1 is assigned by previous for loop
                                sum1 += (j + 2); //2 because labelling starts at 2
                                if(columns[j] == -1){ // [-1,-1,...,-1] Only check columns that havent been checked before (-1). Once checked, mark them as winner.
                                    System.out.println("\n" + copyUsers[i] + " has won column " + (j + 2) + "!\n");
                                    columns[j] = 0;
                                }
                                
                            }
                            break;
                        case 1: // 1 for Row 2
                            if(copy[i][j] != -1){
                                sum2 += (j + 2);
                                if(columns[j] == -1){
                                    System.out.println("\n" + copyUsers[i] + " has won column " + (j + 2) + "!\n");
                                    columns[j] = 1;
                                }
                            }
                            break;
                        case 2: // 2 for Row 3
                            if(copy[i][j] != -1){
                                sum3 += (j + 2);
                                if(columns[j] == -1){
                                    System.out.println("\n" + copyUsers[i] + " has won column " + (j + 2) + "!\n");
                                    columns[j] = 2;
                                }
                            }
                            break;
                    }
                    
                    //check three way tie
                    if(copy[0][j] == -1 && copy[1][j] == -1 && copy[2][j] == -1){
                        if(columns[j] == -1){
                            System.out.println("\nColumn " + (j+2) + " is a tied column! No one gets points for it.\n");
                            columns[j] = 3;
                        }
                    }
                }
            }
        }
        sums[0] = sum1;
        sums[1] = sum2;
        sums[2] = sum3;
        
        displayTable(users, copy, sums);
        return sums;
    }
    
    // Display Table Function
    public static void displayTable(String[] users, int[][] scores, int[] sums){
        // VARIABLES
        String[] copyNames = users;
        int[][] copyScores = scores;
        String[][] score2String = new String[3][11];
        String[] sum2String = new String[3];
        String[] labels = {"Player","2","3","4","5","6","7","8","9","10","11","12","Scores   "};
        int maxLength = 6;
        
        // Convert various arrays' int elements to strings, stored in new arrays
        for(int i = 0; i < 3; i++){
            if(sums[i] == 0){
                sum2String[i] = " ";
            }
            else{
                sum2String[i] = String.valueOf(sums[i]);
            }
            
            for(int j = 0; j < 11; j++){
                switch (copyScores[i][j]) {
                    case -1:
                        score2String[i][j] = "*";
                        break;
                    case 0:
                        score2String[i][j] = " ";
                        break;
                    default:
                        score2String[i][j] = String.valueOf(copyScores[i][j]);
                        break;
                }
            }
        }
        
        // Get length of longest username
        for(int i = 0; i < 3; i++){
            if(copyNames[i].length() > maxLength){
                maxLength = copyNames[i].length(); //For formatting (make all names same length(spacing))
            }
        }
        
        // Add spacing to label "Player" for formatting
        while(labels[0].length() != maxLength){
            labels[0] = labels[0] + " ";
        }
        
        // Add spacing to names for formatting
        for(int i = 0; i < 3; i++){
            while(copyNames[i].length() != maxLength){
                copyNames[i] = copyNames[i] + " ";
            }
        }
        
        // PRINT LABELS
        System.out.print(labels[0] + "   |   ");
        for(int j = 1; j < 12; j++) {
            System.out.print(labels[j] + "   |   ");
        }
        System.out.println(labels[12] + "|");
        
        //PRINT LINE
        for(int i = 0; i < 114; i++){
            System.out.print("-");
        }
        System.out.println();
        
        // PRINT DATA
        for(int i = 0; i < 3; i++) {
            // Print name
            System.out.print(copyNames[i] + "   |   "); 
            
            // Print specified player's scores (not totals)
            for (int j = 0; j < 11; j++) {
                //These cells have longer length than others due to label character length. So this piece
                //of code adjusts with spacing
                if(j == 8 || j == 9 || j == 10){
                    if(score2String[i][j].length() < 2){
                        System.out.print(" " + score2String[i][j] + "   |   ");
                    }
                    else{
                        System.out.print(score2String[i][j] + "   |   ");
                    }
                }
                else{
                    if(score2String[i][j].length() < 2){
                        System.out.print(score2String[i][j] + "   |   ");
                    }
                    else{
                        System.out.print(score2String[i][j] + "  |   ");
                    }
                }
            }
            // Print the total sum score for the players
            switch (sum2String[i].length()) {
                case 1:
                    System.out.println("   " + sum2String[i] + "     |");
                    break;
                case 2:
                    System.out.println("   " + sum2String[i] + "    |");
                    break;
                case 3:
                    System.out.println("  " + sum2String[i] + "    |");
                    break;
            }
            // Print Line
            for(int c = 0; c < 114; c++){
                System.out.print("-");
            }
            System.out.println();
        }
        
    }
    
    public static String getName(int playerNum){
        // Variables
        Scanner inputs = new Scanner(System.in);
        String username = "";
        int nameCheck = 0;

        // REGEX PATTERN VARIABLES
        Pattern notAlphabet = Pattern.compile("[^a-zA-Z]+");
        Matcher nameTest;
        boolean result;
        
        while(nameCheck == 0){ //While loop to keep going until valid
            System.out.print("Please enter Player " + playerNum + "'s Name: ");
            username = inputs.nextLine();
            nameTest = notAlphabet.matcher(username);
            result = nameTest.find();
            if(username.length() == 0){
                System.out.println("No name detected. Please try again.\n");
            }
            else if(result){
                System.out.println("Please only use letters in your name. Try again.\n");
            }
            else if(username.length() > 15){
                System.out.println("Please stick to 15 characters only. Try again.\n");
            }
            else{
                System.out.println();
                nameCheck++;
                return username;
            }
        }
        // Should never reach this return statement. But Java wants it there.
        return username;
    }
    
    // -------------- MAIN ---------------
    public static void main(String[] args) {
        // DATA VARIABLES
        String[] users = new String[3];
        String[] userPass;
        int[][] scores;
        int[] sums = new int[3];
        Scanner inputs = new Scanner(System.in);
        int maxSum;
        int maxIndex;
        List<Integer> tieIndice = new ArrayList<>();
        
        // TRACKER VARIABLES
        int[] dice = new int[2];
        String checkColumn;
        int lastColumn = 0;
        int inGame = 1;
        int inRoll;
        String isRoll;
        int currRollTotal;
        int inColumns;
        int atEnd;
        String yesno = "";
        int[] colCheck = new int[11];

        // REGEX PATTERN VARIABLES
        Pattern notNum = Pattern.compile("[^0-9]+");
        Matcher testColumn;
        
        // Initiate Game
        System.out.println("Hello and welcome to Tice, the Table Dice game!");
        System.out.println("This game assumes you already know the rules. :)\n");
        System.out.println("So, let's begin!");

        // Apply users
        for(int i = 0; i < 3; i++){
            users[i] = getName(i+1);
        }
        
        userPass = Arrays.copyOf(users, 3); // Found out about this late.
        // Created a copy because the padding I added in displayTable changes the original array too.
        
        // Stay in game 
        while(inGame == 1){
            //RESET VARIABLES FOR NEW GAME
            scores = new int[3][11];
            maxSum = 0;
            maxIndex = 0;
            atEnd = 0;
            for(int i = 0; i < 11; i++){
                colCheck[i] = -1;
            }
            
            System.out.println ("Welcome " + users[0] + ", " + users[1] + ",and " + users[2] + "!\n");
            System.out.println("Let's begin. \n");
        
            // 11 ROUNDS
            for(int i = 0; i < 11; i++){
                System.out.println("Round " + (i+1) +"!");
                // 3 USERS
                for(int j = 0; j < 3; j++){
                    inRoll = 0;
                    inColumns = 0;
                    while(inRoll == 0){ //While loop to keep going until valid
                        System.out.print(users[j] + "'s turn to roll the dice (type 'roll'): ");
                        isRoll = inputs.next();
                        System.out.println();

                        
                        if(!isRoll.equals("roll")){
                            System.out.println("That's not how you roll dice! Try again.\n");
                        }
                        else{
                            inRoll++;
                        } 
                    }
                     // Dice Rolls
                    dice[0] = rollDie();
                    dice[1] = rollDie();
                    displayDie(dice[0]);
                    displayDie(dice[1]);
                    currRollTotal = dice[0] + dice[1];
                    
                    System.out.println("You got a " + currRollTotal + "!\n");
                    
                    calculateScores(userPass, scores, colCheck);
                    System.out.println();
                    inputs.nextLine(); // Consume line
                    
                    // Check selected column
                    while(inColumns == 0){ //While loop to keep going until valid
                        System.out.print("Where would you like to store your number, " + users[j] + "?: ");
                        checkColumn = inputs.nextLine();
                        testColumn = notNum.matcher(checkColumn);
                        System.out.println();
                        
                        if(checkColumn.equals("")){
                            System.out.println("No column inputted. Try again.\n");
                        }
                        else if(testColumn.find()){
                            System.out.println("Please only use numbers. Try again.\n");
                        }
                        else if(Integer.parseInt(checkColumn) < 2 || Integer.parseInt(checkColumn) > 12){
                            System.out.println("That column number doesn't exist!\n");
                        }
                        else if(Integer.parseInt(checkColumn) == lastColumn && i == 0){ // Only check continuance if first round
                            System.out.println("The previous player already chose that column. This is the first round. Try again.\n");
                        }
                        else if(scores[j][Integer.parseInt(checkColumn) - 2] != 0){ // Non 0 means cell has been edited before
                            System.out.println("Sorry, you've already used that column!\n");
                        }
                        else{
                            lastColumn = Integer.parseInt(checkColumn); //set the selected column as the last column selected
                            scores[j][Integer.parseInt(checkColumn) - 2] = currRollTotal; //insert cell
                            inColumns++;
                            System.out.println();
                        }
                    }
                    
                    sums = calculateScores(userPass, scores, colCheck); //Generates table and grabs totals
                    System.out.println();
                }
            }// For Loop Parent End
            
            // Show everyone's scores and determine which was highest
            for(int x = 0; x < 3; x++){
                System.out.println(users[x] + " got a total of: " + sums[x]);
                
                if(sums[x] > maxSum){
                    maxIndex  = x;
                    maxSum = sums[x];
                    //If maxSum is beaten, and there was a previous tie, then sums[x] also beats the previous tie holder
                    //i.e. maxIndex = 0, maxSum = 1, tieIndice.get(0) = 1. 
                    //  if sums[2] > maxSum (sums[2] > sums[0]), then sums[2] > sums[1]
                    if(!tieIndice.isEmpty()){
                        tieIndice.remove(0);
                    }
                }
                else if(sums[x] == maxSum){
                    tieIndice.add(x);
                }
            }
            System.out.println();
            
            //RESULTS TEXT
            if(tieIndice.isEmpty()){
                System.out.println(users[maxIndex] + " is the winner!\n");
            }
            else if(tieIndice.size() > 1){ //Not just a tie between 2 people. 
                System.out.println("Everyone tied for first place!\n");
            }
            else{ //Grab the tied users
                System.out.println(users[maxIndex] + " and " + users[tieIndice.get(0)] + " tied for first place!\n");
            }
            for(int i = 0; i < 11; i++){
                // Check each column for the winner using colCheck array.
                switch(colCheck[i]){
                    case 0:
                        System.out.println(users[colCheck[i]] + " won column " + (i + 2) + ".");
                        break;
                    case 1:
                        System.out.println(users[colCheck[i]] + " won column " + (i + 2) + ".");
                        break;
                    case 2:
                        System.out.println(users[colCheck[i]] + " won column " + (i + 2) + ".");
                        break;
                    default:
                        System.out.println("Column " + (i + 2) + " was tied.");
                        break;
                }
            }
            System.out.println();
            
            // "Game Over" screen. User can enter "y" or "n";
            while(atEnd == 0){ //While loop to keep going until valid
                System.out.print("Would you like to keep playing? (y/n): ");
                yesno = inputs.next();
                
                if((!yesno.equals("y")) && (!yesno.equals("n"))){
                    System.out.println("That is not a valid input. Try again.\n"); 
                }
                else{
                    atEnd++;
                    System.out.println();
                }
            }
            
            // Restart or end based on input
            if(yesno.equals("n")){
                System.out.println("Thank you three for playing!");
                System.out.println("We hope to see you again. Bye!");
                inGame--;
            }
            else{
                System.out.println("Starting a new game!...");
            }
        }
        inputs.close();
    }
    
}
