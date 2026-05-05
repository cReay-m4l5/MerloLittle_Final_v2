package model;


import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import ui.ChessController;

public class Bishop extends Piece {
    private String color;
    private GridPane board;
    private static boolean clicked = false;

    public Bishop(String path, VBox cell, GridPane board, String color) {
        super(path, cell);
        this.color = color;
        this.board = board;
    }

    @Override
    public void canMoveOnClick(MouseEvent event) {
        clicked = !clicked;
        removeMovePlaceholder();
        if(clicked) {
            int rowIndex = GridPane.getRowIndex((Node) event.getSource());
            int columnIndex = GridPane.getColumnIndex((Node) event.getSource());
            VBox currentCell = (VBox) board.getChildren().get(8 * rowIndex + columnIndex);
            setPieceToMove(currentCell);
            // move up right
            VBox checkCell;
            rowIndex--;
            columnIndex++;
            while (rowIndex >= 0 && columnIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + columnIndex);
                if(!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex--;
                columnIndex++;
            }
            // move down right
            rowIndex = GridPane.getRowIndex(currentCell) + 1;
            columnIndex = GridPane.getColumnIndex(currentCell) + 1;
            while (rowIndex <= 7 && columnIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + columnIndex);
                if(!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex++;
                columnIndex++;
            }
            // move left down
            rowIndex = GridPane.getRowIndex(currentCell) + 1;
            columnIndex = GridPane.getColumnIndex(currentCell) - 1;
            while (rowIndex <= 7 && columnIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + columnIndex);
                if(!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex++;
                columnIndex--;
            }
            // move up left
            rowIndex = GridPane.getRowIndex(currentCell) - 1;
            columnIndex = GridPane.getColumnIndex(currentCell) - 1;
            while (columnIndex >= 0 && rowIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + columnIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                columnIndex--;
                rowIndex--;
            }
        }
    }

    @Override
    public void canCapture(VBox cell) {
        if(!this.getColor().equals(ChessController.getColor(cell))) {
            drawCapturePlaceholder(cell);
        }
    }

    @Override
    public String getColor() {
        return color;
    }
}
