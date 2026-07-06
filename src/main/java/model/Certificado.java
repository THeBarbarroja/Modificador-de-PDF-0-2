package model;

public class Certificado {
    // --- DATOS BÁSICOS (Comunes a todos) ---
    private String serie;
    private String nombre;
    private String dni;
    private String provincia;
    private String anexo;
    private String duracion; 
    private String fechaEgreso; 
    private String ciudad; 
    private String dia;
    private String mes;
    private String anio;

    // --- DATOS ESPECÍFICOS DE CAPACITACIÓN / TRAYECTORIA ---
    private String identificador_1;
    private String identificador_2;
    private String identificador_3;
    private String cfp_numero;
    private String fecha_nacimiento;
    private String curso;
    private String area;
    private String dia_emision;
    private String mes_emision;
    private String anio_emision;
    private String cantidadHoras; // O horasReloj

 
    private String numero; 
    private String codigodecertificado;
    private String institucion;
    private String alosdias;
    private String perfeccionamiento;
    private String diasDelMes;
    private String tipoCertificado;

   
    public Certificado() {}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getAnexo() {
		return anexo;
	}

	public void setAnexo(String anexo) {
		this.anexo = anexo;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getFechaEgreso() {
		return fechaEgreso;
	}

	public void setFechaEgreso(String fechaEgreso) {
		this.fechaEgreso = fechaEgreso;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getDia() {
		return dia;
	}

	public void setDia(String dia) {
		this.dia = dia;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public String getAnio() {
		return anio;
	}

	public void setAnio(String anio) {
		this.anio = anio;
	}

	public String getIdentificador_1() {
		return identificador_1;
	}

	public void setIdentificador_1(String identificador_1) {
		this.identificador_1 = identificador_1;
	}

	public String getIdentificador_2() {
		return identificador_2;
	}

	public void setIdentificador_2(String identificador_2) {
		this.identificador_2 = identificador_2;
	}

	public String getIdentificador_3() {
		return identificador_3;
	}

	public void setIdentificador_3(String identificador_3) {
		this.identificador_3 = identificador_3;
	}

	public String getCfp_numero() {
		return cfp_numero;
	}

	public void setCfp_numero(String cfp_numero) {
		this.cfp_numero = cfp_numero;
	}

	public String getFecha_nacimiento() {
		return fecha_nacimiento;
	}

	public void setFecha_nacimiento(String fecha_nacimiento) {
		this.fecha_nacimiento = fecha_nacimiento;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getDia_emision() {
		return dia_emision;
	}

	public void setDia_emision(String dia_emision) {
		this.dia_emision = dia_emision;
	}

	public String getMes_emision() {
		return mes_emision;
	}

	public void setMes_emision(String mes_emision) {
		this.mes_emision = mes_emision;
	}

	public String getAnio_emision() {
		return anio_emision;
	}

	public void setAnio_emision(String anio_emision) {
		this.anio_emision = anio_emision;
	}

	public String getCantidadHoras() {
		return cantidadHoras;
	}

	public void setCantidadHoras(String cantidadHoras) {
		this.cantidadHoras = cantidadHoras;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getCodigodecertificado() {
		return codigodecertificado;
	}

	public void setCodigodecertificado(String codigodecertificado) {
		this.codigodecertificado = codigodecertificado;
	}

	public String getInstitucion() {
		return institucion;
	}

	public void setInstitucion(String institucion) {
		this.institucion = institucion;
	}

	public String getAlosdias() {
		return alosdias;
	}

	public void setAlosdias(String alosdias) {
		this.alosdias = alosdias;
	}

	public String getPerfeccionamiento() {
		return perfeccionamiento;
	}

	public void setPerfeccionamiento(String perfeccionamiento) {
		this.perfeccionamiento = perfeccionamiento;
	}

	public String getDiasDelMes() {
		return diasDelMes;
	}

	public void setDiasDelMes(String diasDelMes) {
		this.diasDelMes = diasDelMes;
	}

	public String getTipoCertificado() {
		return tipoCertificado;
	}

	public void setTipoCertificado(String tipoCertificado) {
		this.tipoCertificado = tipoCertificado;
	}
}