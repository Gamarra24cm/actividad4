package actividad4lucho;

public class Cliente {
	 int dni;
	 String nombre, apellido, mail, direccion, localidad, tipoDeTarjeta;
	 int telefono, codigopostal;
	 int claveDeSeguridad;
	 char categoriaCliente;
	 int numeroDeTarjeta;
	 float saldoEnCuenta;
	 float deudaTarjeta;

	
	public Cliente() {

	}

    public float cobrodeMantinimiento(float deudaTarjeta) {
    	   this.deudaTarjeta = deudaTarjeta+ 5000;
    	return deudaTarjeta;
    }
    public float interesPorAhorros(float saldoEnCuenta) {
    	   this.saldoEnCuenta = saldoEnCuenta * 1.10f;
    	return saldoEnCuenta;
    	
    }
    
    public float cierrePorMes(float deudaTarjeta) {
    	return deudaTarjeta;
    	
    }
	public int getDni() {
		return dni;
	}


	public void setDni(int dni) {
		this.dni = dni;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellido() {
		return apellido;
	}


	public void setApellido(String apellido) {
		this.apellido = apellido;
	}


	public String getMail() {
		return mail;
	}


	public void setMail(String mail) {
		this.mail = mail;
	}


	public String getDireccion() {
		return direccion;
	}


	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}


	public String getLocalidad() {
		return localidad;
	}


	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}


	public String getTipoDeTarjeta() {
		return tipoDeTarjeta;
	}


	public void setTipoDeTarjeta(String tipoDeTarjeta) {
		this.tipoDeTarjeta = tipoDeTarjeta;
	}


	public int getTelefono() {
		return telefono;
	}


	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}


	public int getCodigopostal() {
		return codigopostal;
	}


	public void setCodigopostal(int codigopostal) {
		this.codigopostal = codigopostal;
	}


	public int getClaveDeSeguridad() {
		return claveDeSeguridad;
	}


	public void setClaveDeSeguridad(int claveDeSeguridad) {
		this.claveDeSeguridad = claveDeSeguridad;
	}


	public char getCategoriaCliente() {
		return categoriaCliente;
	}


	public void setCategoriaCliente(char categoriaCliente) {
		this.categoriaCliente = categoriaCliente;
	}


	public int getNumeroDeTarjeta() {
		return numeroDeTarjeta;
	}


	public void setNumeroDeTarjeta(int numeroDeTarjeta) {
		this.numeroDeTarjeta = numeroDeTarjeta;
	}


	public float getSaldoEnCuenta() {
		return saldoEnCuenta;
	}


	public void setSaldoEnCuenta(float saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}


	public float getDeudaTarjeta() {
		return deudaTarjeta;
	}


	public void setDeudaTarjeta(float deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}

	@Override
	public String toString() {
		return "Cliente [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", mail=" + mail
				+ ", direccion=" + direccion + ", localidad=" + localidad + ", tipoDeTarjeta=" + tipoDeTarjeta
				+ ", telefono=" + telefono + ", codigopostal=" + codigopostal + ", claveDeSeguridad=" + claveDeSeguridad
				+ ", categoriaCliente=" + categoriaCliente + ", numeroDeTarjeta=" + numeroDeTarjeta + ", saldoEnCuenta="
				+ saldoEnCuenta + ", deudaTarjeta=" + deudaTarjeta + "]";
	}

	
}
