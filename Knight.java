package model;

import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import ui.ChessController;

import java.awt.*;

public class Knight extends Piece {
    private String color;
    private GridPane board;
    private static boolean clicked = false;

    public Knight (String path, VBox cell, GridPane board, String color) {
        super(path, cell);
        this.color = color;
        this.board = board;
    }

    private void testMove(int toMoveRowIndex, int toMoveColIndex) {
        VBox cellToMove = (VBox) board.getChildren().get(8 * toMoveRowIndex + toMoveColIndex);
        if(!isFree(cellToMove)) {
            canCapture(cellToMove);
            return;
        }
        drawMovePlaceholder(cellToMove);
    }

    @Override
    public void canMoveOnClick(MouseEvent event) {
        clicked = !clicked;
        removeMovePlaceholder();
        if (clicked) {
            int rowIndex = GridPane.getRowIndex((Node) event.getSource());
            int columnIndex = GridPane.getColumnIndex((Node) event.getSource());
            VBox currentCell = (VBox) board.getChildren().get(8 * rowIndex + columnIndex);
            setPieceToMove(currentCell);
            // Move up, left or right
            int toMoveRowIndex = rowIndex - 2;
            int toMoveColIndex = columnIndex - 1;
            if(toMoveRowIndex >= 0) {
                if (toMoveColIndex >= 0) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
                toMoveColIndex = columnIndex + 1;
                if (toMoveColIndex <= 7) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
            }
            // Move one row up, two rows right or left
            toMoveRowIndex = rowIndex - 1;
            if (toMoveRowIndex >= 0) {
                toMoveColIndex = columnIndex + 2;
                if (toMoveColIndex <= 7) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
                toMoveColIndex = columnIndex - 2;
                if (toMoveColIndex >= 0) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
            }
            // Move down left or right
            toMoveRowIndex = rowIndex + 2;
            if (toMoveRowIndex <= 7) {
                toMoveColIndex = columnIndex - 1;
                if (toMoveColIndex >= 0) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
                toMoveColIndex = columnIndex + 1;
                if (toMoveColIndex <= 7) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
            }
            // Move one row down, left or right
            toMoveRowIndex = rowIndex + 1;
            if (toMoveRowIndex <= 7) {
                toMoveColIndex = columnIndex - 2;
                if (toMoveColIndex >= 0) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
                toMoveColIndex = columnIndex + 2;
                if (toMoveColIndex <= 7) {
                    testMove(toMoveRowIndex, toMoveColIndex);
                }
            }
        }
    }

    @Override
    public void canCapture(VBox cell) {
        if(!this.getColor().equals(ChessController.getColor(cell))) {
            drawMovePlaceholder(cell);
        }
    }

    @Override
    public String getColor() {
        return color;
    }
}
