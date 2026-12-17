public class Operaio extends Dipendente {
    protected double pagaOraria;
    protected int oreSettimanali;

    public Operaio(String matricola, String cognome, String nome, String indirizzo,
                   double pagaOraria, int oreSettimanali) {
        super(matricola, cognome, nome, indirizzo);
        this.pagaOraria = pagaOraria;
        this.oreSettimanali = oreSettimanali;
    }

    public Operaio() {

    }

    public double getPagaOraria() { return pagaOraria; }
    public void setPagaOraria(double pagaOraria) { this.pagaOraria = pagaOraria; }

    public int getOreSettimanali() { return oreSettimanali; }
    public void setOreSettimanali(int oreSettimanali) { this.oreSettimanali = oreSettimanali; }

    @Override
    public double guadagno() {
        return (pagaOraria * oreSettimanali) * 4;
    }

    @Override
    public String toString() {
        return "[Operaio] " + super.toString() +
               " - Paga: " + pagaOraria + " €/h, Ore sett.: " + oreSettimanali +
               String.format(" - Guadagno mensile: %.2f €", guadagno());
    }
}
