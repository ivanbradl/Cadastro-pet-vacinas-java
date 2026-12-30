import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Vacina {
    private final String nome;
    private final LocalDate dataAplicacao;
    private final LocalDate proximaDose;

    public Vacina(String nome, LocalDate dataAplicacao, LocalDate proximaDose) {
        this.nome = nome;
        this.dataAplicacao = dataAplicacao;
        this.proximaDose = proximaDose;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public LocalDate getProximaDose() {
        return proximaDose;
    }

    public long diasParaProximaDose() {
        return ChronoUnit.DAYS.between(LocalDate.now(), proximaDose);
    }

    public boolean estaVencida() {
        return diasParaProximaDose() < 0;
    }

    public boolean venceEmAte(int dias) {
        long diasRestantes = diasParaProximaDose();
        return diasRestantes >= 0 && diasRestantes <= dias;
    }
}
