package map.camera;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.ScrollEvent;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;

public class CameraController {
    private final Group pivot;
    private double anchorX, anchorY, anchorAngleX, anchorAngleY;

    private final Rotate rotateX = new Rotate(0, Rotate.X_AXIS);
    private final Rotate rotateY = new Rotate(0, Rotate.Y_AXIS);
    private final Translate zoom = new Translate(0, 0, 0);

    public CameraController(Group pivot) {
        this.pivot = pivot;
        this.pivot.getTransforms().addAll(rotateY, rotateX, zoom);
    }

    public void enableMouseControl(Scene scene) {
        scene.setOnMousePressed(event -> {
            anchorX = event.getSceneX();
            anchorY = event.getSceneY();
            anchorAngleX = rotateX.getAngle();
            anchorAngleY = rotateY.getAngle();
        });

        scene.setOnMouseDragged(event -> {
            rotateX.setAngle(anchorAngleX + (anchorY - event.getSceneY()) * 0.2);
            rotateY.setAngle(anchorAngleY - (anchorX - event.getSceneX()) * 0.2);
        });

        scene.addEventHandler(ScrollEvent.SCROLL, event -> {
            zoom.setZ(zoom.getZ() + event.getDeltaY() * 2);
        });
    }
}