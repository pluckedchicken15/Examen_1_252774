package itson.presentacion.vista;

import itson.entidades.DTOs.InscripcionDTO;
import itson.presentacion.control.ControlInscripcion;
import itson.presentacion.modelo.IModelo;
import itson.presentacion.modelo.IObserver;
import itson.presentacion.modelo.Modelo;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class IU_InscribirClases extends JFrame implements IObserver {

    private static final Color HEADER_BG = new Color(30, 55, 90);
    private static final Color FOOTER_BG = new Color(30, 55, 90);
    private static final Color BODY_BG   = new Color(220, 225, 230);

    private ControlInscripcion control;
    private IU_ClasesDisponibles panelDisponibles;
    private IU_ClasesSeleccionadas panelSeleccionadas;
    private IU_FichaPago panelFichaPago;
    private JPanel overlayPanel;
    private JPanel contenedorFicha;
    private IModelo modeloActual;

    public IU_InscribirClases(ControlInscripcion control) {
        this.control = control;
        setTitle("Inscripción a Clases - ITSON");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1536, 900);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BODY_BG);

        Header();
        Body();
        Footer();
        FichaPago();
    }

    private void Header() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setPreferredSize(new Dimension(0, 90));
        header.setBorder(new EmptyBorder(0, 30, 0, 30));

        JPanel logo = new JPanel(new BorderLayout());
        logo.setBackground(new Color(20, 40, 70));
        logo.setPreferredSize(new Dimension(80, 70));
        logo.setBorder(new EmptyBorder(5, 5, 5, 5));

        JLabel logoText = new JLabel("<html><center>ITSON</center></html>", SwingConstants.CENTER);
        logoText.setForeground(Color.WHITE);
        logoText.setFont(new Font("Segoe UI", Font.BOLD, 11));
        logo.add(logoText, BorderLayout.CENTER);

        JLabel titulo = new JLabel("INSCRIPCION DE CLASES");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setBorder(new EmptyBorder(0, 20, 0, 0));

        header.add(logo, BorderLayout.WEST);
        header.add(titulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);
    }

    private void Body() {
        JPanel body = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 40));
        body.setBackground(BODY_BG);

        panelDisponibles = new IU_ClasesDisponibles();
        panelDisponibles.setListener(idClase -> control.seleccionarClase(idClase));

        panelSeleccionadas = new IU_ClasesSeleccionadas();
        panelSeleccionadas.setListener(() -> control.inscribirClases());

        body.add(panelDisponibles);
        body.add(panelSeleccionadas);

        add(body, BorderLayout.CENTER);
    }

    private void Footer() {
        JPanel footer = new JPanel();
        footer.setBackground(FOOTER_BG);
        footer.setPreferredSize(new Dimension(0, 50));
        add(footer, BorderLayout.SOUTH);
    }

    private void FichaPago() {
        panelFichaPago = new IU_FichaPago();

        overlayPanel = new JPanel();
        overlayPanel.setBackground(new Color(0, 0, 0, 160));
        overlayPanel.setOpaque(false);
        overlayPanel.setVisible(false);
        getLayeredPane().add(overlayPanel, JLayeredPane.MODAL_LAYER);

        contenedorFicha = new JPanel(new GridBagLayout());
        contenedorFicha.setOpaque(false);
        contenedorFicha.setVisible(false);
        panelFichaPago.setPreferredSize(new Dimension(650, 480));
        contenedorFicha.add(panelFichaPago);
        getLayeredPane().add(contenedorFicha, JLayeredPane.POPUP_LAYER);

        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override public void componentResized(java.awt.event.ComponentEvent e) {
                ajustarOverlay();
            }
        });
    }

    private void ajustarOverlay() {
        if (overlayPanel != null) {
            overlayPanel.setBounds(0, 0, getWidth(), getHeight());
            contenedorFicha.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override
    public void update(IModelo modelo) {
        this.modeloActual = modelo;

        panelDisponibles.updateModel(modelo);
        panelSeleccionadas.updateModel(modelo);

        InscripcionDTO ins = modelo.getInscripcion();
        if (ins.isInscrita()) {
            actualizar(ins);
        }
    }

    private void actualizar(InscripcionDTO ins) {
        panelFichaPago.mostrar(ins);
        ajustarOverlay();
        overlayPanel.setVisible(true);
        contenedorFicha.setVisible(true);
        getLayeredPane().repaint();
    }
}
