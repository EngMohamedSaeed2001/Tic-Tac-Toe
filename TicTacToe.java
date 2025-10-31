import java.util.Scanner;
public class TicTacToe {
    private char[][] board ;

    public TicTacToe(){
        board = new char[3][3];
    }

    public void play() {

        // create board game
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        char player = 'X';
        boolean gameOver = false;
        Scanner scanner = new Scanner(System.in);

        while (!gameOver) {
            displayBoard(board);
            System.out.println("Player " + player + " add position ");
            System.out.println("Enter row: ");
            int row = scanner.nextInt();
            System.out.println("Enter col: ");
            int col = scanner.nextInt();

            if (board[row][col] == ' ') {

                board[row][col] = player;

                gameOver = isGameOver(board,player);



                if (gameOver) {
                    System.out.println("Player " + player + " Won");

                }

                player = (player == 'X') ?  'O' : 'X';

            } else {
                System.out.println("Invalid position try again !!!");
            }

        }
    }

    private  boolean isGameOver(char[][] board,char player) {
        // Check row
        for (int i = 0; i < board.length; i++) {
            if (board[i][0] == player && board[i][ 1] == player && board[i][ 2] == player) return true;
        }

        // Check col
        for (int i = 0; i < board.length; i++) {
            if (board[0][i] == player && board[1][i] == player&& board[ 2][i]==player) return true;
        }
        // Check left diagonal

        if (board[0][0] == player && board[ 1][1] == player && board[ 2][2]==player) return true;

        // Check right diagonal

        if (board[0][2] == player && board[1][1] ==player && board[ 2][0]==player) return true;


        return false;
    }

    private  void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");

            }

            System.out.println();
            System.out.println("-------------");

        }
    }
}