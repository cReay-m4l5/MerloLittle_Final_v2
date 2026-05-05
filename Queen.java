package model;

import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import ui.ChessController;

/*
 * Charlotte Merlo-Little - jrlittle4
 * CIS171 Online
 * Date:
 * Operating System: Windows 11
 * IDE: IntelliJ
 * Program Description(short):
 * Academic Honesty: I attest that this is my original work.
 * I have not used unauthorized source code, either modified or unmodified
 * Resources used (AI, websites, YouTube, peers, etc)
 */
public class Queen extends Piece{
    private String color;
    private GridPane board;
    private static boolean clicked = false;

    //constructor
    public Queen(String path, VBox cell, GridPane baord, String color) {
        super(path, cell);
        this.color = color;
        this.board = baord;
    }

    public void canMoveOnClick(MouseEvent event) {
        clicked = !clicked;
        removeMovePlaceholder();
        if (clicked) {
            int rowIndex = GridPane.getRowIndex((Node) event.getSource());
            int colIndex = GridPane.getColumnIndex((Node) event.getSource());
            VBox currentCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
            setPieceToMove(currentCell);

            VBox checkCell;
            rowIndex--;
            while (rowIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex--;
            }

            rowIndex = GridPane.getRowIndex(currentCell);
            colIndex++;
            while (colIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                colIndex++;
            }

            rowIndex = GridPane.getRowIndex(currentCell);
            colIndex = GridPane.getColumnIndex(currentCell);
            colIndex--;
            while (colIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                colIndex--;
            }

            rowIndex = GridPane.getRowIndex((Node) event.getSource()) - 1;
            colIndex = GridPane.getColumnIndex((Node) event.getSource()) + 1;
            while (rowIndex >= 0 && colIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex--;
                colIndex--;
            }

            rowIndex = GridPane.getRowIndex(currentCell) + 1;
            colIndex = GridPane.getColumnIndex(currentCell) + 1;
            while (rowIndex <= 7 && colIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if(!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex++;
                colIndex++;
            }

            rowIndex = GridPane.getRowIndex(currentCell) + 1;
            colIndex = GridPane.getColumnIndex(currentCell) - 1;
            while (rowIndex <= 7 && colIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if(!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex++;
                colIndex--;
            }

            rowIndex = GridPane.getRowIndex(currentCell) - 1;
            colIndex = GridPane.getColumnIndex(currentCell) - 1;
            while (colIndex >= 0 && rowIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex--;
                colIndex--;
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
