import java.util.Scanner;
import java.util.ArrayList;

public class AppFilme {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Filme> listaFilmes = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========= MENU DE FILMES =========");
            System.out.println("1. Cadastrar Filme (Manual)");
            System.out.println("2. Adicionar Filme Rápido (Padrão)");
            System.out.println("3. Listar Acervo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.println("\n--- NOVO CADASTRO ---");
                        System.out.print("Título: ");
                        String t = sc.nextLine();
                        System.out.print("Género: ");
                        String g = sc.nextLine();
                        System.out.print("Duração (min): ");
                        int d = Integer.parseInt(sc.nextLine());
                        System.out.print("Ano: ");
                        int a = Integer.parseInt(sc.nextLine());

                        listaFilmes.add(new Filme(t, g, d, a));
                        System.out.println("Filme adicionado com sucesso!");
                        break;

                    case 2:
                        listaFilmes.add(new Filme());
                        System.out.println("Filme com valores padrão adicionado.");
                        break;

                    case 3:
                        if (listaFilmes.isEmpty()) {
                            System.out.println("A lista está vazia.");
                        } else {
                            System.out.println("\n--- LISTAGEM DE FILMES ---");
                            for (Filme f : listaFilmes) {
                                System.out.println(f.toString());
                            }
                        }
                        break;

                    case 0:
                        System.out.println("A encerrar sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: Entrada inválida. Digite apenas números para opções, duração e ano.");
            }
        }
        sc.close();
    }
}