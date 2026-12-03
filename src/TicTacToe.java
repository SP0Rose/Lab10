import java.util.Scanner;

public class TicTacToe {
    //Make game board here so it can be accessed by all methods
    private static String[][] board = new String[3][3];


    //main method - game simulated here
    public static void main(String[] args) {
        //Variables you might want to make
        Scanner scan = new Scanner(System.in);
        String player1 = "X";
        String player2 = "O";
        String conti;
        int p1row;
        int p1col;
        int p2row;
        int p2col;
        boolean player1Valid;
        boolean player2Valid;
        boolean gameOver;
        boolean playAgain = false;
        boolean valid = false;

        //This do-while loops allows for multiple games to be played
        do {
            clearBoard();
            gameOver = false;
            //This do-while loop keeps running while the game is still going
            //Stops once a winner or tie occurs
            do {
                player1Valid = false;
                player2Valid = false;

                //Player 1 - loops until valid move made
                do {
                    System.out.println("Player 1:");
                    p1row = InputHelper.getRangedInt(scan, "Enter which row you want to play in:", 0, 2);
                    p1col = InputHelper.getRangedInt(scan, "Enter which column you want to play in:", 0, 2);
                    if (isValidMove(p1row, p1col)){
                        board[p1row][p1col] = player1;
                        player1Valid = true;
                    } else {
                        System.out.println("There's already a move there. Try again.");
                    }
                    displayBoard();
                } while (!player1Valid);

                if (isWin(player1)){
                    System.out.println("Player 1 wins!");
                    gameOver = true;
                } else if (isTie(player1, player2)){
                    System.out.println("You tied!");
                    gameOver = true;
                }

                //Player 2 - loops until valid move made
                do {
                    System.out.println("Player 2:");
                    p2row = InputHelper.getRangedInt(scan, "Enter which row you want to play in:", 0, 2);
                    p2col = InputHelper.getRangedInt(scan, "Enter which column you want to play in:", 0, 2);
                    if (isValidMove(p2row, p2col)){
                        board[p2row][p2col] = player2;
                        player2Valid = true;
                    } else {
                        System.out.println("There's already a move there. Try again.");
                    }
                    displayBoard();
                } while (!player2Valid);

                if (isWin(player2)){
                    System.out.println("Player 2 wins!");
                    gameOver = true;
                }
            } while (!gameOver);

            System.out.println("Do you want to play again?");
            conti = scan.nextLine();

            do {
                if (conti.equalsIgnoreCase("Y") || conti.equalsIgnoreCase("Yes")) {
                    System.out.println("You will play again.");
                    valid = true;
                } else if (conti.equalsIgnoreCase("N") || conti.equalsIgnoreCase("No")) {
                    System.out.println("Goodbye.");
                    valid = true;
                    playAgain = true;
                } else {
                    System.out.println("Error: Please enter yes or no.");
                }
            } while (!valid);

        } while (!playAgain);
    }

    // Helper methods go here
    private static void clearBoard(){
        //Accesses each row
        for(int r = 0; r < board.length; r++){
        //Accesses each column in the row
            for(int c = 0; c < board[r].length; c++){
                board[r][c] = "-";
            }
        }
    }

    private static void displayBoard(){
        //Accesses each row
        for(int r = 0; r < board.length; r++){
            //Accesses each column in the row
            for(int c = 0; c < board[r].length; c++){
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int col){
        return board[row][col].equalsIgnoreCase("-");
    }

    private static boolean isRowWin(String player){
        //Accesses each row
        for(int r = 0; r < board.length; r++){
            //Accesses each column in the row
            boolean isWin = true;
            for(int c = 0; c < board[r].length; c++){
                if (!board[r][c].equals(player)){
                    isWin = false;
                }
            }

            if (isWin){
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player){
        //Accesses each row
        for(int c = 0; c < board[0].length; c++){
            //Accesses each column in the row
            boolean isWin = true;
            for(int r = 0; r < board.length; r++){
                if (!board[r][c].equals(player)) {
                    isWin = false;
                    break;
                }
            }

            if (isWin){
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player){
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)){
            return true;
        } else return board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player);
    }

    private static boolean isWin(String player){
        if (TicTacToe.isColWin(player) || TicTacToe.isRowWin(player) || TicTacToe.isDiagonalWin(player)){
            return true;
        }
        return false;
    }

    private static boolean isTie(String player1, String player2){
        if (!TicTacToe.isColWin(player1) && !TicTacToe.isRowWin(player1) && !TicTacToe.isDiagonalWin(player1) && !TicTacToe.isColWin(player2) && !TicTacToe.isRowWin(player2) && !TicTacToe.isDiagonalWin(player2)){
            return true;
        }
        return false;
    }
}