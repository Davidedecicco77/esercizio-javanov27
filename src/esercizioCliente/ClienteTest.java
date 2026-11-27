package esercizioCliente;

public class ClienteTest {

	public static void main(String[] args) {
		
		Cliente mioCliente = new Cliente();
		
		mioCliente.idCliente = 22;
		mioCliente.clienteNuovo = false; 
		mioCliente.importoTotaleAcquisti = 2396.99;
		
		mioCliente.displayInfoCliente();

	}

}
