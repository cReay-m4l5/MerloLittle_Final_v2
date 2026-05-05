package model;

import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.event.EventHandler;
import ui.ChessApplication;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class Piece extends ImageView {
    private static ArrayList<VBox> movePlaceholders;
    private static ArrayList<VBox> capturePlaceholders;
    private VBox pieceToMove = null;
    private static GridPane board;
    private HashMap<VBox, EventHandler<? super MouseEvent>> originalClickHandler = new HashMap<>();

    // Constructor
    public Piece(String move, VBox cell) {
        cell.getChildren().add(new ImageView());
        cell.setOnMouseClicked(event -> canMoveOnClick(event));
        movePlaceholders = new ArrayList<>();
        capturePlaceholders = new ArrayList<>();
    }

    public static void setBoard(GridPane b) {
        board = b;
    }

    // drawMovePlaceholder: Shows where a piece can legally move to with a highlighted circle
    // VBox / no return
    public void drawMovePlaceholder(VBox cell) {
        Circle move = new Circle(10);
        move.setFill(Color.LIGHTBLUE);
        move.setOnMouseClicked(event -> moveOnClick(event));
        cell.getChildren().add(move);
        movePlaceholders.add(cell);
    }

    // drawCapturePlaceholder: variation of drawMove, using different syling to show peices that
    // can be captured
    // VBox / no move
    public void drawCapturePlaceholder(VBox cell) {
        saveOriginalCLickHandler(cell);
        cell.getStyleClass().add("Capture");
        cell.setOnMouseClicked(ev -> captureOnClick(cell));
        capturePlaceholders.add(cell);
    }

    private void saveOriginalCLickHandler(VBox cell) {
        originalClickHandler.put(cell, cell.getOnMouseClicked());
    }

    // removeCapturePlaceholder: removes the capture placeholder styling
    public void removeCapturePlaceholder() {
        for (VBox cell : capturePlaceholders) {
            cell.getStyleClass().removeAll("Capture");
            cell.setOnMouseClicked(originalClickHandler.get(cell));
        }
        originalClickHandler.clear();
        capturePlaceholders.clear();
    }

    // removeMovePlaceholer: removes the move legal move placeholder syling
    public void removeMovePlaceholder() {
        for (VBox cell : movePlaceholders) {
            cell.getChildren().removeIf(node -> node instanceof Circle);
        }
        movePlaceholders.clear();
        removeCapturePlaceholder();
    }

    // isFree: Checks to see if a cell is free for a piece to move to
    // VBox -> boolean
    public boolean isFree(VBox cell) {
        return cell.getChildren().isEmpty();
    }

    public void setPieceToMove(VBox cell) {
        pieceToMove = cell;
    }

    public void moveOnClick(MouseEvent event) {
        Node node = (Node) event.getSource();
        int rowIndex = GridPane.getRowIndex(node.getParent());
        int columnIndex = GridPane.getColumnIndex((node.getParent()));
        VBox moveToCell = (VBox) board.getChildren().get(rowIndex * 8 + columnIndex);
        ImageView piece = (ImageView) pieceToMove.getChildren().get(0);
        pieceToMove.getChildren().remove(piece);
        pieceToMove.setOnMouseClicked(null);
        removeMovePlaceholder();
        moveToCell.getChildren().add(piece);
        pieceToMove = moveToCell;
        moveToCell.setOnMouseClicked(ev -> canMoveOnClick(ev));
    }

    public void captureOnClick(VBox cell) {
        cell.getChildren().remove(0);
        pieceToMove.setOnMouseClicked(null);
        removeMovePlaceholder();
        cell.getChildren().add((ImageView) pieceToMove.getChildren().get(0));
        pieceToMove.getChildren().removeAll();
        pieceToMove = cell;
        cell.setOnMouseClicked(ev -> canMoveOnClick(ev));
    }

    public abstract void canMoveOnClick(MouseEvent event);

    public abstract void canCapture(VBox cell);

    public abstract String getColor();
}
