package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import model.TipoCertificado;

public class SeleccionController {

    @FXML
    private ComboBox<TipoCertificado> cmbTipo;

    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll(
                TipoCertificado.values());
    }

    @FXML
    private void continuar() throws IOException {

    	  TipoCertificado tipo =
	                cmbTipo.getValue();

	        if (tipo == null) {
	            return;
	        }
          
	        if(tipo == TipoCertificado.MINISTERIALES) {FXMLLoader loader =
	                new FXMLLoader(
	                        getClass().getResource(
	                                "/view/ministeriales-view.fxml"));

	        Scene scene =
	                new Scene(loader.load());
	        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

	        MinisterialesController controller =
	                loader.getController();

	        controller.setTipoCertificado(tipo);

	        Stage stage =
	                (Stage) cmbTipo.getScene().getWindow();

	        stage.setScene(scene);}
	        
	        if(tipo == TipoCertificado.CAPACITACION_LABORAL) {
		        FXMLLoader loader =
		                new FXMLLoader(
		                        getClass().getResource(
		                                "/view/capacitacion-view.fxml"));

		        Scene scene =
		                new Scene(loader.load());
		        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

		        CapacitacionController controller =
		                loader.getController();

		        controller.setTipoCertificado(tipo);

		        Stage stage =
		                (Stage) cmbTipo.getScene().getWindow();

		        stage.setScene(scene);}
	        if(tipo == TipoCertificado.ACTUALIZACION) {
		        FXMLLoader loader =
		                new FXMLLoader(
		                        getClass().getResource(
		                                "/view/actualizacion-view.fxml"));

		        Scene scene =
		                new Scene(loader.load());
		        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

		        ActualizacionController controller =
		                loader.getController();

		        controller.setTipoCertificado(tipo);

		        Stage stage =
		                (Stage) cmbTipo.getScene().getWindow();

		        stage.setScene(scene);}
	        if(tipo == TipoCertificado.TRAYECTORIA_FORMATIVA) {
		        FXMLLoader loader =
		                new FXMLLoader(
		                        getClass().getResource(
		                                "/view/trayectoria-view.fxml"));

		        Scene scene =
		                new Scene(loader.load());
		        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

		        TrayectoriaController controller =
		                loader.getController();

		        controller.setTipoCertificado(tipo);

		        Stage stage =
		                (Stage) cmbTipo.getScene().getWindow();

		        stage.setScene(scene);}



        }
    	
    
        
    }
