package gasolinera;

/**
 *
 * @author afers
 */
public class FrmReportes extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmReportes.class.getName());

    // Uso el mismo sistema en las ventanas para no perder los tanques.
    private final SistemaGasolinera sistema;

    public FrmReportes() {
        this(new SistemaGasolinera());
    }

    public FrmReportes(SistemaGasolinera sistema) {
        this.sistema = java.util.Objects.requireNonNull(sistema, "El sistema es obligatorio.");
        initComponents();
    }

    // No toco este bloque a mano porque lo actualiza NetBeans.
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("REPORTES");

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setLineWrap(true);
        jTextArea1.setRows(5);
        jTextArea1.setWrapStyleWord(true);
        jScrollPane1.setViewportView(jTextArea1);

        jButton1.setText("Generar Reporte");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Regresar");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton2)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(217, 217, 217)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(214, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(46, 46, 46)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2)
                .addContainerGap(66, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        jTextArea1.setText(generarReporte(sistema));
        jTextArea1.setCaretPosition(0);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        MenuPrincipal menu = new MenuPrincipal(sistema);
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * Armo el texto del reporte. Lo uso aquí y también al exportar desde el menú,
     * así los dos muestran lo mismo.
     */
    public static String generarReporte(SistemaGasolinera sistema) {
        String reporte = "===== REPORTE DE GASOLINERA =====\n\n";

        reporte = reporte + "----- FACTURAS -----\n\n";
        if (sistema.getVentas().isEmpty()) {
            reporte = reporte + "No hay ventas registradas.\n\n";
        } else {
            int numero = 1;
            for (Combustible venta : sistema.getVentas()) {
                reporte = reporte + "Factura #" + numero + "\n";
                // Uso el método de la interfaz Facturable.
                reporte = reporte + venta.generarDetalleFactura() + "\n";
                reporte = reporte + "--------------------------\n";
                numero++;
            }
            reporte = reporte + "Cantidad de ventas: " + sistema.getVentas().size() + "\n";
            reporte = reporte + "TOTAL VENDIDO: L. " + Combustible.formato(sistema.getTotalVendido()) + "\n\n";
        }

        reporte = reporte + "----- ESTADO DE TANQUES -----\n\n";
        if (sistema.getTanques().isEmpty()) {
            reporte = reporte + "No hay tanques registrados.\n";
        } else {
            for (Tanque tanque : sistema.getTanques()) {
                reporte = reporte + "Código: " + tanque.getCodigo()
                        + "\nCombustible: " + tanque.getTipo()
                        + "\nCapacidad: " + Combustible.formato(tanque.getCapacidad()) + " gal"
                        + "\nDisponible: " + Combustible.formato(tanque.getDisponible()) + " gal";
                if (tanque.getDisponible() <= tanque.getCapacidad() * 0.20) {
                    reporte = reporte + "  (NIVEL BAJO)";
                }
                reporte = reporte + "\n--------------------------\n";
            }
        }
        return reporte;
    }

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
        java.awt.EventQueue.invokeLater(() -> new FrmReportes().setVisible(true));
    }

    // Aquí dejo los componentes de la ventana.//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
//GEN-END:variables
}
