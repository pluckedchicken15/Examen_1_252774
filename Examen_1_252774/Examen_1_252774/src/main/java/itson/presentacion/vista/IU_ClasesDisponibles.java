package itson.presentacion.vista;

import itson.entidades.DTOs.ClaseDTO;
import itson.presentacion.modelo.IModelo;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

public class IU_ClasesDisponibles extends JPanel {

    public interface ClaseListener {
        void onSeleccionarClase(String idClase);
    }

    private static final Color BG           = new Color(220, 225, 230);
    private static final Color HEADER_ROW   = new Color(200, 210, 218);
    private static final Color ROW_ODD      = new Color(210, 218, 224);
    private static final Color ROW_EVEN     = new Color(225, 230, 235);
    private static final Color ROW_HOVER    = new Color(180, 200, 215);
    private static final Color TEXT_DARK    = new Color(40, 60, 80);
    private static final Color TITLE_COLOR  = new Color(30, 55, 90);

    private ClaseListener listener;
    private JPanel tableBody;

    public IU_ClasesDisponibles() {
        setLayout(new BorderLayout());
        setBackground(BG);
        setPreferredSize(new Dimension(602, 405));
        setBorder(new EmptyBorder(10, 20, 10, 10));

        // Título
        JLabel titulo = new JLabel("Cursos disponibles");
        titulo.setForeground(TITLE_COLOR);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titulo.setBorder(new EmptyBorder(0, 0, 8, 0));
        add(titulo, BorderLayout.NORTH);

        // Tabla
        JPanel tabla = new JPanel(new BorderLayout());
        tabla.setBackground(BG);
        tabla.add(crearEncabezado(), BorderLayout.NORTH);

        tableBody = new JPanel();
        tableBody.setLayout(new BoxLayout(tableBody, BoxLayout.Y_AXIS));
        tableBody.setBackground(BG);

        JScrollPane scroll = new JScrollPane(tableBody);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG);
        tabla.add(scroll, BorderLayout.CENTER);

        add(tabla, BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {
        JPanel enc = new JPanel(new GridLayout(1, 3));
        enc.setBackground(HEADER_ROW);
        enc.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        enc.setPreferredSize(new Dimension(0, 36));
        enc.setBorder(new MatteBorder(1, 1, 1, 1, new Color(180, 190, 200)));

        enc.add(celda("Nombre", true));
        enc.add(celda("Horario", true));
        enc.add(celda("Costo", true));
        return enc;
    }

    private JLabel celda(String texto, boolean esHeader) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setForeground(TEXT_DARK);
        lbl.setFont(new Font("Segoe UI", esHeader ? Font.BOLD : Font.PLAIN, 13));
        lbl.setBorder(new MatteBorder(0, 0, 0, 1, new Color(180, 190, 200)));
        return lbl;
    }

    public void setListener(ClaseListener listener) {
        this.listener = listener;
    }

    public void updateModel(IModelo modelo) {
        actualizarClasesDisponibles(modelo.getInscripcion().getClasesDisponibles());
    }

    private void actualizarClasesDisponibles(List<ClaseDTO> clases) {
        tableBody.removeAll();

        if (clases == null || clases.isEmpty()) {
            JLabel vacio = new JLabel("No hay cursos disponibles", SwingConstants.CENTER);
            vacio.setForeground(new Color(120, 130, 140));
            vacio.setFont(new Font("Segoe UI", Font.ITALIC, 13));
            tableBody.add(vacio);
        } else {
            for (int i = 0; i < clases.size(); i++) {
                tableBody.add(crearFila(clases.get(i), i % 2 == 0));
            }
        }

        tableBody.revalidate();
        tableBody.repaint();
    }

    private JPanel crearFila(ClaseDTO clase, boolean par) {
        Color bg = par ? ROW_ODD : ROW_EVEN;

        JPanel fila = new JPanel(new GridLayout(1, 3));
        fila.setBackground(bg);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        fila.setPreferredSize(new Dimension(0, 44));
        fila.setBorder(new MatteBorder(0, 1, 1, 1, new Color(180, 190, 200)));
        fila.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel nombre  = celda(clase.getNombre(), false);
        JLabel horario = celda(clase.getHorario(), false);
        JLabel costo   = celda(String.valueOf((int) clase.getCosto()), false);

        fila.add(nombre);
        fila.add(horario);
        fila.add(costo);

        fila.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { fila.setBackground(ROW_HOVER); repintarHijos(fila, ROW_HOVER); }
            @Override public void mouseExited(java.awt.event.MouseEvent e)  { fila.setBackground(bg);       repintarHijos(fila, bg); }
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                if (listener != null) listener.onSeleccionarClase(clase.getId());
            }
        });

        return fila;
    }

    private void repintarHijos(JPanel panel, Color color) {
        for (Component c : panel.getComponents()) c.setBackground(color);
        panel.repaint();
    }
}
