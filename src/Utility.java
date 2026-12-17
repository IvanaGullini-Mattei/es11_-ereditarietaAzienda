import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Utility {

    // BufferedReader condiviso da tutti i metodi statici
    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    // Costruttore privato per impedire di creare oggetti InputUtility
    private Utility() {}

    public static String leggiStringa(String messaggio) {
        String risultato = "";
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                String input = reader.readLine();
                if (input == null || input.trim().isEmpty()) {
                    System.out.println("Errore: il testo non può essere vuoto.");
                } else {
                    risultato = input.trim();
                    valido = true;
                }
            } catch (IOException e) {
                System.out.println("Errore di lettura da tastiera (" + e.getMessage() + ").");
            }
        } while (!valido);
        return risultato;
    }

    public static int leggiIntero(String messaggio) {
        int numero = 0;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                String input = reader.readLine();
                if (input == null) {
                    System.out.println("Errore: devi inserire un numero intero valido.");
                } else {
                    numero = Integer.parseInt(input.trim());
                    valido = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Errore: devi inserire un numero intero valido.");
            } catch (IOException e) {
                System.out.println("Errore di lettura da tastiera (" + e.getMessage() + ").");
            }
        } while (!valido);
        return numero;
    }

    public static double leggiDouble(String messaggio) {
        double numero = 0.0;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                String input = reader.readLine();
                if (input == null) {
                    System.out.println("Errore: devi inserire un numero decimale valido (es. 12.5).");
                } else {
                    numero = Double.parseDouble(input.trim().replace(',', '.'));
                    valido = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Errore: devi inserire un numero decimale valido (es. 12.5).");
            } catch (IOException e) {
                System.out.println("Errore di lettura da tastiera (" + e.getMessage() + ").");
            }
        } while (!valido);
        return numero;
    }

    public static char leggiChar(String messaggio) {
        char carattere = '\0';
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                String input = reader.readLine();
                if (input == null || input.trim().length() != 1) {
                    System.out.println("Errore: devi inserire un solo carattere.");
                } else {
                    carattere = input.trim().charAt(0);
                    valido = true;
                }
            } catch (IOException e) {
                System.out.println("Errore di lettura da tastiera (" + e.getMessage() + ").");
            }
        } while (!valido);
        return carattere;
    }

    public static boolean leggiBoolean(String messaggio) {
        boolean risultato = false;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                String input = reader.readLine();
                if (input == null) {
                    System.out.println("Errore: valore non valido. Scrivi 'si' o 'no' (oppure true/false).");
                } else {
                    String pulito = input.trim().toLowerCase();
                    if (pulito.equals("true") || pulito.equals("si") || pulito.equals("sì") || pulito.equals("s")) {
                        risultato = true;
                        valido = true;
                    } else if (pulito.equals("false") || pulito.equals("no") || pulito.equals("n")) {
                        risultato = false;
                        valido = true;
                    } else {
                        System.out.println("Errore: risposta non valida. Scrivi 'si' o 'no' (oppure true/false).");
                    }
                }
            } catch (IOException e) {
                System.out.println("Errore di lettura da tastiera (" + e.getMessage() + ").");
            }
        } while (!valido);
        return risultato;
    }
        public static int mostraMenu(String titolo, String voceZero, String[] opzioni) {
        	System.out.println("\n===========================================");
        	System.out.println(" " + titolo.toUpperCase());
        	System.out.println("===========================================");
        	for (int i = 0; i < opzioni.length; i++) {
        	System.out.println((i + 1) + ". " + opzioni[i]);
        	}
        	System.out.println("0. " + voceZero);
        	System.out.println("===========================================");
        	return leggiIntero("Scegli un'opzione: ");

    } 
}   
