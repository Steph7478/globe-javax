package map.globe;

import javafx.scene.*;
import javafx.scene.paint.Color;

public class GlobeView {
    private final SubScene subScene;
    private final PerspectiveCamera camera;
    private final Group cameraPivot = new Group();

    public GlobeView() {
        String imagePath = getClass().getResource("/world.jpg").toExternalForm();
        GlobeModel world = new GlobeModel(imagePath);

        this.camera = new PerspectiveCamera(true);
        this.camera.setNearClip(0.1);
        this.camera.setFarClip(5000.0);
        this.camera.setTranslateZ(-800);

        PointLight light = new PointLight(Color.WHITE);
        light.translateXProperty().bind(camera.translateXProperty());
        light.translateYProperty().bind(camera.translateYProperty());
        light.translateZProperty().bind(camera.translateZProperty());
        light.setConstantAttenuation(0.5);

        cameraPivot.getChildren().addAll(camera, light);

        Group root = new Group(world, cameraPivot, new AmbientLight(Color.rgb(80, 80, 80)));
        this.subScene = new SubScene(root, 800, 600, true, SceneAntialiasing.BALANCED);
        this.subScene.setFill(Color.rgb(0, 5, 5));
        this.subScene.setCamera(camera);
    }

    public Node getRoot() {
        return subScene;
    }

    public Group getCameraPivot() {
        return cameraPivot;
    }

    public PerspectiveCamera getCamera() {
        return camera;
    }
}