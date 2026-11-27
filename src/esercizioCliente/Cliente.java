package esercizioCliente;

public class Cliente {
			
	public int idCliente;
	public boolean clienteNuovo;
	public double importoTotaleAcquisti;
	
	public void displayInfoCliente() {
		
		System.out.println("Scheda Cliente Vestinjava");
		
		if (clienteNuovo == true) {
			System.out.println("Tipo cliente: Nuovo");
		} else {
			System.out.println("Tipo cliente: Preesistente");
		}
		
		
		System.out.println("ID Cliente: " + idCliente);
		System.out.println("Importo totale: " + importoTotaleAcquisti + " € ");
	
	}
	
}
