package actividad4lucho;

public class Main {

	public static void main(String[] args) {
		Cliente cliente1 = new Cliente();
		
	    cliente1.setNombre("Miguel");
	    cliente1.setApellido("Serrudo");
	    cliente1.setMail("49122210@fatimarem.edu.ar");
	    cliente1.setDireccion("Martinez Castro M2 C129");
	    cliente1.setLocalidad("Caba");
	    cliente1.setDni(49122210);
	    cliente1.setTelefono(173123821);
	    cliente1.setNumeroDeTarjeta(4921482);
	    cliente1.setCodigopostal(1437);
	    cliente1.setClaveDeSeguridad(3821);
	    cliente1.setTipoDeTarjeta("Mastercard");
	    cliente1.setCategoriaCliente('A');
	    cliente1.setSaldoEnCuenta(80000);
	    cliente1.setDeudaTarjeta(15000);
	    

	    
	    
	   
	    cliente1.cobrodeMantinimiento(cliente1.getDeudaTarjeta());
	    cliente1.interesPorAhorros(cliente1.getSaldoEnCuenta());
	   System.out.println("Deuda total de la tarjeta: "+cliente1.cierrePorMes(cliente1.deudaTarjeta)); 
	    
	    System.out.println(cliente1.toString());
	}

}
