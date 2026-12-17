public class OperaioSpecializzato extends Operaio {
    private double indennita; // Indennità settimanale

    public OperaioSpecializzato(String matricola, String cognome, String nome, String indirizzo,
                                double pagaOraria, int oreSettimanali, double indennita) {
        super(matricola, cognome, nome, indirizzo, pagaOraria, oreSettimanali);
        this.indennita = indennita;
    }

    public OperaioSpecializzato() {

    }

    public double getIndennita() { return indennita; }
    public void setIndennita(double indennita) { this.indennita = indennita; }

    @Override
    public double guadagno() {
        // Sfrutta il guadagno mensile di Operaio e somma l'indennità moltiplicata per 4
        return super.guadagno() + (indennita * 4);
    }

    @Override
    public String toString() {
        return "[Operaio Specializzato] [Matr. " + matricola + "] " + cognome + " " + nome +
               " (Indirizzo: " + indirizzo + ")" +
               " - Paga: " + pagaOraria + " €/h, Ore sett.: " + oreSettimanali +
               ", Indennità sett.: " + indennita + " €" +
               String.format(" - Guadagno mensile: %.2f €", guadagno());
    }
}
