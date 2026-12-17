public class Dirigente extends Dipendente {
    private double stipendioSettimanale;

    public Dirigente(String matricola, String cognome, String nome, String indirizzo, double stipendioSettimanale) {
        super(matricola, cognome, nome, indirizzo);
        this.stipendioSettimanale = stipendioSettimanale;
    }

    public Dirigente() {

    }

    public double getStipendioSettimanale() { return stipendioSettimanale; }
    public void setStipendioSettimanale(double stipendioSettimanale) {
        this.stipendioSettimanale = stipendioSettimanale;
    }

    @Override
    public double guadagno() {
        return stipendioSettimanale * 4;
    }

    @Override
    public String toString() {
        return "[Dirigente] " + super.toString() +
               String.format(" - Guadagno mensile: %.2f €", guadagno());
    }
}
