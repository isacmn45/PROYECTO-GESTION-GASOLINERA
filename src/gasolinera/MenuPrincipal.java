package gasolinera;

/**
 *
 * @author afers
 */
public class MenuPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuPrincipal.class.getName());

    // Uso el mismo sistema en las ventanas para no perder los tanques.
    private final SistemaGasolinera sistema;

    public MenuPrincipal() {
        this(new SistemaGasolinera());
    }

    public MenuPrincipal(SistemaGasolinera sistema) {
        this.sistema = java.util.Objects.requireNonNull(sistema, "El sistema es obligatorio.");
        initComponents();
        actualizarResumen();
    }

    // Recuerdo la última carpeta usada para no tener que buscarla cada vez.
    private static java.io.File ultimaCarpeta = null;

    /** Creo el selector de archivos mostrando solo los .txt y abierto en la última carpeta. */
    private javax.swing.JFileChooser crearSelector(String nombreSugerido) {
        javax.swing.JFileChooser selector = new javax.swing.JFileChooser(ultimaCarpeta);
        selector.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
        if (nombreSugerido != null) {
            selector.setSelectedFile(new java.io.File(selector.getCurrentDirectory(), nombreSugerido));
        }
        return selector;
    }

    /** Si escriben un nombre sin .txt, se lo agrego. */
    private java.io.File conExtensionTxt(java.io.File archivo) {
        if (archivo.getName().toLowerCase().endsWith(".txt")) {
            return archivo;
        }
        return new java.io.File(archivo.getParentFile(), archivo.getName() + ".txt");
    }

    /** ventas.txt y precios.txt los maneja el programa; no se pueden usar para otra cosa. */
    private boolean esNombreReservado(java.io.File archivo) {
        String nombre = archivo.getName();
        return nombre.equalsIgnoreCase("ventas.txt") || nombre.equalsIgnoreCase("precios.txt");
    }

    /** Muestro abajo un resumen rápido de lo que hay en el sistema. */
    private void actualizarResumen() {
        String texto = "Tanques: " + sistema.getTanques().size()
                + "      Ventas: " + sistema.getVentas().size()
                + "      Total vendido: L. " + Combustible.formato(sistema.getTotalVendido());
        if (sistema.hayCombustible()) {
            jLabel4.setForeground(new java.awt.Color(0, 110, 50));
        } else {
            // Si no hay combustible lo aviso en rojo.
            texto = texto + "      (Registre o rellene un tanque para vender)";
            jLabel4.setForeground(new java.awt.Color(190, 30, 30));
        }
        jLabel4.setText(texto);
    }

    // No toco este bloque a mano porque lo actualiza NetBeans.
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem6 = new javax.swing.JMenuItem();
        jMenuItem7 = new javax.swing.JMenuItem();
        jMenuItem8 = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        jMenuItem9 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gasolinera - Menú principal");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 90, 160));

        jLabel1.setFont(jLabel1.getFont().deriveFont(jLabel1.getFont().getStyle() | java.awt.Font.BOLD, jLabel1.getFont().getSize()+14));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("¡Bienvenido!");

        jLabel2.setFont(jLabel2.getFont().deriveFont(jLabel2.getFont().getSize()+3f));
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Sistema de Gestión de Gasolinera");

        jLabel3.setForeground(new java.awt.Color(200, 225, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Elija una opción para comenzar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(4, 4, 4)
                .addComponent(jLabel2)
                .addGap(6, 6, 6)
                .addComponent(jLabel3)
                .addGap(18, 18, 18))
        );

        jButton1.setText("<html><center><font size='5'><b>Ventas</b></font><br>Registrar, modificar y eliminar ventas</center></html>");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("<html><center><font size='5'><b>Tanques</b></font><br>Registrar y rellenar tanques</center></html>");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("<html><center><font size='5'><b>Reportes</b></font><br>Facturas, total vendido y tanques</center></html>");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("<html><center><font size='5' color='#b02020'><b>Salir</b></font><br>Cerrar el programa</center></html>");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Resumen");

        jLabel5.setForeground(new java.awt.Color(120, 120, 120));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Proyecto final - Programación 2");

        jMenu1.setBackground(new java.awt.Color(0, 90, 160));
        jMenu1.setForeground(new java.awt.Color(255, 255, 255));
        jMenu1.setText("  Archivo  ");
        jMenu1.setFont(jMenu1.getFont().deriveFont(jMenu1.getFont().getStyle() | java.awt.Font.BOLD, jMenu1.getFont().getSize()+2));
        jMenu1.setOpaque(true);

        jMenuItem1.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_G, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem1.setText("Guardar datos");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        jMenu1.add(jMenuItem1);

        jMenuItem2.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_O, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem2.setText("Cargar datos");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        jMenu1.add(jMenuItem2);

        jMenuItem3.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem3.setText("Exportar reporte");
        jMenuItem3.addActionListener(this::jMenuItem3ActionPerformed);
        jMenu1.add(jMenuItem3);

        jMenuItem5.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem5.setText("Salir");
        jMenuItem5.addActionListener(this::jMenuItem5ActionPerformed);
        jMenu1.add(jMenuItem5);

        jMenuBar1.add(jMenu1);

        jMenu2.setBackground(new java.awt.Color(0, 90, 160));
        jMenu2.setForeground(new java.awt.Color(255, 255, 255));
        jMenu2.setText("  Precios  ");
        jMenu2.setFont(jMenu2.getFont().deriveFont(jMenu2.getFont().getStyle() | java.awt.Font.BOLD, jMenu2.getFont().getSize()+2));
        jMenu2.setOpaque(true);

        jMenuItem4.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_P, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem4.setText("Cambiar precios por galón");
        jMenuItem4.addActionListener(this::jMenuItem4ActionPerformed);
        jMenu2.add(jMenuItem4);

        jMenuBar1.add(jMenu2);

        jMenu3.setBackground(new java.awt.Color(0, 90, 160));
        jMenu3.setForeground(new java.awt.Color(255, 255, 255));
        jMenu3.setText("  Gestión  ");
        jMenu3.setFont(jMenu3.getFont().deriveFont(jMenu3.getFont().getStyle() | java.awt.Font.BOLD, jMenu3.getFont().getSize()+2));
        jMenu3.setOpaque(true);

        jMenuItem6.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_V, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem6.setText("Ventas");
        jMenuItem6.addActionListener(this::jMenuItem6ActionPerformed);
        jMenu3.add(jMenuItem6);

        jMenuItem7.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_T, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem7.setText("Tanques");
        jMenuItem7.addActionListener(this::jMenuItem7ActionPerformed);
        jMenu3.add(jMenuItem7);

        jMenuItem8.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_R, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItem8.setText("Reportes");
        jMenuItem8.addActionListener(this::jMenuItem8ActionPerformed);
        jMenu3.add(jMenuItem8);

        jMenuBar1.add(jMenu3);

        jMenu4.setBackground(new java.awt.Color(0, 90, 160));
        jMenu4.setForeground(new java.awt.Color(255, 255, 255));
        jMenu4.setText("  Ayuda  ");
        jMenu4.setFont(jMenu4.getFont().deriveFont(jMenu4.getFont().getStyle() | java.awt.Font.BOLD, jMenu4.getFont().getSize()+2));
        jMenu4.setOpaque(true);

        jMenuItem9.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F1, 0));
        jMenuItem9.setText("Acerca de");
        jMenuItem9.addActionListener(this::jMenuItem9ActionPerformed);
        jMenu4.add(jMenuItem9);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addComponent(jLabel4)
                .addGap(8, 8, 8)
                .addComponent(jLabel5)
                .addGap(12, 12, 12))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // No se puede vender si no hay combustible en ningún tanque.
        if (!sistema.hayCombustible()) {
            String mensaje;
            if (sistema.getTanques().isEmpty()) {
                mensaje = "No hay tanques registrados.\n"
                        + "Primero registre al menos un tanque con combustible.";
            } else {
                mensaje = "TANQUES VACÍOS - RELLENAR\n"
                        + "Todos los tanques están en 0 galones.";
            }
            int opcion = javax.swing.JOptionPane.showConfirmDialog(this,
                    mensaje + "\n\n¿Desea ir a Tanques?",
                    "No se pueden hacer ventas",
                    javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            if (opcion == javax.swing.JOptionPane.YES_OPTION) {
                FrmTanques tanque = new FrmTanques(sistema);
                tanque.setVisible(true);
                this.dispose();
            }
            return;
        }

        FrmGasolinera ventas = new FrmGasolinera(sistema);
        ventas.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        FrmTanques tanque = new FrmTanques(sistema);
        tanque.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
        jButton4ActionPerformed(evt); // Igual que el botón Salir
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
        jButton1ActionPerformed(evt); // Igual que el botón Ventas
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    private void jMenuItem7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem7ActionPerformed
        jButton2ActionPerformed(evt); // Igual que el botón Tanques
    }//GEN-LAST:event_jMenuItem7ActionPerformed

    private void jMenuItem8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem8ActionPerformed
        jButton3ActionPerformed(evt); // Igual que el botón Reportes
    }//GEN-LAST:event_jMenuItem8ActionPerformed

    private void jMenuItem9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem9ActionPerformed
        javax.swing.JOptionPane.showMessageDialog(this,
                "Sistema de Gestión de Gasolinera\n"
                + "Proyecto final - Programación 2\n\n"
                + "Registra tanques y ventas de Regular, Super y Diesel,\n"
                + "genera facturas y reportes, y guarda los datos en archivos.",
                "Acerca de", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_jMenuItem9ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        FrmReportes reporte = new FrmReportes(sistema);
        reporte.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // Guardo los tanques en el archivo elegido; ventas.txt y precios.txt van en la misma carpeta.
        javax.swing.JFileChooser selector = crearSelector("tanques.txt");
        if (selector.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }
        java.io.File archivo = conExtensionTxt(selector.getSelectedFile());
        ultimaCarpeta = archivo.getParentFile();

        if (esNombreReservado(archivo)) {
            javax.swing.JOptionPane.showMessageDialog(this, "El nombre " + archivo.getName()
                    + " lo usa el programa para las ventas y los precios.\n"
                    + "Elija otro nombre, por ejemplo tanques.txt.",
                    "Nombre no permitido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Si ya hay datos guardados en esa carpeta, pregunto antes de reemplazarlos.
        java.io.File ventas = new java.io.File(ultimaCarpeta, "ventas.txt");
        if (archivo.exists() || ventas.exists()) {
            int opcion = javax.swing.JOptionPane.showConfirmDialog(this,
                    "En esa carpeta ya hay datos guardados.\n¿Desea reemplazarlos?",
                    "Reemplazar datos", javax.swing.JOptionPane.YES_NO_OPTION);
            if (opcion != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            sistema.guardarArchivo(archivo);
            javax.swing.JOptionPane.showMessageDialog(this, "Datos guardados en la carpeta:\n"
                    + ultimaCarpeta.getAbsolutePath()
                    + "\n\n" + archivo.getName() + "  (" + sistema.getTanques().size() + " tanques)"
                    + "\nventas.txt  (" + sistema.getVentas().size() + " ventas)"
                    + "\nprecios.txt  (precios por galón)");
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(),
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        // Se elige el archivo de tanques; ventas.txt y precios.txt se leen de la misma carpeta.
        javax.swing.JFileChooser selector = crearSelector(null);
        if (selector.showOpenDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }
        java.io.File archivo = selector.getSelectedFile();
        ultimaCarpeta = archivo.getParentFile();

        if (esNombreReservado(archivo)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Elija el archivo de tanques (por ejemplo tanques.txt).\n"
                    + "Las ventas y los precios se cargan solos desde la misma carpeta.",
                    "Archivo equivocado", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Si ya hay datos en el programa, aviso que se van a reemplazar.
        if (!sistema.getTanques().isEmpty() || !sistema.getVentas().isEmpty()) {
            int opcion = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Los datos que tiene ahora se van a reemplazar por los del archivo.\n¿Desea continuar?",
                    "Cargar datos", javax.swing.JOptionPane.YES_NO_OPTION);
            if (opcion != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            sistema.cargarArchivo(archivo);
            actualizarResumen();
            javax.swing.JOptionPane.showMessageDialog(this, "Datos cargados correctamente desde:\n"
                    + ultimaCarpeta.getAbsolutePath()
                    + "\n\nTanques: " + sistema.getTanques().size()
                    + "\nVentas: " + sistema.getVentas().size()
                    + "\nPrecios: Regular L. " + Combustible.formato(sistema.getPrecio("Regular"))
                    + ", Super L. " + Combustible.formato(sistema.getPrecio("Super"))
                    + ", Diesel L. " + Combustible.formato(sistema.getPrecio("Diesel")));
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al cargar: " + ex.getMessage()
                    + "\nNo se cambió ningún dato.",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        // Exporto el mismo reporte que se ve en la ventana Reportes.
        javax.swing.JFileChooser selector = crearSelector("reporte_gasolinera.txt");
        if (selector.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }
        java.io.File archivo = conExtensionTxt(selector.getSelectedFile());
        ultimaCarpeta = archivo.getParentFile();

        if (esNombreReservado(archivo)) {
            javax.swing.JOptionPane.showMessageDialog(this, "El nombre " + archivo.getName()
                    + " lo usa el programa para guardar datos.\nElija otro nombre, por ejemplo reporte_gasolinera.txt.",
                    "Nombre no permitido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (archivo.exists()) {
            int opcion = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Ya existe el archivo " + archivo.getName() + ".\n¿Desea reemplazarlo?",
                    "Reemplazar archivo", javax.swing.JOptionPane.YES_NO_OPTION);
            if (opcion != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            java.io.PrintWriter escritor = new java.io.PrintWriter(archivo);
            escritor.print(FrmReportes.generarReporte(sistema));
            escritor.close();
            javax.swing.JOptionPane.showMessageDialog(this, "Reporte exportado en:\n" + archivo.getAbsolutePath());
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(),
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        // Armo una ventanita con los 3 precios juntos, cada uno con su precio actual.
        javax.swing.JTextField txtRegular = new javax.swing.JTextField(Combustible.formato(sistema.getPrecio("Regular")), 8);
        javax.swing.JTextField txtSuper = new javax.swing.JTextField(Combustible.formato(sistema.getPrecio("Super")), 8);
        javax.swing.JTextField txtDiesel = new javax.swing.JTextField(Combustible.formato(sistema.getPrecio("Diesel")), 8);

        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(3, 2, 10, 8));
        panel.add(new javax.swing.JLabel("Regular (L. por galón):"));
        panel.add(txtRegular);
        panel.add(new javax.swing.JLabel("Super (L. por galón):"));
        panel.add(txtSuper);
        panel.add(new javax.swing.JLabel("Diesel (L. por galón):"));
        panel.add(txtDiesel);

        Object[] contenido = {"Escriba el precio por galón de cada combustible:", " ", panel};
        int opcion = javax.swing.JOptionPane.showConfirmDialog(this, contenido, "Precios por galón",
                javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE);
        if (opcion != javax.swing.JOptionPane.OK_OPTION) {
            return; // Presionaron Cancelar: no cambio nada.
        }

        try {
            // Primero reviso los tres; si alguno está mal no cambio ninguno.
            double regular = Validaciones.positivo(Validaciones.decimal(txtRegular.getText(), "El precio de Regular"), "El precio de Regular");
            double superior = Validaciones.positivo(Validaciones.decimal(txtSuper.getText(), "El precio de Super"), "El precio de Super");
            double diesel = Validaciones.positivo(Validaciones.decimal(txtDiesel.getText(), "El precio de Diesel"), "El precio de Diesel");

            sistema.setPrecio("Regular", regular);
            sistema.setPrecio("Super", superior);
            sistema.setPrecio("Diesel", diesel);

            javax.swing.JOptionPane.showMessageDialog(this, "Precios actualizados:"
                    + "\nRegular: L. " + Combustible.formato(regular)
                    + "\nSuper: L. " + Combustible.formato(superior)
                    + "\nDiesel: L. " + Combustible.formato(diesel));
        } catch (IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage() + "\nNo se cambió ningún precio.",
                    "Precio inválido", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    public static void main(String args[]) {
        // Uso Nimbus si está disponible.
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        // Abro la ventana desde el hilo de Swing.
        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JMenuItem jMenuItem7;
    private javax.swing.JMenuItem jMenuItem8;
    private javax.swing.JMenuItem jMenuItem9;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
