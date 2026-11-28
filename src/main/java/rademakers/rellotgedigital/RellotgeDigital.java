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
        mainFrame.add(new JLabelRellotge());
        mainFrame.pack(); //Adapta el tamany de la finestra al contingut
        mainFrame.setVisible(true);
    }
}
