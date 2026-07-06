package model;

public enum TipoCertificado {

	ACTUALIZACION("actualizacion.pdf"),
    CAPACITACION_LABORAL("capacitacion.pdf"),
    TRAYECTORIA_FORMATIVA("trayectoria.pdf"),
    MINISTERIALES("Ministeriales.pdf");
	private String archivoPdf;

    TipoCertificado(String archivoPdf) {
        this.archivoPdf = archivoPdf;
    }

    public String getArchivoPdf() {
        return archivoPdf;
    }
}