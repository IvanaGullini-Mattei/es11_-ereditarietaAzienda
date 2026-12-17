public class Rappresentante extends Dipendente {
    private double salario;
    private double commissioni;
    private int numeroCommissioni;

    public Rappresentante(String matricola, String cognome, String nome, String indirizzo,
                          double salario, double commissioni, int numeroCommissioni) {
        super(matricola, cognome, nome, indirizzo);
        this.salario = salario;
        this.commissioni = commissioni;
        this.numeroCommissioni = numeroCommissioni;
    }

    public Rappresentante() {

    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public double getCommissioni() { return commissioni; }
    public void setCommissioni(double commissioni) { this.commissioni = commissioni; }

    public int getNumeroCommissioni() { return numeroCommissioni; }
    public void setNumeroCommissioni(int numeroCommissioni) { this.numeroCommissioni = numeroCommissioni; }

    @Override
    public double guadagno() {
        return salario + (commissioni * numeroCommissioni);
    }

    @Override
    public String toString() {
        return "[Rappresentante] " + super.toString() +
               " - Fisso: " + salario + " €, Comm: " + numeroCommissioni + "x" + commissioni + " €" +
               String.format(" - Guadagno mensile: %.2f €", guadagno());
    }
}