package ui;

import javafx.scene.layout.GridPane;
import model.*;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

import static javafx.geometry.Pos.CENTER;

public class ChessLogic {
    private static GridPane board;
    private static Piece[][] pieces;
    private static boolean clicked = false;

    //Constructor
    public ChessLogic(GridPane board) {
        this.board = board;
        pieces = new  Piece[4][8];
        drawBoard();
        setUpPieces();
    }

    // drawBoard: initializes the chess board and applies CSS styling to alternating pieces
    public void drawBoard() {
        for (int i = 0; i < board.getRowCount(); i++) {
            for (int j = 0; j < board.getColumnCount(); j++) {
                VBox cell = new VBox();
                if (( i % 2 != 0 || j % 2 != 0) && !(i % 2 != 0 && j % 2 !=0)) {
                    cell.getStyleClass().add("backdrop");
                }
                cell.setAlignment(CENTER);
                GridPane.setRowIndex(cell,i);
                GridPane.setColumnIndex(cell,j);
                board.getChildren().add(cell);
            }
        }
    }

    // setUpPieces: Uses for loops for "Dynamic" starting pieces to set up starting board state on a standard chess board
    // sets starting points for Queen and King.
    public void setUpPieces() {
        // Pawn Loops
        for (int i = 0; i < 8; i++) {
            pieces[1][i] = new Pawn("/pieceIcons/B_Pawn.png", (VBox) board.getChildren().get(8 + i), board, "Black");
            pieces[2][i] = new Pawn("/pieceIcons/W_Pawn.png", (VBox) board.getChildren().get(48 + i), board, "White");
        }

        // Knight Loops
        for (int i = 1; i <= 6; i+=5) {
            pieces[0][i] = new Knight(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\B_Knight.png", (VBox) board.getChildren().get(i), board, "Black");
            pieces[3][i] = new Knight(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\W_Knight.png", (VBox) board.getChildren().get(56 + i), board, "White");
        }

        // Bishop Loops
        for (int i = 2; i <= 5; i+=3) {
            pieces[0][i] = new Bishop(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\B_Bishop.png", (VBox) board.getChildren().get(i), board, "Black");
            pieces[3][i] = new Bishop(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\W_Bishop.png", (VBox) board.getChildren().get(56 + i), board, "White");
        }

        // Queen Start
        pieces[0][3] = new Queen(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\B_Queen.png", (VBox) board.getChildren().get(3), board, "Black");
        pieces[3][3] = new Queen(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\W_Queen.png", (VBox) board.getChildren().get(59), board, "White");

        // King Start
        pieces[0][4] = new King(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\B_King.png", (VBox) board.getChildren().get(4), board, "Black");
        pieces[3][4] = new King(System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\W_King.png", (VBox) board.getChildren().get(60), board, "White");
    }

    // addImageToPromoteView: Changes the png icon of the Pawn to the selected piece in event of promotion
    // String, GridPane, Piece, String, VBox / No return
    public static void addImageToPromoteView(String rowField, GridPane evolve, Piece pawn, String piece, VBox cell) {
        VBox first = (VBox) evolve.lookup("#" + rowField);
        String path = System.getProperty("user.dir") + "\\MerloLittle_Final_v.2\\src\\main\\resources\\pieceIcons\\" + pawn.getColor().charAt(0) + "_" + piece + ".png";
        ImageView i1 = new ImageView(path);
        first.getChildren().add(i1);
        first.setOnMouseClicked(event -> choosePiece(event, path, cell, pawn, piece));
    }

    // choosePiece: Holds the logic for choosing a piece from promoted pawn piece selection
    // MouseEvent, String, VBox, Piece, String / No return
    public static void choosePiece(MouseEvent event, String path, VBox cell, Piece pawn, String piece) {
        Piece userChoice = pawn;
        switch (piece) {
            case "Queen":
                userChoice = new Queen(path, cell, (GridPane) cell.getParent(), pawn.getColor());
                break;
            case "Rook":
                userChoice = new Rook(path, cell,(GridPane) cell.getParent(), pawn.getColor());
                break;
            case "Knight":
                userChoice = new Knight(path, cell,(GridPane) cell.getParent(), pawn.getColor());
                break;
            case "Bishop":
                userChoice = new Bishop(path,cell,(GridPane) cell.getParent(), pawn.getColor());
                break;
        }
        int pieceRowIndex = (pawn.getColor() == "White") ? 2 : 1;
        for(int i = 0; i < 8; i++) {
            if (pawn.equals(pieces[pieceRowIndex][i])) {
                pieces[pieceRowIndex][i] = userChoice;
            }
        }
    }

    // promotePawn: Creates new FXML scene to handle the selection of a promoted pawn
    // VBox, Piece / No return
    public static void promotePawn(VBox cell, Piece pawn) {
        Stage stage = new Stage();
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(ChessApplication.class.getResource("/fxml/promoteView.fxml"));

            GridPane promote = fxmlLoader.load();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initOwner(cell.getScene().getWindow());

            Scene scene = new Scene(promote);
            stage.setTitle("Choose promotion");
            stage.setScene(scene);
            stage.setResizable(false);
            cell.getChildren().remove(0);

            addImageToPromoteView("First", promote, pawn, "Queen", cell);
            addImageToPromoteView("Second", promote, pawn, "Rook", cell);
            addImageToPromoteView("Third", promote, pawn, "Knight", cell);
            addImageToPromoteView("Fourth", promote, pawn, "Bishop", cell);

            stage.addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, event -> {
                event.consume();
            });
            stage.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> closeWindow(event));
            stage.showAndWait();
        } catch (IOException e) {
            e.getMessage();
        }
    }

    public static void closeWindow(MouseEvent event) {
        Stage st = (Stage)  event.getSource();
        st.close();
    }
}
