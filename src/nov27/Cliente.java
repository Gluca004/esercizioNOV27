package nov27;

public class Cliente {
	public int ClienteID;
	public boolean Accesso;
	public double totale;
	
	public void displayInfoCliente() {
		System.out.println("ID: " + ClienteID);
		System.out.println("entrato per la prima volta: " + Accesso);
		System.out.println("totale: " + totale);
}

}