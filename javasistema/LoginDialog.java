package javasistema;
// agrupa as classes relacionadas

import javax.swing.*;
// importa componentes graficos
import java.awt.*;
// importa ferramentas de desenho

public class LoginDialog extends JDialog {
    // cria a janela de dialogo de login
    
    private boolean autenticado = false;
    // armazena se o user foi autenticado
    private String usuario = null;
    // armazena o nome do usuario
    
    // componentes da interface
    private final JTextField campoUsuario;
    // campo de entrada de usuario
    private final JPasswordField campoSenha;
    // campo de entrada de senha
    private final JButton botaoOk;
    // botão de confirmar
    private final JButton botaoCancelar;
    // botão de cancelar
    
    public LoginDialog(JFrame janelaPai) {
    // construtor que cria a janela de login
        super(janelaPai, "SuperSistema - Login", true);
        // define o titulo e torna modal
        
        // painel principal
        JPanel painel = new JPanel();
        // cria o painel
        painel.setLayout(new GridBagLayout());
        // usa layout GridBag para melhor posicionamento
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        // adiciona margem
        
        GridBagConstraints gbc = new GridBagConstraints();
        // objeto para posicionar componentes
        gbc.insets = new Insets(5, 5, 5, 5);
        // espaçamento entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL;
        // preenche horizontalmente
        
        // label usuario
        gbc.gridx = 0;
        // coluna 0
        gbc.gridy = 0;
        // linha 0
        gbc.weightx = 0;
        // sem expansao horizontal
        painel.add(new JLabel("Usuário:"), gbc);
        // adiciona label
        
        // campo usuario
        campoUsuario = new JTextField(15);
        // cria campo com 15 colunas
        gbc.gridx = 1;
        // coluna 1
        gbc.weightx = 1;
        // expande horizontalmente
        painel.add(campoUsuario, gbc);
        // adiciona campo
        
        // label senha
        gbc.gridx = 0;
        // coluna 0
        gbc.gridy = 1;
        // linha 1
        gbc.weightx = 0;
        // sem expansao horizontal
        painel.add(new JLabel("Senha:"), gbc);
        // adiciona label
        
        // campo senha
        campoSenha = new JPasswordField(15);
        // cria campo de senha com 15 colunas
        gbc.gridx = 1;
        // coluna 1
        gbc.weightx = 1;
        // expande horizontalmente
        painel.add(campoSenha, gbc);
        // adiciona campo
        
        // painel de botões
        JPanel painelBotoes = new JPanel();
        // cria painel para botões
        painelBotoes.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        // layout em linha, alinhado -> direita
        
        botaoOk = new JButton("Entrar");
        // cria botao OK
        botaoCancelar = new JButton("Cancelar");
        // cria botão cancelar
        
        painelBotoes.add(botaoOk);
        // adiciona botao OK
        painelBotoes.add(botaoCancelar);
        // adiciona botao cancelar
        
        // adiciona painel de botões ao painel principal
        gbc.gridx = 0;
        // coluna 0
        gbc.gridy = 2;
        // linha 2
        gbc.gridwidth = 2;
        // ocupa 2 colunas
        gbc.weightx = 1;
        // expande horizontalmente
        gbc.insets = new Insets(15, 5, 5, 5);
        // margem maior no topo
        painel.add(painelBotoes, gbc);
        // adiciona painel de botoes
        
        // adiciona painel à janela
        add(painel);
        // adiciona painel ao diálogo
        
        // = =  acoes = =
        // configura o que acontece quando clica
        
        botaoOk.addActionListener(e -> {
        // executa quando clica em "entrar"
            String usr = campoUsuario.getText().trim();
            // pega o texto do campo usuário
            String sen = new String(campoSenha.getPassword()).trim();
            // pega a senha
            
            if (usr.isEmpty()) {
            // se o usuario está vazio
                JOptionPane.showMessageDialog(this,
                // mostra caixa de mensagem
                    "Por favor, informe um usuário.",
                    // mensagem
                    "Atenção",
                    // titulo
                    JOptionPane.WARNING_MESSAGE);
                    // tipo de mensagem
                return;
                // cancela
            }
            // fecha o if
            
            if (sen.isEmpty()) {
            // se a senha esta vazia
                JOptionPane.showMessageDialog(this,
                // mostra caixa de mensagem
                    "Por favor, informe uma senha.",
                    // mensagem
                    "Atenção",
                    // título
                    JOptionPane.WARNING_MESSAGE);
                    // tipo de mensagem
                return;
                // cancela
            }
            // fecha o if
            
            // validaçao simples: usuario == senha (para teste)
            if (usr.equals(sen)) {
            // se usuario e senha sao iguais
                autenticado = true;
                // marca como autenticado
                usuario = usr;
                // armazena o usuario
                dispose();
                // fecha a janela
            } else {
            // se nao coincidem
                JOptionPane.showMessageDialog(this,
                // mostra caixa de mensagem
                    "Usuário ou senha inválidos.",
                    // mensagem
                    "Erro de Autenticação",
                    // titulo
                    JOptionPane.ERROR_MESSAGE);
                    // tipo de mensagem
                campoSenha.setText("");
                // limpa o campo de senha
                campoUsuario.requestFocus();
                // foca no campo de usuario
            }
        });
        // fecha o listener
        
        botaoCancelar.addActionListener(e -> {
        // executa quando clica em "cancelar"
            autenticado = false;
            // marca como não autenticado
            dispose();

            // fecha a janela
        });

        // fecha o listener
        
        // = = janela = =
        // configura a janela
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        // fechar a janela a descarrega
        setResizable(false);
        // nao permite redimensionar
        pack();
        // ajusta o tamanho automaticamente
        setLocationRelativeTo(janelaPai);
        // centraliza em relaçao a janela pai
    }
    // fecha o construtor
    
    /**
     * retorna se o usuario foi autenticado
     */
    public boolean isAutenticado() {
    // método que verifica se foi autenticado
        return autenticado;
        // retorna o status de autenticaçao
    }
    // fecha o metodo
    
    /**
     * retorna o nome do usuario autenticado
     */
    public String getUsuario() {
    // metodo que retorna o usuário
        return usuario;
        // retorna o usuario
    }
    // fecha o metodo
}
// fecha a classe
