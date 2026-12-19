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
import java.awt.Graphics;

import javax.swing.JPanel;
import proyecto.DefineButton;
import proyecto.Juego;

/*
Clase Level2: JFrame donde se encuentra el nivel 2 (Medio) del videojuego. Se cuenta con 5 frascos y 4 colores.
 */
public class Level2 extends javax.swing.JFrame {

    //Imagen de fondo.
    private Image background_imagen;
    private Image background_imagen1;

    private final int MAXCAPACITY = 5; //Cantidad maxima de colores en un frasco.
    private final int NUMBEROFCOLORS = 4;  //Cantidad de colores diferentes.
    private Juego juego2 = new Juego(MAXCAPACITY, NUMBEROFCOLORS); //Instanciar la clase juego
    private JPanel[] panels; //Arreglo con los JPanel de los frascos
    private DefineButton defineButton; //Instanciar la clase DefineButton

    public Level2() {
        //Inicializacion de los componentes. Imagenes de fondo.
        initComponents();
        setLocationRelativeTo(null);
        setbackground_Panel("src/designs/FondoMedio480x480.png", FondoMedio);
        setbackground_Panel1("src/designs/FondoConsola480x480.png", FondoMedioConsola);

        panels = new JPanel[]{V1, V2, V3, V4, V5}; //Añadir los JPanel de la clase al arreglo.
        //Declarar la clase definebutton y se argumenta con la clase juego y componente JTextArea donde se muestran las operaciones.
        defineButton = new DefineButton(juego2, Consola1);
        defineButton.setButtonList(panels);
        juego2.fillVials(); //Añadir los botones a la pila de botones y asignarles un color.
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
        FondoMedio = new javax.swing.JPanel(){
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
        fondoLBL6 = new javax.swing.JLabel();
        V1 = new javax.swing.JPanel();
        b25 = new javax.swing.JButton();
        b23 = new javax.swing.JButton();
        b24 = new javax.swing.JButton();
        b22 = new javax.swing.JButton();
        b21 = new javax.swing.JButton();
        VV2 = new javax.swing.JPanel();
        fondoLBL7 = new javax.swing.JLabel();
        V2 = new javax.swing.JPanel();
        b45 = new javax.swing.JButton();
        b43 = new javax.swing.JButton();
        b44 = new javax.swing.JButton();
        b42 = new javax.swing.JButton();
        b41 = new javax.swing.JButton();
        VV3 = new javax.swing.JPanel();
        fondoLBL8 = new javax.swing.JLabel();
        V3 = new javax.swing.JPanel();
        b30 = new javax.swing.JButton();
        b28 = new javax.swing.JButton();
        b29 = new javax.swing.JButton();
        b27 = new javax.swing.JButton();
        b26 = new javax.swing.JButton();
        VV4 = new javax.swing.JPanel();
        fondoLBL9 = new javax.swing.JLabel();
        V4 = new javax.swing.JPanel();
        b50 = new javax.swing.JButton();
        b48 = new javax.swing.JButton();
        b49 = new javax.swing.JButton();
        b47 = new javax.swing.JButton();
        b46 = new javax.swing.JButton();
        VV5 = new javax.swing.JPanel();
        fondoLBL5 = new javax.swing.JLabel();
        V5 = new javax.swing.JPanel();
        b55 = new javax.swing.JButton();
        b53 = new javax.swing.JButton();
        b54 = new javax.swing.JButton();
        b52 = new javax.swing.JButton();
        b51 = new javax.swing.JButton();
        FondoMedioConsola = new javax.swing.JPanel(){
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

        fondoLBL6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfM110x270.png"))); // NOI18N

        V1.setOpaque(false);
        V1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b25.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b25.setRolloverEnabled(false);
        V1.add(b25, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 60, 40));

        b23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b23.setRolloverEnabled(false);
        V1.add(b23, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 60, 40));

        b24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b24.setRolloverEnabled(false);
        V1.add(b24, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 60, 40));

        b22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b22.setRolloverEnabled(false);
        V1.add(b22, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 60, 50));

        b21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b21.setRolloverEnabled(false);
        V1.add(b21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 60, 50));

        javax.swing.GroupLayout VV1Layout = new javax.swing.GroupLayout(VV1);
        VV1.setLayout(VV1Layout);
        VV1Layout.setHorizontalGroup(
            VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV1Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL6)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV1Layout.setVerticalGroup(
            VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV1Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL6)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 110, 270));

        VV2.setOpaque(false);

        fondoLBL7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfM110x270.png"))); // NOI18N

        V2.setOpaque(false);
        V2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b45.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b45.setRolloverEnabled(false);
        V2.add(b45, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 60, 40));

        b43.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b43.setRolloverEnabled(false);
        V2.add(b43, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 60, 40));

        b44.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b44.setRolloverEnabled(false);
        V2.add(b44, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 60, 40));

        b42.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b42.setRolloverEnabled(false);
        V2.add(b42, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 60, 50));

        b41.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b41.setRolloverEnabled(false);
        V2.add(b41, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 60, 50));

        javax.swing.GroupLayout VV2Layout = new javax.swing.GroupLayout(VV2);
        VV2.setLayout(VV2Layout);
        VV2Layout.setHorizontalGroup(
            VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL7)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV2Layout.setVerticalGroup(
            VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL7)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 0, 110, 270));

        VV3.setOpaque(false);

        fondoLBL8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfM110x270.png"))); // NOI18N

        V3.setOpaque(false);
        V3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b30.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b30.setRolloverEnabled(false);
        V3.add(b30, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 60, 40));

        b28.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b28.setRolloverEnabled(false);
        V3.add(b28, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 60, 40));

        b29.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b29.setRolloverEnabled(false);
        V3.add(b29, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 60, 40));

        b27.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b27.setRolloverEnabled(false);
        V3.add(b27, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 60, 50));

        b26.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b26.setRolloverEnabled(false);
        V3.add(b26, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 60, 50));

        javax.swing.GroupLayout VV3Layout = new javax.swing.GroupLayout(VV3);
        VV3.setLayout(VV3Layout);
        VV3Layout.setHorizontalGroup(
            VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL8)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV3Layout.setVerticalGroup(
            VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL8)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 110, 270));

        VV4.setOpaque(false);

        fondoLBL9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfM110x270.png"))); // NOI18N

        V4.setOpaque(false);
        V4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b50.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b50.setRolloverEnabled(false);
        V4.add(b50, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 60, 40));

        b48.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b48.setRolloverEnabled(false);
        V4.add(b48, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 60, 40));

        b49.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b49.setRolloverEnabled(false);
        V4.add(b49, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 60, 40));

        b47.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b47.setRolloverEnabled(false);
        V4.add(b47, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 60, 50));

        b46.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b46.setRolloverEnabled(false);
        V4.add(b46, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 60, 50));

        javax.swing.GroupLayout VV4Layout = new javax.swing.GroupLayout(VV4);
        VV4.setLayout(VV4Layout);
        VV4Layout.setHorizontalGroup(
            VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL9)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV4Layout.setVerticalGroup(
            VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL9)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV4, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, -1, 270));

        VV5.setOpaque(false);

        fondoLBL5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfM110x270.png"))); // NOI18N

        V5.setOpaque(false);
        V5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b55.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b55.setRolloverEnabled(false);
        V5.add(b55, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 60, 40));

        b53.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b53.setRolloverEnabled(false);
        V5.add(b53, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 60, 40));

        b54.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b54.setRolloverEnabled(false);
        V5.add(b54, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 60, 40));

        b52.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b52.setRolloverEnabled(false);
        V5.add(b52, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 60, 50));

        b51.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        b51.setRolloverEnabled(false);
        V5.add(b51, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 60, 50));

        javax.swing.GroupLayout VV5Layout = new javax.swing.GroupLayout(VV5);
        VV5.setLayout(VV5Layout);
        VV5Layout.setHorizontalGroup(
            VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV5Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL5)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV5Layout.setVerticalGroup(
            VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV5Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL5)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV5, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, 110, 270));

        javax.swing.GroupLayout FondoMedioLayout = new javax.swing.GroupLayout(FondoMedio);
        FondoMedio.setLayout(FondoMedioLayout);
        FondoMedioLayout.setHorizontalGroup(
            FondoMedioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoMedioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelMesa, javax.swing.GroupLayout.DEFAULT_SIZE, 564, Short.MAX_VALUE)
                .addContainerGap())
        );
        FondoMedioLayout.setVerticalGroup(
            FondoMedioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoMedioLayout.createSequentialGroup()
                .addContainerGap(338, Short.MAX_VALUE)
                .addComponent(panelMesa, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelGridLayout.add(FondoMedio);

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

        javax.swing.GroupLayout FondoMedioConsolaLayout = new javax.swing.GroupLayout(FondoMedioConsola);
        FondoMedioConsola.setLayout(FondoMedioConsolaLayout);
        FondoMedioConsolaLayout.setHorizontalGroup(
            FondoMedioConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoMedioConsolaLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(btnMenu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalir)
                .addGap(32, 32, 32))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoMedioConsolaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnReiniciar)
                .addGap(237, 237, 237))
            .addGroup(FondoMedioConsolaLayout.createSequentialGroup()
                .addGap(110, 110, 110)
                .addComponent(ScrollConsola1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(116, Short.MAX_VALUE))
        );
        FondoMedioConsolaLayout.setVerticalGroup(
            FondoMedioConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoMedioConsolaLayout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(ScrollConsola1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FondoMedioConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnSalir)
                    .addGroup(FondoMedioConsolaLayout.createSequentialGroup()
                        .addComponent(btnReiniciar)
                        .addGap(217, 217, 217)
                        .addComponent(btnMenu)))
                .addGap(52, 52, 52))
        );

        panelGridLayout.add(FondoMedioConsola);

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
        //Seleccion del menu: Se cierra el programa
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        juego2.mixVials(); //Mezcla los colores de los botones dentro de una misma pila.
        defineButton.imprimirAyuda(Consola1); //Imprimir mensaje de error en el JTextArea.
    }//GEN-LAST:event_btnReiniciarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Level2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea Consola1;
    private javax.swing.JPanel FondoMedio;
    private javax.swing.JPanel FondoMedioConsola;
    private javax.swing.JScrollPane ScrollConsola1;
    private javax.swing.JPanel V1;
    private javax.swing.JPanel V2;
    private javax.swing.JPanel V3;
    private javax.swing.JPanel V4;
    private javax.swing.JPanel V5;
    private javax.swing.JPanel VV1;
    private javax.swing.JPanel VV2;
    private javax.swing.JPanel VV3;
    private javax.swing.JPanel VV4;
    private javax.swing.JPanel VV5;
    private javax.swing.JButton b21;
    private javax.swing.JButton b22;
    private javax.swing.JButton b23;
    private javax.swing.JButton b24;
    private javax.swing.JButton b25;
    private javax.swing.JButton b26;
    private javax.swing.JButton b27;
    private javax.swing.JButton b28;
    private javax.swing.JButton b29;
    private javax.swing.JButton b30;
    private javax.swing.JButton b41;
    private javax.swing.JButton b42;
    private javax.swing.JButton b43;
    private javax.swing.JButton b44;
    private javax.swing.JButton b45;
    private javax.swing.JButton b46;
    private javax.swing.JButton b47;
    private javax.swing.JButton b48;
    private javax.swing.JButton b49;
    private javax.swing.JButton b50;
    private javax.swing.JButton b51;
    private javax.swing.JButton b52;
    private javax.swing.JButton b53;
    private javax.swing.JButton b54;
    private javax.swing.JButton b55;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel fondoLBL5;
    private javax.swing.JLabel fondoLBL6;
    private javax.swing.JLabel fondoLBL7;
    private javax.swing.JLabel fondoLBL8;
    private javax.swing.JLabel fondoLBL9;
    private javax.swing.JPanel panelGridLayout;
    private javax.swing.JPanel panelMesa;
    // End of variables declaration//GEN-END:variables
}
