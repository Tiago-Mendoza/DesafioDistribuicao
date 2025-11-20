public class Intervalo {
    private int codInscricaoInicio;
    private int codInscricaoFim;
    private String horarioProva;

    public Intervalo() {}

    public Intervalo(int codInscricaoInicio, int codInscricaoFim, String horarioProva) {
        this.codInscricaoInicio = codInscricaoInicio;
        this.codInscricaoFim = codInscricaoFim;
        this.horarioProva = horarioProva;
    }

    public int getCodInscricaoInicio() { return codInscricaoInicio; }
    public void setCodInscricaoInicio(int codInscricaoInicio) { this.codInscricaoInicio = codInscricaoInicio; }

    public int getCodInscricaoFim() { return codInscricaoFim; }
    public void setCodInscricaoFim(int codInscricaoFim) { this.codInscricaoFim = codInscricaoFim; }

    public String getHorarioProva() { return horarioProva; }
    public void setHorarioProva(String horarioProva) { this.horarioProva = horarioProva; }

    public boolean pertenceAoIntervalo(int codInscricao) {
        return codInscricao >= codInscricaoInicio && codInscricao <= codInscricaoFim;
    }

    @Override
    public String toString() {
        return "Intervalo{" +
                "codInscricaoInicio=" + codInscricaoInicio +
                ", codInscricaoFim=" + codInscricaoFim +
                ", horarioProva='" + horarioProva + '\'' +
                '}';
    }
}