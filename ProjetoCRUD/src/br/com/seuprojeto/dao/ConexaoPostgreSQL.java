package br.com.seuprojeto.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoPostgreSQL {

    // --- ATENÇÃO: Substitua pelas suas credenciais ---
    private static final String URL = "jdbc:postgresql://localhost:5432/exercicio2";
    private static final String USUARIO = "postgres"; // ou seu usuário
    private static final String SENHA = "postgres";
    // --------------------------------------------------

    private static Connection conexao = null;

    // Método para obter a conexão
    public static Connection getConexao() {
        if (conexao == null) {
            try {
                // Carrega o driver do PostgreSQL
                Class.forName("org.postgresql.Driver");

                // Estabelece a conexão
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
                System.out.println("Conexão com o banco de dados estabelecida com sucesso!");

            } catch (ClassNotFoundException e) {
                System.err.println("Driver do PostgreSQL não encontrado.");
                e.printStackTrace();
            } catch (SQLException e) {
                System.err.println("Erro ao conectar ao banco de dados.");
                e.printStackTrace();
            }
        }
        return conexao;
    }

    // Método para fechar a conexão
    public static void fecharConexao() {
        if (conexao != null) {
            try {
                conexao.close();
                conexao = null; // Garante que na próxima chamada, uma nova conexão seja criada
                System.out.println("Conexão com o banco de dados fechada.");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão.");
                e.printStackTrace();
            }
        }
    }
}