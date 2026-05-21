import org.w3c.dom.Text;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

void main() {
    JFrame tela = new JFrame ("Adoção");
    tela.setSize(500,600);
    tela.setLayout(null);

    JLabel labelEndereco = new JLabel("endereço");
    labelEndereco.setBounds(20,40,150,40);
    tela.add(labelEndereco);

    JTextField Textendereco = new JTextField();
    Textendereco.setBounds(20,70,250,40);
    tela.add(Textendereco);

    JLabel labelTelefone = new JLabel("Telefone");
    labelTelefone.setBounds(20,180,150,40);
    tela.add(labelTelefone);

    JTextField Texttelefone = new JTextField();
    Texttelefone.setBounds(20,210,250,40);
    tela.add(Texttelefone);

    JLabel labelIdade = new JLabel("Idade");
    labelIdade.setBounds(20,110,150,40);
    tela.add(labelIdade);

    JTextField Textidade = new JTextField();
    Textidade.setBounds(20,140,250,40);
    tela.add(Textidade);

    JLabel labelRaca = new JLabel("Raças");
    labelRaca.setBounds(20,250,150,40);
    tela.add(labelRaca);

    JTextField Textraca = new JTextField();
    Textraca.setBounds(20,280,250,40);
    tela.add(Textraca);

    JLabel labelNome = new JLabel("Digite seu nome");
    labelNome.setBounds(20,330,150,40);
    tela.add(labelNome);

    JTextField Textnome = new JTextField();
    Textnome.setBounds(20,360,250,40);
    tela.add(Textnome);

    JLabel tipo = new JLabel("tipo");
    tipo.setBounds(20,400,150,40);
    tela.add(tipo);

    JComboBox <Tipo> inpuTipo = new JComboBox<>(Tipo.values());
    inpuTipo.setBounds(20,430,150,40);
    tela.add(inpuTipo);




    JButton enviar = new JButton("enviar");
    enviar.setBounds(80,480,150,40);
    tela.add(enviar);

    enviar.addActionListener(e -> {
        String nome = Textnome.getText();
        String idade = Textidade.getText();
        String tipo1 = inpuTipo.getSelectedItem().toString();
        String raca = Textraca.getText();
        String endereco = Textendereco.getText();
        String telefone = Texttelefone.getText();

        String sql = "INSERT INTO animais (nome, idade, tipo1, raca, endereco, telefone) VALUES (?,?,?,?,?,?)";

        try {
            Connection conexao = Conexao.conectar();
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1,nome);
            ps.setString(2,idade);
            ps.setString(3, tipo1);
            ps.setString(4,raca);
            ps.setString(5,endereco);
            ps.setString(6, telefone);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Calvo com sucesso");
            ps.close();
            conexao.close();

            } catch (SQLException ex) {
                throw new RuntimeException(ex);
        }
    });

    tela.setVisible(true);
}
