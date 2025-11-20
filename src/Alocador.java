import java.io.*;
import java.util.*;

public class Alocador {
    private List<Inscricao> inscricoes;
    private List<Sala> salas;
    private List<Intervalo> intervalos;
    private List<Alocacao> alocacoes;

    public Alocador() {
        this.inscricoes = new ArrayList<>();
        this.salas = new ArrayList<>();
        this.intervalos = new ArrayList<>();
        this.alocacoes = new ArrayList<>();
    }

    public void lerCSVs(String arquivoInscricoes, String arquivoSalas, String arquivoIntervalos) {
        lerInscricoesCSV(arquivoInscricoes);
        lerSalasCSV(arquivoSalas);
        lerIntervalosCSV(arquivoIntervalos);
    }

    private void lerInscricoesCSV(String arquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;
            
            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue; 
                }
                
                String[] dados = linha.split(",");
                if (dados.length >= 3) {
                    int codInscricao = Integer.parseInt(dados[0].trim());
                    String nome = dados[1].trim();
                    String tipoProva = dados[2].trim();
                    
                    inscricoes.add(new Inscricao(codInscricao, nome, tipoProva));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo de inscrições: " + e.getMessage());
        }
    }

    private void lerSalasCSV(String arquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;
            
            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue; 
                }
                
                String[] dados = linha.split(",");
                if (dados.length >= 5) {
                    int idSala = Integer.parseInt(dados[0].trim());
                    String numeroSala = dados[1].trim();
                    int capacidade = Integer.parseInt(dados[2].trim());
                    String horarioProva = dados[3].trim();
                    String provasPermitidas = dados[4].trim();
                    
                    salas.add(new Sala(idSala, numeroSala, capacidade, horarioProva, provasPermitidas));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo de salas: " + e.getMessage());
        }
    }

    private void lerIntervalosCSV(String arquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;
            
            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue; 
                }
                
                String[] dados = linha.split(",");
                if (dados.length >= 3) {
                    int codInicio = Integer.parseInt(dados[0].trim());
                    int codFim = Integer.parseInt(dados[1].trim());
                    String horarioProva = dados[2].trim();
                    
                    intervalos.add(new Intervalo(codInicio, codFim, horarioProva));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo de intervalos: " + e.getMessage());
        }
    }

    public void distribuir() {
        for (Inscricao inscricao : inscricoes) {
            for (Intervalo intervalo : intervalos) {
                if (intervalo.pertenceAoIntervalo(inscricao.getCodInscricao())) {
                    inscricao.setHorarioProva(intervalo.getHorarioProva());
                    break;
                }
            }
        }

        inscricoes.sort(Comparator.comparing(Inscricao::getTipoProva));

        for (Inscricao inscricao : inscricoes) {
            boolean alocado = false;
            
            for (Sala sala : salas) {
                if (sala.getHorarioProva().equals(inscricao.getHorarioProva()) &&
                    sala.aceitaProva(inscricao.getTipoProva()) &&
                    sala.temVaga()) {
                    
                    boolean mesmaProvaNaSala = alocacoes.stream()
                        .anyMatch(a -> a.getNumeroSala().equals(sala.getNumeroSala()) && 
                                      a.getTipoProva().equals(inscricao.getTipoProva()));
                    
                    if (mesmaProvaNaSala || !existeSalaComMesmaProva(inscricao, sala)) {
                        alocacoes.add(new Alocacao(
                            inscricao.getHorarioProva(),
                            sala.getNumeroSala(),
                            inscricao.getCodInscricao(),
                            inscricao.getNomeCandidato(),
                            inscricao.getTipoProva()
                        ));
                        sala.alocarCandidato();
                        alocado = true;
                        break;
                    }
                }
            }
            
            if (!alocado) {
                for (Sala sala : salas) {
                    if (sala.getHorarioProva().equals(inscricao.getHorarioProva()) &&
                        sala.aceitaProva(inscricao.getTipoProva()) &&
                        sala.temVaga()) {
                        
                        alocacoes.add(new Alocacao(
                            inscricao.getHorarioProva(),
                            sala.getNumeroSala(),
                            inscricao.getCodInscricao(),
                            inscricao.getNomeCandidato(),
                            inscricao.getTipoProva()
                        ));
                        sala.alocarCandidato();
                        alocado = true;
                        break;
                    }
                }
            }
            
            if (!alocado) {
                System.err.println("Não foi possível alocar o candidato: " + inscricao.getNomeCandidato());
            }
        }
    }

    private boolean existeSalaComMesmaProva(Inscricao inscricao, Sala salaAtual) {
        for (Sala sala : salas) {
            if (!sala.getNumeroSala().equals(salaAtual.getNumeroSala()) &&
                sala.getHorarioProva().equals(inscricao.getHorarioProva()) &&
                sala.aceitaProva(inscricao.getTipoProva()) &&
                sala.temVaga()) {
                
                boolean mesmaProvaNaSala = alocacoes.stream()
                    .anyMatch(a -> a.getNumeroSala().equals(sala.getNumeroSala()) && 
                                  a.getTipoProva().equals(inscricao.getTipoProva()));
                
                if (mesmaProvaNaSala) {
                    return true;
                }
            }
        }
        return false;
    }

    public void gerarCSV(String arquivoSaida) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(arquivoSaida))) {
            pw.println("horario_prova, numero_sala, cod_inscricao, nome_candidato, tipo_prova");
            
            for (Alocacao alocacao : alocacoes) {
                pw.println(alocacao.toString());
            }
            
            System.out.println("Arquivo gerado com sucesso: " + arquivoSaida);
        } catch (IOException e) {
            System.err.println("Erro ao gerar arquivo CSV: " + e.getMessage());
        }
    }

    public void mostrarEstatisticas() {
        System.out.println("=== ESTATÍSTICAS ===");
        System.out.println("Total de inscrições: " + inscricoes.size());
        System.out.println("Total de salas: " + salas.size());
        System.out.println("Total de alocações: " + alocacoes.size());
        
        for (Sala sala : salas) {
            System.out.println("Sala " + sala.getNumeroSala() + " (" + sala.getHorarioProva() + 
                             "): " + sala.getCandidatosAlocados() + "/" + sala.getCapacidade());
        }
    }

    public static void main(String[] args) {
        Alocador alocador = new Alocador();
        
        alocador.lerCSVs("Inscricoes.csv", "Salas.csv", "Intervalos.csv");
        
        alocador.distribuir();
        
        alocador.gerarCSV("Distribuicao.csv");
        
        alocador.mostrarEstatisticas();
    }
}