package com.example.menuunidad2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Cuadruplos {

    @FXML private TextField txtExpresion;
    @FXML private TableView<Cuadruplo> tablaCuadruplos;
    @FXML private TableColumn<Cuadruplo, String> colOp;
    @FXML private TableColumn<Cuadruplo, String> colArg1;
    @FXML private TableColumn<Cuadruplo, String> colArg2;
    @FXML private TableColumn<Cuadruplo, String> colRes;

    private final ObservableList<Cuadruplo> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colOp.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getOp()));
        colArg1.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getArg1()));
        colArg2.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getArg2()));
        colRes.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getRes()));
        tablaCuadruplos.setItems(data);
    }

    @FXML
    private void generarCuadruplos() {
        data.clear();
        String expresion = txtExpresion.getText().trim();

        if (expresion.equalsIgnoreCase("a = b + c * d")) {
            data.add(new Cuadruplo("*", "c", "d", "t1"));
            data.add(new Cuadruplo("+", "b", "t1", "t2"));
            data.add(new Cuadruplo("=", "t2", "-", "a"));
        } else if (expresion.equalsIgnoreCase("a = b + c")) {
            data.add(new Cuadruplo("+", "b", "c", "t1"));
            data.add(new Cuadruplo("=", "t1", "-", "a"));
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION,
                    "Ejemplo no soportado todavía.\nPrueba con 'a = b + c * d' o 'a = b + c'.",
                    ButtonType.OK);
            alert.showAndWait();
        }
    }

    // Clase interna representando un cuádruplo
    public static class Cuadruplo {
        private final String op;
        private final String arg1;
        private final String arg2;
        private final String res;

        public Cuadruplo(String op, String arg1, String arg2, String res) {
            this.op = op;
            this.arg1 = arg1;
            this.arg2 = arg2;
            this.res = res;
        }

        public String getOp() { return op; }
        public String getArg1() { return arg1; }
        public String getArg2() { return arg2; }
        public String getRes() { return res; }
    }
}


