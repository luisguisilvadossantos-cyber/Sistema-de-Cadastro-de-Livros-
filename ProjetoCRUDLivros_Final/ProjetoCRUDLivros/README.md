# Projeto prático – CRUD de Livros (Java + SQLite)

Aplicação desktop em Java Swing para cadastrar, listar, editar e excluir livros em um banco SQLite.

## Requisitos
- JDK 17 ou superior
- Visual Studio Code
- Extensões do VS Code: **Extension Pack for Java** e, opcionalmente, **Maven for Java**
- Internet na primeira execução para o Maven baixar o driver SQLite

## Como abrir e executar no VS Code
1. Extraia o arquivo ZIP.
2. No VS Code, clique em **File > Open Folder** e escolha a pasta `ProjetoCRUDLivros`.
3. Aguarde o Maven reconhecer e baixar as dependências.
4. Abra `src/main/java/br/com/escola/crud/Main.java`.
5. Clique em **Run** acima do método `main`, ou abra o terminal na pasta do projeto e execute:
   ```bash
   mvn clean compile exec:java
   ```
6. O banco `biblioteca.db` será criado automaticamente na pasta principal do projeto na primeira execução.

## Entidade escolhida: Livro
A entidade possui 7 campos:
| Campo | Tipo Java | Função |
|---|---|---|
| id | int | Chave primária, gerada automaticamente |
| titulo | String | Título do livro |
| autor | String | Autor |
| genero | String | Gênero literário |
| quantidade | int | Quantidade disponível |
| preco | double | Preço |
| dataPublicacao | Date | Data de publicação |

A data deve ser digitada no formato `AAAA-MM-DD`, por exemplo `2024-05-17`.

## Telas do sistema
A interface possui duas abas distintas: **Cadastro** e **Consulta / Listagem**. Na listagem, selecione um livro e use **Editar selecionado**; os dados são carregados na aba de cadastro, onde o ID permanece bloqueado. A exclusão também é realizada pela listagem, com confirmação.

## O que o sistema implementa
- **Cadastrar:** grava um novo livro.
- **Consultar/listar:** exibe os livros na tabela.
- **Editar:** selecione uma linha; os dados aparecem no formulário. O ID fica bloqueado durante a edição.
- **Excluir:** selecione uma linha e confirme a exclusão.
- Validação de campos obrigatórios, números e data.
- Mensagens de sucesso e erro.
- Banco SQLite e comandos SQL parametrizados (`PreparedStatement`).

## Organização do código
- `Main.java`: inicia a aplicação.
- `Database.java`: abre a conexão e cria a tabela.
- `Livro.java`: representa a entidade e seus atributos.
- `LivroDAO.java`: contém as operações de acesso ao banco (CRUD).
- `LivroFrame.java`: interface gráfica e validações.

## Antes de apresentar
1. Testem as quatro operações.
2. Fechem e abram o programa para confirmar que os dados continuam salvos.
3. Cada integrante deve conseguir explicar a entidade, a chave primária, a conexão, o DAO, os `PreparedStatement`, a validação e os eventos dos botões.
4. Confirmem com o professor se a entidade **Livro** ainda está disponível para a equipe, pois o documento informa que entidades repetidas podem ser recusadas.

Este projeto é uma base funcional de estudo. A equipe deve executar, testar e compreender o código antes de entregar.

Consulte também `ROTEIRO_APRESENTACAO.md` para o roteiro de demonstração, perguntas de estudo e checklist final.
