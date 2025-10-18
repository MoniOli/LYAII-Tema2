package com.example.menuunidad2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class PrincipalController {

    Stage stage = new Stage();
    @FXML
   protected void OnRepresentacionCI() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/representaciondecodigointermedio-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("GENERACION DE CODIGO INTERMEDIO Y PREFIJA");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
   protected void OncodigoP() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/codigop-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("CODIGO P");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void Oncuadruplos() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/cuadruplos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("CUADRUPLOS");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void OnesquemaG() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/esquemadegeneracion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("ESQUEMA DE GENERACION");
        stage.setScene(scene);
        stage.show();

    }


    @FXML
    protected void Onexpresiones() throws  IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/expresiones-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("EXPRESIONES");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void Oninfija() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/infija-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("INFIJA");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void OnintruccionA() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/instrucciondeasignacion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("INSTRUCCION DE ASIGNACION");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void OnnotacionP() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/notacionpolaca-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("NOTACION POLACA");
        stage.setScene(scene);
        stage.show();

    }


    @FXML
    protected void Onposfija() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/posfija-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("POSFIJA");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void Onprefija() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/prefija-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle(" GENERADOR DE CODIGO INTERMEDIO Y NOTACIONES");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void Ontriplos() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/triplos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("TRIPLOS");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void OnvariablesyC() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/menuunidad2/variablesyconstantes-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("VARIABLES Y CONSTANTES");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    protected void OnControl() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/example/menuunidad2/instruccionesdecontrol-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("INSTRUCCIONES DE CONTROL Y ESTRUCTURAS");
        stage.setScene(scene);
        stage.show();
    }

}
