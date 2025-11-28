package com.zudio;

import javax.swing.*;

public class ZudioMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
