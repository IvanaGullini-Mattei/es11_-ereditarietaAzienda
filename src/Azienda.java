
public class Azienda {
    private String denominazione;
    private Dipendente[] organico;
    private int numDipendenti;
    private static final int MAX_DIPENDENTI = 100;

    public Azienda(String denominazione) {
        this.denominazione = denominazione;
        this.organico = new Dipendente[MAX_DIPENDENTI];
        this.numDipendenti = 0;
    }

    public String getDenominazione() {
        return denominazione;
    }

    public void setDenominazione(String denominazione) {
        this.denominazione = denominazione;
    }

    public int getNumDipendenti() {
        return numDipendenti;
    }

    public Dipendente getDipendente(int indice) {
        if (indice >= 0 && indice < numDipendenti) {
            return organico[indice];
        }
        return null;
    }

    // Ricerca tramite oggetto Dipendente (overloading vedi metodo sotto)
    public int ricerca(Dipendente d) {
        if (d == null || d.getMatricola() == null) {
            return -1;
        }
        for (int i = 0; i < numDipendenti; i++) {
            if (organico[i].getMatricola().equalsIgnoreCase(d.getMatricola())) {
                return i;
            }

            /* if(d.equals(organico[i])){
                return i;
            } */
        }
        return -1;
    }

    // Overload per ricercare direttamente tramite stringa matricola
    public int ricerca(String matricola) {
        if (matricola == null) return -1;
        for (int i = 0; i < numDipendenti; i++) {
            if (organico[i].getMatricola().equalsIgnoreCase(matricola)) {
                return i;
            }
        }
        return -1;
    }
    
 
    // Assunzione con controllo capienza massima e univocità della matricola
    public boolean assumi(Dipendente d) {
        if (d == null) return false;
        if (numDipendenti >= MAX_DIPENDENTI) {
            System.out.println("Errore: organico al completo (massimo " + MAX_DIPENDENTI + " dipendenti).");
            return false;
        }
        if (ricerca(d) != -1) {
            System.out.println("Errore: matricola '" + d.getMatricola() + "' già presente in organico.");
            return false;
        }
        organico[numDipendenti] = d;
        numDipendenti++;
        return true;
    }

    // Visualizzazione di tutti i dipendenti in organico
    public void visualizzaDipendenti() {
        if (numDipendenti == 0) {
            System.out.println("Nessun dipendente attualmente in organico.");
            return;
        }
        System.out.println("\n--- Organico Azienda: " + denominazione + " (" + numDipendenti + "/" + MAX_DIPENDENTI + ") ---");
        for (int i = 0; i < numDipendenti; i++) {
            System.out.println((i + 1) + ". " + organico[i].toString());
        }
    }

    // Calcolo degli stipendi mensili complessivi
    public double stipendiTotali() {
        double totale = 0;
        for (int i = 0; i < numDipendenti; i++) {
            totale += organico[i].guadagno();
        }
        return totale;
    }

    // Stampa del dettaglio stipendi mensili suddiviso per categoria
    public void stampaStipendiPerCategoria() {
        double totDirigenti = 0;
        double totRappresentanti = 0;
        double totOperai = 0;
        double totOperaiSpec = 0;

        for (int i = 0; i < numDipendenti; i++) {
            if (organico[i] instanceof Dirigente) {
                totDirigenti += organico[i].guadagno();
            } else if (organico[i] instanceof Rappresentante) {
                totRappresentanti += organico[i].guadagno();
            } else if (organico[i] instanceof OperaioSpecializzato) {
                // Controllato prima di Operaio perché è una sua sottoclasse
                totOperaiSpec += organico[i].guadagno();
            } else if (organico[i] instanceof Operaio) {
                totOperai += organico[i].guadagno();
            }
        }

        System.out.println("\n--- Dettaglio Stipendi Mensili (" + denominazione + ") ---");
        System.out.printf("Totale Dirigenti:            %.2f €%n", totDirigenti);
        System.out.printf("Totale Rappresentanti:       %.2f €%n", totRappresentanti);
        System.out.printf("Totale Operai:               %.2f €%n", totOperai);
        System.out.printf("Totale Operai Specializzati: %.2f €%n", totOperaiSpec);
        System.out.println("------------------------------------------------------");
        System.out.printf("TOTALE MENSILE COMPLESSIVO:  %.2f €%n", stipendiTotali());
    }
}