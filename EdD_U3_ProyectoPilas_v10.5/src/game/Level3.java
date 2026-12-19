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
Clase Level3: JFrame donde se encuentra el nivel 3 (Dificil) del videojuego. Se cuenta con 6 frascos y 5 colores.
 */
public class Level3 extends javax.swing.JFrame {

    //Imagen de fondo.
    private Image background_imagen;
    private Image background_imagen1;

    private final int MAXCAPACITY = 5; //Cantidad maxima de colores en un frasco.
    private final int NUMBEROFCOLORS = 5; //Cantidad de colores diferentes.
    private Juego juego = new Juego(MAXCAPACITY, NUMBEROFCOLORS);
    private JPanel[] panels; //Arreglo con los JPanel de los frascos
    private DefineButton defineButton; //Instanciar la clase DefineButton

    public Level3() {
        //Inicializacion de los componentes. Imagenes de fondo.
        initComponents();
        setLocationRelativeTo(null);
        setbackground_Panel("src/designs/FondoDificil480x480.png", FondoDificil);
        setbackground_Panel1("src/designs/FondoConsola480x480.png", FondoDificilConsola);

        panels = new JPanel[]{V1, V2, V3, V4, V5, V6}; //Añadir los JPanel de la clase al arreglo.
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
        FondoDificil = new javax.swing.JPanel(){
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
        fondoLBL8 = new javax.swing.JLabel();
        V1 = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        VV2 = new javax.swing.JPanel();
        fondoLBL9 = new javax.swing.JLabel();
        V2 = new javax.swing.JPanel();
        jButton15 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        VV3 = new javax.swing.JPanel();
        fondoLBL10 = new javax.swing.JLabel();
        V3 = new javax.swing.JPanel();
        jButton20 = new javax.swing.JButton();
        jButton19 = new javax.swing.JButton();
        jButton18 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        VV4 = new javax.swing.JPanel();
        fondoLBL11 = new javax.swing.JLabel();
        V4 = new javax.swing.JPanel();
        jButton25 = new javax.swing.JButton();
        jButton24 = new javax.swing.JButton();
        jButton23 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();
        jButton21 = new javax.swing.JButton();
        VV5 = new javax.swing.JPanel();
        fondoLBL12 = new javax.swing.JLabel();
        V5 = new javax.swing.JPanel();
        jButton30 = new javax.swing.JButton();
        jButton29 = new javax.swing.JButton();
        jButton28 = new javax.swing.JButton();
        jButton27 = new javax.swing.JButton();
        jButton26 = new javax.swing.JButton();
        VV6 = new javax.swing.JPanel();
        fondoLBL7 = new javax.swing.JLabel();
        V6 = new javax.swing.JPanel();
        jButton5 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        FondoDificilConsola = new javax.swing.JPanel(){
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

        fondoLBL8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfD93x225.png"))); // NOI18N

        V1.setOpaque(false);
        V1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton10.setRolloverEnabled(false);
        V1.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 50, 30));

        jButton9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton9.setRolloverEnabled(false);
        V1.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 50, 30));

        jButton8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton8.setRolloverEnabled(false);
        V1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 40));

        jButton7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton7.setRolloverEnabled(false);
        V1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 40));

        jButton6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton6.setRolloverEnabled(false);
        V1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        javax.swing.GroupLayout VV1Layout = new javax.swing.GroupLayout(VV1);
        VV1.setLayout(VV1Layout);
        VV1Layout.setHorizontalGroup(
            VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV1Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL8, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV1Layout.setVerticalGroup(
            VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV1Layout.createSequentialGroup()
                .addComponent(V1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(VV1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV1Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL8, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 93, 230));

        VV2.setOpaque(false);

        fondoLBL9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfD93x225.png"))); // NOI18N

        V2.setOpaque(false);
        V2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton15.setRolloverEnabled(false);
        V2.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 50, 30));

        jButton14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton14.setRolloverEnabled(false);
        V2.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 50, 30));

        jButton13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton13.setRolloverEnabled(false);
        V2.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 40));

        jButton12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton12.setRolloverEnabled(false);
        V2.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 40));

        jButton11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton11.setRolloverEnabled(false);
        V2.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        javax.swing.GroupLayout VV2Layout = new javax.swing.GroupLayout(VV2);
        VV2.setLayout(VV2Layout);
        VV2Layout.setHorizontalGroup(
            VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V2, javax.swing.GroupLayout.DEFAULT_SIZE, 93, Short.MAX_VALUE)
            .addGroup(VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL9, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV2Layout.setVerticalGroup(
            VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV2Layout.createSequentialGroup()
                .addComponent(V2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(VV2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL9, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV2, new org.netbeans.lib.awtextra.AbsoluteConstraints(93, 0, 93, 230));

        VV3.setOpaque(false);

        fondoLBL10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfD93x225.png"))); // NOI18N

        V3.setOpaque(false);
        V3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton20.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton20.setRolloverEnabled(false);
        V3.add(jButton20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 50, 30));

        jButton19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton19.setRolloverEnabled(false);
        V3.add(jButton19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 50, 30));

        jButton18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton18.setRolloverEnabled(false);
        V3.add(jButton18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 40));

        jButton17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton17.setRolloverEnabled(false);
        V3.add(jButton17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 40));

        jButton16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton16.setRolloverEnabled(false);
        V3.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        javax.swing.GroupLayout VV3Layout = new javax.swing.GroupLayout(VV3);
        VV3.setLayout(VV3Layout);
        VV3Layout.setHorizontalGroup(
            VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL10, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV3Layout.setVerticalGroup(
            VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV3Layout.createSequentialGroup()
                .addComponent(V3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(VV3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL10, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 0, 93, 230));

        VV4.setOpaque(false);

        fondoLBL11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfD93x225.png"))); // NOI18N

        V4.setOpaque(false);
        V4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton25.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton25.setRolloverEnabled(false);
        V4.add(jButton25, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 50, 30));

        jButton24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton24.setRolloverEnabled(false);
        V4.add(jButton24, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 50, 30));

        jButton23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton23.setRolloverEnabled(false);
        V4.add(jButton23, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 40));

        jButton22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton22.setRolloverEnabled(false);
        V4.add(jButton22, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 40));

        jButton21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton21.setRolloverEnabled(false);
        V4.add(jButton21, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        javax.swing.GroupLayout VV4Layout = new javax.swing.GroupLayout(VV4);
        VV4.setLayout(VV4Layout);
        VV4Layout.setHorizontalGroup(
            VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL11, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV4Layout.setVerticalGroup(
            VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV4Layout.createSequentialGroup()
                .addComponent(V4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(VV4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL11, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV4, new org.netbeans.lib.awtextra.AbsoluteConstraints(283, 0, 93, 230));

        VV5.setOpaque(false);

        fondoLBL12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfD93x225.png"))); // NOI18N

        V5.setOpaque(false);
        V5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton30.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton30.setRolloverEnabled(false);
        V5.add(jButton30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 50, 30));

        jButton29.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton29.setRolloverEnabled(false);
        V5.add(jButton29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 50, 30));

        jButton28.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton28.setRolloverEnabled(false);
        V5.add(jButton28, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 40));

        jButton27.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton27.setRolloverEnabled(false);
        V5.add(jButton27, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 40));

        jButton26.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton26.setRolloverEnabled(false);
        V5.add(jButton26, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        javax.swing.GroupLayout VV5Layout = new javax.swing.GroupLayout(VV5);
        VV5.setLayout(VV5Layout);
        VV5Layout.setHorizontalGroup(
            VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV5Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL12, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV5Layout.setVerticalGroup(
            VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV5Layout.createSequentialGroup()
                .addComponent(V5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(VV5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV5Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL12, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV5, new org.netbeans.lib.awtextra.AbsoluteConstraints(373, 0, 93, 230));

        VV6.setOpaque(false);

        fondoLBL7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/designs/FlaskInfD93x225.png"))); // NOI18N

        V6.setOpaque(false);
        V6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton5.setRolloverEnabled(false);
        V6.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 50, 30));

        jButton4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton4.setRolloverEnabled(false);
        V6.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 50, 30));

        jButton3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton3.setRolloverEnabled(false);
        V6.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 40));

        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton2.setRolloverEnabled(false);
        V6.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 50, 40));

        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jButton1.setRolloverEnabled(false);
        V6.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        javax.swing.GroupLayout VV6Layout = new javax.swing.GroupLayout(VV6);
        VV6.setLayout(VV6Layout);
        VV6Layout.setHorizontalGroup(
            VV6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(V6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VV6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV6Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        VV6Layout.setVerticalGroup(
            VV6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VV6Layout.createSequentialGroup()
                .addComponent(V6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(VV6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VV6Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(fondoLBL7, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        panelMesa.add(VV6, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, 93, 230));

        javax.swing.GroupLayout FondoDificilLayout = new javax.swing.GroupLayout(FondoDificil);
        FondoDificil.setLayout(FondoDificilLayout);
        FondoDificilLayout.setHorizontalGroup(
            FondoDificilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoDificilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelMesa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        FondoDificilLayout.setVerticalGroup(
            FondoDificilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoDificilLayout.createSequentialGroup()
                .addContainerGap(338, Short.MAX_VALUE)
                .addComponent(panelMesa, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelGridLayout.add(FondoDificil);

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

        javax.swing.GroupLayout FondoDificilConsolaLayout = new javax.swing.GroupLayout(FondoDificilConsola);
        FondoDificilConsola.setLayout(FondoDificilConsolaLayout);
        FondoDificilConsolaLayout.setHorizontalGroup(
            FondoDificilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoDificilConsolaLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(btnMenu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalir)
                .addGap(32, 32, 32))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoDificilConsolaLayout.createSequentialGroup()
                .addContainerGap(243, Short.MAX_VALUE)
                .addComponent(btnReiniciar)
                .addGap(237, 237, 237))
            .addGroup(FondoDificilConsolaLayout.createSequentialGroup()
                .addGap(113, 113, 113)
                .addComponent(ScrollConsola1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        FondoDificilConsolaLayout.setVerticalGroup(
            FondoDificilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoDificilConsolaLayout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(ScrollConsola1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FondoDificilConsolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnSalir)
                    .addGroup(FondoDificilConsolaLayout.createSequentialGroup()
                        .addComponent(btnReiniciar)
                        .addGap(217, 217, 217)
                        .addComponent(btnMenu)))
                .addGap(52, 52, 52))
        );

        panelGridLayout.add(FondoDificilConsola);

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

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Level3().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea Consola1;
    private javax.swing.JPanel FondoDificil;
    private javax.swing.JPanel FondoDificilConsola;
    private javax.swing.JScrollPane ScrollConsola1;
    private javax.swing.JPanel V1;
    private javax.swing.JPanel V2;
    private javax.swing.JPanel V3;
    private javax.swing.JPanel V4;
    private javax.swing.JPanel V5;
    private javax.swing.JPanel V6;
    private javax.swing.JPanel VV1;
    private javax.swing.JPanel VV2;
    private javax.swing.JPanel VV3;
    private javax.swing.JPanel VV4;
    private javax.swing.JPanel VV5;
    private javax.swing.JPanel VV6;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel fondoLBL10;
    private javax.swing.JLabel fondoLBL11;
    private javax.swing.JLabel fondoLBL12;
    private javax.swing.JLabel fondoLBL7;
    private javax.swing.JLabel fondoLBL8;
    private javax.swing.JLabel fondoLBL9;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton19;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton20;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton24;
    private javax.swing.JButton jButton25;
    private javax.swing.JButton jButton26;
    private javax.swing.JButton jButton27;
    private javax.swing.JButton jButton28;
    private javax.swing.JButton jButton29;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton30;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JPanel panelGridLayout;
    private javax.swing.JPanel panelMesa;
    // End of variables declaration//GEN-END:variables
}
