package service;

import java.io.InputStream;
import java.awt.Desktop;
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
import config.CoordenadasMinisteriales;
import config.CoordenadasTrayectoria;
import config.CoordenadasCapacitacion;

import model.CertificadoCapacitacion;
import model.CertificadoActualizacion;
import model.CertificadoMinisteriales;
import model.CertificadoTrayectoria;

import model.TipoCertificado;

import util.PdfWriterUtil;

public class PdfService {

	public void generar(
			CertificadoActualizacion certificado ,
			CertificadoMinisteriales Ministeriales,
			CertificadoCapacitacion Capacitacion,
			CertificadoTrayectoria trayectoria,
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

        case CAPACITACION_LABORAL:
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getSerie(),
                CoordenadasCapacitacion.SERIE_X,
                CoordenadasCapacitacion.SERIE_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getIdentificador_1(),
                CoordenadasCapacitacion.IDENTIFICADOR_1_X,
                CoordenadasCapacitacion.IDENTIFICADOR_1_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getIdentificador_2(),
                CoordenadasCapacitacion.IDENTIFICADOR_2_X,
                CoordenadasCapacitacion.IDENTIFICADOR_2_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getIdentificador_3(),
                CoordenadasCapacitacion.IDENTIFICADOR_3_X,
                CoordenadasCapacitacion.IDENTIFICADOR_3_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getCfp_numero(),
                CoordenadasCapacitacion.CFP_NUMERO_X,
                CoordenadasCapacitacion.CFP_NUMERO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getNombre(),
                CoordenadasCapacitacion.NOMBRE_X,
                CoordenadasCapacitacion.NOMBRE_Y,
                12);

        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getDni(),
                CoordenadasActualizacion.DNI_X,
                CoordenadasActualizacion.DNI_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                Capacitacion.getProvincia(),
                CoordenadasActualizacion.PROVINCIA_X,
                CoordenadasActualizacion.PROVINCIA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getFecha_nacimiento(),
                CoordenadasCapacitacion.FECHA_NACIMIENTO_X,
                CoordenadasCapacitacion.FECHA_NACIMIENTO_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                Capacitacion.getCurso(),
                CoordenadasCapacitacion.CURSO_X,
                CoordenadasCapacitacion.CURSO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getArea(),
                CoordenadasCapacitacion.AREA_X,
                CoordenadasCapacitacion.AREA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getAnexo(),
                CoordenadasCapacitacion.ANEXO_X,
                CoordenadasCapacitacion.ANEXO_Y,
                12);
        
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getDuracion_hs(),
                CoordenadasCapacitacion.DURACION_HS_X,
                CoordenadasCapacitacion.DURACION_HS_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getFecha_egreso(),
                CoordenadasCapacitacion.FECHA_EGRESO_X,
                CoordenadasCapacitacion.FECHA_EGRESO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getLocalidad(),
                CoordenadasCapacitacion.LOCALIDAD_X,
                CoordenadasCapacitacion.LOCALIDAD_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getDia_emision(),
                CoordenadasCapacitacion.DIA_EMISION_X,
                CoordenadasCapacitacion.DIA_EMISION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getMes_emision(),
                CoordenadasCapacitacion.MES_EMISION_X,
                CoordenadasCapacitacion.MES_EMISION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                Capacitacion.getAnio_emision(),
                CoordenadasCapacitacion.ANIO_EMISION_X,
                CoordenadasCapacitacion.ANIO_EMISION_Y,
                12);
        
        break;
        
        case ACTUALIZACION:
        	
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
                     certificado.getAlosdias(),
                     CoordenadasActualizacion.alosdias_X,
                     CoordenadasActualizacion.alosdias_Y,
                     12);

             PdfWriterUtil.escribir(
                     content,
                     certificado.getFechadecertificado(),
                     CoordenadasActualizacion.fechadecertificado_X,
                     CoordenadasActualizacion.fechadecertificado_Y,
                     12);
             
             PdfWriterUtil.escribir(
             content,
             certificado.getCodigodecertificado(),
             CoordenadasActualizacion. codigodecertificado_X,
             CoordenadasActualizacion. codigodecertificado_Y,
             12);

             PdfWriterUtil.escribir(
                     content,
                     certificado.getInstitucion(),
                     CoordenadasActualizacion.INSTITUCION_X,
                     CoordenadasActualizacion.INSTITUCION_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getSerie(),
                     CoordenadasActualizacion.serie_X,
                     CoordenadasActualizacion.serie_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getNumero(),
                     CoordenadasActualizacion.numero_X,
                     CoordenadasActualizacion.numero_Y,
                     12);
             PdfWriterUtil.escribir(
                     content,
                     certificado.getCfp(),
                     CoordenadasActualizacion.cfp_X,
                     CoordenadasActualizacion.cfp_Y,
                     15);
             PdfWriterUtil.escribir(
                     content,
                     certificado.getNombre(),
                     CoordenadasActualizacion.nombre_X,
                     CoordenadasActualizacion.nombre_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getDia(),
                     CoordenadasActualizacion.dia_X,
                     CoordenadasActualizacion.dia_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getPerfeccionamiento(),
                     CoordenadasActualizacion.perfeccionamiento_X,
                     CoordenadasActualizacion.perfeccionamiento_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getDuracion(),
                     CoordenadasActualizacion.duracion_X,
                     CoordenadasActualizacion.duracion_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getEgreso(),
                     CoordenadasActualizacion.egreso_X,
                     CoordenadasActualizacion.egreso_Y,
                     12);
             
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getAnexo(),
                     CoordenadasActualizacion.anexo_X,
                     CoordenadasActualizacion.anexo_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getCiudad(),
                     CoordenadasActualizacion.ciudad_X,
                     CoordenadasActualizacion.ciudad_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getDiasDelMes(),
                     CoordenadasActualizacion.diasDelMes_X,
                     CoordenadasActualizacion.diasDelMes_Y,
                     11);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getAnio(),
                     CoordenadasActualizacion.anio_X,
                     CoordenadasActualizacion.anio_Y,
                     12);
        	
       
            break;
            
        case MINISTERIALES:
        	PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getSerie(),
                    CoordenadasMinisteriales.SERIE_X,
                    CoordenadasMinisteriales.SERIE_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNumeroCertificado(),
                    CoordenadasMinisteriales.NCERTIFICADO_X,
                    CoordenadasMinisteriales.NCERTIFICADO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getCodigoCertificado(),
                    CoordenadasMinisteriales.CCODIGO_X,
                    CoordenadasMinisteriales.CCODIGO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAñoCertificado(),
                    CoordenadasMinisteriales.AÑOCERT_X,
                    CoordenadasMinisteriales.AÑOCERT_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAnexo(),
                    CoordenadasMinisteriales.ANEXO_X,
                    CoordenadasMinisteriales.ANEXO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNumeroCentroFormacion(),
                    CoordenadasMinisteriales.NUMEROCENTRO_X,
                    CoordenadasMinisteriales.NUMEROCENTRO_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNombre(),
                    CoordenadasMinisteriales.NOMBRE_X,
                    CoordenadasMinisteriales.NOMBRE_Y,
                    12);
            
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getDni(),
                    CoordenadasMinisteriales.DNI_X,
                    CoordenadasMinisteriales.DNI_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getFechaNacimiento(),
                    CoordenadasMinisteriales.FNACIMIENTO_X,
                    CoordenadasMinisteriales.FNACIMIENTO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getProvinciaNacimiento(),
                    CoordenadasMinisteriales.PNACIMIENTO_X,
                    CoordenadasMinisteriales.PNACIMIENTO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getCiudad(),
                    CoordenadasMinisteriales.CIUDAD_X,
                    CoordenadasMinisteriales.CIUDAD_Y,
                    10);

           
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getDia(),
                    CoordenadasMinisteriales.DIA_X,
                    CoordenadasMinisteriales.DIA_Y,
                    12);

            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getMes(),
                    CoordenadasMinisteriales.MES_X,
                    CoordenadasMinisteriales.MES_Y,
                    10);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAño(),
                    CoordenadasMinisteriales.AÑO_X,
                    CoordenadasMinisteriales.AÑO_Y,
                    12);

           
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getArea(),
                    CoordenadasMinisteriales.AREA_X,
                    CoordenadasMinisteriales.AREA_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getTipoCertificado(),
                    CoordenadasMinisteriales.TCERTIFICADO_X,
                    CoordenadasMinisteriales.TCERTIFICADO_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getHorasReloj(),
                    CoordenadasMinisteriales.HRELOJ_X,
                    CoordenadasMinisteriales.HRELOJ_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getFechaEgreso(),
                    CoordenadasMinisteriales.FEGRESO_X,
                    CoordenadasMinisteriales.FEGRESO_Y,
                    12);
            break;
         
        case TRAYECTORIA_FORMATIVA:

            PdfWriterUtil.escribir(content, trayectoria.getSerie(),
                    CoordenadasTrayectoria.SERIE_X,
                    CoordenadasTrayectoria.SERIE_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getIdentificador_1(),
                    CoordenadasTrayectoria.NUMERO_X,
                    CoordenadasTrayectoria.NUMERO_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getIdentificador_2(),
                    CoordenadasTrayectoria.NUMERO2_X,
                    CoordenadasTrayectoria.NUMERO2_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getIdentificador_3(),
                    CoordenadasTrayectoria.NUMERO3_X,
                    CoordenadasTrayectoria.NUMERO3_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getNombre(),
                    CoordenadasTrayectoria.NOMBRE_X,
                    CoordenadasTrayectoria.NOMBRE_Y,
                    14);

            PdfWriterUtil.escribir(content, trayectoria.getDni(),
                    CoordenadasTrayectoria.DNI_X,
                    CoordenadasTrayectoria.DNI_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getProvincia(),
                    CoordenadasTrayectoria.PROVINCIA_X,
                    CoordenadasTrayectoria.PROVINCIA_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getFecha_nacimiento(),
                    CoordenadasTrayectoria.FECHA_NAC_X,
                    CoordenadasTrayectoria.FECHA_NAC_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getArea(),
                    CoordenadasTrayectoria.CAPACITACION_X,
                    CoordenadasTrayectoria.CAPACITACION_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getCfp_numero(),
                    CoordenadasTrayectoria.CFPNUMERO_X,
                    CoordenadasTrayectoria.CFPNUMERO_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getDuracion_hs(),
                    CoordenadasTrayectoria.HORAS_X,
                    CoordenadasTrayectoria.HORAS_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getCurso(),
                    CoordenadasTrayectoria.TRAYECTO_X,
                    CoordenadasTrayectoria.TRAYECTO_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getFecha_egreso(),
                    CoordenadasTrayectoria.FECHA_EGRESO_X,
                    CoordenadasTrayectoria.FECHA_EGRESO_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getLocalidad(),
                    CoordenadasTrayectoria.CIUDAD_EGRESO_X,
                    CoordenadasTrayectoria.CIUDAD_EGRESO_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getDia_emision(),
                    CoordenadasTrayectoria.DIA_X,
                    CoordenadasTrayectoria.DIA_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getMes_emision(),
                    CoordenadasTrayectoria.MES_X,
                    CoordenadasTrayectoria.MES_Y,
                    12);

            PdfWriterUtil.escribir(content, trayectoria.getAnio_emision(),
                    CoordenadasTrayectoria.ANIO_X,
                    CoordenadasTrayectoria.ANIO_Y,
                    12);

            

            break;
            
        }

        
        content.close();

        Path archivoSalida = crearRutaSalida(tipo, certificado, Ministeriales, Capacitacion, trayectoria);

        document.save(archivoSalida.toString());
        document.close();

        abrirCarpetaSalida(archivoSalida.getParent());
    }

     
        // VALIDACIONES
     

        private void validarCertificado(CertificadoActualizacion c) {

            if (c == null) {
                throw new IllegalArgumentException("Certificado nulo");
            }

            if (c.getDni() == null || c.getDni().isBlank()) {
                throw new IllegalArgumentException("DNI vacío");
            }

            if (c.getNombre() == null || c.getNombre().isBlank()) {
                throw new IllegalArgumentException("Nombre vacío");
            }
        }

        private void validarMinisteriales(CertificadoMinisteriales m) {

            if (m == null) {
                throw new IllegalArgumentException("Ministeriales nulo");
            }

            if (m.getDni() == null || m.getDni().isBlank()) {
                throw new IllegalArgumentException("DNI vacío");
            }

            if (m.getNombre() == null || m.getNombre().isBlank()) {
                throw new IllegalArgumentException("Nombre vacío");
            }
        }

        private void validarCapacitacion(CertificadoCapacitacion c) {

            if (c == null) {
                throw new IllegalArgumentException("Capacitación nula");
            }

            if (c.getDni() == null || c.getDni().isBlank()) {
                throw new IllegalArgumentException("DNI vacío");
            }

            if (c.getNombre() == null || c.getNombre().isBlank()) {
                throw new IllegalArgumentException("Nombre vacío");
            }
        }

        private void validarTrayectoria(CertificadoTrayectoria t) {

            if (t == null) {
                throw new IllegalArgumentException("Trayectoria nula");
            }

            if (t.getDni() == null || t.getDni().isBlank()) {
                throw new IllegalArgumentException("DNI vacío");
            }

            if (t.getNombre() == null || t.getNombre().isBlank()) {
                throw new IllegalArgumentException("Nombre vacío");
            }
        }


        // =========================
        // RUTA DE SALIDA
        // =========================

        private Path crearRutaSalida(
                TipoCertificado tipo,
                CertificadoActualizacion certificado,
                CertificadoMinisteriales ministeriales,
                CertificadoCapacitacion capacitacion,
                CertificadoTrayectoria trayectoria)
                throws IOException {

            Path carpetaSalida = Paths.get(
                    System.getProperty("user.home"),
                    "CertificadosCFP");

            Files.createDirectories(carpetaSalida);

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

            String dni = obtenerDni(certificado, ministeriales, capacitacion, trayectoria);

            String nombreArchivo =
                    "Certificado_" +
                    tipo.name() +
                    "_" +
                    limpiarNombreArchivo(dni) +
                    "_" +
                    LocalDateTime.now().format(formatter) +
                    ".pdf";

            return carpetaSalida.resolve(nombreArchivo);
        }


        // =========================
        // OBTENER DNI
        // =========================

        private String obtenerDni(
                CertificadoActualizacion certificado,
                CertificadoMinisteriales ministeriales,
                CertificadoCapacitacion capacitacion,
                CertificadoTrayectoria trayectoria) {

            if (certificado != null && certificado.getDni() != null && !certificado.getDni().isBlank()) {
                return certificado.getDni();
            }

            if (ministeriales != null && ministeriales.getDni() != null && !ministeriales.getDni().isBlank()) {
                return ministeriales.getDni();
            }

            if (capacitacion != null && capacitacion.getDni() != null && !capacitacion.getDni().isBlank()) {
                return capacitacion.getDni();
            }

            if (trayectoria != null && trayectoria.getDni() != null && !trayectoria.getDni().isBlank()) {
                return trayectoria.getDni();
            }

            return "sin_dni";
        }


        // =========================
        // LIMPIEZA DE NOMBRE
        // =========================

        private String limpiarNombreArchivo(String texto) {

            if (texto == null || texto.isBlank()) {
                return "sin_dni";
            }

            return texto.trim().replaceAll("[^a-zA-Z0-9_-]", "_");
        }


        // =========================
        // ABRIR CARPETA
        // =========================

        private void abrirCarpetaSalida(Path carpetaSalida) {

            try {
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(carpetaSalida.toFile());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        public void abrirCarpetaDeSalida() {
            Path carpetaSalida = Paths.get(
                    System.getProperty("user.home"),
                    "CertificadosCFP");
            abrirCarpetaSalida(carpetaSalida);
        }
}