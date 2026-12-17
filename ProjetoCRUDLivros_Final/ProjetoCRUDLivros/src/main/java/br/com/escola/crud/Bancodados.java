package br.com.escola.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Bancodados {
    private static final String URL = "jdbc:sqlite:biblioteca.db";

    private Bancodados() {
    }

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void criarTabela() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS livros (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    titulo TEXT NOT NULL,
                    autor TEXT NOT NULL,
                    genero TEXT NOT NULL,
                    quantidade INTEGER NOT NULL CHECK (quantidade >= 0),
                    preco REAL NOT NULL CHECK (preco >= 0),
                    data_publicacao TEXT NOT NULL
                )
                """;

        try (Connection conexao = conectar();
             Statement comando = conexao.createStatement()) {
            comando.execute(sql);
        }
    }
}
