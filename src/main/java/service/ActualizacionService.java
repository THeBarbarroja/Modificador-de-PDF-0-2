package service;
import java.io.InputStream;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;
import config.CoordenadasActualizacion;
import model.CertificadoActualizacion;
import model.TipoCertificado;
import util.PdfWriterUtil;

public class ActualizacionService {
	public void generar(
            CertificadoActualizacion certificado,
            TipoCertificado tipo)
            throws IOException {
		
		InputStream plantillaStream = getClass().getResourceAsStream(
		        "/pdf/" + tipo.getArchivoPdf());
		PDDocument document = PDDocument.load(plantillaStream);

        PDPage page =
                document.getPage(0);

        PDPageContentStream content =
                new PDPageContentStream(
                        document,
                        page,
                        AppendMode.APPEND,
                        true, true);

        switch (tipo) {

        case ACTUALIZACION:
        
        PdfWriterUtil.escribir(
                content,
                certificado.getSerie(),
                CoordenadasActualizacion.SERIE_X,
                CoordenadasActualizacion.SERIE_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getIdentificador_1(),
                CoordenadasActualizacion.IDENTIFICADOR_1_X,
                CoordenadasActualizacion.IDENTIFICADOR_1_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getIdentificador_2(),
                CoordenadasActualizacion.IDENTIFICADOR_2_X,
                CoordenadasActualizacion.IDENTIFICADOR_2_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getIdentificador_3(),
                CoordenadasActualizacion.IDENTIFICADOR_3_X,
                CoordenadasActualizacion.IDENTIFICADOR_3_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getCfp_numero(),
                CoordenadasActualizacion.CFP_NUMERO_X,
                CoordenadasActualizacion.CFP_NUMERO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getNombre(),
                CoordenadasActualizacion.NOMBRE_X,
                CoordenadasActualizacion.NOMBRE_Y,
                12);

        
        PdfWriterUtil.escribir(
                content,
                certificado.getDni(),
                CoordenadasActualizacion.DNI_X,
                CoordenadasActualizacion.DNI_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getProvincia(),
                CoordenadasActualizacion.PROVINCIA_X,
                CoordenadasActualizacion.PROVINCIA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getFecha_nacimiento(),
                CoordenadasActualizacion.FECHA_NACIMIENTO_X,
                CoordenadasActualizacion.FECHA_NACIMIENTO_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getCurso(),
                CoordenadasActualizacion.CURSO_X,
                CoordenadasActualizacion.CURSO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getArea(),
                CoordenadasActualizacion.AREA_X,
                CoordenadasActualizacion.AREA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnexo(),
                CoordenadasActualizacion.ANEXO_X,
                CoordenadasActualizacion.ANEXO_Y,
                12);
        
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDuracion_hs(),
                CoordenadasActualizacion.DURACION_HS_X,
                CoordenadasActualizacion.DURACION_HS_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getFecha_egreso(),
                CoordenadasActualizacion.FECHA_EGRESO_X,
                CoordenadasActualizacion.FECHA_EGRESO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getLocalidad(),
                CoordenadasActualizacion.LOCALIDAD_X,
                CoordenadasActualizacion.LOCALIDAD_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDia_emision(),
                CoordenadasActualizacion.DIA_EMISION_X,
                CoordenadasActualizacion.DIA_EMISION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getMes_emision(),
                CoordenadasActualizacion.MES_EMISION_X,
                CoordenadasActualizacion.MES_EMISION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnio_emision(),
                CoordenadasActualizacion.ANIO_EMISION_X,
                CoordenadasActualizacion.ANIO_EMISION_Y,
                12);
        
        break;
        
            
        }

        
        content.close();
        
        // Carpeta donde se guardarán los certificados
        Path carpetaSalida = Paths.get(
                System.getProperty("user.home"),
                "CertificadosCFP"
        );

        // Si no existe, la crea
        Files.createDirectories(carpetaSalida);

        // Fecha y hora para evitar nombres repetidos
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

        // Nombre del archivo
        String nombreArchivo =
                "Certificado_" +
                certificado.getDni()
                           .replace(" ", "_") +
                "_" +
                LocalDateTime.now().format(formatter) +
                ".pdf";

        // Ruta completa
        Path archivoSalida =
                carpetaSalida.resolve(nombreArchivo);

        // Guardar PDF
        document.save(archivoSalida.toString());

        document.close();

        // Abrir la carpeta automáticamente
        Desktop.getDesktop().open(carpetaSalida.toFile());
        
    }
}


