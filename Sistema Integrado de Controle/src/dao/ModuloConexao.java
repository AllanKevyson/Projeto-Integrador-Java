package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ModuloConexao {

    // Método responsável por estabelecer a conexão com o banco
    public static Connection conector() {
        java.sql.Connection conexao = null;
        
        // A linha abaixo "chama" o driver que você adicionou nas bibliotecas
        String driver = "com.mysql.cj.jdbc.Driver"; // ou "com.mysql.jdbc.Driver" para versões antigas
        
        // Armazenando informações do banco (Troque 'sistema_gestao' pelo seu)
        String url = "jdbc:mysql://localhost:3306/sistema_gestao?useTimezone=true&serverTimezone=UTC";
        String user = "root";
        String password = "081520"; // Se tiver senha no seu banco, coloque aqui

        try {
            Class.forName(driver);
            conexao = DriverManager.getConnection(url, user, password);
            return conexao;
            
        } catch (ClassNotFoundException | SQLException e) {
            // A linha abaixo serve para você ver o erro se a conexão falhar
            JOptionPane.showMessageDialog(null, "Erro de conexão: " + e);
            return null;
        }
    }
}