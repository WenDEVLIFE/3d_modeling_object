package com.example._3d_modeling_object;

import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private int cameraIndex = 0;
    private PerspectiveCamera camera;

    @Override
    public void start(Stage stage) {
        TVModel tv = new TVModel();
        Group root = new Group(tv);

        // Lighting
        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateZ(-1000);
        light.setTranslateY(-500);
        root.getChildren().add(light);

        AmbientLight ambient = new AmbientLight(Color.color(0.3, 0.3, 0.3));
        root.getChildren().add(ambient);

        Scene scene = new Scene(root, 1024, 768, true, SceneAntialiasing.BALANCED);
        scene.setFill(Color.SILVER);

        camera = new PerspectiveCamera(true);
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);
        scene.setCamera(camera);

        updateCamera();

        scene.setOnKeyPressed(this::handleKey);

        stage.setTitle("3D TV Model - Press 'S' to switch camera angles");
        stage.setScene(scene);
        stage.show();

        System.out.println("TV Model Nodes: " + tv.getChildren().size());
    }

    private void handleKey(KeyEvent event) {
        if (event.getCode().toString().equals("S")) {
            cameraIndex = (cameraIndex + 1) % 5;
            updateCamera();
        }
    }

    private void updateCamera() {
        // Reset transforms
        camera.setTranslateX(0);
        camera.setTranslateY(0);
        camera.setTranslateZ(0);
        camera.setRotationAxis(Rotate.X_AXIS);
        camera.setRotate(0);

        switch (cameraIndex) {
            case 0: // Required: Y: -400, Z: -400, Axis: X_AXIS, Angle: -45
                camera.setTranslateY(-400);
                camera.setTranslateZ(-400);
                camera.setRotationAxis(Rotate.X_AXIS);
                camera.setRotate(-45);
                System.out.println("Camera: Required Angle");
                break;
            case 1: // Front
                camera.setTranslateZ(-600);
                System.out.println("Camera: Front View");
                break;
            case 2: // Right Side
                camera.setTranslateX(600);
                camera.setRotationAxis(Rotate.Y_AXIS);
                camera.setRotate(90);
                System.out.println("Camera: Side View");
                break;
            case 3: // Back
                camera.setTranslateZ(600);
                camera.setRotationAxis(Rotate.Y_AXIS);
                camera.setRotate(180);
                System.out.println("Camera: Back View");
                break;
            case 4: // Bottom Perspective
                camera.setTranslateY(300);
                camera.setTranslateZ(-600);
                camera.setRotationAxis(Rotate.X_AXIS);
                camera.setRotate(25);
                System.out.println("Camera: Bottom View");
                break;
        }
    }

    public static void main(String[] args) {
        launch();
    }
}