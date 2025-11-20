import java.util.Arrays;
import java.util.List;

public class Sala {
    private int idSala;
    private String numeroSala;
    private int capacidade;
    private String horarioProva;
    private List<String> provasPermitidas;
    private int candidatosAlocados;

    public Sala() {
        this.candidatosAlocados = 0;
    }

    public Sala(int idSala, String numeroSala, int capacidade, String horarioProva, String provasPermitidas) {
        this.idSala = idSala;
        this.numeroSala = numeroSala;
        this.capacidade = capacidade;
        this.horarioProva = horarioProva;
        setProvasPermitidasFromString(provasPermitidas);
        this.candidatosAlocados = 0;
    }

    public int getIdSala() { return idSala; }
    public void setIdSala(int idSala) { this.idSala = idSala; }

    public String getNumeroSala() { return numeroSala; }
    public void setNumeroSala(String numeroSala) { this.numeroSala = numeroSala; }

    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public String getHorarioProva() { return horarioProva; }
    public void setHorarioProva(String horarioProva) { this.horarioProva = horarioProva; }

    public List<String> getProvasPermitidas() { return provasPermitidas; }
    public void setProvasPermitidas(List<String> provasPermitidas) { this.provasPermitidas = provasPermitidas; }

    public int getCandidatosAlocados() { return candidatosAlocados; }
    public void setCandidatosAlocados(int candidatosAlocados) { this.candidatosAlocados = candidatosAlocados; }

    public void setProvasPermitidasFromString(String provasPermitidasStr) {
        if (provasPermitidasStr != null && !provasPermitidasStr.isEmpty()) {
            this.provasPermitidas = Arrays.asList(provasPermitidasStr.split("\\|"));
        }
    }

    public boolean temVaga() {
        return candidatosAlocados < capacidade;
    }

    public boolean aceitaProva(String tipoProva) {
        return provasPermitidas != null && provasPermitidas.contains(tipoProva);
    }

    public void alocarCandidato() {
        if (temVaga()) {
            candidatosAlocados++;
        }
    }

    @Override
    public String toString() {
        return "Sala{" +
                "idSala=" + idSala +
                ", numeroSala='" + numeroSala + '\'' +
                ", capacidade=" + capacidade +
                ", horarioProva='" + horarioProva + '\'' +
                ", provasPermitidas=" + provasPermitidas +
                ", candidatosAlocados=" + candidatosAlocados +
                '}';
    }
}