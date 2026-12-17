import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Classe principale dell'applicazione.
 * Punto di partenza standard.
 *
 * @author Nome Cognome
 * @version 1.0
 */
public class App {

    

    /**
     * Metodo principale (entry point) avviato dalla Java Virtual Machine.
     *
     * @param args Eventuali argomenti passati da riga di comando.
     * @throws IOException In caso di errore durante la lettura dallo stream di input.
     */
    public static void main(String[] args) throws IOException {
        String titoloProgetto = "Azienda - 4ª D";
        stampaIntestazione(titoloProgetto);

        
        String[] categorie = {
            "Dirigente",
            "Rappresentante",
            "Operaio",
            "Operaio Specializzato"
        };


        String nomeAzienda = Utility.leggiStringa("Inserisci la denominazione dell'azienda: ");
        Azienda azienda = new Azienda(nomeAzienda);

        String[] opzioniPrincipali = {
            "Assumi dipendente",
            "Vedi dipendenti",
            "Gestione stipendi",
            "Cerca dipendente per matricola"
        };

        int scelta;
        do {
            scelta = Utility.mostraMenu("GESTIONE ORGANICO: " + azienda.getDenominazione(),"Fine", opzioniPrincipali );

            switch (scelta) {
                case 1:
                    gestisciAssunzione(azienda, categorie);
                    break;
                case 2:
                    azienda.visualizzaDipendenti();
                    break;
                case 3:
                    azienda.stampaStipendiPerCategoria();
                    break;
                case 4:
                    gestisciRicerca(azienda, categorie);
                    break;
                case 0:
                    System.out.println("Chiusura programma. Arrivederci!");
                    break;
                default:
                    System.out.println("Opzione non valida. Scegli un numero tra 0 e " + opzioniPrincipali.length + ".");
            }
        } while (scelta != 0);
    }

    /**
     * Metodo di utilità che stampa a video un titolo incorniciato.
     *
     * @param titolo Il testo da visualizzare come intestazione.
     */
    public static void stampaIntestazione(String titolo) {
        System.out.println("=========================================");
        System.out.println("===   " + titolo );
        System.out.println("=========================================");
    }
     private static void gestisciAssunzione(Azienda azienda, String[] categorie) {
        Dipendente nuovo = null;

        

        String matricola = Utility.leggiStringa("Matricola: ");

        if (azienda.ricerca(matricola) != -1) {
            System.out.println("Errore: matricola '" + matricola + "' già presente in organico.");
        } else {
            String cognome = Utility.leggiStringa("Cognome: ");
            String nome = Utility.leggiStringa("Nome: ");
            String indirizzo = Utility.leggiStringa("Indirizzo: ");

            int tipo;
            do {
                tipo = Utility.mostraMenu("SELEZIONA CATEGORIA DIPENDENTE", "Annulla", categorie);

                switch (tipo) {
                    case 0:
                        System.out.println("Assunzione annullata.");
                        break;
                    case 1:
                        double stip = Utility.leggiDouble("Stipendio settimanale (€): ");
                        nuovo = new Dirigente(matricola, cognome, nome, indirizzo, stip);
                        break;
                    case 2:
                        double sal = Utility.leggiDouble("Salario base mensile (€): ");
                        double comm = Utility.leggiDouble("Importo singola commissione (€): ");
                        int numComm = Utility.leggiIntero("Numero commissioni: ");
                        nuovo = new Rappresentante(matricola, cognome, nome, indirizzo, sal, comm, numComm);
                        break;
                    case 3:
                        double paga = Utility.leggiDouble("Paga oraria (€): ");
                        int ore = Utility.leggiIntero("Ore settimanali: ");
                        nuovo = new Operaio(matricola, cognome, nome, indirizzo, paga, ore);
                        break;
                    case 4:
                        double pagaSpec = Utility.leggiDouble("Paga oraria (€): ");
                        int oreSpec = Utility.leggiIntero("Ore settimanali: ");
                        double indennita = Utility.leggiDouble("Indennità settimanale (€): ");
                        nuovo = new OperaioSpecializzato(matricola, cognome, nome, indirizzo, pagaSpec, oreSpec, indennita);
                        break;
                    default:
                        System.out.println("Scelta non valida. Inserisci un numero tra 0 e 4.");
                        break;
                }
            } while (tipo < 0 || tipo > 4);

            if (nuovo != null && azienda.assumi(nuovo)) {
                System.out.println("Dipendente assunto correttamente!");
            }
        }
    }
    
    private static void gestisciRicerca(Azienda azienda, String[] categorie) {
        System.out.println("\n--- Ricerca Dipendente ---");
        String matricola = Utility.leggiStringa("Inserisci la matricola da cercare: ");

        int posizione = azienda.ricerca(matricola);
        if (posizione != -1) {
            System.out.println("Dipendente trovato in posizione " + (posizione + 1) + ":");
            System.out.println(azienda.getDipendente(posizione).toString());
        } else {
            System.out.println("Nessun dipendente trovato con matricola: " + matricola);
        }

        // ------------

        int tipo = Utility.mostraMenu("SELEZIONA CATEGORIA DIPENDENTE", "Annulla", categorie);
        Dipendente dip = creaDipendente(tipo);
        dip.setMatricola(matricola);
        azienda.ricerca(dip);
    }

    private static Dipendente creaDipendente(int tipo) {
        Dipendente d = null;

        switch (tipo) {
            case 0:
                System.out.println("Assunzione annullata.");
                break;
            case 1:
                d = new Dirigente();
                break;
            case 2:
                d = new Rappresentante();
                break;
            case 3:
                d = new Operaio();
                break;
            case 4:
                d = new OperaioSpecializzato();
                break;
            default:
                System.out.println("Scelta non valida. Inserisci un numero tra 0 e 4.");
                break;
        }

        return d;


    }
}
