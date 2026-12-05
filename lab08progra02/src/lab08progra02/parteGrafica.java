
package lab08progra02;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
public class parteGrafica extends JFrame{
    private static final Color NEGRO = new Color(13, 13, 13);
    private static final Color GRIS_OSCURO = new Color(28, 28, 28);
    private static final Color GRIS_TEXTO = new Color(170, 170, 170);
    private static final Color ROJO = new Color(211, 47, 47);
    private static final Color ROJO_CLARO = new Color(255, 82, 82);
    private static final Color ROJO_OSCURO = new Color(127, 0, 0);
    private static final Color ROJO_OSCURO_HOVER = new Color(170, 20, 20);
    private DefaultListModel<Musica> modelo = new DefaultListModel<>();
    private JList<Musica> lista = new JList<>(modelo);
    private JLabel lblPortada = new JLabel("Sin portada", SwingConstants.CENTER);
    private JLabel lblNombre = new JLabel("Nombre: ");
    private JLabel lblArtista = new JLabel("Artista: ");
    private JLabel lblGenero = new JLabel("Genero: ");
    private JLabel lblDuracion = new JLabel("Duracion: ");
    private JButton btnPlay = new JButton("Play");
    private JButton btnPause = new JButton("Pause");
    private JButton btnStop = new JButton("Stop");
    private JButton btnAdd = new JButton("Add");
    private JButton btnSelect = new JButton("Select");
    private JButton btnRemove = new JButton("Remove");
    private Reproductor reproductor = new Reproductor();
    private ArchivePlayList archivo = new ArchivePlayList();
    public parteGrafica() {
        setTitle("Mytube music (reproductor de musica)");
        setSize(450, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(NEGRO);
        JPanel panelArriba = new JPanel();
        panelArriba.setLayout(new BoxLayout(panelArriba, BoxLayout.Y_AXIS));
        panelArriba.setBackground(NEGRO);
        lblPortada.setPreferredSize(new Dimension(200, 200));
        lblPortada.setMaximumSize(new Dimension(200, 200));
        lblPortada.setOpaque(true);
        lblPortada.setBackground(GRIS_OSCURO);
        lblPortada.setForeground(GRIS_TEXTO);
        lblPortada.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        lblPortada.setBorder(BorderFactory.createLineBorder(ROJO, 3));
        lblPortada.setAlignmentX(Component.CENTER_ALIGNMENT);
        estilizarLabel(lblNombre, new Font("Segoe UI", Font.BOLD, 18), Color.WHITE);
        estilizarLabel(lblArtista, new Font("Segoe UI", Font.PLAIN, 14), ROJO_CLARO);
        estilizarLabel(lblGenero, new Font("Segoe UI", Font.PLAIN, 13), GRIS_TEXTO);
        estilizarLabel(lblDuracion, new Font("Segoe UI", Font.PLAIN, 13), GRIS_TEXTO);
        JPanel panelReproduccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelReproduccion.setBackground(NEGRO);
        estilizarBoton(btnPlay, ROJO, ROJO_CLARO, 90, 40);
        estilizarBoton(btnPause, ROJO, ROJO_CLARO, 90, 40);
        estilizarBoton(btnStop, ROJO, ROJO_CLARO, 90, 40);
        panelReproduccion.add(btnPlay);
        panelReproduccion.add(btnPause);
        panelReproduccion.add(btnStop);
        panelArriba.add(Box.createVerticalStrut(15));
        panelArriba.add(lblPortada);
        panelArriba.add(Box.createVerticalStrut(12));
        panelArriba.add(lblNombre);
        panelArriba.add(Box.createVerticalStrut(3));
        panelArriba.add(lblArtista);
        panelArriba.add(Box.createVerticalStrut(3));
        panelArriba.add(lblGenero);
        panelArriba.add(lblDuracion);
        panelArriba.add(Box.createVerticalStrut(5));
        panelArriba.add(panelReproduccion);
        add(panelArriba, BorderLayout.NORTH);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setBackground(GRIS_OSCURO);
        lista.setForeground(Color.WHITE);
        lista.setSelectionBackground(ROJO);
        lista.setSelectionForeground(Color.WHITE);
        lista.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lista.setFixedCellHeight(34);
        lista.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                JLabel celda = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, false);
                celda.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                return celda;
            }
        });
        JScrollPane scroll = new JScrollPane(lista);
        TitledBorder borde = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ROJO_OSCURO, 2), "Lista de canciones");
        borde.setTitleColor(ROJO_CLARO);
        borde.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 15, 0, 15), borde));
        scroll.setBackground(NEGRO);
        scroll.getViewport().setBackground(GRIS_OSCURO);
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = ROJO_OSCURO;
                trackColor = GRIS_OSCURO;
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                return botonInvisible();
            }
            @Override
            protected JButton createIncreaseButton(int orientation) {
                return botonInvisible();
            }
        });
        add(scroll, BorderLayout.CENTER);
        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelAbajo.setBackground(NEGRO);
        estilizarBoton(btnSelect, ROJO_OSCURO, ROJO_OSCURO_HOVER, 100, 35);
        estilizarBoton(btnAdd, ROJO_OSCURO, ROJO_OSCURO_HOVER, 100, 35);
        estilizarBoton(btnRemove, ROJO_OSCURO, ROJO_OSCURO_HOVER, 100, 35);
        panelAbajo.add(btnSelect);
        panelAbajo.add(btnAdd);
        panelAbajo.add(btnRemove);
        add(panelAbajo, BorderLayout.SOUTH);
    }
    private void estilizarLabel(JLabel lbl, Font fuente, Color color) {
        lbl.setFont(fuente);
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
    private void estilizarBoton(JButton btn, Color normal, Color hover, int ancho, int alto) {
        btn.setBackground(normal);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(ancho, alto));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hover);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(normal);
            }
        });
    }
    private JButton botonInvisible() {
        JButton b = new JButton();
        b.setPreferredSize(new Dimension(0, 0));
        return b;
    }
}
