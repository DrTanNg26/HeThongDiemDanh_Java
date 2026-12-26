/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.utt.diemdanh;

import com.utt.diemdanh.ui.auth.FrmLogin;
import javax.swing.SwingUtilities;

/**
 *
 * @author Admin
 */
public class HeThongDiemDanh {
 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }

}
