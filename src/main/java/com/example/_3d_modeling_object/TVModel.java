package com.example._3d_modeling_object;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;

public class TVModel extends Group {

    public TVModel() {
        createTV();
    }

    private void createTV() {
        // Materials
        PhongMaterial bezelMaterial = new PhongMaterial(Color.DARKSLATEGRAY);
        PhongMaterial screenMaterial = new PhongMaterial(Color.BLACK);
        screenMaterial.setSpecularColor(Color.LIGHTBLUE);
        PhongMaterial standMaterial = new PhongMaterial(Color.GRAY);
        PhongMaterial portMaterial = new PhongMaterial(Color.YELLOW);
        PhongMaterial ventMaterial = new PhongMaterial(Color.BLACK);
        PhongMaterial buttonMaterial = new PhongMaterial(Color.SILVER);

        // 1. Screen (1 node)
        Box screen = new Box(320, 180, 5);
        screen.setMaterial(screenMaterial);
        getChildren().add(screen);

        // 2-5. Bezel (4 nodes)
        Box topBezel = new Box(330, 5, 10);
        topBezel.setTranslateY(-92.5);
        topBezel.setMaterial(bezelMaterial);

        Box bottomBezel = new Box(330, 15, 10);
        bottomBezel.setTranslateY(97.5);
        bottomBezel.setMaterial(bezelMaterial);

        Box leftBezel = new Box(5, 195, 10);
        leftBezel.setTranslateX(-162.5);
        leftBezel.setTranslateY(2.5);
        leftBezel.setMaterial(bezelMaterial);

        Box rightBezel = new Box(5, 195, 10);
        rightBezel.setTranslateX(162.5);
        rightBezel.setTranslateY(2.5);
        rightBezel.setMaterial(bezelMaterial);

        getChildren().addAll(topBezel, bottomBezel, leftBezel, rightBezel);

        // 6-7. Stand (2 nodes)
        Cylinder neck = new Cylinder(10, 40);
        neck.setTranslateY(115);
        neck.setMaterial(standMaterial);

        Box base = new Box(150, 5, 100);
        base.setTranslateY(135);
        base.setMaterial(standMaterial);

        getChildren().addAll(neck, base);

        // 8-9. Back Panel (2 nodes)
        Box backPanel = new Box(300, 160, 20);
        backPanel.setTranslateZ(12.5);
        backPanel.setMaterial(bezelMaterial);

        Box backCenter = new Box(200, 120, 10);
        backCenter.setTranslateZ(27.5);
        backCenter.setMaterial(bezelMaterial);

        getChildren().addAll(backPanel, backCenter);

        // 10-14. Buttons (5 nodes)
        for (int i = 0; i < 5; i++) {
            Sphere button = new Sphere(2);
            button.setTranslateX(130 + (i * 6));
            button.setTranslateY(97.5);
            button.setTranslateZ(-5);
            button.setMaterial(buttonMaterial);
            getChildren().add(button);
        }

        // 15-24. Vents (10 nodes)
        for (int i = 0; i < 10; i++) {
            Box vent = new Box(80, 2, 2);
            vent.setTranslateY(-70 + (i * 10));
            vent.setTranslateZ(22.5);
            vent.setMaterial(ventMaterial);
            getChildren().add(vent);
        }

        // 25-29. Ports (5 nodes)
        for (int i = 0; i < 5; i++) {
            Box port = new Box(10, 5, 5);
            port.setTranslateX(140);
            port.setTranslateY(-30 + (i * 15));
            port.setTranslateZ(15);
            port.setMaterial(portMaterial);
            getChildren().add(port);
        }

        // 30. Logo (1 node)
        Sphere logo = new Sphere(3);
        logo.setTranslateY(97.5);
        logo.setTranslateZ(-6);
        logo.setMaterial(new PhongMaterial(Color.GOLD));
        getChildren().add(logo);

        // Total nodes: 1 (screen) + 4 (bezel) + 2 (stand) + 2 (back) + 5 (buttons) + 10
        // (vents) + 5 (ports) + 1 (logo) = 30
    }
}
