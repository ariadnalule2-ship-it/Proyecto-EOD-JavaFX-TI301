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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class HomeView {

    private final App app;

    public HomeView(App app) {
        this.app = app;
    }

    public Parent getView() {
        VBox contenedor = new VBox(22);
        contenedor.setPadding(new Insets(28, 36, 28, 36));
        contenedor.setAlignment(Pos.TOP_CENTER);

        // Encabezado de bienvenida
        VBox encabezado = new VBox(6);
        encabezado.setAlignment(Pos.CENTER);

        Label titulo = new Label("Aplicación de Estructuras de Datos y Algoritmos");
        titulo.setFont(Font.font(App.TIPOGRAFIA, FontWeight.BOLD, 24));
        titulo.setTextFill(Color.web(App.COLOR_PRIMARIO));

        Label subtitulo = new Label("Implementación en JavaFX con librería net.datastructures  •  ITESS TI-302");
        subtitulo.setFont(Font.font(App.TIPOGRAFIA, FontWeight.NORMAL, 14));
        subtitulo.setTextFill(Color.web("#475569"));

        encabezado.getChildren().addAll(titulo, subtitulo);

        // Cuadrícula 2x2 de tarjetas para los 4 módulos exigidos
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.CENTER);

        VBox cardLineales = crearTarjeta(
            "1. Estructuras Lineales",
            "Listas posicionales, pilas (Stack) y colas (Queue) implementadas con net.datastructures.",
            "#2563EB",
            e -> app.mostrarLineales()
        );

        VBox cardArboles = crearTarjeta(
            "2. Árboles",
            "Árboles binarios, inserción jerárquica y recorridos Preorden, Inorden y Postorden.",
            "#0D9488",
            e -> app.mostrarArboles()
        );

        VBox cardGrafos = crearTarjeta(
            "3. Grafos",
            "Representación con AdjacencyMapGraph, vértices, aristas ponderadas y recorridos BFS / DFS.",
            "#7C3AED",
            e -> app.mostrarGrafos()
        );

        VBox cardOrdenamiento = crearTarjeta(
            "4. Ordenamiento y Búsqueda",
            "Algoritmos de ordenamiento (QuickSort, MergeSort) y búsqueda lineal / binaria.",
            "#D97706",
            e -> app.mostrarOrdenamientoBusqueda()
        );

        grid.add(cardLineales, 0, 0);
        grid.add(cardArboles, 1, 0);
        grid.add(cardGrafos, 0, 1);
        grid.add(cardOrdenamiento, 1, 1);

        contenedor.getChildren().addAll(encabezado, grid);
        return contenedor;
    }

    private VBox crearTarjeta(String titulo, String descripcion, String colorBorde, javafx.event.EventHandler<javafx.event.ActionEvent> accion) {
        VBox card = new VBox(12);
        card.setPrefSize(420, 185);
        card.setPadding(new Insets(20));
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #E2E8F0;" +
            "-fx-border-radius: 10;" +
            "-fx-border-width: 1;" +
            "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 10, 0, 0, 3);"
        );

        Label lblTitulo = new Label(titulo);
        lblTitulo.setFont(Font.font(App.TIPOGRAFIA, FontWeight.BOLD, 17));
        lblTitulo.setTextFill(Color.web(colorBorde));

        Label lblDesc = new Label(descripcion);
        lblDesc.setFont(Font.font(App.TIPOGRAFIA, FontWeight.NORMAL, 13));
        lblDesc.setTextFill(Color.web("#334155"));
        lblDesc.setWrapText(true);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnAbrir = new Button("Abrir módulo  →");
        btnAbrir.setStyle(
            "-fx-background-color: " + colorBorde + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13px;" +
            "-fx-padding: 8 18 8 18;" +
            "-fx-background-radius: 6;" +
            "-fx-cursor: hand;"
        );
        btnAbrir.setOnAction(accion);

        card.getChildren().addAll(lblTitulo, lblDesc, spacer, btnAbrir);
        return card;
    }
}