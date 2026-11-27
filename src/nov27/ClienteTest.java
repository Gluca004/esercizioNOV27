package nov27;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		mioCliente = new Cliente();
		
		mioCliente.ClienteID = 2030;
		mioCliente.Accesso = false;
		double articolo1 = 12.50, articolo2 = 5.70, articolo3 = 8.90;
		mioCliente.totale = articolo1 + articolo2 + articolo3;
		
		mioCliente.displayInfoCliente();

	}

}
