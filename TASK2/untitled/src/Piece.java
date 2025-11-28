import java.util.ArrayList;
import java.util.List;

public class Piece {
    PieceType type;
    Color color;
    Position position;

    public Piece(PieceType type, Color color, Position position) {
        this.type = type;
        this.color = color;
        this.position = position;
    }

    public List<Position> getPossibleMoves(Board board) {
        List<Position> moves = new ArrayList<>();

        switch (type) {
            case KING:
                moves.addAll(getKingMoves(board));
                break;
            case GENERAL:
                moves.addAll(getGeneralMoves(board));
                break;
            case GIRAFFE:
                moves.addAll(getGiraffeMoves(board));
                break;
            case VIZIER:
                moves.addAll(getVizierMoves(board));
                break;
            case KNIGHT:
                moves.addAll(getKnightMoves(board));
                break;
            case BISHOP:
                moves.addAll(getBishopMoves(board));
                break;
            case ROOK:
                moves.addAll(getRookMoves(board));
                break;
            case WAR_MACHINE:
                moves.addAll(getWarMachineMoves(board));
                break;
            case PAWN:
                moves.addAll(getPawnMoves(board));
                break;
        }

        return moves;
    }

    private List<Position> getKingMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            Position newPos = new Position(position.x + dx[i], position.y + dy[i]);
            if (newPos.isValid() && (board.getPieceAt(newPos) == null ||
                    board.getPieceAt(newPos).color != color)) {
                moves.add(newPos);
            }
        }
        return moves;
    }

    private List<Position> getGeneralMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        moves.addAll(getRookMoves(board));
        moves.addAll(getBishopMoves(board));
        return moves;
    }

    private List<Position> getGiraffeMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        moves.addAll(getGeneralMoves(board));
        moves.addAll(getKnightMoves(board));
        return moves;
    }

    private List<Position> getVizierMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        moves.addAll(getBishopMoves(board));
        moves.addAll(getKnightMoves(board));
        return moves;
    }

    private List<Position> getKnightMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        for (int i = 0; i < 8; i++) {
            Position newPos = new Position(position.x + dx[i], position.y + dy[i]);
            if (newPos.isValid() && (board.getPieceAt(newPos) == null ||
                    board.getPieceAt(newPos).color != color)) {
                moves.add(newPos);
            }
        }
        return moves;
    }

    private List<Position> getBishopMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[] dx = {-1, -1, 1, 1};
        int[] dy = {-1, 1, -1, 1};

        for (int i = 0; i < 4; i++) {
            for (int step = 1; step < 10; step++) {
                Position newPos = new Position(position.x + dx[i] * step, position.y + dy[i] * step);
                if (!newPos.isValid()) break;

                Piece target = board.getPieceAt(newPos);
                if (target == null) {
                    moves.add(newPos);
                } else {
                    if (target.color != color) {
                        moves.add(newPos);
                    }
                    break;
                }
            }
        }
        return moves;
    }

    private List<Position> getRookMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {
            for (int step = 1; step < 10; step++) {
                Position newPos = new Position(position.x + dx[i] * step, position.y + dy[i] * step);
                if (!newPos.isValid()) break;

                Piece target = board.getPieceAt(newPos);
                if (target == null) {
                    moves.add(newPos);
                } else {
                    if (target.color != color) {
                        moves.add(newPos);
                    }
                    break;
                }
            }
        }
        return moves;
    }

    private List<Position> getWarMachineMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        moves.addAll(getRookMoves(board));
        moves.addAll(getKnightMoves(board));
        return moves;
    }

    private List<Position> getPawnMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int direction = (color == Color.WHITE) ? 1 : -1;

        Position forward = new Position(position.x, position.y + direction);
        if (forward.isValid() && board.getPieceAt(forward) == null) {
            moves.add(forward);
        }

        int[] captureX = {-1, 1};
        for (int dx : captureX) {
            Position capturePos = new Position(position.x + dx, position.y + direction);
            if (capturePos.isValid()) {
                Piece target = board.getPieceAt(capturePos);
                if (target != null && target.color != color) {
                    moves.add(capturePos);
                }
            }
        }

        return moves;
    }

    @Override
    public String toString() {
        switch (type) {
            case KING: return color == Color.WHITE ? "Кр" : "кр";
            case GENERAL: return color == Color.WHITE ? "Гн" : "гн";
            case GIRAFFE: return color == Color.WHITE ? "Жр" : "жр";
            case VIZIER: return color == Color.WHITE ? "Вз" : "вз";
            case KNIGHT: return color == Color.WHITE ? "Кн" : "кн";
            case BISHOP: return color == Color.WHITE ? "Сл" : "сл";
            case ROOK: return color == Color.WHITE ? "Лд" : "лд";
            case WAR_MACHINE: return color == Color.WHITE ? "Бм" : "бм";
            case PAWN: return color == Color.WHITE ? "Пш" : "пш";
            default: return "  ";
        }
    }
}