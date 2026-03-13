package vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import logica.*;
import data.*;

public class RegistroOperarioGUI extends JFrame implements ActionListener {

    JTextField txtDoc, txtNombre, txtSueldo, txtAnt;
    JLabel lblNuevo, lblAumento;

    JButton btnRegistrar, btnBuscar, btnListar, btnLimpiar;

    Procesos procesos;
    ModeloDatos modelo;

    public RegistroOperarioGUI() {

        setTitle("Registro de Operarios");
        setSize(420, 380);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Font fuente = new Font("Segoe UI", Font.PLAIN, 14);

        procesos = new Procesos();
        modelo = new ModeloDatos();

        JLabel l1 = new JLabel("Documento");
        l1.setBounds(20, 20, 100, 25);
        l1.setFont(fuente);
        add(l1);

        txtDoc = new JTextField();
        txtDoc.setBounds(130, 20, 220, 25);
        txtDoc.setFont(fuente);
        add(txtDoc);

        JLabel l2 = new JLabel("Nombre");
        l2.setBounds(20, 60, 100, 25);
        l2.setFont(fuente);
        add(l2);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 60, 220, 25);
        txtNombre.setFont(fuente);
        add(txtNombre);

        JLabel l3 = new JLabel("Sueldo");
        l3.setBounds(20, 100, 100, 25);
        l3.setFont(fuente);
        add(l3);

        txtSueldo = new JTextField();
        txtSueldo.setBounds(130, 100, 220, 25);
        txtSueldo.setFont(fuente);
        add(txtSueldo);

        JLabel l4 = new JLabel("Antiguedad");
        l4.setBounds(20, 140, 100, 25);
        l4.setFont(fuente);
        add(l4);

        txtAnt = new JTextField();
        txtAnt.setBounds(130, 140, 220, 25);
        txtAnt.setFont(fuente);
        add(txtAnt);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(20, 190, 100, 30);
        btnRegistrar.setFont(fuente);
        add(btnRegistrar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(140, 190, 100, 30);
        btnBuscar.setFont(fuente);
        add(btnBuscar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(260, 190, 100, 30);
        btnListar.setFont(fuente);
        add(btnListar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(140, 230, 100, 30);
        btnLimpiar.setFont(fuente);
        add(btnLimpiar);

        lblNuevo = new JLabel("Sueldo Nuevo:");
        lblNuevo.setBounds(20, 280, 300, 25);
        lblNuevo.setFont(fuente);
        add(lblNuevo);

        lblAumento = new JLabel("Aumento:");
        lblAumento.setBounds(20, 310, 300, 25);
        lblAumento.setFont(fuente);
        add(lblAumento);

        btnRegistrar.addActionListener(this);
        btnBuscar.addActionListener(this);
        btnListar.addActionListener(this);
        btnLimpiar.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnRegistrar)
            registrar();
        if (e.getSource() == btnBuscar)
            buscar();
        if (e.getSource() == btnListar)
            modelo.listar();
        if (e.getSource() == btnLimpiar)
            limpiar();
    }

    private void registrar() {

        try {

            String doc = txtDoc.getText();
            String nom = txtNombre.getText();
            double sueldo = Double.parseDouble(txtSueldo.getText());
            int ant = Integer.parseInt(txtAnt.getText());

            Operario op = new Operario(doc, nom, sueldo, ant);

            procesos.calcularSueldoNuevo(op);

            boolean r = modelo.registrar(op);

            if (r) {

                lblNuevo.setText("Sueldo Nuevo: " + op.getSueldoNuevo());
                lblAumento.setText("Aumento: " + op.getAumento() + "%");

                JOptionPane.showMessageDialog(this, "Empleado registrado");

            } else {

                JOptionPane.showMessageDialog(this, "Empleado ya existe");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, "Datos incorrectos");

        }
    }

    private void buscar() {

        String doc = txtDoc.getText();

        Operario op = modelo.consultar(doc);

        if (op != null) {

            txtNombre.setText(op.getNombre());
            txtSueldo.setText(op.getSueldo() + "");
            txtAnt.setText(op.getAntiguedad() + "");

            lblNuevo.setText("Sueldo Nuevo: " + op.getSueldoNuevo());
            lblAumento.setText("Aumento: " + op.getAumento() + "%");

        } else {

            JOptionPane.showMessageDialog(this, "Empleado no encontrado");

        }
    }

    private void limpiar() {

        txtDoc.setText("");
        txtNombre.setText("");
        txtSueldo.setText("");
        txtAnt.setText("");

        lblNuevo.setText("Sueldo Nuevo:");
        lblAumento.setText("Aumento:");
    }
}