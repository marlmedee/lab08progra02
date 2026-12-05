/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab08progra02;

import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author marlo
 */
public class Lab08progra02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception{
        Reproductor r = new Reproductor();
        Musica c = new Musica("Rehab","Amy Winehouse",0,"","Jazz", "C:\\Users\\marlo\\Downloads\\Amy_Winehouse_-_Rehab_(Audio).wav");
        r.play(c);
        Thread.sleep(5000);  
        r.pause();
        Thread.sleep(2000);   
        r.play(c);            
        Thread.sleep(5000);
        r.stop();
    }
    
}
