package com.ti2cc;

import java.util.Scanner;

public class Principal {
	
	public static void main(String[] args) {
			
		Scanner sc = new Scanner(System.in);
		DAO dao = new DAO();
		
		dao.conectar();

		
		int opcao = -1;
		while (opcao != 5) {
			System.out.println("\n==== MENU CRUD ====");
			System.out.println("1) Listar");
			System.out.println("2) Inserir");
			System.out.println("3) Excluir");
			System.out.println("4) Atualizar");
			System.out.println("5) Sair");
			System.out.print("Escolha uma opção: ");
			
			opcao = sc.nextInt();
			sc.nextLine(); 

			switch (opcao) {
				case 1:
					// Listar usuários
					System.out.println("==== Lista de Usuários ====");
					Usuario[] usuarios = dao.getUsuarios();
					if (usuarios != null) {
						for (Usuario u : usuarios) {
							System.out.println(u.toString());
						}
					}
					break;

				case 2:
					// Inserir usuário
					System.out.print("Digite o código: ");
					int cod = sc.nextInt();
					sc.nextLine();
					System.out.print("Digite o nome: ");
					String nome = sc.nextLine();
					System.out.print("Digite o login: ");
					String login = sc.nextLine();
					System.out.print("Digite a senha: ");
					String senha = sc.nextLine();
					System.out.print("Digite o sexo (M/F): ");
					char sexo = sc.nextLine().charAt(0);

					Usuario novoUsuario = new Usuario(cod, nome, login, senha, sexo);
					if (dao.inserirUsuario(novoUsuario)) {
						System.out.println("Inserção com sucesso!");
					}
					break;

				case 3:
					// Excluir usuário
					System.out.print("Digite o código do usuário para excluir: ");
					int codExcluir = sc.nextInt();
					if (dao.excluirUsuario(codExcluir)) {
						System.out.println("Exclusão realizada com sucesso!");
					}
					break;

				case 4:
					// Atualizar usuário
					System.out.print("Digite o código do usuário para atualizar: ");
					int codAtu = sc.nextInt();
					sc.nextLine();
					System.out.print("Novo nome: ");
					String nNome = sc.nextLine();
					System.out.print("Novo login: ");
					String nLogin = sc.nextLine();
					System.out.print("Nova senha: ");
					String nSenha = sc.nextLine();
					System.out.print("Novo sexo (M/F): ");
					char nSexo = sc.nextLine().charAt(0);

					Usuario usuarioAtu = new Usuario(codAtu, nNome, nLogin, nSenha, nSexo);
					if (dao.atualizarUsuario(usuarioAtu)) {
						System.out.println("Atualização realizada com sucesso!");
					}
					break;

				case 5:
					// Sair
					System.out.println("Saindo");
					break;

				default:
					System.out.println("Opção inválida!");
					break;
			}
		}

		dao.close();
		sc.close();
	}
}