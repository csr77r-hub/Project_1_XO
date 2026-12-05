//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
    System.out.println(" ");
    System.out.println("\" Welcome to tic tac toe game \"" +
            "\n    user (x) , computer (o) ");

    int numberOfTime;

    while (true) {
        try {
            System.out.print("\nEnter how many rounds you want to play: ");
            numberOfTime = input.nextInt();
            if (numberOfTime>0){
                break;
            }
            System.out.println("Please enter positive number.");
        } catch (InputMismatchException e) {
            System.out.print("Please enter number.");
            input.nextLine();
        }
    }

    for (int i = 1; i <= numberOfTime; i++) {
        System.out.print("\nThe round is: "+i);
        char[][] boardGame = new char[3][3];

        char user = 'x';
        char computer = 'o';
        startBoard(boardGame);
        boardGamePrint(boardGame);

        while (true) {
            userRole(boardGame, user, input);
            boardGamePrint(boardGame);
            if (winner(boardGame, user)) {
                System.out.println("\nCongratulations you won.");
                break;
            }
            if (fullBoardA(boardGame)) {
                System.out.println("It is a draw");
                break;
            }

            computerRole(boardGame, computer);
            boardGamePrint(boardGame);
            if (winner(boardGame, computer)) {
                System.out.println("\nCongratulations won computer.");
                break;
            }
            if (fullBoardA(boardGame)) {
                System.out.println("\nOops, no winner play again.");
                break;
            }
        }
    }
}

static void startBoard(char[][] boardGame) {
    for (int rowBoard = 0; rowBoard < 3; rowBoard++) {
        for (int colBoard = 0; colBoard < 3; colBoard++) {
            boardGame[rowBoard][colBoard] = '_';
        }
    }
}


static void boardGamePrint(char[][] boardGame) {
    System.out.println("\n    |*** tic tac toe ***| ");
    for (int rowBoard = 0; rowBoard < 3; rowBoard++) {
        System.out.print("        | ");
        for (int colBoard = 0; colBoard < 3; colBoard++) {
            System.out.print(boardGame[rowBoard][colBoard] + " | ");
        }
        System.out.println();
    }
}


static boolean positionFoundOrNotfound(char[][] boardGame, int row, int column) {
    if (row < 0 || row > 2 || column < 0 || column > 2) {
        return false;
    }
    return boardGame[row][column] == '_';
}


static void userRole(char[][] boardGame, char enterUser, Scanner input) {
    while (true) {
        try {
            System.out.print("\nPlease enter row: ");
            int numRowU = input.nextInt();
            System.out.print("\nPlease enter column: ");
            int numColumnU = input.nextInt();
            while (!positionFoundOrNotfound(boardGame, numRowU, numColumnU)) {
                System.out.println("Invalid position: ");
                System.out.print("Please enter row: ");
                numRowU = input.nextInt();
                System.out.print("Please enter column: ");
                numColumnU = input.nextInt();
            }
            boardGame[numRowU][numColumnU] = enterUser;
            break;
        } catch (InputMismatchException e) {
            System.out.print("Please enter number.");
            input.nextLine();
        }
    }
}


static void computerRole(char[][] boardGame, char enterComputer) {
    Random rnd = new Random();
    int numRowC = rnd.nextInt(3);
    int numColumnC = rnd.nextInt(3);
    while (!positionFoundOrNotfound(boardGame, numRowC, numColumnC)) {
        numRowC = rnd.nextInt(3);
        numColumnC = rnd.nextInt(3);
    }
    boardGame[numRowC][numColumnC] = enterComputer;
    System.out.println("\nComputer: " + numRowC + " , " + numColumnC);
}


static boolean fullBoardA(char[][] boardGame) {
    for (int rowBoard = 0; rowBoard < 3; rowBoard++) {
        for (int colBoard = 0; colBoard < 3; colBoard++) {
            if (boardGame[rowBoard][colBoard] == '_') {
                return false;
            }
        }
    }
    return true;
}


static boolean winner(char[][] boardGame, char charSymbol) {
    for (int i = 0; i < 3; i++) {
        if (boardGame[i][0] == charSymbol && boardGame[i][1] == charSymbol && boardGame[i][2] == charSymbol) {
            return true;
        }
        if (boardGame[0][i] == charSymbol && boardGame[1][i] == charSymbol && boardGame[2][i] == charSymbol) {
            return true;
        }
    }
    if (boardGame[0][0] == charSymbol && boardGame[1][1] == charSymbol && boardGame[2][2] == charSymbol) {
        return true;
    }
    if (boardGame[0][2] == charSymbol && boardGame[1][1] == charSymbol && boardGame[2][0] == charSymbol) {
        return true;
    }
    return false;
}


