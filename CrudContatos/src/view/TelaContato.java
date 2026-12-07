/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

// ---------- IMPORTS ----------
// Cada import "traz" uma classe de outro pacote para podermos usar nesse projeto;
import java.awt.Color;                       // para criar cores
import java.awt.Font;                        // para definir fonte (tipo, estilo, tamanho)
import java.awt.event.MouseAdapter;          // "ouvinte" de mouse (já vem com os métodos vazios)
import java.awt.event.MouseEvent;            // o evento gerado quando clicamos com o mouse
import javax.swing.JButton;                  // botão
import javax.swing.JFrame;                   // a janela
import javax.swing.JLabel;                   // texto fixo na tela
import javax.swing.JOptionPane;              // caixinhas de aviso e de confirmação
import javax.swing.JScrollPane;              // painel com barra de rolagem
import javax.swing.JTable;                   // tabela
import javax.swing.JTextField;               // campo onde o usuário digita
import javax.swing.SwingConstants;           // constantes, ex.: CENTER (centralizar)
import javax.swing.table.DefaultTableModel;  // guarda as linhas da tabela
import model.ContatoModel;                   // nossa classe que conversa com o banco

// JFrame é a janela do Swing. Com "extends JFrame", a nossa classe "é uma" janela
// e herda tudo que uma janela tem (setTitle, setSize, add, setVisible...).
public class TelaContato extends JFrame {

    // =====================================================================
    // 1) ATRIBUTOS (os componentes da tela)
    // Aqui só CRIAMOS os objetos. Eles ainda não aparecem na janela:
    // quem posiciona e adiciona cada um é o método montarTela().
    // =====================================================================

    // objeto da model: é ele quem conversa com o banco de dados
    ContatoModel contatoModel = new ContatoModel();

    // cores do SENAC, no formato RGB (vermelho, verde, azul), de 0 a 255
    Color azul = new Color(0, 76, 148);       // #004C94
    Color laranja = new Color(247, 148, 29);  // #F7941D

    // rótulos (textos fixos na tela)
    // O título recebe CENTER para o texto ficar centralizado dentro do label
    JLabel lblTitulo = new JLabel("Agenda de Contatos", SwingConstants.CENTER);
    JLabel lblId = new JLabel("ID:");
    JLabel lblNome = new JLabel("Nome:");
    JLabel lblEmail = new JLabel("E-mail:");
    JLabel lblTelefone = new JLabel("Telefone:");

    // campos de texto (onde o usuário digita)
    JTextField txtId = new JTextField();
    JTextField txtNome = new JTextField();
    JTextField txtEmail = new JTextField();
    JTextField txtTelefone = new JTextField();

    // os 4 botões
    JButton btnCadastrar = new JButton("Cadastrar");
    JButton btnAlterar = new JButton("Alterar");
    JButton btnExcluir = new JButton("Excluir");
    JButton btnLimpar = new JButton("Limpar");

    // tabelaModelo guarda as linhas; a JTable apenas as desenha na tela.
    // O array com os nomes são os títulos das colunas; o 0 significa "começa sem nenhuma linha".
    DefaultTableModel tabelaModelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "E-mail", "Telefone"}, 0);
    JTable tabela = new JTable(tabelaModelo);
    JScrollPane rolagem = new JScrollPane(tabela); // barra de rolagem (a tabela fica DENTRO dela)

    // =====================================================================
    // 2) MÉTODO QUE MONTA A TELA (usamos ele no lugar do construtor)
    // Um método comum não roda sozinho: o main() precisa chamar montarTela().
    // =====================================================================
    public void montarTela() {

        // ---------- CONFIGURAÇÕES DA JANELA ----------
        setTitle("CRUD Básico - Agenda de Contatos");     // texto da barra de título
        setSize(650, 540);                                // largura, altura (em pixels)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // fechar a janela = encerrar o programa
        setLocationRelativeTo(null);                      // centraliza na tela
        setResizable(false);                              // tamanho fixo (o usuário não redimensiona)
        getContentPane().setBackground(Color.WHITE);      // fundo branco

        // ---------- ABSOLUTE LAYOUT ----------
        // Com setLayout(null) NÃO existe posicionamento automático: nós mesmos dizemos
        // onde cada componente fica. Para isso, TODO componente recebe quatro números:
        //
        //     setBounds(x, y, largura, altura)
        //
        //   x       = distância da borda ESQUERDA da janela até o componente
        //   y       = distância do TOPO da janela até o componente
        //   largura = tamanho na horizontal
        //   altura  = tamanho na vertical
        //
        // O ponto (0, 0) fica no canto SUPERIOR ESQUERDO da janela.
        // O x cresce para a DIREITA e o y cresce para BAIXO.
        //
        // Exemplo: setBounds(100, 50, 130, 44)
        //   -> o componente começa a 100 px da esquerda e a 50 px do topo,
        //      e mede 130 px de largura por 44 px de altura.
        //
        // PADRÃO DO PROJETO: margem de 20 px nas laterais e 10 px entre os componentes.
        // Por isso, a conta para achar a posição do próximo componente é:
        //   próximo y (para baixo)     = y + altura + 10
        //   próximo x (para a direita) = x + largura + 10
        getContentPane().setLayout(null);

        // ---------- CABEÇALHO AZUL ----------
        lblTitulo.setBounds(0, 0, 650, 50);               // encostado no topo, ocupa toda a largura
        lblTitulo.setOpaque(true);                        // sem isso o label é transparente e o fundo não é pintado
        lblTitulo.setBackground(azul);
        lblTitulo.setForeground(Color.WHITE);             // cor do texto
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblTitulo);                                   // sem o add(), o componente existe mas não aparece

        // ---------- LINHA 1: ID (somente leitura) ----------
        // y = 60  ->  50 (fim do cabeçalho) + 10 de espaço
        lblId.setBounds(20, 60, 80, 25);                  // x, y, largura, altura (x = 20: margem lateral)
        txtId.setBounds(110, 60, 80, 25);                 // x = 110  ->  20 + 80 (largura do rótulo) + 10
        txtId.setEditable(false);                         // o banco gera o ID, o usuário não digita
        add(lblId);
        add(txtId);

        // ---------- LINHA 2: Nome ----------
        // y = 95  ->  60 + 25 (altura da linha anterior) + 10
        lblNome.setBounds(20, 95, 80, 25);
        txtNome.setBounds(110, 95, 500, 25);
        add(lblNome);
        add(txtNome);

        // ---------- LINHA 3: E-mail ----------
        // y = 130  ->  95 + 25 + 10
        lblEmail.setBounds(20, 130, 80, 25);
        txtEmail.setBounds(110, 130, 500, 25);
        add(lblEmail);
        add(txtEmail);

        // ---------- LINHA 4: Telefone ----------
        // y = 165  ->  130 + 25 + 10
        lblTelefone.setBounds(20, 165, 80, 25);
        txtTelefone.setBounds(110, 165, 250, 25);
        add(lblTelefone);
        add(txtTelefone);

        // ATENÇÃO!
        // Sem o add(...) o componente não aparece.
        // Sem o setBounds ele aparece com tamanho zero, ou seja, invisível.
        // Se algo sumiu, confira estas duas coisas primeiro.

        // ---------- BOTÕES (lado a lado, 10 px de espaço) ----------
        // y = 200  ->  165 + 25 (altura da última linha) + 10
        // x: 20, depois 20 + 140 + 10 = 170, depois 320, depois 470
        btnCadastrar.setBounds(20, 200, 140, 35);
        btnAlterar.setBounds(170, 200, 140, 35);
        btnExcluir.setBounds(320, 200, 140, 35);
        btnLimpar.setBounds(470, 200, 140, 35);
        // pinta cada botão (método criado mais abaixo, no item 4)
        pintarBotao(btnCadastrar, azul, Color.WHITE);
        pintarBotao(btnAlterar, azul, Color.WHITE);
        pintarBotao(btnExcluir, laranja, Color.BLACK);
        pintarBotao(btnLimpar, azul, Color.WHITE);
        add(btnCadastrar);
        add(btnAlterar);
        add(btnExcluir);
        add(btnLimpar);

        // ---------- TABELA (dentro da barra de rolagem) ----------
        // y = 245  ->  200 + 35 (altura dos botões) + 10
        rolagem.setBounds(20, 245, 590, 230);
        tabela.setDefaultEditor(Object.class, null);      // não edita direto na célula
        tabela.setRowHeight(24);                          // altura de cada linha da tabela
        tabela.setSelectionBackground(laranja);           // linha clicada: laranja
        tabela.setSelectionForeground(Color.BLACK);       // texto da linha clicada: preto
        tabela.getTableHeader().setBackground(azul);      // cabeçalho da tabela azul
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(40); // coluna ID mais estreita
        add(rolagem);                                     // adiciona a rolagem (ela já contém a tabela)

        // ---------- LIGANDO OS BOTÕES AOS MÉTODOS ----------
        // "e -> cadastrar()" significa: quando clicar, execute cadastrar()
        // (o "e" é o evento do clique; aqui não precisamos dele, só chamamos o método)
        btnCadastrar.addActionListener(e -> cadastrar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limpar());

        // ---------- CLIQUE NA TABELA ----------
        // O MouseListener é o "ouvinte" da tabela: toda vez que alguém clica nela,
        // o Swing chama o método mouseClicked, e dentro dele chamamos o nosso selecionarLinha().
        tabela.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evento) {
                selecionarLinha(); // copia a linha clicada para os campos
            }
        });

        // ao abrir a janela, já mostra o que existe no banco
        carregarTabela();
    }

    // =====================================================================
    // 3) MÉTODOS DO CRUD (ficam FORA do montarTela(), mas DENTRO da classe)
    // Cada botão chama um destes métodos e todos seguem o mesmo caminho:
    //   1 - Validar: os campos necessários estão preenchidos?
    //   2 - Chamar a model: enviar os valores dos campos direto para o método.
    //   3 - Atualizar a tela: recarregar a tabela e limpar os campos.
    // =====================================================================

    // READ: pede para a model preencher a tabela
    public void carregarTabela() {
        contatoModel.listar(tabelaModelo);
    }

    // CREATE: botão Cadastrar
    public void cadastrar() {
        // 1) validação: o nome é obrigatório
        if (txtNome.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o nome do contato!");
            return; // sai do método sem cadastrar
        }

        // 2) envia os valores dos campos DIRETO para o método da model
        //    (getText() devolve o que foi digitado; não precisamos criar um objeto Contato)
        contatoModel.inserir(txtNome.getText(), txtEmail.getText(),
                txtTelefone.getText());

        // 3) atualiza a tela
        carregarTabela(); // atualiza a tabela
        limpar();         // esvazia os campos
    }

    // UPDATE: botão Alterar
    public void alterar() {
        // 1) sem ID não sabemos qual contato alterar
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Clique em um contato da tabela primeiro!");
            return;
        }

        // 2) converte o texto do campo ID para número inteiro e chama a model
        int id = Integer.parseInt(txtId.getText());
        contatoModel.atualizar(id, txtNome.getText(), txtEmail.getText(),
                txtTelefone.getText());

        // 3) atualiza a tela
        carregarTabela();
        limpar();
    }

    // DELETE: botão Excluir
    public void excluir() {
        // 1) sem ID não sabemos qual contato excluir
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Clique em um contato da tabela primeiro!");
            return;
        }

        // pergunta antes de apagar (Sim / Não)
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja excluir este contato?", "Confirmação",
                JOptionPane.YES_NO_OPTION);

        // só exclui se o usuário clicou em "Sim"
        if (resposta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            contatoModel.excluir(id);   // 2) chama a model
            carregarTabela();           // 3) atualiza a tela
            limpar();
        }
    }

    // botão Limpar: esvazia os campos e tira a seleção da tabela
    public void limpar() {
        txtId.setText("");           // setText("") deixa o campo vazio
        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        tabela.clearSelection();     // tira o destaque laranja da linha
        txtNome.requestFocus();      // cursor volta para o campo Nome
    }

    // chamado quando o usuário clica em uma linha da tabela:
    // descobre qual linha foi e copia o valor de cada coluna para o campo correspondente.
    // Isso permite alterar ou excluir aquele contato.
    public void selecionarLinha() {
        // descobre a linha clicada (começa em 0; -1 = nenhuma selecionada)
        int linha = tabela.getSelectedRow();

        // só continua se existir uma linha selecionada
        if (linha >= 0) {
            // getValueAt(linha, coluna): 0=ID, 1=Nome, 2=E-mail, 3=Telefone
            txtId.setText(tabela.getValueAt(linha, 0).toString());
            txtNome.setText(tabela.getValueAt(linha, 1).toString());
            txtEmail.setText(tabela.getValueAt(linha, 2).toString());
            txtTelefone.setText(tabela.getValueAt(linha, 3).toString());
        }
    }

    // =====================================================================
    // 4) MÉTODO QUE PINTA OS BOTÕES
    // =====================================================================

    // deixa o botão colorido: recebe o botão, a cor do fundo e a cor do texto
    public void pintarBotao(JButton botao, Color fundo, Color texto) {
        botao.setBackground(fundo);
        botao.setForeground(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setOpaque(true);          // permite pintar o fundo
        botao.setBorderPainted(false);  // tira a borda para a cor aparecer inteira
        botao.setFocusPainted(false);   // tira o contorno pontilhado ao clicar
    }

    // =====================================================================
    // 5) PONTO DE PARTIDA DO PROGRAMA (o Java começa sempre por aqui)
    // =====================================================================
    public static void main(String[] args) {
        TelaContato tela = new TelaContato(); // cria a janela (nasce com os atributos do item 1)
        tela.montarTela();                    // monta os componentes
        tela.setVisible(true);                // mostra na tela
    }
}