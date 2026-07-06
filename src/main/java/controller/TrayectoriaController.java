package controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.CertificadoTrayectoria;
import model.TipoCertificado;
import service.PdfService;
import service.ExcelService;

public class TrayectoriaController {

    @FXML private Label lblTipo;
    @FXML private Label lblMensaje;

    @FXML private TextField txtNombre;
    @FXML private TextField txtDni;
    @FXML private TextField txtProvinciaNacimiento;
    @FXML private DatePicker dpFechaNacimiento;

    @FXML private TextField txtCapacitacionCursada;
    @FXML private TextField txtCfpnumero;
    @FXML private TextField txtCantidadHoras;
    @FXML private TextField txtTrayectoFormativo;
    @FXML private DatePicker dpFechaEgreso;
    @FXML private TextField txtCiudadEgreso;

    @FXML private TextField txtIdComponente1;
    @FXML private TextField txtCapacitacion1;
    @FXML private TextField txtHorasReloj1;
    @FXML private TextField numeroCarton1;

    @FXML private TextField txtIdComponente2;
    @FXML private TextField txtCapacitacion2;
    @FXML private TextField txtHorasReloj2;
    @FXML private TextField numeroCarton2;

    @FXML private TextField cargaHorariaAcumulada;

    @FXML private TextField txtSerie;
    @FXML private TextField txtNumero;
    @FXML private TextField txtNumero2;
    @FXML private TextField txtNumero3;

    @FXML private TextField txtDiaCertificado;
    @FXML private TextField txtMesCertificado;
    @FXML private TextField txtAnioCertificado;
    
    private final PdfService pdfService = new PdfService();
    private final ExcelService excelService = new ExcelService();

    private TipoCertificado tipoSeleccionado;

    public void setTipoCertificado(TipoCertificado tipo) {
        this.tipoSeleccionado = tipo;
        if (lblTipo != null) {
            lblTipo.setText("Certificado: " + tipo.name());
        }
    }

    @FXML
    private void generarCertificado() {
        try {
            CertificadoTrayectoria c = new CertificadoTrayectoria();

            c.setNombre(txtNombre.getText());
            c.setDni(txtDni.getText());
            c.setProvincia(txtProvinciaNacimiento.getText());
            
            LocalDate fechaNac = dpFechaNacimiento.getValue();
            c.setFecha_nacimiento(fechaNac != null ? fechaNac.toString() : "");

            c.setCurso(txtTrayectoFormativo.getText());
            c.setArea(txtCapacitacionCursada.getText());
            c.setCfp_numero(txtCfpnumero.getText());
            c.setDuracion_hs(txtCantidadHoras.getText());
            
            LocalDate fechaEgreso = dpFechaEgreso.getValue();
            c.setFecha_egreso(fechaEgreso != null ? fechaEgreso.toString() : "");
            
            c.setLocalidad(txtCiudadEgreso.getText());

            c.setSerie(txtSerie.getText());
            c.setIdentificador_1(txtNumero.getText());
            c.setIdentificador_2(txtNumero2.getText());
            c.setIdentificador_3(txtNumero3.getText());

            c.setDia_emision(txtDiaCertificado.getText());
            c.setMes_emision(txtMesCertificado.getText());
            c.setAnio_emision(txtAnioCertificado.getText());

            PdfService service = new PdfService();
            service.generar(null, null, null, c, tipoSeleccionado);

            lblMensaje.setText("PDF generado");

        } catch (Exception e) {
            lblMensaje.setText(e.getMessage());
        }
        
    }
    @FXML
    private void importarDesdeExcel() {
 
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar archivo Excel");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Excel Files", "*.xlsx", "*.xls"));
 
        Stage stage = (Stage) lblTipo.getScene().getWindow();
        File archivo = fileChooser.showOpenDialog(stage);
 
        if (archivo == null) {
            lblMensaje.setText("No se seleccionó archivo.");
            return;
        }
 
        try {
            List<CertificadoTrayectoria> lista =
                    excelService.leerTrayectoria(archivo);
 
            if (lista.isEmpty()) {
                lblMensaje.setText("El Excel no tiene filas para procesar.");
                return;
            }
 
            int cantidad = 0;
            for (CertificadoTrayectoria c : lista) {
            	pdfService.generar(null, null, null, c, tipoSeleccionado);
                cantidad++;
            }

           
 
            pdfService.abrirCarpetaDeSalida();
 
            lblMensaje.setText(cantidad + " certificado(s) generados desde Excel.");
 
        } catch (Exception e) {
            e.printStackTrace();
            lblMensaje.setText("Error al procesar el Excel: " + e.getMessage());
        }
    }

    @FXML
    private void volver() throws IOException {
        Scene scene = new Scene(
            FXMLLoader.load(getClass().getResource("/view/seleccion-view.fxml")));
        scene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm());
        Stage stage = (Stage) txtSerie.getScene().getWindow();
        stage.setScene(scene);
    }
}

