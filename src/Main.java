import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Scanner TECLADO = new Scanner(System.in);
    private static final List<Pet> PETS = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Cadastro de Pets e Vacinas");

        boolean executando = true;
        while (executando) {
            mostrarMenu();
            int opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1 -> cadastrarPet();
                case 2 -> cadastrarVacina();
                case 3 -> listarPets();
                case 4 -> buscarPet();
                case 5 -> listarVacinasParaAcompanhar();
                case 6 -> carregarExemplos();
                case 0 -> executando = false;
                default -> System.out.println("Opcao invalida. Tente novamente.");
            }
            System.out.println();
        }

        System.out.println("Programa encerrado.");
    }

    private static void mostrarMenu() {
        System.out.println("1 - Cadastrar pet");
        System.out.println("2 - Cadastrar vacina de um pet");
        System.out.println("3 - Listar pets");
        System.out.println("4 - Buscar pet pelo nome");
        System.out.println("5 - Vacinas vencidas ou vencendo em 30 dias");
        System.out.println("6 - Carregar pets de exemplo");
        System.out.println("0 - Sair");
    }

    private static void cadastrarPet() {
        String nome = lerTexto("Nome do pet: ");
        String especie = lerTexto("Especie (cao, gato etc.): ");
        String raca = lerTexto("Raca: ");
        int idade = lerInteiro("Idade em anos: ");
        String tutor = lerTexto("Nome do tutor: ");

        if (idade < 0) {
            System.out.println("A idade nao pode ser negativa.");
            return;
        }

        PETS.add(new Pet(nome, especie, raca, idade, tutor));
        System.out.println("Pet cadastrado com sucesso: " + nome);
    }

    private static void cadastrarVacina() {
        Pet pet = escolherPet();
        if (pet == null) {
            return;
        }

        String nomeVacina = lerTexto("Nome da vacina: ");
        LocalDate aplicacao = lerData("Data de aplicacao (dd/MM/yyyy): ");
        LocalDate proximaDose = lerData("Data da proxima dose (dd/MM/yyyy): ");

        if (aplicacao == null || proximaDose == null) {
            return;
        }
        if (proximaDose.isBefore(aplicacao)) {
            System.out.println("A proxima dose nao pode ser antes da aplicacao.");
            return;
        }

        pet.adicionarVacina(new Vacina(nomeVacina, aplicacao, proximaDose));
        System.out.println("Vacina cadastrada para " + pet.getNome() + ".");
    }

    private static void listarPets() {
        if (PETS.isEmpty()) {
            System.out.println("Nenhum pet cadastrado ainda.");
            return;
        }

        for (int i = 0; i < PETS.size(); i++) {
            System.out.println((i + 1) + " - " + PETS.get(i).resumo());
        }
    }

    private static void buscarPet() {
        String busca = lerTexto("Digite o nome ou parte do nome: ").toLowerCase();
        boolean encontrou = false;

        for (Pet pet : PETS) {
            if (pet.getNome().toLowerCase().contains(busca)) {
                System.out.println(pet.resumo());
                mostrarVacinas(pet);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum pet encontrado com esse nome.");
        }
    }

    private static void listarVacinasParaAcompanhar() {
        boolean encontrou = false;

        for (Pet pet : PETS) {
            for (Vacina vacina : pet.getVacinas()) {
                if (vacina.estaVencida()) {
                    System.out.println("[VENCIDA] " + pet.getNome() + " - " + vacina.getNome()
                            + " - proxima dose era " + vacina.getProximaDose().format(FORMATO_DATA));
                    encontrou = true;
                } else if (vacina.venceEmAte(30)) {
                    System.out.println("[VENCE EM " + vacina.diasParaProximaDose() + " DIA(S)] "
                            + pet.getNome() + " - " + vacina.getNome()
                            + " - proxima dose em " + vacina.getProximaDose().format(FORMATO_DATA));
                    encontrou = true;
                }
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma vacina vencida ou vencendo nos proximos 30 dias.");
        }
    }

    private static void mostrarVacinas(Pet pet) {
        if (pet.getVacinas().isEmpty()) {
            System.out.println("  Sem vacinas cadastradas.");
            return;
        }

        for (Vacina vacina : pet.getVacinas()) {
            System.out.println("  - " + vacina.getNome()
                    + " | aplicada em " + vacina.getDataAplicacao().format(FORMATO_DATA)
                    + " | proxima dose em " + vacina.getProximaDose().format(FORMATO_DATA));
        }
    }

    private static Pet escolherPet() {
        if (PETS.isEmpty()) {
            System.out.println("Cadastre um pet antes de cadastrar vacinas.");
            return null;
        }

        listarPets();
        int numero = lerInteiro("Numero do pet: ");
        if (numero < 1 || numero > PETS.size()) {
            System.out.println("Numero de pet invalido.");
            return null;
        }
        return PETS.get(numero - 1);
    }

    private static void carregarExemplos() {
        Pet thor = new Pet("Thor", "Cao", "Golden Retriever", 3, "Maria");
        thor.adicionarVacina(new Vacina("Antirrabica", LocalDate.now().minusMonths(11), LocalDate.now().plusDays(20)));

        Pet mel = new Pet("Mel", "Gato", "SRD", 2, "Joao");
        mel.adicionarVacina(new Vacina("V4", LocalDate.now().minusYears(1), LocalDate.now().minusDays(5)));

        PETS.add(thor);
        PETS.add(mel);
        System.out.println("Pets de exemplo carregados: Thor e Mel.");
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return TECLADO.nextLine().trim();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        String texto = lerTexto(mensagem);
        try {
            return LocalDate.parse(texto, FORMATO_DATA);
        } catch (DateTimeParseException e) {
            System.out.println("Data invalida. Use o formato dd/MM/yyyy, por exemplo 30/12/2026.");
            return null;
        }
    }
}
