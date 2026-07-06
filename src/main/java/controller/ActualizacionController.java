package controller;
import java.io.File;
import java.util.List;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.CertificadoActualizacion;
import model.TipoCertificado;
import service.PdfService;
import service.ExcelService; 

public class ActualizacionController {


    @FXML
    private TextField txtDni;
    
    @FXML
    private TextField txtCodigodecertificado;
    
    @FXML
    private TextField  txtFechadecertificado;

    @FXML
    private TextField txtProvincia;
    
    @FXML
    private TextField txtAnexo;

    @FXML
    private TextField txtCurso;

    @FXML
    private TextField txtInstitucion;
    
    @FXML
    private TextField txtAlosdias;
    
    @FXML
    private TextField txtSerie;
    
    @FXML
    private TextField txtNumero;
    
    @FXML
    private TextField txtCfp;
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtDia;
    
    @FXML
    private TextField txtPerfeccionamiento;
    
    @FXML
    private TextField txtEgreso;
    
    @FXML
    private TextField txtCiudad;
    
    @FXML
    private TextField txtDiasDelMes;
    
    @FXML
    private TextField txtDuracion;
    
    @FXML
    private TextField txtAnio;

    @FXML
    private Label lblArchivo;

    @FXML
    private Label lblMensaje;
    
    @FXML
    private Label lblTipo;


    private PdfService PdfService =new PdfService();
    private ExcelService excelService =new ExcelService();
    
    private TipoCertificado tipo;

    public void setTipoCertificado(
            TipoCertificado tipo) {

        this.tipo = tipo;

        lblTipo.setText(
                "Certificado: " + tipo.name());
    }

    @FXML
    private void generarCertificado() {

        try {

        	CertificadoActualizacion c =
                    new CertificadoActualizacion();

            c.setDni(
                    txtDni.getText());

            c.setProvincia(
                    txtProvincia.getText());

            c.setCodigodecertificado(
                    txtCodigodecertificado.getText());

            c.setInstitucion(
                    txtInstitucion.getText());
            
            c.setSerie(
                    txtSerie.getText());
            
            c.setAnexo(
                    txtAnexo.getText());
            
            c.setNumero(
                    txtNumero.getText());
            
            c.setCfp(
                    txtCfp.getText());
            
            c.setNombre(
                    txtNombre.getText());
            
            
            c.setAlosdias(
                    txtAlosdias.getText());
            
            c.setDia(
                    txtDia.getText());
            
            c.setPerfeccionamiento(
                    txtPerfeccionamiento.getText());
            
            c.setDuracion(
                    txtDuracion.getText());
            
            c.setEgreso(
                    txtEgreso.getText());
            
            c.setCiudad(
                    txtCiudad.getText());
            
            c.setFechadecertificado(
                    txtFechadecertificado.getText());
            
            c.setDiasDelMes(
                    txtDiasDelMes.getText());
            
            c.setAnio(
                    txtAnio.getText());

            PdfService.generar(c, null,null,null, tipo);

            lblMensaje.setText(
                    "PDF generado");
            
        } catch (Exception e) {

            lblMensaje.setText(
                    e.getMessage());
    }   
    }  
    @FXML
    private void importarDesdeExcel() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar archivo Excel");

        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Excel Files", "*.xlsx", "*.xls")
        );

        File archivo = fileChooser.showOpenDialog(null);

        if (archivo == null) {
            lblMensaje.setText("No se seleccionó archivo.");
            return;
        }

        try {

            List<CertificadoActualizacion> lista =
                    excelService.leerActualizacion(archivo);

            if (lista.isEmpty()) {
                lblMensaje.setText("El Excel no tiene filas para procesar.");
                return;
            }

            int cantidad = 0;
            for (CertificadoActualizacion c : lista) {
                PdfService.generar(c, null, null, null, tipo);
                cantidad++;
            }

            PdfService.abrirCarpetaDeSalida();

            lblMensaje.setText(cantidad + " certificado(s) generados desde Excel.");

        } catch (Exception e) {
            e.printStackTrace();
            lblMensaje.setText("Error al procesar el Excel: " + e.getMessage());
        }
    }
    @FXML
    private void volverAlMenu() throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/view/seleccion-view.fxml"));
        Parent root = loader.load();
        
        Stage stage = (Stage) lblTipo.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}


