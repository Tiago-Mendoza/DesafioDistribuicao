public class Alocacao {
    private String horarioProva;
    private String numeroSala;
    private int codInscricao;
    private String nomeCandidato;
    private String tipoProva;

    public Alocacao() {}

    public Alocacao(String horarioProva, String numeroSala, int codInscricao, String nomeCandidato, String tipoProva) {
        this.horarioProva = horarioProva;
        this.numeroSala = numeroSala;
        this.codInscricao = codInscricao;
        this.nomeCandidato = nomeCandidato;
        this.tipoProva = tipoProva;
    }

    public String getHorarioProva() { return horarioProva; }
    public void setHorarioProva(String horarioProva) { this.horarioProva = horarioProva; }

    public String getNumeroSala() { return numeroSala; }
    public void setNumeroSala(String numeroSala) { this.numeroSala = numeroSala; }

    public int getCodInscricao() { return codInscricao; }
    public void setCodInscricao(int codInscricao) { this.codInscricao = codInscricao; }

    public String getNomeCandidato() { return nomeCandidato; }
    public void setNomeCandidato(String nomeCandidato) { this.nomeCandidato = nomeCandidato; }

    public String getTipoProva() { return tipoProva; }
    public void setTipoProva(String tipoProva) { this.tipoProva = tipoProva; }

    @Override
    public String toString() {
        return horarioProva + ", " + numeroSala + ", " + codInscricao + ", " + nomeCandidato + ", " + tipoProva;
    }
}