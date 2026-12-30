import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pet {
    private final String nome;
    private final String especie;
    private final String raca;
    private final int idadeAnos;
    private final String tutor;
    private final List<Vacina> vacinas = new ArrayList<>();

    public Pet(String nome, String especie, String raca, int idadeAnos, String tutor) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idadeAnos = idadeAnos;
        this.tutor = tutor;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdadeAnos() {
        return idadeAnos;
    }

    public String getTutor() {
        return tutor;
    }

    public List<Vacina> getVacinas() {
        return Collections.unmodifiableList(vacinas);
    }

    public void adicionarVacina(Vacina vacina) {
        vacinas.add(vacina);
    }

    public String resumo() {
        return nome + " (" + especie + ", " + raca + ", " + idadeAnos
                + " ano(s)) - tutor: " + tutor + " - vacinas: " + vacinas.size();
    }
}
