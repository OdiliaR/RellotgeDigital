/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package rademakers.rellotgedigital;

import javax.swing.JFrame;

/**
 *
 * @author Usuario
 */
public class RellotgeDigital {

    public static void main(String[] args) {
        JFrame mainFrame= new JFrame();
        JLabelRellotge rellotge = new JLabelRellotge();
        rellotge.setAlarmaActivada(true);
        rellotge.setHoraAlarma(22);
        rellotge.setMinutAlarma(18);
        rellotge.addAlarmaListener(e -> System.out.print(e.getMissatgeAlarma()));
        mainFrame.add(rellotge);
        mainFrame.pack(); //Adapta el tamany de la finestra al contingut
        mainFrame.setVisible(true);
    }
}
