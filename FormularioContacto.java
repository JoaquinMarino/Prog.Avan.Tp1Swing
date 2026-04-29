package com.mycompany.formulariocontacto;
import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author Usuario
 */
public class FormularioContacto extends JFrame {

    private JTextField txtNombre, txtApellido, txtDni, txtPasaporte, txtTelefono, txtCodigoPostal, txtDomicilio;

    public FormularioContacto() {
        setTitle("Carga de Contacto");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(9, 2, 5, 5));

        // Campos
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtDni = new JTextField();
        txtPasaporte = new JTextField();
        txtTelefono = new JTextField();
        txtCodigoPostal = new JTextField();
        txtDomicilio = new JTextField();

        // Filtros (validación dentro del campo)
        ((AbstractDocument) txtNombre.getDocument()).setDocumentFilter(new SoloLetrasFilter(20));
        ((AbstractDocument) txtApellido.getDocument()).setDocumentFilter(new SoloLetrasFilter(20));
        ((AbstractDocument) txtDni.getDocument()).setDocumentFilter(new SoloNumerosFilter(8));
        ((AbstractDocument) txtCodigoPostal.getDocument()).setDocumentFilter(new SoloNumerosFilter(4));

        // Componentes
        add(new JLabel("Nombre:"));
        add(txtNombre);

        add(new JLabel("Apellido:"));
        add(txtApellido);

        add(new JLabel("DNI:"));
        add(txtDni);

        add(new JLabel("Pasaporte:"));
        add(txtPasaporte);

        add(new JLabel("Teléfono:"));
        add(txtTelefono);

        add(new JLabel("Código Postal:"));
        add(txtCodigoPostal);

        add(new JLabel("Domicilio:"));
        add(txtDomicilio);

        // Botones
        JButton btnValidar = new JButton("Validar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");

        add(btnValidar);
        add(btnLimpiar);
        add(btnCerrar);

        // Eventos
        btnValidar.addActionListener(e -> validarFormulario());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> System.exit(0));
    }

    // VALIDACIÓN FINAL
    private void validarFormulario() {
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String dni = txtDni.getText();
        String pasaporte = txtPasaporte.getText();
        String telefono = txtTelefono.getText();
        String cp = txtCodigoPostal.getText();
        String domicilio = txtDomicilio.getText();

        // Validaciones
        if (nombre.isEmpty() || apellido.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y Apellido son obligatorios");
            return;
        }

        if (dni.isEmpty() && pasaporte.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar DNI o Pasaporte");
            return;
        }

        if (!dni.isEmpty() && !pasaporte.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Solo puede ingresar DNI o Pasaporte, no ambos");
            return;
        }

        if (!dni.isEmpty()) {
            int dniNum = Integer.parseInt(dni);
            if (dniNum < 10000000 || dniNum > 60000000) {
                JOptionPane.showMessageDialog(this, "DNI fuera de rango");
                return;
            }
        }

        if (!pasaporte.isEmpty()) {
            if (!pasaporte.matches("^[A-Z][0-9]{8}$")) {
                JOptionPane.showMessageDialog(this, "Formato de pasaporte inválido");
                return;
            }
        }

        if (telefono.length() < 6) {
            JOptionPane.showMessageDialog(this, "Teléfono inválido");
            return;
        }

        if (cp.length() != 4) {
            JOptionPane.showMessageDialog(this, "Código Postal inválido");
            return;
        }

        if (domicilio.length() > 50) {
            JOptionPane.showMessageDialog(this, "Domicilio demasiado largo");
            return;
        }

        JOptionPane.showMessageDialog(this, "Formulario válido ");
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtPasaporte.setText("");
        txtTelefono.setText("");
        txtCodigoPostal.setText("");
        txtDomicilio.setText("");
    }

    // FILTRO SOLO LETRAS
    class SoloLetrasFilter extends DocumentFilter {
        private int max;

        public SoloLetrasFilter(int max) {
            this.max = max;
        }

        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {

            if (text.matches("[a-zA-Z]*") && fb.getDocument().getLength() + text.length() <= max) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }

    // FILTRO SOLO NÚMEROS
    class SoloNumerosFilter extends DocumentFilter {
        private int max;

        public SoloNumerosFilter(int max) {
            this.max = max;
        }

        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {

            if (text.matches("[0-9]*") && fb.getDocument().getLength() + text.length() <= max) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }

    public static void main(String[] args) {
        new FormularioContacto().setVisible(true);
    }
}

