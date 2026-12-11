package com.datastruct.proyectoeyod;


import com.datastruct.proyectoeyod.ui.ArbolesView;
import com.datastruct.proyectoeyod.ui.GrafosView;
import com.datastruct.proyectoeyod.ui.HomeView;
import com.datastruct.proyectoeyod.ui.LinealesView;
import com.datastruct.proyectoeyod.ui.OrdenamientoBusquedaView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class App extends Application {

    // Paleta de colores del sistema
    public static final String COLOR_PRIMARIO = "#0F172A";
    public static final String COLOR_SECUNDARIO = "#1E293B";
    public static final String COLOR_ACENTO = "#2563EB";
    public static final String COLOR_FONDO = "#F1F5F9";
    public static final String TIPOGRAFIA = "Segoe UI";

    private BorderPane rootLayout;
    private Button btnInicio;
    private Label lblRutaActual;

    @Override
    public void start(Stage primaryStage) {
        rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + COLOR_FONDO + "; -fx-font-family: '" + TIPOGRAFIA + "';");

        // Barra superior fija con logotipo y navegación
        rootLayout.setTop(crearBarraSuperior());

        // Cargar pantalla de inicio por defecto
        mostrarInicio();

        Scene scene = new Scene(rootLayout, 1024, 640);
        primaryStage.setTitle("ProyectoEyOD — Estructuras de Datos y Algoritmos (TI-302)");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(580);
        primaryStage.show();
    }

    private HBox crearBarraSuperior() {
        HBox header = new HBox(14);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(14, 24, 14, 24));
        header.setStyle("-fx-background-color: " + COLOR_PRIMARIO + ";");

        // Logotipo vectorial (red de nodos)
        Pane logoPane = crearLogotipo();

        VBox titulos = new VBox(2);
        Label lblApp = new Label("ProyectoEyOD");
        lblApp.setFont(Font.font(TIPOGRAFIA, FontWeight.BOLD, 18));
        lblApp.setTextFill(Color.WHITE);

        lblRutaActual = new Label("Panel Principal / Inicio");
        lblRutaActual.setFont(Font.font(TIPOGRAFIA, FontWeight.NORMAL, 12));
        lblRutaActual.setTextFill(Color.web("#94A3B8"));
        titulos.getChildren().addAll(lblApp, lblRutaActual);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        btnInicio = new Button("⌂  Pantalla de Inicio");
        btnInicio.setStyle(
            "-fx-background-color: " + COLOR_ACENTO + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13px;" +
            "-fx-padding: 8 16 8 16;" +
            "-fx-background-radius: 6;" +
            "-fx-cursor: hand;"
        );
        btnInicio.setOnAction(e -> mostrarInicio());

        header.getChildren().addAll(logoPane, titulos, spacer, btnInicio);
        return header;
    }

    private Pane crearLogotipo() {
        Pane pane = new Pane();
        pane.setPrefSize(38, 38);
        pane.setMinSize(38, 38);
        pane.setMaxSize(38, 38);
        pane.setStyle("-fx-background-color: " + COLOR_SECUNDARIO + "; -fx-background-radius: 8;");

        Line l1 = new Line(10, 11, 28, 11);
        Line l2 = new Line(10, 11, 19, 27);
        Line l3 = new Line(28, 11, 19, 27);
        for (Line l : new Line[]{l1, l2, l3}) {
            l.setStroke(Color.web("#60A5FA"));
            l.setStrokeWidth(2);
        }

        Circle c1 = new Circle(10, 11, 4, Color.web("#38BDF8"));
        Circle c2 = new Circle(28, 11, 4, Color.web("#34D399"));
        Circle c3 = new Circle(19, 27, 4, Color.web("#FBBF24"));

        pane.getChildren().addAll(l1, l2, l3, c1, c2, c3);
        return pane;
    }

    public void mostrarInicio() {
        lblRutaActual.setText("Panel Principal / Inicio");
        btnInicio.setVisible(false);
        cambiarVista(new HomeView(this).getView());
    }

    public void mostrarLineales() {
        lblRutaActual.setText("Inicio  >  Módulo 1: Estructuras Lineales");
        btnInicio.setVisible(true);
        cambiarVista(new LinealesView(this).getView());
    }

    public void mostrarArboles() {
        lblRutaActual.setText("Inicio  >  Módulo 2: Árboles");
        btnInicio.setVisible(true);
        cambiarVista(new ArbolesView(this).getView());
    }

    public void mostrarGrafos() {
        lblRutaActual.setText("Inicio  >  Módulo 3: Grafos");
        btnInicio.setVisible(true);
        cambiarVista(new GrafosView(this).getView());
    }

    public void mostrarOrdenamientoBusqueda() {
        lblRutaActual.setText("Inicio  >  Módulo 4: Ordenamiento y Búsqueda");
        btnInicio.setVisible(true);
        cambiarVista(new OrdenamientoBusquedaView(this).getView());
    }

    private void cambiarVista(Node vista) {
        rootLayout.setCenter(vista);
    }

    public static void main(String[] args) {
        launch(args);
    }
}