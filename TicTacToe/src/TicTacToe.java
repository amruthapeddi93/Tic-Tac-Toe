import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            char[][] board = {
                    {' ', ' ', ' '},
                    {' ', ' ', ' '},
                    {' ', ' ', ' '}
            };
            char currentPlayer = 'X';
            boolean gameWon = false;
            int moves = 0;

            while (!gameWon && moves < 9) {
                printBoard(board);
                System.out.println("Player " + currentPlayer + ", enter move (row 0-2 and col 0-2): ");
                int row = scanner.nextInt();
                int col = scanner.nextInt();

                if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
                    board[row][col] = currentPlayer;
                    moves++;
                    gameWon = checkWin(board, currentPlayer);

                    if (gameWon) {
                        printBoard(board);
                        System.out.println("Player " + currentPlayer + " wins!");
                    } else if (moves == 9) {
                        printBoard(board);
                        System.out.println("It's a draw!");
                    } else {
                        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                    }
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            }

            System.out.print("Play another round? (y/n): ");
            playAgain = scanner.next().equalsIgnoreCase("y");
        }
        scanner.close();
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static boolean checkWin(char[][] board, char p) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == p && board[i][1] == p && board[i][2] == p) ||
                    (board[0][i] == p && board[1][i] == p && board[2][i] == p)) {
                return true;
            }
        }
        return (board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
                (board[0][2] == p && board[1][1] == p && board[2][0] == p);
    }
}