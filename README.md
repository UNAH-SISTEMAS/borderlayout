# BorderLayout - Ejemplo de componentes JavaFX

Proyecto didáctico que muestra el uso de un `BorderPane` y la interacción entre componentes de interfaz en JavaFX.

## Qué demuestra

| Componente | Comportamiento |
|---|---|
| `ColorPicker` | Cambia el fondo del panel `VBox` que lo contiene y el color de la barra de progreso. |
| `Spinner` | Al incrementar o disminuir (0 a 100, de 10 en 10), la `ProgressBar` sube o baja. |
| Botón **Reiniciar** | Regresa el `Spinner` y la barra de progreso a 0. |
| Botón **Habilitar Editor** | Activa / desactiva el `HTMLEditor`. |
| Botón **Limpiar Editor** | Borra el contenido del `HTMLEditor`. |
| `TreeView` | Muestra un árbol de ejemplo con los temas del curso de POO. |

La lógica está en `src/main/java/com/unahpoom/borderlayout/PrimaryController.java` y la vista en `src/main/resources/com/unahpoom/borderlayout/primary.fxml`.

## Ejecutar

Requiere Java 11 o superior y Maven:

```
mvn clean javafx:run
```

También se puede abrir y ejecutar directamente desde NetBeans.
