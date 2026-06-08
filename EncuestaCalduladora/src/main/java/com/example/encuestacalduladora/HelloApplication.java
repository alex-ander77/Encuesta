package com.example.encuestacalduladora;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private TextField txtNombre;
    private TextField txtEdad;
    private ComboBox<String> cmbCarrera;
    private ListView<String> listaMaterias;
    private Label lblMensaje;

    private TextField txtNumero1;
    private TextField txtNumero2;
    private ComboBox<String> cmbOperacion;
    private TextField txtResultado;

    private ObservableList<String> historialDatos;
    private ListView<String> listaHistorial;

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Label titulo = new Label("ENCUESTA ESTUDIANTIL Y CALCULADORA");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        VBox cabecera = new VBox(titulo);
        cabecera.setAlignment(Pos.CENTER);
        cabecera.setPadding(new Insets(15));

        root.setTop(cabecera);

        HBox contenido = new HBox(20);
        contenido.setPadding(new Insets(20));

        VBox panelEncuesta = crearPanelEncuesta();
        VBox panelCalculos = crearPanelCalculos();

        HBox.setHgrow(panelEncuesta, Priority.ALWAYS);
        HBox.setHgrow(panelCalculos, Priority.ALWAYS);

        contenido.getChildren().addAll(panelEncuesta, panelCalculos);

        root.setCenter(contenido);

        Scene scene = new Scene(root, 1000, 600);

        stage.setTitle("Tarea JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearPanelEncuesta() {

        Label lblTitulo = new Label("ENCUESTA");

        Label lblNombre = new Label("Nombre:");
        txtNombre = new TextField();

        Label lblEdad = new Label("Edad:");
        txtEdad = new TextField();

        Label lblCarrera = new Label("Carrera:");
        cmbCarrera = new ComboBox<>();
        cmbCarrera.setItems(FXCollections.observableArrayList(
                "Software",
                "Mecánica",
                "Electrónica",
                "Civil",
                "Administración"
        ));

        Label lblMaterias = new Label("Materias Favoritas:");

        ObservableList<String> materias = FXCollections.observableArrayList(
                "Programación",
                "Base de Datos",
                "Matemáticas",
                "Redes",
                "Física"
        );

        listaMaterias = new ListView<>(materias);
        listaMaterias.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        listaMaterias.setPrefHeight(120);

        Button btnRegistrar = new Button("Registrar");
        Button btnLimpiar = new Button("Limpiar");

        btnRegistrar.setOnAction(e -> registrarEncuesta());
        btnLimpiar.setOnAction(e -> limpiarEncuesta());

        HBox botones = new HBox(10, btnRegistrar, btnLimpiar);

        lblMensaje = new Label();

        VBox panel = new VBox(10,
                lblTitulo,
                lblNombre,
                txtNombre,
                lblEdad,
                txtEdad,
                lblCarrera,
                cmbCarrera,
                lblMaterias,
                listaMaterias,
                botones,
                lblMensaje
        );

        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-border-color: black; -fx-border-width:2;");

        return panel;
    }

    private VBox crearPanelCalculos() {

        Label lblTitulo = new Label("CALCULADORA");

        Label lblNum1 = new Label("Número 1:");
        txtNumero1 = new TextField();

        Label lblNum2 = new Label("Número 2:");
        txtNumero2 = new TextField();

        Label lblOperacion = new Label("Operación:");

        cmbOperacion = new ComboBox<>();
        cmbOperacion.setItems(FXCollections.observableArrayList(
                "Suma",
                "Resta",
                "Multiplicación",
                "División"
        ));

        Label lblResultado = new Label("Resultado:");

        txtResultado = new TextField();
        txtResultado.setEditable(false);

        Button btnCalcular = new Button("Calcular");
        Button btnLimpiar = new Button("Limpiar");

        btnCalcular.setOnAction(e -> realizarCalculo());
        btnLimpiar.setOnAction(e -> limpiarCalculo());

        historialDatos = FXCollections.observableArrayList();
        listaHistorial = new ListView<>(historialDatos);
        listaHistorial.setPrefHeight(150);

        VBox panel = new VBox(10,
                lblTitulo,
                lblNum1,
                txtNumero1,
                lblNum2,
                txtNumero2,
                lblOperacion,
                cmbOperacion,
                lblResultado,
                txtResultado,
                btnCalcular,
                btnLimpiar,
                new Label("Historial"),
                listaHistorial
        );

        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-border-color: black; -fx-border-width:2;");

        return panel;
    }

    private void registrarEncuesta() {

        String nombre = txtNombre.getText().trim();
        String edadTexto = txtEdad.getText().trim();

        if (nombre.isEmpty() || edadTexto.isEmpty()) {
            lblMensaje.setText("Complete todos los campos.");
            return;
        }

        try {

            int edad = Integer.parseInt(edadTexto);

            String carrera = cmbCarrera.getValue();

            if (carrera == null) {
                lblMensaje.setText("Seleccione una carrera.");
                return;
            }

            ObservableList<String> materias =
                    listaMaterias.getSelectionModel().getSelectedItems();

            lblMensaje.setText(
                    "Registrado: " + nombre +
                            " | Edad: " + edad +
                            " | Carrera: " + carrera +
                            " | Materias: " + materias
            );

        } catch (NumberFormatException ex) {
            lblMensaje.setText("La edad debe ser numérica.");
        }
    }

    private void realizarCalculo() {

        try {

            double n1 = Double.parseDouble(txtNumero1.getText().trim());
            double n2 = Double.parseDouble(txtNumero2.getText().trim());

            String operacion = cmbOperacion.getValue();

            if (operacion == null) {
                txtResultado.setText("Seleccione operación");
                return;
            }

            double resultado = 0;

            switch (operacion) {

                case "Suma":
                    resultado = n1 + n2;
                    break;

                case "Resta":
                    resultado = n1 - n2;
                    break;

                case "Multiplicación":
                    resultado = n1 * n2;
                    break;

                case "División":

                    if (n2 == 0) {
                        txtResultado.setText("No dividir por cero");
                        return;
                    }

                    resultado = n1 / n2;
                    break;
            }

            txtResultado.setText(String.format("%.2f", resultado));

            historialDatos.add(
                    n1 + " " + operacion + " " + n2 +
                            " = " + String.format("%.2f", resultado)
            );

        } catch (NumberFormatException ex) {
            txtResultado.setText("Ingrese números válidos");
        }
    }

    private void limpiarEncuesta() {

        txtNombre.clear();
        txtEdad.clear();
        cmbCarrera.setValue(null);
        listaMaterias.getSelectionModel().clearSelection();
        lblMensaje.setText("");
    }

    private void limpiarCalculo() {

        txtNumero1.clear();
        txtNumero2.clear();
        txtResultado.clear();
        cmbOperacion.setValue(null);
    }

  /*  public static void main(String[] args) {
        launch(args);
    }

   */
}