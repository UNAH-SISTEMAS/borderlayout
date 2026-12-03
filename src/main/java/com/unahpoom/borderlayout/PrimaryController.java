package com.unahpoom.borderlayout;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.web.HTMLEditor;












/**
 * Controlador de la vista principal.
 *
 * Ejemplo didactico de como conectar componentes de interfaz:
 *  - ColorPicker -> cambia el fondo del VBox y el color del ProgressBar.
 *  - Spinner     -> controla el avance del ProgressBar.
 *  - Boton "Reiniciar" -> regresa el Spinner (y por lo tanto el progreso) a 0.
 *  - Botones "Limpiar Editor" y "Habilitar Editor" -> controlan el HTMLEditor.
 *
 * @author UNAH-IS
 */
public class PrimaryController implements Initializable {

    @FXML
    private Button btn_limpiar_editor;
    @FXML
    private Button btn_habilitar_editor;
    @FXML
    private HTMLEditor editor;
    @FXML
    private VBox panelIzquierdo;
    @FXML
    private ColorPicker color;
    @FXML
    private Spinner<Integer> incremento;
    @FXML
    private Button btn_reiniciar_progreso;
    @FXML
    private ProgressBar progreso;
    @FXML
    private TreeView<String> treview;

    /** Valores del Spinner: de 0 a 100, avanzando de 10 en 10. */
    private static final int MINIMO = 0;
    private static final int MAXIMO = 100;
    private static final int PASO = 10;

    /** Boton "Ver Gráficas >": cambia a la vista secundaria (secondary.fxml). */
    @FXML
    private void irAGraficas() throws IOException {
        App.setRoot("secondary");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarSpinner();
        configurarColorPicker();
        configurarBotonReiniciar();
        configurarBotonesEditor();
        llenarTreeView();
    }

    /**
     * Un TreeView muestra datos en forma de arbol:
     *  - Hay un nodo raiz (TreeItem) del que cuelgan los demas.
     *  - Cada TreeItem puede tener hijos: item.getChildren().add(...)
     *  - setExpanded(true) muestra los hijos abiertos desde el inicio.
     */
    private void llenarTreeView() {
        TreeItem<String> raiz = new TreeItem<>("Programación Orientada a Objetos");
        raiz.setExpanded(true);

        TreeItem<String> unidad1 = new TreeItem<>("Unidad I - Fundamentos");
        unidad1.getChildren().add(new TreeItem<>("Clases y objetos"));
        unidad1.getChildren().add(new TreeItem<>("Atributos y métodos"));
        unidad1.getChildren().add(new TreeItem<>("Constructores"));

        TreeItem<String> unidad2 = new TreeItem<>("Unidad II - Pilares de POO");
        unidad2.getChildren().add(new TreeItem<>("Encapsulamiento"));
        unidad2.getChildren().add(new TreeItem<>("Herencia"));
        unidad2.getChildren().add(new TreeItem<>("Polimorfismo"));
        unidad2.getChildren().add(new TreeItem<>("Abstracción"));

        TreeItem<String> unidad3 = new TreeItem<>("Unidad III - Interfaces gráficas");
        unidad3.setExpanded(true);
        TreeItem<String> layouts = new TreeItem<>("Layouts");
        layouts.getChildren().add(new TreeItem<>("BorderPane"));
        layouts.getChildren().add(new TreeItem<>("VBox / HBox"));
        layouts.getChildren().add(new TreeItem<>("AnchorPane"));
        TreeItem<String> controles = new TreeItem<>("Controles");
        controles.getChildren().add(new TreeItem<>("Button"));
        controles.getChildren().add(new TreeItem<>("ColorPicker"));
        controles.getChildren().add(new TreeItem<>("Spinner"));
        controles.getChildren().add(new TreeItem<>("ProgressBar"));
        controles.getChildren().add(new TreeItem<>("HTMLEditor"));
        controles.getChildren().add(new TreeItem<>("TreeView"));
        unidad3.getChildren().add(layouts);
        unidad3.getChildren().add(controles);

        raiz.getChildren().add(unidad1);
        raiz.getChildren().add(unidad2);
        raiz.getChildren().add(unidad3);

        treview.setRoot(raiz);
    }

    /**
     * Botones de la barra superior:
     *  - "Limpiar Editor": borra todo el contenido del HTMLEditor.
     *  - "Habilitar Editor": activa / desactiva el HTMLEditor (alterna),
     *    y cambia su propio texto para indicar la siguiente accion.
     *
     * El editor inicia deshabilitado para que se note el efecto del boton.
     */
    private void configurarBotonesEditor() {
        editor.setDisable(true);
        btn_limpiar_editor.setDisable(true);

        btn_limpiar_editor.setOnAction(evento -> {
            editor.setHtmlText("");
            editor.requestFocus();
        });

        btn_habilitar_editor.setOnAction(evento -> {
            boolean estabaDeshabilitado = editor.isDisable();
            editor.setDisable(!estabaDeshabilitado);
            // Solo tiene sentido limpiar cuando el editor esta habilitado
            btn_limpiar_editor.setDisable(!estabaDeshabilitado);
            btn_habilitar_editor.setText(estabaDeshabilitado ? "Deshabilitar Editor" : "Habilitar Editor");
        });
    }

    /**
     * 1) Le damos al Spinner un rango de valores enteros.
     * 2) Escuchamos cada cambio de valor y actualizamos el ProgressBar.
     *    El ProgressBar trabaja con valores entre 0.0 y 1.0,
     *    por eso dividimos el valor del Spinner entre el maximo (100).
     */
    private void configurarSpinner() {
        SpinnerValueFactory<Integer> valores =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(MINIMO, MAXIMO, MINIMO, PASO);
        incremento.setValueFactory(valores);

        incremento.valueProperty().addListener((observable, valorAnterior, valorNuevo) -> {
            progreso.setProgress(valorNuevo / (double) MAXIMO);
        });
    }

    /**
     * Cada vez que el usuario elige un color:
     *  - Se pinta el fondo del VBox que contiene al ColorPicker.
     *  - Se cambia el color de la barra del ProgressBar (propiedad CSS -fx-accent).
     */
    private void configurarColorPicker() {
        color.setOnAction(evento -> {
            Color seleccionado = color.getValue();

            // Fondo del panel VBox
            panelIzquierdo.setBackground(new Background(
                    new BackgroundFill(seleccionado, null, null)));

            // Color de la barra de progreso
            progreso.setStyle("-fx-accent: " + aHexadecimal(seleccionado) + ";");
        });
    }

    /** El boton "Reiniciar" regresa el Spinner a 0; el listener del Spinner baja la barra. */
    private void configurarBotonReiniciar() {
        btn_reiniciar_progreso.setOnAction(evento -> incremento.getValueFactory().setValue(MINIMO));
    }

    /** Convierte un Color de JavaFX a texto "#RRGGBB" para poder usarlo en CSS. */
    private String aHexadecimal(Color c) {
        return String.format("#%02X%02X%02X",
                (int) Math.round(c.getRed() * 255),
                (int) Math.round(c.getGreen() * 255),
                (int) Math.round(c.getBlue() * 255));
    }
}
