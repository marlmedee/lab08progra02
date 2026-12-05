
package lab08progra02;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.util.ArrayList;
import javax.sound.sampled.*;
import javax.swing.filechooser.FileNameExtensionFilter;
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
    private Musica seleccionada;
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
        btnAdd.addActionListener(e -> agregarCancion());
        btnSelect.addActionListener(e -> seleccionarCancion());
        btnPlay.addActionListener(e -> reproducir());
        btnPause.addActionListener(e -> reproductor.pause());
        btnStop.addActionListener(e -> reproductor.stop());
        btnRemove.addActionListener(e -> eliminarCancion());
        cargarLista();
    }
    private void agregarCancion() {
        JFileChooser fcAudio = new JFileChooser();
        fcAudio.setFileFilter(new FileNameExtensionFilter("Audio WAV", "wav"));
        if (fcAudio.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File audio = fcAudio.getSelectedFile();
        long duracion;
        try (AudioInputStream ais = AudioSystem.getAudioInputStream(audio)) {
            duracion = (long) (ais.getFrameLength() / ais.getFormat().getFrameRate());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ese archivo no es un WAV valido.");
            return;
        }
        String sugerido = audio.getName().replaceAll("(?i)\\.wav$", "");
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la cancion:", sugerido);
        if (nombre == null || nombre.isBlank()) return;
        String artista = JOptionPane.showInputDialog(this, "Artista:");
        if (artista == null || artista.isBlank()) artista = "Desconocido";
        String[] generos = {"Pop", "Rock", "Jazz", "Reggaeton", "Hip-Hop", "Electronica", "Clasica", "Otro"};
        String genero = (String) JOptionPane.showInputDialog(this, "Genero:", "Genero",JOptionPane.QUESTION_MESSAGE, null, generos, generos[0]);
        if (genero == null) genero = "Otro";
        String ubiImagen = "";
        JFileChooser fcImg = new JFileChooser();
        fcImg.setDialogTitle("Elige la portada (o cancela si no tiene)");
        fcImg.setFileFilter(new FileNameExtensionFilter("Imagenes", "jpg", "jpeg", "png"));
        if (fcImg.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            ubiImagen = fcImg.getSelectedFile().getAbsolutePath();
        }
        Musica m = new Musica(nombre, artista, duracion, ubiImagen, genero, audio.getAbsolutePath());
        modelo.addElement(m);
        guardarLista();
    }
    private void seleccionarCancion() {
        Musica c = lista.getSelectedValue();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Primero elige una cancion de la lista.");
            return;
        }
        seleccionada = c;
        mostrarCancion(c);
    }
    private void mostrarCancion(Musica c) {
        lblNombre.setText(c.getNombrecan());
        lblArtista.setText(c.getArtista());
        lblGenero.setText("Genero: " + c.getGenero());
        lblDuracion.setText("Duracion: " + c.getDuracionFormateada());
        File img = new File(c.getUbiImagen());
        if (!c.getUbiImagen().isEmpty() && img.exists()) {
            Image escalada = new ImageIcon(c.getUbiImagen()).getImage().getScaledInstance(194, 194, Image.SCALE_SMOOTH);
            lblPortada.setIcon(new ImageIcon(escalada));
            lblPortada.setText("");
        } else {
            lblPortada.setIcon(null);
            lblPortada.setText("Sin portada");
        }
    }
    private void limpiarInfo() {
        seleccionada = null;
        lblNombre.setText("Nombre: ");
        lblArtista.setText("Artista: ");
        lblGenero.setText("Genero: ");
        lblDuracion.setText("Duracion: ");
        lblPortada.setIcon(null);
        lblPortada.setText("Sin portada");
    }
    private void reproducir() {
        if (seleccionada == null) {
            JOptionPane.showMessageDialog(this, "Selecciona una cancion con el boton Select.");
            return;
        }
        try {
            reproductor.play(seleccionada);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se pudo reproducir: " + ex.getMessage());
        }
    }
    private void eliminarCancion() {
        int indice = lista.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "Elige en la lista la cancion que quieres eliminar");
            return;
        }
        Musica c = modelo.get(indice);
        int resp = JOptionPane.showConfirmDialog(this,"Eliminar \""+c.getNombrecan()+"\" de la lista?","Eliminar", JOptionPane.YES_NO_OPTION);
        if (resp != JOptionPane.YES_OPTION) return;
        if (reproductor.esLaActual(c)) reproductor.cerrar();
        if (c == seleccionada) limpiarInfo();
        modelo.remove(indice);
        guardarLista();
    }
    private void guardarLista() {
        ArrayList<Musica> canciones = new ArrayList<>();
        for (int i = 0; i < modelo.size(); i++) {
            canciones.add(modelo.get(i));
        }
        try {
            archivo.guardar(canciones);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }
    private void cargarLista() {
        try {
            for (Musica m : archivo.cargar()) {
                modelo.addElement(m);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar: " + ex.getMessage());
        }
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
