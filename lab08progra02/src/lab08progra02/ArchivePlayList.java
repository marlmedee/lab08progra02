
package lab08progra02;

import java.util.ArrayList;
import java.io.*;
public class ArchivePlayList {
    private final String ruta = "playlist.dat";
    public void guardar(ArrayList<Musica> lista) throws IOException {
        RandomAccessFile raf = new RandomAccessFile(ruta, "rw");
        raf.setLength(0); 
        for (Musica c : lista) {
            raf.writeUTF(c.getNombrecan());
            raf.writeUTF(c.getArtista());
            raf.writeLong(c.getDuracion());
            raf.writeUTF(c.getUbiImagen());
            raf.writeUTF(c.getGenero());
            raf.writeUTF(c.getUbiaudio());
        }
        raf.close();
    }
    public ArrayList<Musica> cargar() throws IOException {
        ArrayList<Musica> lista = new ArrayList<>();
        File f = new File(ruta);
        if (!f.exists()) return lista; 
        RandomAccessFile raf = new RandomAccessFile(f, "r");
        while (raf.getFilePointer() < raf.length()) {
            String nombrecan = raf.readUTF();
            String artista = raf.readUTF();
            long duracion = raf.readLong();
            String ubiImagen = raf.readUTF();
            String genero = raf.readUTF();
            String ubiaudio = raf.readUTF();
            lista.add(new Musica(nombrecan,artista,duracion,ubiImagen,genero,ubiaudio));
        }
        raf.close();
        return lista;
    }
}
