package com.zapateria.zapateria;

import com.zapateria.zapateria.gui.FrameMenu;

public class Zapateria {

    public static void main(String[] args) {
//        System.out.print("yuju");
        java.awt.EventQueue.invokeLater(() -> {
            new FrameMenu().setVisible(true);
        });
    }
}
