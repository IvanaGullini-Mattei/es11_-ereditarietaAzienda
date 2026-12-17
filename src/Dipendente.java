public abstract class Dipendente {
    protected String matricola;
    protected String cognome;
    protected String nome;
    protected String indirizzo;

    public Dipendente(String matricola, String cognome, String nome, String indirizzo) {
        this.matricola = matricola;
        this.cognome = cognome;
        this.nome = nome;
        this.indirizzo = indirizzo;
    }

    public Dipendente() {

    }

    public String getMatricola() { return matricola; }
    public void setMatricola(String matricola) { this.matricola = matricola; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getIndirizzo() { return indirizzo; }
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }

    public abstract double guadagno();

    @Override
    public String toString() {
        return "[Matr. " + matricola + "] " + cognome + " " + nome + " (Indirizzo: " + indirizzo + ")";
    }
   }

