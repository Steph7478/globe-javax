package map.globe;

import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.CullFace;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

public class GlobeModel extends Group {
    private final Sphere globe = new Sphere(200);
    private final Sphere atmosphere = new Sphere(202);

    public GlobeModel(String texturePath) {
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseMap(new Image(texturePath));
        material.setSpecularPower(20);
        globe.setMaterial(material);

        PhongMaterial atmosMat = new PhongMaterial();
        atmosMat.setDiffuseColor(Color.rgb(10, 15, 30, 0.01));
        atmosMat.setSpecularColor(Color.rgb(10, 15, 30, 0.01));

        atmosphere.setMaterial(atmosMat);
        atmosphere.setCullFace(CullFace.FRONT);
        atmosphere.setMouseTransparent(true);

        this.getChildren().addAll(globe, atmosphere);

        startAutoRotation();
    }

    private void startAutoRotation() {
        RotateTransition rt = new RotateTransition(Duration.seconds(40), this);
        rt.setAxis(Rotate.Y_AXIS);
        rt.setByAngle(360);
        rt.setInterpolator(Interpolator.LINEAR);
        rt.setCycleCount(RotateTransition.INDEFINITE);
        rt.play();
    }
}