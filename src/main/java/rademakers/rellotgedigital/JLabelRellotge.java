/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rademakers.rellotgedigital;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;

/**
 *
 * @author Usuario
 */
public class JLabelRellotge extends JLabel implements Serializable {

    public JLabelRellotge() {
        LocalTime reloj = LocalTime.now();
        DateTimeFormatter formatHora= DateTimeFormatter.ofPattern("HH:mm:ss"); //www.w3schools.com/java/java_date
        this.setText(reloj.format(formatHora));
        
    }
    
    
    
}
