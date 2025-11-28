import java.util.List;
import java.util.Scanner;

public class GreatChess {
    private Board board;
    private Color currentPlayer;
    private Scanner scanner;

    public GreatChess() {
        board = new Board();
        currentPlayer = Color.WHITE;
        scanner = new Scanner(System.in);
    }

    public void play() {
        System.out.println("   Добро пожаловать в Великие шахматы!");
        System.out.println("   Особенности:");
        System.out.println("   - Доска 10x10");
        System.out.println("   - Рокировки нет");
        System.out.println("   - Пешка превращается только в генерала");
        System.out.println("   - Нет взятия на проходе");
        System.out.println("   - Первый ход делают белые");
        System.out.println();

        while (true) {
            board.printBoard();
            System.out.println("\nХод: " + (currentPlayer == Color.WHITE ? "Белые" : "Черные"));

            if (board.isCheckmate(currentPlayer)) {
                System.out.println("МАТ! Победа за " +
                        (currentPlayer == Color.WHITE ? "черными" : "белыми") + "!");
                break;
            }

            if (board.isKingInCheck(currentPlayer)) {
                System.out.println("ШАХ!");
            }

            if (!makeMove()) {
                System.out.println("Некорректный ход. Попробуйте снова.");
                continue;
            }

            currentPlayer = (currentPlayer == Color.WHITE) ? Color.BLACK : Color.WHITE;
        }

        scanner.close();
    }

    private boolean makeMove() {
        System.out.print("Введите ход (например, 'e3 e4' или 'exit' для выхода): ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.equals("exit")) {
            System.exit(0);
        }

        String[] parts = input.split(" ");
        if (parts.length != 2) {
            return false;
        }

        Position from = parsePosition(parts[0]);
        Position to = parsePosition(parts[1]);

        if (from == null || to == null) {
            return false;
        }

        Piece piece = board.getPieceAt(from);
        if (piece == null || piece.color != currentPlayer) {
            return false;
        }

        List<Position> possibleMoves = piece.getPossibleMoves(board);
        if (!possibleMoves.contains(to)) {
            return false;
        }

        Board testBoard = board.copy();
        Piece testPiece = testBoard.getPieceAt(from);
        testBoard.movePiece(testPiece, to);

        if (testBoard.isKingInCheck(currentPlayer)) {
            return false;
        }

        board.movePiece(piece, to);

        System.out.println("Ход выполнен: " + piece + " с " + from + " на " + to);
        return true;
    }

    private Position parsePosition(String posStr) {
        if (posStr.length() != 2) return null;

        char v = posStr.charAt(0);
        char h = posStr.charAt(1);

        if (v < 'a' || v > 'j' || h < '1' || h > '9') {
            return null;
        }

        int x = v - 'a';
        int y = h - '1';

        return new Position(x, y);
    }

    public static void main(String[] args) {
        GreatChess game = new GreatChess();
        game.play();
    }
}