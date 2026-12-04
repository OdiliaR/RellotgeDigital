/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rademakers.rellotgedigital;

import java.io.Serializable;
import java.time.LocalTime;

/**
 *
 * @author Usuario
 */
public class Alarma implements Serializable {
    private LocalTime horaAlarma;
    private boolean alarmaActivada;

    public Alarma() {
    }

    public Alarma(LocalTime horaAlarma, boolean alarmaActivada) {
        this.horaAlarma = horaAlarma;
        this.alarmaActivada = alarmaActivada;
    }

    public LocalTime getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(LocalTime horaAlarma) {
        this.horaAlarma = horaAlarma;
    }

    public boolean isAlarmaActivada() {
        return alarmaActivada;
    }

    public void setAlarmaActivada(boolean alarmaActivada) {
        this.alarmaActivada = alarmaActivada;
    }
    
    
}

