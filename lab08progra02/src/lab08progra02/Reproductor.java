/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab08progra02;

import javax.sound.sampled.*;
import java.io.File;
public class Reproductor {
    private Clip clip;
    private long posicionPausa;
    private Musica actual;
    public void play(Musica c) throws Exception {
        if (c != actual){
            if (clip != null) clip.close();
            AudioInputStream ais = AudioSystem.getAudioInputStream(new File(c.getUbiaudio()));
            clip = AudioSystem.getClip();
            clip.open(ais);
            actual = c;
            posicionPausa = 0;
        }
        clip.setMicrosecondPosition(posicionPausa);
        clip.start();
    }
    public void pause() {
        if (clip != null && clip.isRunning()) {
            posicionPausa = clip.getMicrosecondPosition();
            clip.stop();
        }
    }
    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.setMicrosecondPosition(0);
        }
        posicionPausa = 0;
    }
    public boolean esLaActual(Musica c) {
        return c == actual;
    }
    public void cerrar() { 
        stop();
        if (clip != null) clip.close();
        clip = null;
        actual = null;
    }
}
