import java.util.ArrayList;
import java.util.List;


public class Board {
    private Piece[][] grid;
    private List<Piece> whitePieces;
    private List<Piece> blackPieces;

    public Board() {
        grid = new Piece[10][10];
        whitePieces = new ArrayList<>();
        blackPieces = new ArrayList<>();
        initializeBoard();
    }

    private void initializeBoard() {
        placePiece(new Piece(PieceType.KING, Color.WHITE, new Position(5, 0)));
        placePiece(new Piece(PieceType.GIRAFFE, Color.WHITE, new Position(4, 0)));
        placePiece(new Piece(PieceType.VIZIER, Color.WHITE, new Position(3, 0)));
        placePiece(new Piece(PieceType.GENERAL, Color.WHITE, new Position(6, 0)));
        placePiece(new Piece(PieceType.ROOK, Color.WHITE, new Position(0, 0)));
        placePiece(new Piece(PieceType.ROOK, Color.WHITE, new Position(9, 0)));
        placePiece(new Piece(PieceType.KNIGHT, Color.WHITE, new Position(1, 0)));
        placePiece(new Piece(PieceType.KNIGHT, Color.WHITE, new Position(8, 0)));
        placePiece(new Piece(PieceType.BISHOP, Color.WHITE, new Position(2, 0)));
        placePiece(new Piece(PieceType.BISHOP, Color.WHITE, new Position(7, 0)));
        placePiece(new Piece(PieceType.WAR_MACHINE, Color.WHITE, new Position(4, 1)));
        placePiece(new Piece(PieceType.WAR_MACHINE, Color.WHITE, new Position(5, 1)));

        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(0, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(1, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(2, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(3, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(4, 2)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(5, 2)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(6, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(7, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(8, 1)));
        placePiece(new Piece(PieceType.PAWN, Color.WHITE, new Position(9, 1)));/////////

        placePiece(new Piece(PieceType.KING, Color.BLACK, new Position(4, 9)));
        placePiece(new Piece(PieceType.GIRAFFE, Color.BLACK, new Position(5, 9)));
        placePiece(new Piece(PieceType.VIZIER, Color.BLACK, new Position(6, 9)));
        placePiece(new Piece(PieceType.GENERAL, Color.BLACK, new Position(3, 9)));
        placePiece(new Piece(PieceType.ROOK, Color.BLACK, new Position(0, 9)));
        placePiece(new Piece(PieceType.ROOK, Color.BLACK, new Position(9, 9)));
        placePiece(new Piece(PieceType.KNIGHT, Color.BLACK, new Position(1, 9)));
        placePiece(new Piece(PieceType.KNIGHT, Color.BLACK, new Position(8, 9)));
        placePiece(new Piece(PieceType.BISHOP, Color.BLACK, new Position(2, 9)));
        placePiece(new Piece(PieceType.BISHOP, Color.BLACK, new Position(7, 9)));
        placePiece(new Piece(PieceType.WAR_MACHINE, Color.BLACK, new Position(4, 8)));
        placePiece(new Piece(PieceType.WAR_MACHINE, Color.BLACK, new Position(5, 8)));

        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(0, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(1, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(2, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(3, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(4, 7)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(5, 7)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(6, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(7, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(8, 8)));
        placePiece(new Piece(PieceType.PAWN, Color.BLACK, new Position(9, 8)));
    }

    private void placePiece(Piece piece) {
        grid[piece.position.x][piece.position.y] = piece;
        if (piece.color == Color.WHITE) {
            whitePieces.add(piece);
        } else {
            blackPieces.add(piece);
        }
    }

    public Piece getPieceAt(Position pos) {
        if (!pos.isValid()) return null;
        return grid[pos.x][pos.y];
    }

    public void movePiece(Piece piece, Position newPosition) {
        grid[piece.position.x][piece.position.y] = null;

        Piece target = getPieceAt(newPosition);
        if (target != null) {
            if (target.color == Color.WHITE) {
                whitePieces.remove(target);
            } else {
                blackPieces.remove(target);
            }
        }

        piece.position = newPosition;
        grid[newPosition.x][newPosition.y] = piece;

        if (piece.type == PieceType.PAWN) {
            if ((piece.color == Color.WHITE && newPosition.y == 9) ||
                    (piece.color == Color.BLACK && newPosition.y == 0)) {
                piece.type = PieceType.GENERAL;
            }
        }
    }

    public boolean isKingInCheck(Color color) {
        Position kingPos = findKingPosition(color);
        if (kingPos == null) return false;

        List<Piece> opponentPieces = (color == Color.WHITE) ? blackPieces : whitePieces;

        for (Piece piece : opponentPieces) {
            List<Position> moves = piece.getPossibleMoves(this);
            if (moves.contains(kingPos)) {
                return true;
            }
        }

        return false;
    }

    public boolean isCheckmate(Color color) {
        if (!isKingInCheck(color)) return false;

        List<Piece> pieces = (color == Color.WHITE) ? whitePieces : blackPieces;

        for (Piece piece : pieces) {
            List<Position> moves = piece.getPossibleMoves(this);
            for (Position move : moves) {
                Board testBoard = copy();
                Piece testPiece = testBoard.getPieceAt(piece.position);
                testBoard.movePiece(testPiece, move);

                if (!testBoard.isKingInCheck(color)) {
                    return false;
                }
            }
        }

        return true;
    }

    private Position findKingPosition(Color color) {
        List<Piece> pieces = (color == Color.WHITE) ? whitePieces : blackPieces;
        for (Piece piece : pieces) {
            if (piece.type == PieceType.KING) {
                return piece.position;
            }
        }
        return null;
    }

    Board copy() {
        Board copy = new Board();
        copy.grid = new Piece[10][10];
        copy.whitePieces = new ArrayList<>();
        copy.blackPieces = new ArrayList<>();

        for (Piece piece : whitePieces) {
            Piece pieceCopy = new Piece(piece.type, piece.color,
                    new Position(piece.position.x, piece.position.y));
            copy.placePiece(pieceCopy);
        }
        for (Piece piece : blackPieces) {
            Piece pieceCopy = new Piece(piece.type, piece.color,
                    new Position(piece.position.x, piece.position.y));
            copy.placePiece(pieceCopy);
        }

        return copy;
    }

    public void printBoard() {
        System.out.println("     a   b   c   d   e   f   g   h   i   j");
        System.out.println("   ╔═══╦═══╦═══╦═══╦═══╦═══╦═══╦═══╦═══╦═══╗");

        for (int y = 9; y >= 0; y--) {
            System.out.printf("%2d ║", y + 1);
            for (int x = 0; x < 10; x++) {
                Piece piece = grid[x][y];
                if (piece == null) {
                    if ((x + y) % 2 == 0) {
                        System.out.print(" █ ║");
                    } else {
                        System.out.print("   ║");
                    }
                } else {
                    System.out.print(piece + " ║");
                }
            }
            System.out.printf(" %2d", y + 1);
            System.out.println();

            if (y > 0) {
                System.out.println("   ╠═══╬═══╬═══╬═══╬═══╬═══╬═══╬═══╬═══╬═══╣");
            }
        }

        System.out.println("   ╚═══╩═══╩═══╩═══╩═══╩═══╩═══╩═══╩═══╩═══╝");
        System.out.println("     a   b   c   d   e   f   g   h   i   j");

        System.out.println("\n Обозначения:");
        System.out.println("Белые: Кр-король, Гн-генерал, Жр-жираф, Вз-визирь, Кн-конь, Сл-слон, Лд-ладья, Бм-боевая машина, Пш-пешка");
        System.out.println("Черные: строчные буквы");
    }
}