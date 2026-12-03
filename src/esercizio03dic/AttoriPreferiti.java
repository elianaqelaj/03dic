package esercizio03dic;

import java.util.ArrayList;

public class AttoriPreferiti {
	
	ArrayList<String> listaAttori = new ArrayList<String>(); //creazione dell'ArrayList di String	
	
	  public void stampaLista() {
	
		  System.out.println("Lista dei miei attori preferiti:");
		  
		  // stampo l'array in forma di elenco
		  for( int i = 0 ; i < listaAttori.size(); i++) {
			 
			 System.out.println("*" + listaAttori.get(i));
		  }
		 System.out.println(); // rigo vuoto
	
	}

	
}
