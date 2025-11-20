public class Inscricao {
    private int codInscricao;
    private String nomeCandidato;
    private String tipoProva;
    private String horarioProva;

    public Inscricao() {}

    public Inscricao(int codInscricao, String nomeCandidato, String tipoProva) {
        this.codInscricao = codInscricao;
        this.nomeCandidato = nomeCandidato;
        this.tipoProva = tipoProva;
    }

    public int getCodInscricao() { return codInscricao; }
    public void setCodInscricao(int codInscricao) { this.codInscricao = codInscricao; }

    public String getNomeCandidato() { return nomeCandidato; }
    public void setNomeCandidato(String nomeCandidato) { this.nomeCandidato = nomeCandidato; }

    public String getTipoProva() { return tipoProva; }
    public void setTipoProva(String tipoProva) { this.tipoProva = tipoProva; }

    public String getHorarioProva() { return horarioProva; }
    public void setHorarioProva(String horarioProva) { this.horarioProva = horarioProva; }

    @Override
    public String toString() {
        return "Inscricao{" +
                "codInscricao=" + codInscricao +
                ", nomeCandidato='" + nomeCandidato + '\'' +
                ", tipoProva='" + tipoProva + '\'' +
                ", horarioProva='" + horarioProva + '\'' +
                '}';
    }
}