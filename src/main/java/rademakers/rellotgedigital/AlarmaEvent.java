/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rademakers.rellotgedigital;

import java.util.EventObject;

/**
 *
 * @author Usuario
 */
public class AlarmaEvent extends EventObject {
    private String missatgeAlarma;
    
    public AlarmaEvent (Object source, String missatgeAlarma) {
        super(source);
        this.missatgeAlarma = missatgeAlarma;
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }
    
}
