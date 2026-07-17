package br.com.snoosegosse.bibliotecajogos_a3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class JLabelImagem extends JLabel {
    
    private ImageIcon imagem;

    @Override
    public void setIcon(javax.swing.Icon icon) {
        if (icon instanceof ImageIcon imageIcon) {
            this.imagem = imageIcon;
        } else {
            this.imagem = null;
        }
        super.setIcon(icon);
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (imagem != null) {
            g.drawImage(imagem.getImage(), 0, 0, getWidth(), getHeight(), this);
        } else {
            super.paintComponent(g);
        }
    }
}
