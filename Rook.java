package model;

import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;
import ui.ChessController;

import java.awt.*;

public class Rook extends Piece{
    private String color;
    private GridPane board;
    private static boolean clicked = false;
    private boolean moved = false;
    private VBox curentlyAtCell;

    public Rook(String path, VBox cell, GridPane board, String color) {
        super(path, cell);
        this.board = board;
        this.color = color;
        curentlyAtCell = cell;
    }

    public boolean getMoved() {
        return moved;
    }

    public void setEventAfterCastle(VBox cell) {
        curentlyAtCell = cell;
        cell.setOnMouseClicked(ev -> canMoveOnClick(ev));
    }

    @Override
    public void canMoveOnClick(MouseEvent event) {
        clicked = !clicked;
        removeMovePlaceholder();
        if (clicked) {
            int rowIndex = GridPane.getRowIndex((Node) event.getSource());
            int colIndex = GridPane.getColumnIndex((Node) event.getSource());
            VBox currentCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
            setPieceToMove(currentCell);
            // Move V axis -
            VBox checkCell;
            while (rowIndex >= 0) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                rowIndex--;
            }
            // Move V axis +
            rowIndex = GridPane.getRowIndex(currentCell);
            rowIndex++;
            while (rowIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                canCapture(checkCell);
                break;
            }
            // Move H axis +
            rowIndex = GridPane.getRowIndex(currentCell);
            colIndex++;
            while (colIndex <= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if(!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                colIndex++;
            }
            // Move H axis -
            rowIndex = GridPane.getRowIndex(currentCell);
            colIndex = GridPane.getColumnIndex(currentCell);
            colIndex++;
            while (colIndex >= 7) {
                checkCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
                if (!isFree(checkCell)) {
                    canCapture(checkCell);
                    break;
                }
                drawMovePlaceholder(checkCell);
                colIndex--;
            }
        }
    }

    public void moveOnClick(MouseEvent event) {
        Node node = (Node) event.getSource();
        int rowIndex = GridPane.getRowIndex(node.getParent());
        int columnIndex = GridPane.getColumnIndex((node.getParent()));
        VBox moveToCell = (VBox) board.getChildren().get(rowIndex * 8 + columnIndex);
        ImageView board = (ImageView) curentlyAtCell.getChildren().get(0);

        curentlyAtCell.getChildren().remove(board);
        curentlyAtCell.setOnMouseClicked(null);
        removeMovePlaceholder();
        moveToCell.getChildren().add(board);
        curentlyAtCell = moveToCell;
        moveToCell.setOnMouseClicked(ev -> canMoveOnClick(ev));
        moved = true;
    }

    public void captureOnClick(VBox cell) {
        cell.getChildren().remove(0);
        curentlyAtCell.setOnMouseClicked(null);
        removeMovePlaceholder();
        cell.getChildren().add((ImageView) curentlyAtCell.getChildren().get(0));
        curentlyAtCell.getChildren().removeAll();
        curentlyAtCell = cell;
        cell.setOnMouseClicked(ev -> canMoveOnClick(ev));
        moved = true;
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public void canCapture(VBox cell) {
        /* TODO: Implement logic once Chess Controller implemented
        if(!this.getColor().equals(ChessController.getColor(cell))) {
            drawCapturePlaceholder(cell);
        }
        */
    }


}
