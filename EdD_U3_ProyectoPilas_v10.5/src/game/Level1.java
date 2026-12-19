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
import javax.swing.JTextArea;

import proyecto.Juego;
import proyecto.DefineButton;

/*
Clase Level1: JFrame donde se encuentra el nivel 1 (Facil) del videojuego. Se cuenta con 4 frascos y 3 colores.
 */
public class Level1 extends javax.swing.JFrame {

    //Imagen de fondo.
    private Image background_imagen;
    private Image background_imagen1;

    private final int MAXCAPACITY = 5; //Cantidad maxima de colores en un frasco.
    private final int NUMBEROFCOLORS = 3; //Cantidad de colores diferentes.
    private Juego juego = new Juego(MAXCAPACITY, NUMBEROFCOLORS); //Instanciar la clase juego
    private JPanel[] panels; //Arreglo con los JPanel de los frascos
    private DefineButton defineButton; //Instanciar la clase DefineButton

    public Level1() {
        //Inicializacion de los componentes. Imagenes de fondo.
        initComponents();
        setLocationRelativeTo(null);
        setbackground_Panel("src/designs/FondoFacil480x480.png", FondoFacil);
        setbackground_Panel1("src/designs/FondoConsola480x480.png", FondoFacilConsola);

        panels = new JPanel[]{V1, V2, V3, V4}; //Añadir los JPanel de la clase al arreglo.
        //Declarar la clase definebutton y se argumenta con la clase juego y componente JTextArea donde se muestran las operaciones.
        defineButton = new DefineButton(juego, Consola1);
        defineButton.setButtonList(panels);
        juego.fillVials(); //Añadir los botones a la pila de botones y asignarles un color.

    }

    //Imagen de fondo.
    public void setbackground_Panel(String ruta_imagen, JPanel Fondo) {
        Fondo.setOpaque(false);
        background_imagen = new ImageIcon(ruta_imagen).getImage();
        Fondo.repaint();
    }

    public void setbackground_Panel1(String ruta_imagen, JPanel Fondo) {
        Fondo.setOpaque(false);
        background_imagen1 = new ImageIcon(ruta_imagen).getImage();
        Fondo.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelGridLayout = new javax.swing.JPanel();
        FondoFacil = new javax.swing.JPanel(){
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
        panelMesa = new javax.swing.JPanel();
        VV1 = new javax.swing.JPanel();
        fondoLBL = new javax.swing.JLabel();
        V1 = new javax.swing.JPanel();
        b5 = new javax.swing.JButton();
        b3 = new javax.swing.JButton();
        b4 = new javax.swing.JButton();
        b2 = new javax.swing.JButton();
        b1 = new javax.swing.JButton();
        VV2 = new javax.swing.JPanel();
        fondoLBL1 = new javax.swing.JLabel();
        V2 = new javax.swing.JPanel();
        b10 = new javax.swing.JButton();
        b8 = new javax.swing.JButton();
        b9 = new javax.swing.JButton();
        b7 = new javax.swing.JButton();
        b6 = new javax.swing.JButton();
        VV3 = new javax.swing.JPanel();
        fondoLBL2 = new javax.swing.JLabel();
        V3 = new javax.swing.JPanel();
        b15 = new javax.swing.JButton();
        b13 = new javax.swing.JButton();
        b14 = new javax.swing.JButton();
        b12 = new javax.swing.JButton();
        b11 = new javax.swing.JButton();
        VV4 = new javax.swing.JPanel();
        fondoLBL3 = new javax.swing.JLabel();
        V4 = new javax.swing.JPanel();
        b20 = new javax.swing.JButton();
        b18 = new javax.swing.JButton();
        b19 = new javax.swing.JButton();
        b17 = new javax.swing.JButton();
        b16 = new javax.swing.JButton();
        FondoFacilConsola = new javax.swing.JPanel(){
            @Override
            public void paintComponent(Graphics g){
                int width = this.getSize().width;
                int height = this.getSize().height;

                if (background_imagen1 != null){
                    g.drawImage(background_imagen1, 0, 0, width, height, null);
                }
                super.paintComponent(g);
            }
        };
        btnReiniciar = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        ScrollConsola1 = new javax.swing.JScrollPane();
        Consola1 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelGridLayout.setLayout(new java.awt.GridLayout(1, 0));

        panelMesa.setOpaque(false);
        panelMesa.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        VV1.setOpaque(false);

        fondoLBL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/Flask2FR145X258.png"))); // NOI18N

        V1.setOpaque(false);
        V1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b5.setRolloverEnabled(false);
        V1.add(b5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 70, 40));

        b3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b3.setRolloverEnabled(false);
        V1.add(b3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 70, 40));

        b4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b4.setRolloverEnabled(false);
        V1.add(b4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 70, 40));

        b2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b2.setRolloverEnabled(false);
        V1.add(b2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 70, 40));

        b1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b1.setRolloverEnabled(false);
        V1.add(b1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 70, 50));

        javax.swing.GroupLayout VV1Layout = new javax.swing.GroupLayout(VV1);
        VV1.setLayout(VV1Layout);
        VV1Layout.setHorizontalGroup(
            VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV1Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV1Layout.setVerticalGroup(
            VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV1Layout.createSequentialGroup()
                .addComponent(V1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV1Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 140, 270));

        VV2.setOpaque(false);

        fondoLBL1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/Flask2FR145X258.png"))); // NOI18N

        V2.setOpaque(false);
        V2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b10.setRolloverEnabled(false);
        V2.add(b10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 70, 40));

        b8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b8.setRolloverEnabled(false);
        V2.add(b8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 70, 40));

        b9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b9.setRolloverEnabled(false);
        V2.add(b9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 70, 40));

        b7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b7.setRolloverEnabled(false);
        V2.add(b7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 70, 40));

        b6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b6.setRolloverEnabled(false);
        V2.add(b6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 70, 50));

        javax.swing.GroupLayout VV2Layout = new javax.swing.GroupLayout(VV2);
        VV2.setLayout(VV2Layout);
        VV2Layout.setHorizontalGroup(
            VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV2Layout.setVerticalGroup(
            VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV2Layout.createSequentialGroup()
                .addComponent(V2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 140, 270));

        VV3.setOpaque(false);

        fondoLBL2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/Flask2FR145X258.png"))); // NOI18N

        V3.setOpaque(false);
        V3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b15.setRolloverEnabled(false);
        V3.add(b15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 70, 40));

        b13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b13.setRolloverEnabled(false);
        b13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b13ActionPerformed(evt);
            }
        });
        V3.add(b13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 70, 40));

        b14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b14.setRolloverEnabled(false);
        V3.add(b14, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 70, 40));

        b12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b12.setRolloverEnabled(false);
        V3.add(b12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 70, 40));

        b11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b11.setRolloverEnabled(false);
        V3.add(b11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 70, 50));

        javax.swing.GroupLayout VV3Layout = new javax.swing.GroupLayout(VV3);
        VV3.setLayout(VV3Layout);
        VV3Layout.setHorizontalGroup(
            VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL2, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV3Layout.setVerticalGroup(
            VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV3Layout.createSequentialGroup()
                .addComponent(V3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL2, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 140, 270));

        VV4.setOpaque(false);

        fondoLBL3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/Flask2FR145X258.png"))); // NOI18N

        V4.setOpaque(false);
        V4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b20.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b20.setRolloverEnabled(false);
        V4.add(b20, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 70, 40));

        b18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b18.setRolloverEnabled(false);
        V4.add(b18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 70, 40));

        b19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b19.setRolloverEnabled(false);
        V4.add(b19, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 70, 40));

        b17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b17.setRolloverEnabled(false);
        V4.add(b17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 70, 40));

        b16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b16.setRolloverEnabled(false);
        V4.add(b16, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 70, 50));

        javax.swing.GroupLayout VV4Layout = new javax.swing.GroupLayout(VV4);
        VV4.setLayout(VV4Layout);
        VV4Layout.setHorizontalGroup(
            VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL3, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV4Layout.setVerticalGroup(
            VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV4Layout.createSequentialGroup()
                .addComponent(V4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL3, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 0, 140, 270));

        javax.swing.GroupLayout FondoFacilLayout = new javax.swing.GroupLayout(FondoFacil);
        FondoFacil.setLayout(FondoFacilLayout);
        FondoFacilLayout.setHorizontalGroup(
            FondoFacilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoFacilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelMesa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        FondoFacilLayout.setVerticalGroup(
            FondoFacilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoFacilLayout.createSequentialGroup()
                .addContainerGap(338, Short.MAX_VALUE)
                .addComponent(panelMesa, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelGridLayout.add(FondoFacil);

        btnReiniciar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/BtnHelp96x42.png"))); // NOI18N
        btnReiniciar.setBorder(null);
        btnReiniciar.setBorderPainted(false);
        btnReiniciar.setContentAreaFilled(false);
        btnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciarActionPerformed(evt);
            }
        });

        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/btnMenu96x42.png"))); // NOI18N
        btnMenu.setBorder(null);
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/btnSalir256x48.png"))); // NOI18N
        btnSalir.setBorder(null);
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        ScrollConsola1.setBackground(new java.awt.Color(255, 255, 255));
        ScrollConsola1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollConsola1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        Consola1.setBackground(new java.awt.Color(0, 0, 0));
        Consola1.setColumns(20);
        Consola1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Consola1.setForeground(new java.awt.Color(0, 255, 0));
        Consola1.setRows(5);
        Consola1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 0), 5));
        ScrollConsola1.setViewportView(Consola1);

        javax.swing.GroupLayout FondoFacilConsolaLayout = new javax.swing.GroupLayout(FondoFacilConsola);
        FondoFacilConsola.setLayout(FondoFacilConsolaLayout);
        FondoFacilConsolaLayout.setHorizontalGroup(
            FondoFacilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoFacilConsolaLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(btnMenu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalir)
                .addGap(32, 32, 32))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoFacilConsolaLayout.createSequentialGroup()
                .addContainerGap(108, Short.MAX_VALUE)
                .addGroup(FondoFacilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoFacilConsolaLayout.createSequentialGroup()
                        .addComponent(btnReiniciar)
                        .addGap(237, 237, 237))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoFacilConsolaLayout.createSequentialGroup()
                        .addComponent(ScrollConsola1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(118, 118, 118))))
        );
        FondoFacilConsolaLayout.setVerticalGroup(
            FondoFacilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoFacilConsolaLayout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(ScrollConsola1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FondoFacilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnSalir)
                    .addGroup(FondoFacilConsolaLayout.createSequentialGroup()
                        .addComponent(btnReiniciar)
                        .addGap(217, 217, 217)
                        .addComponent(btnMenu)))
                .addGap(52, 52, 52))
        );

        panelGridLayout.add(FondoFacilConsola);

        getContentPane().add(panelGridLayout, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        //Seleccion del menu: Se llama al JFrame Start. El JFrame actual desaparece.
        Start start = new Start();
        start.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnMenuActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        //Seleccion del menu: Se cierra el programa.
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        juego.mixVials(); //Mezcla los colores de los botones dentro de una misma pila.
        defineButton.imprimirAyuda(Consola1); //Imprimir mensaje de error en el JTextArea.
    }//GEN-LAST:event_btnReiniciarActionPerformed

    private void b13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b13ActionPerformed

    }//GEN-LAST:event_b13ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Level1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea Consola1;
    private javax.swing.JPanel FondoFacil;
    private javax.swing.JPanel FondoFacilConsola;
    private javax.swing.JScrollPane ScrollConsola1;
    private javax.swing.JPanel V1;
    private javax.swing.JPanel V2;
    private javax.swing.JPanel V3;
    private javax.swing.JPanel V4;
    private javax.swing.JPanel VV1;
    private javax.swing.JPanel VV2;
    private javax.swing.JPanel VV3;
    private javax.swing.JPanel VV4;
    private javax.swing.JButton b1;
    private javax.swing.JButton b10;
    private javax.swing.JButton b11;
    private javax.swing.JButton b12;
    private javax.swing.JButton b13;
    private javax.swing.JButton b14;
    private javax.swing.JButton b15;
    private javax.swing.JButton b16;
    private javax.swing.JButton b17;
    private javax.swing.JButton b18;
    private javax.swing.JButton b19;
    private javax.swing.JButton b2;
    private javax.swing.JButton b20;
    private javax.swing.JButton b3;
    private javax.swing.JButton b4;
    private javax.swing.JButton b5;
    private javax.swing.JButton b6;
    private javax.swing.JButton b7;
    private javax.swing.JButton b8;
    private javax.swing.JButton b9;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel fondoLBL;
    private javax.swing.JLabel fondoLBL1;
    private javax.swing.JLabel fondoLBL2;
    private javax.swing.JLabel fondoLBL3;
    private javax.swing.JPanel panelGridLayout;
    private javax.swing.JPanel panelMesa;
    // End of variables declaration//GEN-END:variables
}
