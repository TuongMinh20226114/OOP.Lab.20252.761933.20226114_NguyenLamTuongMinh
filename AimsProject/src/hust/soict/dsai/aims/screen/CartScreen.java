package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CartScreen extends Application {

    private Cart cart;

    public CartScreen() {
    }

    public CartScreen(Cart cart) {
        this.cart = cart;
    }

    @Override
    public void start(Stage stage) {

        BorderPane root =
                new BorderPane();

        HBox header =
                new HBox();

        Label title =
                new Label("Cart");

        title.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;"
        );

        Button backBtn =
                new Button("Back To Store");

        backBtn.setOnAction(e -> {
            try {
                new StoreScreen().start(
                        new Stage()
                );
                stage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        header.getChildren().addAll(
                title,
                spacer,
                backBtn
        );

        header.setPadding(
                new Insets(15)
        );

        root.setTop(header);

        ListView<String> listView =
                new ListView<>();

        if (cart != null) {

            for (Media media :
                    cart.getItemsOrdered()) {

                listView.getItems().add(
                        media.toString()
                );
            }
        }

        root.setCenter(listView);

        Scene scene =
                new Scene(root, 800, 600);

        stage.setTitle("Cart");

        stage.setScene(scene);

        stage.show();
    }
}