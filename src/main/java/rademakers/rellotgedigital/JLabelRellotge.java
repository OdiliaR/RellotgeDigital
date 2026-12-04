/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rademakers.rellotgedigital;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 *
 * @author Usuario
 */
public class JLabelRellotge extends JLabel implements Serializable {

    private boolean format24h = true;
    private boolean alarmaActivada = false;
    private int horaAlarma;
    private int minutAlarma;
    private String missatgeAlarma="Alarma!";
    private List<AlarmaListener> listeners = new ArrayList<AlarmaListener>();
    private boolean alarmaJaHaSonat = false;
    
    public JLabelRellotge() {
        actualitzarHora();
        Timer t = new Timer(1000, e -> actualitzarHora());
        t.start();
    }

    private void actualitzarHora() {
        LocalTime rellotge = LocalTime.now();
        String formatHora = format24h?  "HH:mm:ss":"hh:mm:ss";
        DateTimeFormatter temps =  DateTimeFormatter.ofPattern(formatHora); //www.w3schools.com/java/java_date
        String texte;
        
        if (format24h) {
            texte = rellotge.format(temps);
        }else{
            boolean esMati=true;
            if (rellotge.getHour() >= 12) {
                esMati=false;
            }
            String matiVespre = esMati? "AM":"PM"; 
            texte = rellotge.format(temps)+ " " + matiVespre;
        }
        this.setText(texte);
        
        if (alarmaActivada && rellotge.getHour()==horaAlarma && rellotge.getMinute()==minutAlarma) {
            if (!alarmaJaHaSonat) {
                avisarListeners();
                alarmaJaHaSonat = true;
            }    
        }else {
            alarmaJaHaSonat = false;
        }
    }

    public boolean isFormat24h() {
        return format24h;
    }

    public void setFormat24h(boolean format24h) {
        this.format24h = format24h;
        actualitzarHora();
    }

    public boolean isAlarmaActivada() {
        return alarmaActivada;
    }

    public void setAlarmaActivada(boolean alarmaActivada) {
        this.alarmaActivada = alarmaActivada;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma>23 || horaAlarma<0) {
            throw new IllegalArgumentException("Hora entre 0 i 23");
        }
        this.horaAlarma = horaAlarma;
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma > 59 || minutAlarma < 0) {
            throw new IllegalArgumentException("Minuts entre 0 i 59");
        }
        this.minutAlarma = minutAlarma;
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        this.missatgeAlarma = missatgeAlarma;
    }
    
    public void addAlarmaListener (AlarmaListener listener){
        listeners.add(listener);
    }
    
    public void removeAlarmaListener (AlarmaListener listener) {
        listeners.remove(listener);
    }
    
    private void avisarListeners(){
        AlarmaEvent alarma = new AlarmaEvent(this, this.missatgeAlarma);
        for (AlarmaListener listener:listeners) {
            listener.alarmaSonat(alarma);
        }
    }
}
