package br.com.escola.crud;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void inserir(Livro livro) throws SQLException {
        String sql = """
                INSERT INTO livros (titulo, autor, genero, quantidade, preco, data_publicacao)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexao = Bancodados.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencherParametros(comando, livro);
            comando.executeUpdate();
        }
    }

    public List<Livro> listarTodos() throws SQLException {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros ORDER BY id";

        try (Connection conexao = Bancodados.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                livros.add(new Livro(
                        resultado.getInt("id"),
                        resultado.getString("titulo"),
                        resultado.getString("autor"),
                        resultado.getString("genero"),
                        resultado.getInt("quantidade"),
                        resultado.getDouble("preco"),
                        Date.valueOf(resultado.getString("data_publicacao"))
                ));
            }
        }
        return livros;
    }

    public void atualizar(Livro livro) throws SQLException {
        String sql = """
                UPDATE livros
                SET titulo = ?, autor = ?, genero = ?, quantidade = ?, preco = ?, data_publicacao = ?
                WHERE id = ?
                """;

        try (Connection conexao = Bancodados.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencherParametros(comando, livro);
            comando.setInt(7, livro.getId());
            comando.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM livros WHERE id = ?";

        try (Connection conexao = Bancodados.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, id);
            comando.executeUpdate();
        }
    }

    private void preencherParametros(PreparedStatement comando, Livro livro) throws SQLException {
        comando.setString(1, livro.getTitulo());
        comando.setString(2, livro.getAutor());
        comando.setString(3, livro.getGenero());
        comando.setInt(4, livro.getQuantidade());
        comando.setDouble(5, livro.getPreco());
        comando.setString(6, new Date(livro.getDataPublicacao().getTime()).toString());
    }
}
