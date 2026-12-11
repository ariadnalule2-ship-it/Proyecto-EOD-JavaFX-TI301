/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.datastruct.proyectoeyod.ui;


import com.datastruct.proyectoeyod.App;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class OrdenamientoBusquedaView {

    private final App app;

    public OrdenamientoBusquedaView(App app) {
        this.app = app;
    }

    public Parent getView() {
        VBox box = new VBox(16);
        box.setPadding(new Insets(32));
        box.setAlignment(Pos.CENTER);

        Label titulo = new Label("Módulo 4: Ordenamiento y Búsqueda");
        titulo.setFont(Font.font(App.TIPOGRAFIA, FontWeight.BOLD, 22));
        titulo.setTextFill(Color.web("#D97706"));

        Label info = new Label("Vista lista para integrar algoritmos de ordenamiento y búsqueda (Sprint 6).");
        info.setFont(Font.font(App.TIPOGRAFIA, 14));
        info.setTextFill(Color.web("#475569"));

        Button btnVolver = new Button("← Volver al Inicio");
        btnVolver.setStyle("-fx-background-color: #1E293B; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6;");
        btnVolver.setOnAction(e -> app.mostrarInicio());

        box.getChildren().addAll(titulo, info, btnVolver);
        return box;
    }
}