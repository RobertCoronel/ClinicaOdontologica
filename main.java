import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        // Definir o usuário e senha para login (em um sistema real, você usaria um banco de dados)
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

        // Criar um scanner para capturar a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Lógica de login
        System.out.println("### Sistema de Consulta ###");
        System.out.print("Digite o nome de usuário: ");
        String usuario = scanner.nextLine();

        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        // Verificar se as credenciais estão corretas
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login bem-sucedido!");

            // Exibir o menu de opções
            mostrarMenu(scanner);
        } else {
            System.out.println("Usuário ou senha incorretos!");
        }

        scanner.close();
    }

    // Função para mostrar o menu e tratar as opções
    public static void mostrarMenu(Scanner scanner) {
        boolean continuar = true;

        while (continuar) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Verificar consulta");
            System.out.println("2. Agendar nova consulta");
            System.out.println("3. Finalizar consulta");
            System.out.println("4. Sair");

            System.out.print("Digite sua opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();  // Consumir o '\n' que fica no buffer

            switch (opcao) {
                case 1:
                    verificarConsulta();
                    break;
                case 2:
                    agendarConsulta(scanner);
                    break;
                case 3:
                    finalizarConsulta();
                    break;
                case 4:
                    System.out.println("Saindo... Até logo!");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    // Função para verificar consulta
    public static void verificarConsulta() {
        System.out.println("\nConsulta verificada: Não há consultas agendadas no momento.");
    }

    // Função para agendar nova consulta
    public static void agendarConsulta(Scanner scanner) {
        System.out.print("\nDigite a data da consulta (ex: 10/11/2025): ");
        String dataConsulta = scanner.nextLine();
        System.out.println("Consulta agendada para " + dataConsulta);
    }

    // Função para finalizar consulta
    public static void finalizarConsulta() {
        System.out.println("\nConsulta finalizada com sucesso!");
    }
}
