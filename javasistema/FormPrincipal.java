package javasistema;
// agrupa as classes relacionadas

import javax.swing.*;
// importa componentes graficos
import java.awt.*;
// importa ferramentas de desenho

public class FormPrincipal extends JFrame {
    // cria a janela principal
    
    private String usuarioLogado = null;
    // guarda o nome do user logado
    
    // menus principais
    private final JMenuBar menuBar;
    // barra que contem todos os menus
    private final JMenu menuSistema;
    // menu "sistema"
    
    // segurança so aparece quando logado
    private JMenu menuSeguranca;
    // menu ''segurança''
    private JMenuItem itemUsuarios;
    // item ''usuários'' do menu segurança
    
    // itens de menu
    private final JMenuItem itemFechar;
    // botão "fechar"
    private final JMenuItem itemLogin;
    // botão "logar/logout"
    
    public FormPrincipal() {
    // construtor que monta toda a interface
        super("SuperSistema");
        // define o título da janela
        
        // fundo com logo
        JPanel painelFundo = new JPanel() {
        // cria o painel de fundo
            @Override
            // sobrescreve um metodo da classe pai
            protected void paintComponent(Graphics g) {
            // desenha coisas customizadas no painel
                super.paintComponent(g);
                // desenha o fundo padrão
                Image img = new ImageIcon(getClass().getResource("/javasistema/logo.jpg")).getImage();
                // carrega a imagem do logo
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                // desenha a imagem no tamanho da janela
            }
        };
        // fecha a classe do painel
        
        setLayout(new BorderLayout());
        // define o tipo de layout da janela
        add(painelFundo, BorderLayout.CENTER);
        // coloca o painel no centro da janela
        
        // = = menu = =
        // cria os menus
        menuBar = new JMenuBar();
        // cria a barra de menus
        
        menuSistema = new JMenu("Sistema");
        // cria o menu ''sistema''
        itemLogin = new JMenuItem("Logar");
        // cria o item "logar"
        itemFechar = new JMenuItem("Fechar");
        // cria o item "fechar"
        
        menuSistema.add(itemLogin);
        // adiciona "logar" ao menu sistema
        menuSistema.addSeparator();
        // adiciona uma linha separadora
        menuSistema.add(itemFechar);
        // adiciona "fechar" ao menu sistema
        
        menuBar.add(menuSistema);
        // adiciona o menu na barra de menus
        setJMenuBar(menuBar);
        // coloca a barra na janela
        
        // = = acoes = =
        // configura o que acontece quando clica
        
        // login / logout
        itemLogin.addActionListener(e -> {
        // executa quando clica em "logar"
            if (usuarioLogado == null) {
            // se n ha USER logado
                realizarLogin();
                // abre a tela de login
            } else {
            // se ha user logado
                int op = JOptionPane.showConfirmDialog(this,
                // mostra caixa de confirmacao
                    "Deseja sair da sessão de \"" + usuarioLogado + "\"?",
                    // pergunta se quer sair
                    "Logout", JOptionPane.YES_NO_OPTION);
                    // titulo e opcoes SIM/NAO
                
                if (op == JOptionPane.YES_OPTION) {
                // se clicou em "sim"
                    usuarioLogado = null;
                    // limpa o user
                    aplicarEstadoAutenticacao();
                    // atualiza a interface
                    JOptionPane.showMessageDialog(this, "Sessão encerrada.");
                    // mostra mensagem
                }
            }
        });
        // fecha o listener
        
        // fechar
        itemFechar.addActionListener(e -> {
        // executa quando clica em "fechar"
            int resposta = JOptionPane.showConfirmDialog(this,
            // mostra caixa de confirmacao
                "Deseja realmente sair?",
                // pergunta se quer sair
                "Confirmação",
                // titulo
                JOptionPane.YES_NO_OPTION);
                // opcoes SIM/NAO
            
            if (resposta == JOptionPane.YES_OPTION) {
            // se clicou em "sim"
                System.exit(0);
                // fecha o programa
            }
        });
        // fecha o listener
        
        // = = janela = =

        // configura a janela
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        // abre a janela maximizada
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // fechar a janela encerra o programa
        
        // inicial: sem login, sem menu seguranca
        aplicarEstadoAutenticacao();
        // aplica o estado inicial
        
        setVisible(true);
        // mostra a janela
    }
    // fecha o construtor
    
    /**
     * mostra/esconde o menu seguranca conforme esteja logado
     */
    private void aplicarEstadoAutenticacao() {
    // método que atualiza a interface conforme o login
        boolean logado = (usuarioLogado != null);
        // verifica se ha usuário logado
        itemLogin.setText(logado ? "Logout" : "Logar");
        // muda o texto do botão de acordo com o login
        
        if (logado) {
        // se ha USER logado
            // cria uma vez
            if (menuSeguranca == null) {
            // se o menu seguranca ainda nao foi criado
                menuSeguranca = new JMenu("Segurança");
                // cria o menu seguranca
                itemUsuarios = new JMenuItem("Usuários");
                // cria o item "usuarios"
                itemUsuarios.addActionListener(e ->
                // executa quando clica em "usuarios"
                    JOptionPane.showMessageDialog(this,
                    // mostra uma caixa de mensagem
                        "Abrir tela de Gestão de Usuários...",
                        // mensagem
                        "Segurança > Usuários",
                        // titulo
                        JOptionPane.INFORMATION_MESSAGE)
                        // tipo de mensagem
                );
                // fecha o listener
                menuSeguranca.add(itemUsuarios);
                // adiciona "usuarios" ao menu seguranca
            }
            // fecha o if de criacao
            
            // adiciona se ainda nao estiver na barra
            if (!isMenuPresente(menuSeguranca)) {
            // se o menu seguranca nao esta na barra
                menuBar.add(menuSeguranca);
                // adiciona o menu na barra
            }
        } else {
        // se não ha USER logado
            // remove se existir
            if (isMenuPresente(menuSeguranca)) {
            // se o menu seguranca esta na barra
                menuBar.remove(menuSeguranca);
                // remove o menu
            }
        }
        // fecha o if/else
        
        menuBar.revalidate();
        // recalcula o layout da barra
        menuBar.repaint();
        // redesenha a barra
    }
    // fecha o metodo
    
    /**
     * checa se um menu ja esta na barra
     */
    private boolean isMenuPresente(JMenu menu) {
    // metodo que verifica se um menu existe na barra
        if (menu == null) {
        // se o menu -> nulo
            return false;
            // retorna falso
        }
        // fecha o if
        
        for (int i = 0; i < menuBar.getMenuCount(); i++) {
        // percorre todos os menus
            if (menuBar.getMenu(i) == menu) {
            // se encontrou o menu
                return true;
                // retorna verdadeiro
            }
            // fecha o if
        }
        // fecha o loop
        
        return false;
        // nao encontrou, retorna falso
    }
    // fecha o metodo
    
    /**
     * abre o dialogo de login e, se ok, aplica estado LOGADO
     */
    private void realizarLogin() {
    // metodo que abre a tela de login
        LoginDialog dlg = new LoginDialog(this);
        // cria a janela de login
        dlg.setVisible(true);
        // mostra a janela de login
        
        if (dlg.isAutenticado()) {
        // se o USER se autenticou
            this.usuarioLogado = dlg.getUsuario();
            // guarda o nome do usuário
            aplicarEstadoAutenticacao();
            // atualiza a interface
            JOptionPane.showMessageDialog(this, "Bem-vindo, " + usuarioLogado + "!");
            // mostra mensagem de boas-vindas
        }
        // fecha o if
    }
    // fecha o método
    
    public static void main(String[] args) {
    // metodo que inicia o programa
        SwingUtilities.invokeLater(FormPrincipal::new);
        // cria a janela na thread correta
    }
    // fecha o metodo
}
// fecha a classe
