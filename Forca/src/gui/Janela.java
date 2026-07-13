package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class Janela extends JFrame implements ActionListener {
    private JPanel panel;
    private JButton[] buttons;
    private JTextField[] tfields;

    public Janela(){
        instanciarComponentes();
        definirLayout();
        adicionarComponentes();
        registrarHandlers();
        setVisible(true);
    }

    private void instanciarComponentes(){
        panel = new JPanel(new BorderLayout(10, 10));
        tfields = new JTextField[7];
        for (int i = 0; i < tfields.length; i++){
            tfields[i] = new JTextField();
        }
        buttons = new JButton[29];
        String[] textoButoes = {"Q","W","E","R","T","Y","U","I","O","P",
                "A","S","D","F","G","H","J","K","L","Ç",
                "Z","X","C","V","B","N","M",
                "NOVO JOGO","SAIR"};
        for (int i = 0; i < buttons.length; i++){
            buttons[i] = new JButton(textoButoes[i]);
        }
    }

    private void definirLayout(){
        setTitle("Forca");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        for (int i = 0; i < tfields.length; i++){
            tfields[i].setPreferredSize(new Dimension(40, 40));
            tfields[i].setEditable(false); //desabilitar digitar no texfield para o keylistener lidar com o teclado e nao dar problema
        }
        for (int i = 0; i < buttons.length-2; i++){
            buttons[i].setPreferredSize(new Dimension(40, 40));
        }
        buttons[buttons.length-1].setPreferredSize(new Dimension(100, 40));
        buttons[buttons.length-2].setPreferredSize(new Dimension(100, 40));
    }

    private void adicionarComponentes(){
        JPanel campos = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        campos.setBorder(BorderFactory.createEmptyBorder(60, 0, 10, 0));
        for (int i = 0; i < tfields.length; i++){
            campos.add(tfields[i]);
        }
        JPanel letras1 = new JPanel(new FlowLayout(FlowLayout.CENTER,10,5));
        for (int i = 0; i < 10; i++){
            letras1.add(buttons[i]);
        }
        JPanel letras2 = new JPanel(new FlowLayout(FlowLayout.CENTER,5,5));
        for (int i = 10; i < 20; i++){
            letras2.add(buttons[i]);
        }
        JPanel letras3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        letras3.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        for (int i = 20; i < 27; i++){
            letras3.add(buttons[i]);
        }
        JPanel controle = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        controle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        for (int i = 27; i < 29; i++){
            controle.add(buttons[i]);
        }
        JPanel teclado = new JPanel();
        teclado.setLayout(new BoxLayout(teclado, BoxLayout.Y_AXIS));
        teclado.add(letras1);
        teclado.add(letras2);
        teclado.add(letras3);
        teclado.add(controle);
        panel.add(campos, BorderLayout.NORTH);
        panel.add(teclado, BorderLayout.SOUTH);
        add(panel);
    }

    private void registrarHandlers(){
        HashMap<Character, JButton> buttonMap = new HashMap<>(); //mapear texto das teclas para botoes (talvez nao funcione com teclas nao visiveis
        for (int i = 0; i < buttons.length; i++){
            buttonMap.put(buttons[i].getText().charAt(0), buttons[i]);
            buttons[i].addActionListener(this);
        }

        tfields[0].addKeyListener(new Keycapture(buttonMap)); //registrar teclas
    }

    @Override
    public void actionPerformed(ActionEvent e){
        char btext = ((JButton)e.getSource()).getText().charAt(0);
        //chamar forca
//        try{
//            Double.parseDouble(String.valueOf(btext));
//            calc.atribuirOperadores(btext);
//            tfield.setBorder(null); //retirar borda vermelha caso caixa vazia
//        } catch (NumberFormatException ex) {
//            calc.decidirOperacao(btext, tfield);
//        }
//        finally {
//            tfield.setText(calc.getVisor());
//            tfield.requestFocusInWindow();
//        }
//    }
}
}
