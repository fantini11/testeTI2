package br.com.seuprojeto.main;

import java.util.List;
import java.util.Scanner;

import br.com.seuprojeto.dao.ClienteDAO;
import br.com.seuprojeto.model.Cliente;

public class Principal {

    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU DE GERENCIAMENTO DE CLIENTES ---");
            System.out.println("1. Listar Clientes");
            System.out.println("2. Inserir Novo Cliente");
            System.out.println("3. Atualizar Cliente");
            System.out.println("4. Excluir Cliente");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Por favor, insira um número.");
                continue;
            }

            switch (opcao) {
                case 1: // Listar
                    System.out.println("\n--- LISTA DE CLIENTES ---");
                    List<Cliente> clientes = clienteDAO.listarTodos();
                    if (clientes.isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        for (Cliente cliente : clientes) {
                            System.out.println(cliente);
                        }
                    }
                    break;

                case 2: // Inserir
                    System.out.println("\n--- INSERIR NOVO CLIENTE ---");
                    Cliente novoCliente = new Cliente();
                    System.out.print("Digite o nome: ");
                    novoCliente.setNome(scanner.nextLine());
                    System.out.print("Digite o email: ");
                    novoCliente.setEmail(scanner.nextLine());
                    clienteDAO.inserir(novoCliente);
                    break;

                case 3: // Atualizar
                    System.out.println("\n--- ATUALIZAR CLIENTE ---");
                    System.out.print("Digite o ID do cliente que deseja atualizar: ");
                    try {
                        int idAtualizar = Integer.parseInt(scanner.nextLine());
                        Cliente clienteAtualizar = new Cliente();
                        clienteAtualizar.setId(idAtualizar);
                        System.out.print("Digite o novo nome: ");
                        clienteAtualizar.setNome(scanner.nextLine());
                        System.out.print("Digite o novo email: ");
                        clienteAtualizar.setEmail(scanner.nextLine());
                        clienteDAO.atualizar(clienteAtualizar);
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido.");
                    }
                    break;

                case 4: // Excluir
                    System.out.println("\n--- EXCLUIR CLIENTE ---");
                    System.out.print("Digite o ID do cliente que deseja excluir: ");
                    try {
                        int idExcluir = Integer.parseInt(scanner.nextLine());
                        clienteDAO.excluir(idExcluir);
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido.");
                    }
                    break;
                    
                case 0: // Sair
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        scanner.close();
    }
}