package lab03;


import java.util.Scanner;
import java.util.Random;

public class Lab03 {

    private static Scanner input = new Scanner(System.in);
    private static final char EMPTY = ' ';
    private static char[][] board;

    public static void main(String[] args) {
        boolean end;
        boolean humanTurn = chooseOption(new String[]{"Primeiro humano", "Primeiro computador"}) == 1;
        boolean humanX = chooseOption(new String[]{"Humano X", "Humano 0"}) == 1;

        
 initializeBoard(readBoardSize());
 printlnBoard(false);

 do {
 System.out.println();
 humanTurn = play(humanTurn, humanX);
 printlnBoard(false);
 end = checkVictory();
 if (end) {
 System.out.println("Ganhou o " + (humanTurn ? "computador" : "humano") + "!");
 } else {
 end = noMoreMoves();
 if (end) {
 System.out.println("Empataram!");
 }
 }
 } while (!end);
    }

    private static int chooseOption(String[] string) {
        int option = 0;

        for (int i = 0; i < string.length; ++i) {
            System.out.println((i + 1) + " - " + string[i]);
        }

        do {
            System.out.print("Escolha entre [1," + string.length + "]: ");
            option = input.nextInt();

            if (option > string.length || option < 1) {
                System.out.println("Opção invalida! [1," + string.length + "]");
            }
        } while (option > string.length || option < 1);

        return option;
    }
    
    private static int readBoardSize() {
        int size = 0;
        int minSize = 3;

        do{
            System.out.print("Indique um tamanho para o tabuleiro: ");
            size = input.nextInt();
        } while (size < minSize);
        return size;
    }
    
    private static void initializeBoard(int size) {
        board = new char[size][size];
        
        for (int i = 0; i < size; ++i){
            for (int v = 0; v < size; ++v){
             board[i][v] = EMPTY;   
            }
            
        }
    }
    
    private static int getPosition(int row, int column){
        
        return (row * board.length + column + 1);
    }
    
    private static int[] getRowColumn(int position){
        int row;
        int column;
        
        position--;
        
        row = position / board.length;
        column = position % board.length;
        
        return new int[]{row, column};
    }
   
    private static boolean isEmpty (int line, int column){
      return board[line][column] == EMPTY;
    }
    
    private static boolean isEmpty (int posmortal){
        posmortal--;
        
      if (isEmpty(posmortal/board.length,posmortal%board.length))
      {return true;}
      
      return false;
    }
    
    private static int getPositionMaxLength() {
    int maxPosition = board.length * board.length;
    String maxPositionStr = "" + maxPosition;
    return maxPositionStr.length();
    }
    
    private static String getRepeatedChar(char character){
    String repeatedChar = "";
    
    for (int i = 0; i <getPositionMaxLength() ; ++i){
        repeatedChar += character;
    }
    return repeatedChar;
}
    
    private static String getPositionFormatter() {
    int n = getPositionMaxLength();
    return "%0" + n + "d";
}
    
private static void printlnRow(int row, boolean printPositions) {
    for (int col = 0; col < board.length; col++) {
        if (col > 0) System.out.print("|");

        if (printPositions) {
            int pos = getPosition(row, col);
            if (isEmpty(row, col)) {
                System.out.print(String.format("%" + getPositionMaxLength() + "d", pos));
            } else {
                System.out.print(getRepeatedChar(' '));
            }
        } else {
            char c = board[row][col];
            if (c == EMPTY) {
                System.out.print(getRepeatedChar(' '));
            } else {
                int padding = getPositionMaxLength() - 1; 
                int left = padding / 2;
                int right = padding - left;
                System.out.print(getRepeatedChar(' ').substring(0, left) + c + getRepeatedChar(' ').substring(0, right));
            }
        }
    }
    System.out.println();
}

private static void printlnRowSeparator(boolean printPositions) {
    for (int col = 0; col < board.length; col++) {
        if (col > 0) System.out.print("+");
        System.out.print(getRepeatedChar('-'));
    }
    System.out.println();
}

private static void printlnBoard(boolean printPositions) {
    for (int row = 0; row < board.length; row++) {
        if (row > 0) printlnRowSeparator(printPositions);
        printlnRow(row, printPositions);
    }
}
    
private static int readPosition() {
    int pos;
    do {
        
        printlnBoard(true);
        
       
        System.out.print("Escolha uma posição: ");
        pos = input.nextInt();
        
      
        if (!isEmpty(pos)) {
            System.out.println("Posição ocupada! Escolha outra.");
        }
    } while (!isEmpty(pos));
    
    return pos; 
}
    private static int getEmptyPositionsCounter() {
    int count = 0; 
    
    for (int row = 0; row < board.length; row++) {
        for (int col = 0; col < board.length; col++) {
            if (isEmpty(row, col)) {
                count++;
            }
        }
    }
    
    return count; 
}
    
    private static int[] getEmptyPositions() {
    int emptyCount = getEmptyPositionsCounter();
    int[] result = new int[emptyCount];
    int index = 0; 
    for (int row = 0; row < board.length; row++) {
        for (int col = 0; col < board.length; col++) {
            if (isEmpty(row, col)) {
                result[index] = getPosition(row, col); 
                index++; 
            }
        }
    }

        return result;
    }
    
private static int pickPosition() {
    int[] emptyPositions = getEmptyPositions();
    if (emptyPositions.length == 0) {
        return -1;
    }

    Random rand = new Random();
    int randomIndex = rand.nextInt(emptyPositions.length);
    return emptyPositions[randomIndex];
}

private static boolean play(boolean humanTurn, boolean humanX) {
    int pos;       
    char symbol;  

    if (humanTurn) {
        pos = readPosition();
        symbol = humanX ? 'X' : 'O';
    } else {
        pos = pickPosition();
        symbol = humanX ? 'O' : 'X';
    }

    int[] rc = getRowColumn(pos);
    board[rc[0]][rc[1]] = symbol;

    return !humanTurn;
    }

private static boolean noMoreMoves() {
    return getEmptyPositionsCounter() == 0;
}

private static boolean checkVictory() {
    int n = board.length;


    for (int row = 0; row < n; row++) {
        char first = board[row][0];
        if (first == EMPTY) continue;

        boolean allEqual = true;
        for (int col = 1; col < n; col++) {
            if (board[row][col] != first) {
                allEqual = false;
                break;
            }
        }
        if (allEqual) return true;
    }

    for (int col = 0; col < n; col++) {
        char first = board[0][col];
        if (first == EMPTY) continue;

        boolean allEqual = true;
        for (int row = 1; row < n; row++) {
            if (board[row][col] != first) {
                allEqual = false;
                break;
            }
        }
        if (allEqual) return true;
    }

    char first = board[0][0];
    if (first != EMPTY) {
        boolean allEqual = true;
        for (int i = 1; i < n; i++) {
            if (board[i][i] != first) {
                allEqual = false;
                break;
            }
        }
        if (allEqual) return true;
    }

    first = board[0][n - 1];
    if (first != EMPTY) {
        boolean allEqual = true;
        for (int i = 1; i < n; i++) {
            if (board[i][n - 1 - i] != first) {
                allEqual = false;
                break;
            }
        }
        if (allEqual) return true;
    }
    return false;
}
}