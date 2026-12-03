package esercizio03dic;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		
		// popoloiamo l'arraylist nel main
		mieiAttori.listaAttori.add("Jean Reno");
		mieiAttori.listaAttori.add("Meryl Streep");
		mieiAttori.listaAttori.add("Brittany Murphy");
		mieiAttori.listaAttori.add("Michael Caine");
		mieiAttori.listaAttori.add("Angelina Jolie");
		mieiAttori.listaAttori.add("Ethan Hawke");
		mieiAttori.listaAttori.add("Clint Eastwood");
		mieiAttori.listaAttori.add("Audrey Hepburn");
		mieiAttori.listaAttori.add("Jodie Foster");
		mieiAttori.listaAttori.add("Robert DeNiro");
		
		mieiAttori.stampaLista(); // stampa lista
		
		mieiAttori.listaAttori.remove(3); // rimuovo l'attore/attrice per indice
		mieiAttori.listaAttori.add( 0 , "Michael Caine"); // reinserisco l'attore all'indice 0
		System.out.println("La lista è stata modificata, un nome presente nella lista è stato spostato. ");
		System.out.println(); // rigo vuoto per separare
		mieiAttori.stampaLista(); // stampa lista

	}

}
