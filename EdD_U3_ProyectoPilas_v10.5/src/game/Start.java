/*
Equipo ARC:
    Fernando Ivan Delgado Jimenez - 23550321
    Carlos Villalobos Gonzalez - 23550322    
    Edwin David Morales Guevara - 23550323
    
--- Grupo: C
--- Fecha: 08/10/2024
--- Estructura de Datos: Proyecto - Pilas
 */
package game;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import java.awt.Graphics;

/*
Clase Start: JFrame que nos muestra la pantalla inicial con la que interactua el usuario
 */

public class Start extends javax.swing.JFrame {

    //Imagen de fondo
    private Image background_imagen;

    //Inicializacion de los componentes. Colocacion de la imagen de fondo
    public Start() {
        initComponents();
        setLocationRelativeTo(null);
        setbackground_Panel("src/designs/FondoStart(480x480).png", panelStart);
    }

    public void setbackground_Panel(String ruta_imagen, JPanel panelStart) {
        panelStart.setOpaque(false);
        background_imagen = new ImageIcon(ruta_imagen).getImage();
        panelStart.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelStart = new javax.swing.JPanel(){

            @Override
            public void paintComponent(Graphics g){
                int width = this.getSize().width;
                int height = this.getSize().height;

                if (background_imagen != null){
                    g.drawImage(background_imagen, 0, 0, width, height, null);
                }
                super.paintComponent(g);
            }
        };
        lbl1 = new javax.swing.JLabel();
        btnFacil = new javax.swing.JButton();
        btnMedio = new javax.swing.JButton();
        btnDificil = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/ARClogo130.png"))); // NOI18N

        btnFacil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/btnFacil96x42.png"))); // NOI18N
        btnFacil.setBorder(null);
        btnFacil.setBorderPainted(false);
        btnFacil.setContentAreaFilled(false);
        btnFacil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacilActionPerformed(evt);
            }
        });

        btnMedio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/btnMedio96x42.png"))); // NOI18N
        btnMedio.setBorder(null);
        btnMedio.setBorderPainted(false);
        btnMedio.setContentAreaFilled(false);
        btnMedio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMedioActionPerformed(evt);
            }
        });

        btnDificil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/btnDificil96x42.png"))); // NOI18N
        btnDificil.setBorder(null);
        btnDificil.setBorderPainted(false);
        btnDificil.setContentAreaFilled(false);
        btnDificil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDificilActionPerformed(evt);
            }
        });

        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/btnSalir96x42.png"))); // NOI18N
        btnSalir.setBorder(null);
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelStartLayout = new javax.swing.GroupLayout(panelStart);
        panelStart.setLayout(panelStartLayout);
        panelStartLayout.setHorizontalGroup(
            panelStartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelStartLayout.createSequentialGroup()
                .addContainerGap(94, Short.MAX_VALUE)
                .addGroup(panelStartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelStartLayout.createSequentialGroup()
                        .addGroup(panelStartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnMedio)
                            .addComponent(btnFacil)
                            .addComponent(btnDificil)
                            .addComponent(btnSalir))
                        .addGap(185, 185, 185))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelStartLayout.createSequentialGroup()
                        .addComponent(lbl1)
                        .addGap(85, 85, 85))))
        );
        panelStartLayout.setVerticalGroup(
            panelStartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelStartLayout.createSequentialGroup()
                .addContainerGap(51, Short.MAX_VALUE)
                .addComponent(lbl1)
                .addGap(18, 18, 18)
                .addComponent(btnFacil)
                .addGap(18, 18, 18)
                .addComponent(btnMedio)
                .addGap(18, 18, 18)
                .addComponent(btnDificil)
                .addGap(18, 18, 18)
                .addComponent(btnSalir)
                .addGap(50, 50, 50))
        );

        getContentPane().add(panelStart, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 480, 480));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnFacilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacilActionPerformed
        //Seleccion del menu: Se llama al JFrame Level1. El JFrame actual desaparece.
        Level1 level1 = new Level1();
        level1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnFacilActionPerformed

    private void btnMedioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMedioActionPerformed
        //Seleccion del menu: Se llama al JFrame Level2. El JFrame actual desaparece.
        Level2 level2 = new Level2();
        level2.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnMedioActionPerformed

    private void btnDificilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDificilActionPerformed
        //Seleccion del menu: Se llama al JFrame Level3. El JFrame actual desaparece.
        Level3 level3 = new Level3();
        level3.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDificilActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        //Seleccion del menu: Se cierra el programa
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Start().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDificil;
    private javax.swing.JButton btnFacil;
    private javax.swing.JButton btnMedio;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel lbl1;
    private javax.swing.JPanel panelStart;
    // End of variables declaration//GEN-END:variables
}
