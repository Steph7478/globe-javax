package map;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.SubScene;
import javafx.stage.Stage;
import map.globe.GlobeView;
import map.camera.CameraController;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        GlobeView globeView = new GlobeView();

        SubScene subScene = (SubScene) globeView.getRoot();

        Group mainRoot = new Group(subScene);
        Scene scene = new Scene(mainRoot, 800, 600, true);

        subScene.widthProperty().bind(scene.widthProperty());
        subScene.heightProperty().bind(scene.heightProperty());

        CameraController cameraController = new CameraController(globeView.getCameraPivot());
        cameraController.enableMouseControl(scene);

        stage.setTitle("Globo 3D Interativo - Luz e Câmera Unidas");
        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}