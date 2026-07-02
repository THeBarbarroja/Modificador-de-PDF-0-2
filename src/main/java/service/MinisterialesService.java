package service;

import java.awt.Color;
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

import config.CoordenadasMinisteriales;
import model.CertificadoMinisteriales;
import model.TipoCertificado;
import util.PdfWriterUtil;


public class MinisterialesService {

	public void generar(
            CertificadoMinisteriales certificado,
            TipoCertificado tipo)
            throws IOException {

    	File plantilla =
                new File(
                        "src/main/resources/pdf/"
                        + tipo.getArchivoPdf());

        PDDocument document =
                PDDocument.load(plantilla);

        PDPage page =
                document.getPage(0);

        PDPageContentStream content =
                new PDPageContentStream(
                        document,
                        page,
                        AppendMode.APPEND,
                        true);
        content.setNonStrokingColor(Color.BLACK);
        
        switch (tipo) {  
        case MINISTERIALES:
        	
        PdfWriterUtil.escribir(
                content,
                certificado.getSerie(),
                CoordenadasMinisteriales.SERIE_X,
                CoordenadasMinisteriales.SERIE_Y,
                14);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getNumeroCertificado(),
                CoordenadasMinisteriales.NCERTIFICADO_X,
                CoordenadasMinisteriales.NCERTIFICADO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getCodigoCertificado(),
                CoordenadasMinisteriales.CCODIGO_X,
                CoordenadasMinisteriales.CCODIGO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAñoCertificado(),
                CoordenadasMinisteriales.AÑOCERT_X,
                CoordenadasMinisteriales.AÑOCERT_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnexo(),
                CoordenadasMinisteriales.ANEXO_X,
                CoordenadasMinisteriales.ANEXO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getNumeroCentroFormacion(),
                CoordenadasMinisteriales.NUMEROCENTRO_X,
                CoordenadasMinisteriales.NUMEROCENTRO_Y,
                14);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getNombre(),
                CoordenadasMinisteriales.NOMBRE_X,
                CoordenadasMinisteriales.NOMBRE_Y,
                12);
        
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDni(),
                CoordenadasMinisteriales.DNI_X,
                CoordenadasMinisteriales.DNI_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getFechaNacimiento(),
                CoordenadasMinisteriales.FNACIMIENTO_X,
                CoordenadasMinisteriales.FNACIMIENTO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getProvinciaNacimiento(),
                CoordenadasMinisteriales.PNACIMIENTO_X,
                CoordenadasMinisteriales.PNACIMIENTO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getCiudad(),
                CoordenadasMinisteriales.CIUDAD_X,
                CoordenadasMinisteriales.CIUDAD_Y,
                10);

       
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDia(),
                CoordenadasMinisteriales.DIA_X,
                CoordenadasMinisteriales.DIA_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getMes(),
                CoordenadasMinisteriales.MES_X,
                CoordenadasMinisteriales.MES_Y,
                10);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAño(),
                CoordenadasMinisteriales.AÑO_X,
                CoordenadasMinisteriales.AÑO_Y,
                12);

       
        
        PdfWriterUtil.escribir(
                content,
                certificado.getArea(),
                CoordenadasMinisteriales.AREA_X,
                CoordenadasMinisteriales.AREA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getTipoCertificado(),
                CoordenadasMinisteriales.TCERTIFICADO_X,
                CoordenadasMinisteriales.TCERTIFICADO_Y,
                14);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getHorasReloj(),
                CoordenadasMinisteriales.HRELOJ_X,
                CoordenadasMinisteriales.HRELOJ_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getFechaEgreso(),
                CoordenadasMinisteriales.FEGRESO_X,
                CoordenadasMinisteriales.FEGRESO_Y,
                12);
        
        break;

        case ACTUALIZACION:


            break;
		default:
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