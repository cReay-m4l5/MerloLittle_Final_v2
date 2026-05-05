package model;


import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;

import ui.ChessController;

public class King extends Piece{
    private String color;
    private GridPane board;
    private static boolean clicked = false;
    private boolean moved = false;
    private VBox currentlyAtCell;

    // L Rook
    Rook QueenSideRook;

    // R Rook
    Rook KingSideRook;

    public King(String path, VBox cell, GridPane board, String color) {
        super(path, cell);
        this.color = color;
        this.board = board;
        currentlyAtCell = cell;
        int rowIndex = GridPane.getRowIndex(cell);
        VBox leftCell = (VBox) board.getChildren().get(rowIndex * 8);
        QueenSideRook = new Rook(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\" + color.toLowerCase() + "_Rook.png", leftCell, board, color);
        VBox rightCell = (VBox) board.getChildren().get(rowIndex * 8 + 7);
        KingSideRook = new Rook(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\" + color.toLowerCase() + "_Rook.png", rightCell, board, color);

    }

    private void testMove(int toMoveRowIndex, int toMoveColIndex) {
        VBox cellToMove = (VBox) board.getChildren().get(8 * toMoveRowIndex + toMoveColIndex);
        if (!isFree(cellToMove)) {
            canCapture(cellToMove);
            return;
        }
        drawMovePlaceholder(cellToMove);
    }

    private boolean castleTest(int currentRow, int startForm, int goTill) {
        for (int i=startForm; i < goTill; i++) {
            VBox testCell = (VBox) board.getChildren().get(currentRow * 8 + 1);
            if (!isFree(testCell)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void canMoveOnClick(MouseEvent event) {
        clicked = !clicked;
        removeMovePlaceholder();
        if (clicked) {
            int rowIndex = GridPane.getRowIndex((Node) event.getSource());
            int colIndex = GridPane.getColumnIndex((Node) event.getSource());
            VBox cell = (VBox) board.getChildren().get(8 * rowIndex + colIndex);

            if (!moved) {
                castle(event);
            }

            setPieceToMove(cell);

            int rowToTest = rowIndex - 1;
            int colToTest;
            if (rowToTest >= 0) {

                colToTest = colIndex - 1;
                if(colToTest >= 0) {
                    testMove(rowToTest, colToTest);
                }

                colToTest = colIndex;
                testMove(rowToTest, colToTest);

                colToTest = colToTest + 1;
                if(colToTest <= 7) {
                    testMove(rowToTest,colToTest);
                }
            }

            rowToTest = rowIndex;
            colToTest = colIndex - 1;
            if (colToTest >= 0) {
                testMove(rowToTest,colToTest);
            }

            colToTest = colIndex + 1;
            if (colToTest <= 7) {
                testMove(rowToTest, colToTest);
            }

            rowToTest = rowIndex + 1;
            if (rowToTest <= 7) {
                if (colToTest <= 7) {
                    testMove(rowToTest, colToTest) ;
                }

                colToTest = colIndex - 1;
                if (colToTest >= 0) {
                    testMove(rowToTest, colToTest);
                }

                colToTest = colIndex;
                testMove(rowToTest, colToTest);
            }
        }
    }

    public void moveOnClick(MouseEvent event) {
        Node node = (Node) event.getSource();
        int rowIndex = GridPane.getRowIndex(node.getParent());
        int colIndex = GridPane.getColumnIndex((node.getParent()));
        VBox moveToCell = (VBox) board.getChildren().get(rowIndex * 8 + colIndex);
        ImageView piece = (ImageView) currentlyAtCell.getChildren().get(0);

        currentlyAtCell.getChildren().remove(piece);
        currentlyAtCell.setOnMouseClicked(null);
        removeMovePlaceholder();
        moveToCell.getChildren().add(piece);
        currentlyAtCell = moveToCell;
        moveToCell.setOnMouseClicked(ev -> canMoveOnClick(ev));

        if(!moved) {
            if(moveToCell.equals((VBox) board.getChildren().get(rowIndex * 8 + 2))) {
                VBox rookPos = (VBox) board.getChildren().get(rowIndex * 8);
                VBox goTo = (VBox) board.getChildren().get(rowIndex * 8 + 3);
                ImageView rook = (ImageView) rookPos.getChildren().get(0);

                rookPos.getChildren().remove(rook);
                rookPos.setOnMouseClicked(null);
                goTo.getChildren().add(rook);
                QueenSideRook.setEventAfterCastle(goTo);
            }

            if(moveToCell.equals((VBox) board.getChildren().get(rowIndex * 8 + 6))) {
                VBox rookPos = (VBox) board.getChildren().get(rowIndex * 8 + 7);
                VBox goTo = (VBox) board.getChildren().get(rowIndex *8 + 5);
                ImageView rook = (ImageView) rookPos.getChildren().get(0);

                rookPos.getChildren().remove(rook);
                rookPos.setOnMouseClicked(null);
                goTo.getChildren().add(rook);
                KingSideRook.setEventAfterCastle(goTo);
            }
        }
        moved = true;
    }

    // Castle: uses the castle test method to check for the ability to castle legally within the rules of chess
    // Mouse Event
    public void castle(MouseEvent event) {
        int rowIndex = GridPane.getRowIndex((Node) event.getSource());
        // testing cells between Rook and King to check if can castle
        if (castleTest(rowIndex, 1, 4) && !QueenSideRook.getMoved()) {
            VBox queenSideCastleCell = (VBox) board.getChildren().get(rowIndex * 8 + 2);
            drawMovePlaceholder(queenSideCastleCell);
        }

        if (castleTest(rowIndex, 5, 7) && !KingSideRook.getMoved()) {
            VBox kingSideCastleCell = (VBox) board.getChildren().get(rowIndex * 8 + 6);
            drawMovePlaceholder(kingSideCastleCell);
        }
    }

    @Override
    public void canCapture(VBox cell) {
        if(!this.getColor().equals(ChessController.getColor(cell))) {
            drawCapturePlaceholder(cell);
        }
    }

    public void captureOnClick(VBox cell) {
        cell.getChildren().remove(0);
        currentlyAtCell.setOnMouseClicked(null);
        removeMovePlaceholder();
        //cell.getChildren().add((ImageView)curentlyAtCell.getChildren().get(0));
        cell.getChildren().removeAll();
        currentlyAtCell = cell;
        cell.setOnMouseClicked(ev -> canMoveOnClick(ev));
        moved = true;
    }

    public String getColor() {
        return color;
    }
}
