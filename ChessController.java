package ui;

import model.*;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class ChessController {

    @FXML
    private GridPane board;

    @FXML
    public void initialize() {
        Piece.setBoard(board);
        ChessLogic cL = new ChessLogic(board);
    }

    public static String getColor(VBox cell) {
        ImageView iV = (ImageView) cell.getChildren().get(0);
        String word = iV.getImage().getUrl();
        for (int i = word.length() - 1; i >= 0; i--) {
            if(word.charAt(i) == '_') {
                return word.charAt(i-1) == 'e' ? "White" : "Black";
            }
        }
        return "Blank";
    }
}
