package vista;
import javax.swing.*;
import java.awt.*;

public class Formulario extends JFrame {
    public JTextField txtNombre = new JTextField(15);
    public JTextField txtEdad = new JTextField(5);
    public JTextField txtPeso = new JTextField(5);
    public JTextField txtEstatura = new JTextField(5);
    public JButton btnCalcular = new JButton("Calcular y Guardar");
    public JButton btnConsultar = new JButton("Ver Registros");
    public JButton btnAcercaDe = new JButton("Créditos");

    public Formulario () {
        setTitle("Registro IMC");
        setLayout(new GridLayout(6, 2, 10, 10));
        add(new JLabel("Nombre:")); add(txtNombre);
        add(new JLabel("Edad:")); add(txtEdad);
        add(new JLabel("Peso (kg):")); add(txtPeso);
        add(new JLabel("Estatura (m):")); add(txtEstatura);
        add(btnCalcular); add(btnConsultar);
        add(new JLabel("")); add(btnAcercaDe);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}