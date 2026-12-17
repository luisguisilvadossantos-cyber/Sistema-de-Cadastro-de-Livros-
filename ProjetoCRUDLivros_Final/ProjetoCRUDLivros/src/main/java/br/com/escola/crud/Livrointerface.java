package br.com.escola.crud;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class Livrointerface extends JFrame {
    private final LivroDAO dao = new LivroDAO();

    private final JTextField campoId = new JTextField(10);
    private final JTextField campoTitulo = new JTextField(24);
    private final JTextField campoAutor = new JTextField(24);
    private final JTextField campoGenero = new JTextField(18);
    private final JTextField campoQuantidade = new JTextField(10);
    private final JTextField campoPreco = new JTextField(10);
    private final JTextField campoData = new JTextField(12);

    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Título", "Autor", "Gênero", "Quantidade", "Preço", "Data de publicação"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabela = new JTable(modelo);
    private final JTabbedPane abas = new JTabbedPane();
    private Integer idEmEdicao = null;

    public Livrointerface() {
        setTitle("Sistema de Cadastro de Livros");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 650);
        setMinimumSize(new Dimension(850, 520));
        setLocationRelativeTo(null);

        montarTela();
        try {
            Bancodados.criarTabela();
            carregarTabela();
        } catch (SQLException erro) {
            mostrarErro("Não foi possível iniciar o banco de dados: " + erro.getMessage());
        }
    }

    private void montarTela() {
        JPanel cadastro = new JPanel(new BorderLayout(12, 12));
        cadastro.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel titulo = new JLabel("CADASTRO DE LIVROS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        cadastro.add(titulo, BorderLayout.NORTH);
        cadastro.add(criarFormulario(), BorderLayout.CENTER);

        JPanel consulta = new JPanel(new BorderLayout(10, 10));
        consulta.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel tituloConsulta = new JLabel("CONSULTA / LISTAGEM DE LIVROS", SwingConstants.CENTER);
        tituloConsulta.setFont(new Font("Arial", Font.BOLD, 22));
        consulta.add(tituloConsulta, BorderLayout.NORTH);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(true);
        tabela.setFillsViewportHeight(true);
        consulta.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton editar = new JButton("Editar");
        JButton excluir = new JButton("Excluir");
        JButton atualizarLista = new JButton("Atualizar lista");
        editar.addActionListener(e -> prepararEdicao());
        excluir.addActionListener(e -> excluirSelecionado());
        atualizarLista.addActionListener(e -> carregarTabela());
        acoes.add(editar);
        acoes.add(excluir);
        acoes.add(atualizarLista);
        consulta.add(acoes, BorderLayout.SOUTH);

        abas.addTab("Cadastro", cadastro);
        abas.addTab("Consulta / Listagem", consulta);
        add(abas);
    }

    private JPanel criarFormulario() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createTitledBorder("Informe os dados do livro"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        adicionarCampo(painel, c, 0, 0, "ID:", campoId);
        adicionarCampo(painel, c, 0, 1, "Título:", campoTitulo);
        adicionarCampo(painel, c, 0, 2, "Autor(a):", campoAutor);
        adicionarCampo(painel, c, 0, 3, "Gênero:", campoGenero);
        adicionarCampo(painel, c, 0, 4, "Quantidade (inteiro):", campoQuantidade);
        adicionarCampo(painel, c, 0, 5, "Preço (ex.: 29,90):", campoPreco);
        adicionarCampo(painel, c, 0, 6, "Data de publicação (DD-MM-AAAA):", campoData);

        campoId.setEditable(false);
        campoId.setText("Gerado automaticamente");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton salvar = new JButton("Cadastrar livro");
        JButton atualizar = new JButton("Salvar alterações");
        JButton limpar = new JButton("Limpar formulário");
        JButton irConsulta = new JButton("Ver livros cadastrados");
        salvar.addActionListener(e -> cadastrar());
        atualizar.addActionListener(e -> atualizar());
        limpar.addActionListener(e -> limparFormulario());
        irConsulta.addActionListener(e -> {
            carregarTabela();
            abas.setSelectedIndex(1);
        });
        botoes.add(salvar);
        botoes.add(atualizar);
        botoes.add(limpar);
        botoes.add(irConsulta);

        c.gridx = 0;
        c.gridy = 7;
        c.gridwidth = 2;
        painel.add(botoes, c);
        return painel;
    }

    private void adicionarCampo(JPanel painel, GridBagConstraints c, int coluna, int linha,
                                String rotulo, JTextField campo) {
        c.gridx = coluna;
        c.gridy = linha;
        c.gridwidth = 1;
        c.weightx = 0;
        painel.add(new JLabel(rotulo), c);
        c.gridx = coluna + 1;
        c.weightx = 1;
        painel.add(campo, c);
    }

    private Livro lerFormulario() {
        String titulo = campoTitulo.getText().trim();
        String autor = campoAutor.getText().trim();
        String genero = campoGenero.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty() || genero.isEmpty()
                || campoQuantidade.getText().trim().isEmpty()
                || campoPreco.getText().trim().isEmpty()
                || campoData.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }

        int quantidade;
        try {
            quantidade = Integer.parseInt(campoQuantidade.getText().trim());
            if (quantidade < 0) {
                throw new IllegalArgumentException("A quantidade não pode ser negativa.");
            }
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Quantidade deve ser um número inteiro.");
        }

        double preco;
        try {
            preco = Double.parseDouble(campoPreco.getText().trim().replace(",","."));
            if (!Double.isFinite(preco) || preco < 0) {
                throw new IllegalArgumentException("Digite um preço válido.");
            }
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Preço inválido. Exemplo: 29,90.");
        }

        LocalDate data;
        try {
            data = LocalDate.parse(campoData.getText().trim(), java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        } catch (DateTimeParseException erro) {
            throw new IllegalArgumentException("Data inválida. Use DD-MM-AAAA.");
        }

        return new Livro(0, titulo, autor, genero, quantidade, preco,
                java.sql.Date.valueOf(data));
    }

    private void cadastrar() {
        if (idEmEdicao != null) {
            mostrarErro("Você está editando um livro. Salve as alterações ou limpe o formulário antes de cadastrar outro.");
            return;
        }
        try {
            dao.inserir(lerFormulario());
            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
            limparFormulario();
            carregarTabela();
        } catch (IllegalArgumentException erro) {
            mostrarErro(erro.getMessage());
        } catch (SQLException erro) {
            mostrarErro("Erro ao cadastrar: " + erro.getMessage());
        }
    }

    private void atualizar() {
        if (idEmEdicao == null) {
            mostrarErro("Primeiro selecione um livro na consulta e clique em Editar.");
            return;
        }
        try {
            Livro dados = lerFormulario();
            Livro livro = new Livro(idEmEdicao, dados.getTitulo(), dados.getAutor(), dados.getGenero(),
                    dados.getQuantidade(), dados.getPreco(), dados.getDataPublicacao());
            dao.atualizar(livro);
            JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
            limparFormulario();
            carregarTabela();
            abas.setSelectedIndex(1);
        } catch (IllegalArgumentException erro) {
            mostrarErro(erro.getMessage());
        } catch (SQLException erro) {
            mostrarErro("Erro ao atualizar: " + erro.getMessage());
        }
    }

    private void prepararEdicao() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            mostrarErro("Selecione na tabela o livro que deseja editar.");
            return;
        }
        int linhaModelo = tabela.convertRowIndexToModel(linha);
        idEmEdicao = (Integer) modelo.getValueAt(linhaModelo, 0);
        campoId.setText(String.valueOf(idEmEdicao));
        campoTitulo.setText(String.valueOf(modelo.getValueAt(linhaModelo, 1)));
        campoAutor.setText(String.valueOf(modelo.getValueAt(linhaModelo, 2)));
        campoGenero.setText(String.valueOf(modelo.getValueAt(linhaModelo, 3)));
        campoQuantidade.setText(String.valueOf(modelo.getValueAt(linhaModelo, 4)));
        campoPreco.setText(String.valueOf(modelo.getValueAt(linhaModelo, 5)).replace(",", "."));
        campoData.setText(String.valueOf(modelo.getValueAt(linhaModelo, 6)));
        abas.setSelectedIndex(0);
    }

    private void excluirSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            mostrarErro("Selecione na tabela o livro que deseja excluir.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
                "Tem certeza de que deseja excluir o livro selecionado?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            try {
                int linhaModelo = tabela.convertRowIndexToModel(linha);
                int id = (Integer) modelo.getValueAt(linhaModelo, 0);
                dao.excluir(id);
                JOptionPane.showMessageDialog(this, "Livro excluído com sucesso!");
                if (idEmEdicao != null && idEmEdicao == id) limparFormulario();
                carregarTabela();
            } catch (SQLException erro) {
                mostrarErro("Erro ao excluir: " + erro.getMessage());
            }
        }
    }

    private void carregarTabela() {
        try {
            modelo.setRowCount(0);
            List<Livro> livros = dao.listarTodos();
            for (Livro livro : livros) {
                modelo.addRow(new Object[]{
                        livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getGenero(),
                        livro.getQuantidade(), String.format(java.util.Locale.forLanguageTag("pt-BR"), "%.2f", livro.getPreco()),
                        livro.getDataPublicacao().toString()
                });
            }
        } catch (SQLException erro) {
            mostrarErro("Erro ao consultar os livros: " + erro.getMessage());
        }
    }

    private void limparFormulario() {
        idEmEdicao = null;
        campoId.setText("Gerado automaticamente");
        campoTitulo.setText("");
        campoAutor.setText("");
        campoGenero.setText("");
        campoQuantidade.setText("");
        campoPreco.setText("");
        campoData.setText("");
        tabela.clearSelection();
    }


    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    
    }
}