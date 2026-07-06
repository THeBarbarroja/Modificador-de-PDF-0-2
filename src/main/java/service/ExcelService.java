package service;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import model.CertificadoCapacitacion;
import model.CertificadoActualizacion;
import model.CertificadoMinisteriales;
import model.CertificadoTrayectoria;
import model.TipoCertificado;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelService {

    
    public List<?> leerExcel(File archivo, TipoCertificado tipo) throws Exception {

        switch (tipo) {

            case CAPACITACION_LABORAL:
                return leerCapacitacion(archivo);

            case ACTUALIZACION:
                return leerActualizacion(archivo);

            case MINISTERIALES:
                return leerMinisteriales(archivo);

            case TRAYECTORIA_FORMATIVA:
                return leerTrayectoria(archivo);

            default:
                throw new IllegalArgumentException("Tipo de certificado no soportado.");
        }
    }

    // =====================================================
    // CAPACITACION
    // =====================================================

    public List<CertificadoCapacitacion> leerCapacitacion(File archivo) throws Exception {

        List<CertificadoCapacitacion> certificados = new ArrayList<>();

        FileInputStream fis = new FileInputStream(archivo);
        XSSFWorkbook libro = new XSSFWorkbook(fis);

        Sheet hoja = libro.getSheetAt(0);

        for (int i = 1; i <= hoja.getLastRowNum(); i++) {

            Row fila = hoja.getRow(i);

            if (fila == null) {
                continue;
            }

            CertificadoCapacitacion c = new CertificadoCapacitacion();
            c.setSerie(obtenerTexto(fila.getCell(0)));
            c.setIdentificador_1(obtenerTexto(fila.getCell(1)));
            c.setIdentificador_2(obtenerTexto(fila.getCell(2)));
            c.setIdentificador_3(obtenerTexto(fila.getCell(3)));
            c.setCfp_numero(obtenerTexto(fila.getCell(4)));
            c.setNombre(obtenerTexto(fila.getCell(5)));
            c.setDni(obtenerTexto(fila.getCell(6)));
            c.setProvincia(obtenerTexto(fila.getCell(7)));
            c.setFecha_nacimiento(obtenerTexto(fila.getCell(8)));
            c.setCurso(obtenerTexto(fila.getCell(9)));
            c.setArea(obtenerTexto(fila.getCell(10)));
            c.setAnexo(obtenerTexto(fila.getCell(11)));
            c.setDuracion_hs(obtenerTexto(fila.getCell(12)));
            c.setFecha_egreso(obtenerTexto(fila.getCell(13)));
            c.setLocalidad(obtenerTexto(fila.getCell(14)));
            c.setDia_emision(obtenerTexto(fila.getCell(15)));
            c.setMes_emision(obtenerTexto(fila.getCell(16)));
            c.setAnio_emision(obtenerTexto(fila.getCell(17)));

            certificados.add(c);
        }

        libro.close();
        fis.close();

        return certificados;
    }

    // =====================================================
    // ACTUALIZACION
    // =====================================================

    public List<CertificadoActualizacion> leerActualizacion(File archivo) throws Exception {

        List<CertificadoActualizacion> certificados = new ArrayList<>();

        FileInputStream fis = new FileInputStream(archivo);
        XSSFWorkbook libro = new XSSFWorkbook(fis);

        Sheet hoja = libro.getSheetAt(0);

        for (int i = 1; i <= hoja.getLastRowNum(); i++) {

            Row fila = hoja.getRow(i);

            if (fila == null) {
                continue;
            }

            CertificadoActualizacion c = new CertificadoActualizacion();
            c.setSerie(obtenerTexto(fila.getCell(0)));
            c.setNumero(obtenerTexto(fila.getCell(1)));
            c.setCfp(obtenerTexto(fila.getCell(2)));
            c.setNombre(obtenerTexto(fila.getCell(3)));
            c.setDia(obtenerTexto(fila.getCell(4)));
            c.setDni(obtenerTexto(fila.getCell(5)));
            c.setProvincia(obtenerTexto(fila.getCell(6)));
            c.setFechadecertificado(obtenerTexto(fila.getCell(7)));
            c.setInstitucion(obtenerTexto(fila.getCell(8)));
            c.setPerfeccionamiento(obtenerTexto(fila.getCell(9)));
            c.setDuracion(obtenerTexto(fila.getCell(10)));
            c.setEgreso(obtenerTexto(fila.getCell(11)));
            c.setCiudad(obtenerTexto(fila.getCell(12)));
            c.setDiasDelMes(obtenerTexto(fila.getCell(13)));
            c.setAnio(obtenerTexto(fila.getCell(14)));
            c.setCodigodecertificado(obtenerTexto(fila.getCell(15)));
            c.setAlosdias(obtenerTexto(fila.getCell(16)));
            c.setAnexo(obtenerTexto(fila.getCell(17)));

            certificados.add(c);
        }

        libro.close();
        fis.close();

        return certificados;
    }

    // =====================================================
    // MINISTERIALES
    // =====================================================

    public List<CertificadoMinisteriales> leerMinisteriales(File archivo) throws Exception {

        List<CertificadoMinisteriales> certificados = new ArrayList<>();

        FileInputStream fis = new FileInputStream(archivo);
        XSSFWorkbook libro = new XSSFWorkbook(fis);

        Sheet hoja = libro.getSheetAt(0);

        for (int i = 1; i <= hoja.getLastRowNum(); i++) {

            Row fila = hoja.getRow(i);

            if (fila == null) {
                continue;
            }

            CertificadoMinisteriales c = new CertificadoMinisteriales();
            c.setSerie(obtenerTexto(fila.getCell(0)));
            c.setNumeroCertificado(obtenerTexto(fila.getCell(1)));
            c.setCodigoCertificado(obtenerTexto(fila.getCell(2)));
            c.setAñoCertificado(obtenerTexto(fila.getCell(3)));
            c.setNumeroCentroFormacion(obtenerTexto(fila.getCell(4)));
            c.setAnexo(obtenerTexto(fila.getCell(5)));
            c.setNombre(obtenerTexto(fila.getCell(6)));
            c.setDni(obtenerTexto(fila.getCell(7)));
            c.setFechaNacimiento(obtenerTexto(fila.getCell(8)));
            c.setProvinciaNacimiento(obtenerTexto(fila.getCell(9)));
            c.setCiudad(obtenerTexto(fila.getCell(10)));
            c.setDia(obtenerTexto(fila.getCell(11)));
            c.setMes(obtenerTexto(fila.getCell(12)));
            c.setAño(obtenerTexto(fila.getCell(13)));
            c.setArea(obtenerTexto(fila.getCell(14)));
            c.setTipoCertificado(obtenerTexto(fila.getCell(15)));
            c.setHorasReloj(obtenerTexto(fila.getCell(16)));
            c.setFechaEgreso(obtenerTexto(fila.getCell(17)));

            certificados.add(c);
        }

        libro.close();
        fis.close();

        return certificados;
    }

    // =====================================================
    // TRAYECTORIA
    // =====================================================

    public List<CertificadoTrayectoria> leerTrayectoria(File archivo) throws Exception {

        List<CertificadoTrayectoria> certificados = new ArrayList<>();

        FileInputStream fis = new FileInputStream(archivo);
        XSSFWorkbook libro = new XSSFWorkbook(fis);

        Sheet hoja = libro.getSheetAt(0);

        for (int i = 1; i <= hoja.getLastRowNum(); i++) {

            Row fila = hoja.getRow(i);

            if (fila == null) {
                continue;
            }

            CertificadoTrayectoria c = new CertificadoTrayectoria();
            c.setSerie(obtenerTexto(fila.getCell(0)));
            c.setIdentificador_1(obtenerTexto(fila.getCell(1)));
            c.setIdentificador_2(obtenerTexto(fila.getCell(2)));
            c.setIdentificador_3(obtenerTexto(fila.getCell(3)));
            c.setCfp_numero(obtenerTexto(fila.getCell(4)));
            c.setNombre(obtenerTexto(fila.getCell(5)));
            c.setDni(obtenerTexto(fila.getCell(6)));
            c.setProvincia(obtenerTexto(fila.getCell(7)));
            c.setFecha_nacimiento(obtenerTexto(fila.getCell(8)));
            c.setCurso(obtenerTexto(fila.getCell(9)));
            c.setArea(obtenerTexto(fila.getCell(10)));
            c.setAnexo(obtenerTexto(fila.getCell(11)));
            c.setDuracion_hs(obtenerTexto(fila.getCell(12)));
            c.setFecha_egreso(obtenerTexto(fila.getCell(13)));
            c.setLocalidad(obtenerTexto(fila.getCell(14)));
            c.setDia_emision(obtenerTexto(fila.getCell(15)));
            c.setMes_emision(obtenerTexto(fila.getCell(16)));
            c.setAnio_emision(obtenerTexto(fila.getCell(17)));

            certificados.add(c);
        }

        libro.close();
        fis.close();

        return certificados;
    }

    // =====================================================
    // MÉTODO AUXILIAR
    // =====================================================

    private String obtenerTexto(Cell celda) {

        if (celda == null) {
            return "";
        }

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(celda).trim();
    }

}