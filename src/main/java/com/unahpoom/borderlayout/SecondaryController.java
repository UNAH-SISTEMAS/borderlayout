package com.unahpoom.borderlayout;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;

/**
 * Controlador de la vista secundaria.
 *
 * Ejemplo didactico de dos componentes trabajando juntos:
 *  - Pagination: cada pagina representa un año de ventas (5 paginas = 5 años).
 *  - AreaChart : muestra las ventas y los costos mensuales del año seleccionado.
 *
 * Al cambiar de pagina, la grafica se actualiza con los datos de ese año.
 *
 * @author UNAH-IS
 */
public class SecondaryController implements Initializable {

    @FXML
    private AreaChart<String, Number> grafica;
    @FXML
    private CategoryAxis ejeX;
    @FXML
    private NumberAxis ejeY;
    @FXML
    private Pagination paginacion;

    // ===================== DATOS DE PRUEBA =====================
    // Ventas de una empresa ficticia, en miles de Lempiras.
    // Cada fila es un año (una pagina) y cada columna un mes.

    private static final String[] MESES = {
        "Ene", "Feb", "Mar", "Abr", "May", "Jun",
        "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"
    };

    private static final int[] ANIOS = {2022, 2023, 2024, 2025, 2026};

    private static final int[][] VENTAS = {
        {120, 135, 150, 140, 160, 175, 170, 165, 180, 190, 210, 260}, // 2022
        {130, 140, 155, 160, 170, 185, 180, 190, 200, 205, 230, 280}, // 2023
        {110, 125, 140, 150, 145, 160, 175, 185, 195, 215, 240, 300}, // 2024
        {150, 160, 170, 180, 190, 200, 210, 205, 220, 235, 260, 320}, // 2025
        {160, 175, 185, 190, 210, 220, 230, 240, 250, 265, 290, 350}  // 2026
    };

    private static final int[][] COSTOS = {
        { 90, 100, 110, 105, 115, 120, 118, 115, 125, 130, 140, 170}, // 2022
        { 95, 102, 112, 115, 120, 128, 125, 130, 135, 138, 150, 180}, // 2023
        { 85,  95, 100, 108, 105, 112, 120, 125, 130, 140, 155, 190}, // 2024
        {105, 110, 118, 122, 128, 135, 140, 138, 145, 152, 165, 200}, // 2025
        {110, 118, 125, 128, 138, 145, 150, 155, 160, 168, 180, 215}  // 2026
    };
    // ===========================================================

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Sin animacion para que el cambio entre paginas sea inmediato
        grafica.setAnimated(false);

        configurarPaginacion();
    }

    /**
     * Configuracion basica de Pagination:
     *  1) setPageCount: cuantas paginas hay (una por año).
     *  2) setPageFactory: metodo que se llama cada vez que se muestra una pagina.
     *     Recibe el indice de la pagina (0, 1, 2...) y devuelve el contenido
     *     que se dibuja encima de los botones de paginacion.
     */
    private void configurarPaginacion() {
        paginacion.setPageCount(ANIOS.length);
        paginacion.setCurrentPageIndex(0);

        paginacion.setPageFactory(indicePagina -> {
            mostrarAnio(indicePagina);
            return crearResumen(indicePagina);
        });
    }

    /**
     * Llena la grafica con los datos del año indicado.
     * Una grafica puede tener varias series: aqui usamos "Ventas" y "Costos".
     * Cada serie es una lista de puntos (mes, valor).
     */
    private void mostrarAnio(int indice) {
        XYChart.Series<String, Number> serieVentas = new XYChart.Series<>();
        serieVentas.setName("Ventas");

        XYChart.Series<String, Number> serieCostos = new XYChart.Series<>();
        serieCostos.setName("Costos");

        for (int mes = 0; mes < MESES.length; mes++) {
            serieVentas.getData().add(new XYChart.Data<>(MESES[mes], VENTAS[indice][mes]));
            serieCostos.getData().add(new XYChart.Data<>(MESES[mes], COSTOS[indice][mes]));
        }

        grafica.getData().clear();
        grafica.getData().add(serieVentas);
        grafica.getData().add(serieCostos);
        grafica.setTitle("Ventas y costos " + ANIOS[indice]);
    }

    /** Texto que aparece en la pagina: totales del año y ganancia. */
    private Label crearResumen(int indice) {
        int totalVentas = sumar(VENTAS[indice]);
        int totalCostos = sumar(COSTOS[indice]);
        int ganancia = totalVentas - totalCostos;

        return new Label(String.format(
                "Año %d  |  Ventas: L %,d mil  |  Costos: L %,d mil  |  Ganancia: L %,d mil",
                ANIOS[indice], totalVentas, totalCostos, ganancia));
    }

    private int sumar(int[] valores) {
        int total = 0;
        for (int valor : valores) {
            total += valor;
        }
        return total;
    }

    /** Boton "< Regresar": vuelve a la vista principal. */
    @FXML
    private void regresar() throws IOException {
        App.setRoot("primary");
    }
}
