/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rademakers.rellotgedigital;

import java.util.EventListener;

/**
 *
 * @author Usuario
 */
public interface AlarmaListener extends EventListener {
    void alarmaSonat(AlarmaEvent alarma);
}
