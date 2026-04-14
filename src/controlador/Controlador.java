package controlador;

import modelo.Persona;
import vista.*;
import javax.swing.JOptionPane;

public class Controlador {
    private Formulario vistaForm;
    private Persona modeloPersona;

    public Controlador(Formulario vista) {
        this.vistaForm = vista;
        
        // Listeners
        this.vistaForm.btnCalcular.addActionListener(e -> registrarDatos());
        this.vistaForm.btnConsultar.addActionListener(e -> mostrarConsulta());
        this.vistaForm.btnAcercaDe.addActionListener(e -> mostrarAcercaDe());
    }

    private void registrarDatos() {
        try {
            String nombre = vistaForm.txtNombre.getText();
            int edad = Integer.parseInt(vistaForm.txtEdad.getText());
            double peso = Double.parseDouble(vistaForm.txtPeso.getText());
            double estatura = Double.parseDouble(vistaForm.txtEstatura.getText());

            if (peso <= 0 || estatura <= 0) throw new Exception("Valores positivos solamente.");

            modeloPersona = new Persona(nombre, edad, peso, estatura);
            JOptionPane.showMessageDialog(vistaForm, "Datos guardados con éxito.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vistaForm, "Error: Verifique los datos ingresados.");
        }
    }

    private void mostrarConsulta() {
        if (modeloPersona == null) {
            JOptionPane.showMessageDialog(vistaForm, "No hay datos registrados.");
            return;
        }
        String info = "Nombre: " + modeloPersona.getNombre() +
                     "\nIMC: " + String.format("%.2f", modeloPersona.getImc()) +
                     "\nEstado: " + modeloPersona.getClasificacion();
        JOptionPane.showMessageDialog(vistaForm, info, "Consulta de Datos", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarAcercaDe() {
        String dev = "Desarrollador: Jostin David Acevedo\n" +
                     "Programa: ADSO\n" +
                     "Fecha: Abril 2026\n" +
                     "App: Sistema de gestión de salud preventiva.";
        JOptionPane.showMessageDialog(vistaForm, dev, "Acerca de", JOptionPane.PLAIN_MESSAGE);
    }
}
