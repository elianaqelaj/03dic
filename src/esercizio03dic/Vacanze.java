package esercizio03dic;

public class Vacanze {
	public int [] giorniVacanze; // dichiaro array di int chiamato giorniVacanze
	public int anniDiServizio; // classe int chiamata anniDiServizio usata per indicare gli anni.
	
	public void setVacanze(){ // inizializzo metodo setVacanze
		giorniVacanze = new int [7]; // inizialilzzo l'arrey avente 7 spazi (da indice 0 a indice 6) 
		
		//popolo l'array
		giorniVacanze[0] =10; // meno di 1 anno in azienda
		
		giorniVacanze[1] =15; // da 1 a tre anni
		giorniVacanze[2] =15;
		giorniVacanze[3] =15;
		
		giorniVacanze[4] =20;// da 4 a 5 anni
		giorniVacanze[5] =20;
		
		giorniVacanze[6] =25;//da più di 5 anni
	
		
	}
	
	public void mostraGiorniVacanze() { // metodo per ostrare i giorni vacanze spettanti
		int giorni;
		
		if (anniDiServizio  > 5) { //
			giorni = giorniVacanze[6] =25;
		}else if (anniDiServizio < 0){ // per comunicare che i numeri negativi vengono calcolati  come errore)
			System.out.println("Errore: anno di servizio non valido!");
			return; //fermo il metodo altrimenti mi stampa comunque la riga sotto (es.Errore: anno di servizio non valido! Con -9 anno/i di servizio mi spettano 0 giorni di ferie.)
		}else {
			giorni = giorniVacanze[anniDiServizio];
		}
		System.out.println("Con " + anniDiServizio + " anno/i di servizio mi spettano " + giorni +" giorni di ferie.");
	}
	
}
