package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import java.util.ArrayList;

public class StoreScreen extends Application {

    private static Cart cart = new Cart();

    private final ArrayList<Media> storeItems =
            new ArrayList<>();

    @Override
    public void start(Stage stage) {

        storeItems.add(
                new DigitalVideoDisc(
                        "The Lion King",
                        "Animation",
                        "Roger Allers",
                        87,
                        19.95f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "Star Wars",
                        "Science Fiction",
                        "George Lucas",
                        124,
                        24.95f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "Aladdin",
                        "Animation",
                        "John Musker",
                        90,
                        18.99f
                )
        );
        storeItems.add(
                new DigitalVideoDisc(
                        "Frozen",
                        "Animation",
                        "Chris Buck",
                        102,
                        21.99f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "Avengers Endgame",
                        "Action",
                        "Russo Brothers",
                        181,
                        29.95f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "Inception",
                        "Sci-Fi",
                        "Christopher Nolan",
                        148,
                        22.95f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "Interstellar",
                        "Sci-Fi",
                        "Christopher Nolan",
                        169,
                        24.95f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "The Dark Knight",
                        "Action",
                        "Christopher Nolan",
                        152,
                        23.95f
                )
        );

        storeItems.add(
                new DigitalVideoDisc(
                        "Toy Story",
                        "Animation",
                        "John Lasseter",
                        81,
                        17.95f
                )
        );

        BorderPane root = new BorderPane();

        HBox header = new HBox();

        Label title = new Label("AIMS Store");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        Button viewCartBtn = new Button("View Cart");

        viewCartBtn.setOnAction(e -> {
            try {
                new CartScreen(cart).start(new Stage());
                stage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        header.getChildren().addAll(
                title,
                spacer,
                viewCartBtn
        );

        header.setPadding(new Insets(15));

        root.setTop(header);

        GridPane grid = new GridPane();

        grid.setHgap(20);
        grid.setVgap(20);
        grid.setPadding(new Insets(30));

        int index = 0;

        for (Media media : storeItems) {

            VBox cell = createMediaCell(media);

            grid.add(
                    cell,
                    index % 3,
                    index / 3
            );

            index++;
        }

        StackPane centerPane = new StackPane();

        centerPane.getChildren().add(grid);

        root.setCenter(centerPane);

        Scene scene =
                new Scene(root, 900, 600);

        stage.setTitle("AIMS Store");
        stage.setScene(scene);
        stage.show();
    }

    private VBox createMediaCell(Media media) {

        Label title =
                new Label(media.getTitle());

        Label cost =
                new Label(media.getCost() + " $");

        Button addBtn =
                new Button("Add to Cart");

        addBtn.setOnAction(e -> {
            cart.addMedia(media);
            System.out.println(
                    media.getTitle()
                            + " added to cart"
            );
        });

        VBox box = new VBox(
                10,
                title,
                cost,
                addBtn
        );

        box.setAlignment(Pos.CENTER);

        box.setPadding(
                new Insets(15)
        );

        box.setStyle(
                "-fx-border-color: black;" +
                        "-fx-border-width: 1;"
        );

        return box;
    }

    public static void main(String[] args) {
        launch(args);
    }
}