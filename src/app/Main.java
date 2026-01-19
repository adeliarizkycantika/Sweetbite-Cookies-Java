package app;

import javafx.application.Application; //JavaFX yang harus di-extend
import javafx.fxml.FXMLLoader; //file FXML (tampilan GUI)
import javafx.scene.Scene; //Scene GUI
import javafx.stage.Stage; //window utama

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("hello.fxml"));
        Scene scene = new Scene(loader.load(), 450, 550);

        stage.setTitle("SweetBite Cookies 🍪");
        stage.setScene(scene); //Menetapkan Scene
        stage.show(); //Menampilkan kelayar
    }

    public static void main(String[] args) {    
        launch();
    }
}
