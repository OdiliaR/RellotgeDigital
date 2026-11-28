/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rademakers.rellotgedigital;

import java.io.Serializable;
import java.time.LocalTime;
import javax.swing.JLabel;

/**
 *
 * @author Usuario
 */
public class JLabelRellotge extends JLabel implements Serializable {

    public JLabelRellotge() {
        this.setText("00:00:00");
        LocalTime reloj = LocalTime.now();
        this.setText(reloj.toString());
    }
    
    
    
}
