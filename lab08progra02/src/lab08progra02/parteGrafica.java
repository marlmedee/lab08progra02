
package lab08progra02;

import javax.swing.*;
import java.awt.*;
public class parteGrafica extends JFrame{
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
        setTitle("Esporifai (reproductor de musica)");
        setSize(450, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        JPanel panelArriba = new JPanel();
        panelArriba.setLayout(new BoxLayout(panelArriba, BoxLayout.Y_AXIS));
        lblPortada.setPreferredSize(new Dimension(200, 200));
        lblPortada.setMaximumSize(new Dimension(200, 200));
        lblPortada.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblPortada.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblArtista.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblGenero.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblDuracion.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel panelReproduccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelReproduccion.add(btnPlay);
        panelReproduccion.add(btnPause);
        panelReproduccion.add(btnStop);
        panelArriba.add(Box.createVerticalStrut(10));
        panelArriba.add(lblPortada);
        panelArriba.add(Box.createVerticalStrut(5));
        panelArriba.add(lblNombre);
        panelArriba.add(lblArtista);
        panelArriba.add(lblGenero);
        panelArriba.add(lblDuracion);
        panelArriba.add(panelReproduccion);
        add(panelArriba, BorderLayout.NORTH);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de canciones"));
        add(scroll, BorderLayout.CENTER);
        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelAbajo.add(btnSelect);
        panelAbajo.add(btnAdd);
        panelAbajo.add(btnRemove);
        add(panelAbajo, BorderLayout.SOUTH);
    }
}
