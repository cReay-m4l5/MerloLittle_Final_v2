package model;

import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import ui.ChessLogic;
import ui.ChessController;

public class Pawn extends Piece{
    private String color;
    private  GridPane board;
    private static boolean clicked = false;
    private VBox pieceToMove;

    public Pawn(String path, VBox cell, GridPane board, String color) {
        super(path, cell);
        this.color = color;
        this.board = board;
        pieceToMove = cell;
    }

    private void promote(VBox cell) {
        ChessLogic.promotePawn(cell, this);
    }

    @Override
    public void canMoveOnClick(MouseEvent event) {
        clicked = !clicked;
        removeMovePlaceholder();
        if(clicked) {
            int rowIndex = GridPane.getRowIndex((Node) event.getSource());
            int columnIndex = GridPane.getColumnIndex((Node) event.getSource());
            VBox cell = (VBox)  board.getChildren().get(8 * rowIndex + columnIndex);
            setPieceToMove(cell);
            canCapture(cell);
            if (color.equals("White")) {
                rowIndex--;
            } else {
                rowIndex++;
            }

            if (rowIndex < 0 || rowIndex > 7) {return;}
            cell = (VBox) board.getChildren().get(8 * rowIndex + columnIndex);
            if (isFree(cell)) {
                drawMovePlaceholder(cell);
                if (color.equals("White") && rowIndex + 1 == 6) {
                    cell = (VBox) board.getChildren().get((4 * 8 + columnIndex));
                    if (isFree(cell)) {
                        drawMovePlaceholder(cell);
                    }
                }
                if (color.equals("Black") && rowIndex - 1 == 1) {
                    cell = (VBox) board.getChildren().get(8 * 3 + columnIndex);
                    if (isFree(cell)) {
                        drawMovePlaceholder(cell);
                    }
                }
            }
        }
    }

    @Override
    public void canCapture(VBox cell) {
        int nextRowIndex = this.color.equals("White") ? GridPane.getRowIndex(cell) - 1 : GridPane.getRowIndex( cell) + 1;
        int currentColumnIndex = GridPane.getColumnIndex(cell);

        if (nextRowIndex >= 0 && nextRowIndex <= 7) {
            int plusColIndex = -1;
            int minusColIndex = -1;
            if (currentColumnIndex != 0) {
                minusColIndex = currentColumnIndex - 1;
            }
            if (currentColumnIndex != 7) {
                plusColIndex = currentColumnIndex + 1;
            }
            if (plusColIndex != -1) {
                VBox capture = (VBox) board.getChildren().get(nextRowIndex * 8 + minusColIndex);
                //TODO: If logic using Chess controller for capture
            }
            if (minusColIndex != -1) {
                VBox capture = (VBox) board.getChildren().get(nextRowIndex * 8 + minusColIndex);
                //TODO: If logic using Chess Controller for capture
            }
        }
    }

    public void moveOnClick(MouseEvent event) {
        Node node = (Node) event.getSource();
        int rowIndex = GridPane.getRowIndex(node.getParent());
        int colIndex = GridPane.getColumnIndex((node.getParent()));
        VBox moveToCell = (VBox) board.getChildren().get(rowIndex * 8 +colIndex);
        ImageView piece = (ImageView) pieceToMove.getChildren().get(0);

        pieceToMove.getChildren().remove(piece);
        pieceToMove.setOnMouseClicked(null);
        removeMovePlaceholder();
        moveToCell.getChildren().add(piece);
        pieceToMove = moveToCell;
        moveToCell.setOnMouseClicked(ev -> canMoveOnClick(ev));
        if (rowIndex == 0 || rowIndex == 7) {
            promote(moveToCell);
        }
    }

    public void captureOnClick(VBox cell) {
        cell.getChildren().remove(0);
        pieceToMove.setOnMouseClicked(null);
        removeMovePlaceholder();
        cell.getChildren().add((ImageView) pieceToMove.getChildren().get(0));
        pieceToMove.getChildren().removeAll();
        pieceToMove = cell;
        cell.setOnMouseClicked(ev -> canMoveOnClick(ev));
        if (GridPane.getRowIndex(cell) == 0 || GridPane.getRowIndex(cell) == 7) {
            promote(cell);
        }
    }

    @Override
    public String getColor() {
        return color;
    }
}
