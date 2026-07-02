package model;

public enum TipoCertificado {

	ACTUALIZACION("actualizacion.pdf"),
    CAPACITACION_LABORAL(""),
    TRAYECTORIA_FORMATIVA(""),
    MINISTERIALES("Ministeriales.pdf");
	private String archivoPdf;

    TipoCertificado(String archivoPdf) {
        this.archivoPdf = archivoPdf;
    }

    public String getArchivoPdf() {
        return archivoPdf;
    }
}