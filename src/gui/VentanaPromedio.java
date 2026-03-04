package gui;

import javax.swing.*;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import clases.Procesos;
import clases.ModeloDatos;
import entidades.Estudiante;

public class VentanaPromedio extends JFrame implements ActionListener {

	
	private JTextField txtDocumento;
	private JTextField txtMateria;
    private JTextField txtNombre;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;

    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JButton btnConsultar;
    private JButton btnLista;
    private JButton btnActualizar;
	private JButton btnEliminar;

    private JLabel lblResultado;

    private JTextArea txtArea;
    private JScrollPane scroll;

    private Procesos misProcesos;
    private ModeloDatos miModelo;

    public VentanaPromedio() {

        setTitle("Promedio estudiantes");
        setSize(800, 600); // Ventana ampliada
        setLayout(null);
        setLocationRelativeTo(null);

        misProcesos = new Procesos();
        miModelo = new ModeloDatos();

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("SISTEMA CONTROL DE NOTAS");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 28));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(10, 26, 760, 59);
        
        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(860, 270, 120, 30);
        
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(730, 270, 120, 30);
        
        JLabel lblDocumento = new JLabel("Documento:");
        lblDocumento.setBounds(40, 90, 80, 22);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(110, 90, 220, 22);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(40, 120, 72, 22);

        txtNombre = new JTextField();
        txtNombre.setBounds(110, 120, 220, 22);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(380, 120, 72, 22);

        txtMateria = new JTextField();
        txtMateria.setBounds(450, 120, 220, 22);

        JLabel lblNota1 = new JLabel("Nota1:");
        lblNota1.setBounds(40, 170, 72, 22);

        txtNota1 = new JTextField();
        txtNota1.setBounds(110, 170, 100, 22);

        JLabel lblNota2 = new JLabel("Nota2:");
        lblNota2.setBounds(250, 170, 72, 22);

        txtNota2 = new JTextField();
        txtNota2.setBounds(320, 170, 100, 22);

        JLabel lblNota3 = new JLabel("Nota3:");
        lblNota3.setBounds(460, 170, 72, 22);

        txtNota3 = new JTextField();
        txtNota3.setBounds(530, 170, 100, 22);

        lblResultado = new JLabel("");
        lblResultado.setBounds(40, 220, 700, 22);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(150, 270, 120, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(300, 270, 120, 30);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(450, 270, 120, 30);

        btnLista = new JButton("Lista");
        btnLista.setBounds(600, 270, 120, 30);

        txtArea = new JTextArea();
        scroll = new JScrollPane(txtArea);
        scroll.setBounds(40, 330, 700, 180);

        add(lblTitulo);
        add(lblDocumento);
        add(txtDocumento);
        add(lblNombre);
        add(txtNombre);
        add(lblMateria);
        add(txtMateria);
        add(lblNota1);
        add(txtNota1);
        add(lblNota2);
        add(txtNota2);
        add(lblNota3);
        add(txtNota3);
        add(lblResultado);
        add(btnCalcular);
        add(btnLimpiar);
        add(btnConsultar);
        add(btnLista);
        add(btnEliminar);
        add(btnActualizar);
        add(scroll);

        btnCalcular.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnConsultar.addActionListener(this);
        btnLista.addActionListener(this);
        btnEliminar.addActionListener(this);
        btnActualizar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {
            calcular();
        }

        if (e.getSource() == btnLimpiar) {
            limpiar();
        }

        if (e.getSource() == btnConsultar) {
            consultar();
        }

        if (e.getSource() == btnLista) {
        	VentanaLista vLista = new VentanaLista(miModelo.imprimirListaEstudiantes());
        	vLista.setVisible(true);
        }
        
        if (e.getSource() == btnEliminar) {

            boolean eliminado = miModelo.eliminarEstudiante(txtDocumento.getText());

            if (eliminado) {
                txtArea.setText("Estudiante eliminado correctamente");
            } else {
                txtArea.setText("No existe estudiante con ese documento");
            }
        }
        
        if (e.getSource() == btnActualizar) {

            Estudiante est = new Estudiante();

            est.setDocumento(txtDocumento.getText());
            est.setNombre(txtNombre.getText());
            est.setMateria(txtMateria.getText());
            est.setNota1(Double.parseDouble(txtNota1.getText()));
            est.setNota2(Double.parseDouble(txtNota2.getText()));
            est.setNota3(Double.parseDouble(txtNota3.getText()));

            double promedio = misProcesos.calcularPromedio(est);
            est.setPromedio(promedio);

            boolean actualizado = miModelo.actualizarEstudiante(est);

            if (actualizado) {
                txtArea.setText("Estudiante actualizado correctamente");
            } else {
                txtArea.setText("No existe estudiante para actualizar");
            }
        }
    }

    private void calcular() {

        try {

            Estudiante est = miModelo.consultaEstudiante(txtDocumento.getText());
            
            est.setDocumento(txtDocumento.getText());
            est.setNombre(txtNombre.getText());
            est.setMateria(txtMateria.getText());
            est.setNota1(Double.parseDouble(txtNota1.getText()));
            est.setNota2(Double.parseDouble(txtNota2.getText()));
            est.setNota3(Double.parseDouble(txtNota3.getText()));

            double promedio = misProcesos.calcularPromedio(est);

            if (promedio != -1) {

                est.setPromedio(promedio);
                miModelo.registrarEstudiante(est);
                
                if (promedio < 3.5) {

                    lblResultado.setText("El promedio es: " + promedio + " - ESTUDIANTE PIERDE");
                    lblResultado.setForeground(Color.RED);

                } else {

                    lblResultado.setText("El promedio es: " + promedio + " - ESTUDIANTE APRUEBA");
                    lblResultado.setForeground(Color.BLUE);
                }

            } else {

                lblResultado.setText("Revise los datos, no pueden ser negativos ni mayores a 5");
                lblResultado.setForeground(Color.RED);
            }

        } catch (Exception ex) {
            lblResultado.setText("Error en los datos");
            lblResultado.setForeground(Color.RED);
        }
    }

    private void consultar() {

        Estudiante est = miModelo.consultaEstudiante(txtNombre.getText());

        if (est != null) {

            txtArea.setText("Nombre: " + est.getNombre() + ", Materia: " + est.getMateria() + "\n");
            txtArea.append("Nota1: " + est.getNota1() +
                    ", Nota2: " + est.getNota2() +
                    ", Nota3: " + est.getNota3() +
                    ", Promedio:" + est.getPromedio());

        } else {
            txtArea.setText("Estudiante no encontrado");
        }
    }

    private void limpiar() {

        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResultado.setText("");
        txtArea.setText("");
    }
}