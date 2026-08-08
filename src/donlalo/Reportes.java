package donlalo;

import donlalo.dao.ProductoDAOImpl;
import donlalo.dao.VentaDAOImpl;
import donlalo.modelo.FilaReporteVenta;
import donlalo.service.ReporteService;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author cosun
 */
public class Reportes extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Reportes.class.getName());

    private final ReporteService reporteService = new ReporteService(new VentaDAOImpl(), new ProductoDAOImpl());

    /**
     * Creates new form Reportes
     */
    public Reportes() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelDesde = new javax.swing.JLabel();
        jTextFieldDesde = new javax.swing.JTextField();
        jLabelHasta = new javax.swing.JLabel();
        jTextFieldHasta = new javax.swing.JTextField();
        jButtonBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableVentas = new javax.swing.JTable();
        jLabelTotalTexto = new javax.swing.JLabel();
        jLabelTotalValor = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabelDesde.setText("Desde (yyyy-mm-dd)");
        jLabelHasta.setText("Hasta (yyyy-mm-dd)");
        jLabelTotalTexto.setText("Total general:");
        jLabelTotalValor.setText("$0.00");

        jButtonBuscar.setText("Buscar");
        jButtonBuscar.addActionListener(this::jButtonBuscarActionPerformed);

        jTableVentas.setModel(new DefaultTableModel(
            new Object[][]{},
            new String[]{"Cliente", "Fecha", "Producto", "Cantidad", "Total"}
        ) {
            final Class<?>[] tipos = new Class<?>[]{
                java.lang.String.class, java.lang.String.class, java.lang.String.class,
                java.lang.Integer.class, java.lang.Double.class
            };
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return tipos[columnIndex];
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        jScrollPane1.setViewportView(jTableVentas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelDesde)
                        .addGap(6, 6, 6)
                        .addComponent(jTextFieldDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jLabelHasta)
                        .addGap(6, 6, 6)
                        .addComponent(jTextFieldHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jButtonBuscar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelTotalTexto)
                        .addGap(6, 6, 6)
                        .addComponent(jLabelTotalValor)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelDesde)
                    .addComponent(jTextFieldDesde, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelHasta)
                    .addComponent(jTextFieldHasta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonBuscar))
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTotalTexto)
                    .addComponent(jLabelTotalValor))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuscarActionPerformed
        try {
            LocalDate desde = LocalDate.parse(jTextFieldDesde.getText().trim());
            LocalDate hasta = LocalDate.parse(jTextFieldHasta.getText().trim());

            List<FilaReporteVenta> filas = reporteService.listarVentas(desde, hasta);

            DefaultTableModel modelo = (DefaultTableModel) jTableVentas.getModel();
            modelo.setRowCount(0);
            for (FilaReporteVenta fila : filas) {
                modelo.addRow(new Object[]{
                    fila.getCliente(), fila.getFecha(), fila.getNombreProducto(),
                    fila.getCantidad(), fila.getTotal()
                });
            }

            jLabelTotalValor.setText(String.format("$%.2f", reporteService.calcularTotalGeneral(filas)));

            if (filas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay ventas en ese rango de fechas.");
            }
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Escribe las fechas en formato yyyy-mm-dd (ejemplo: 2026-08-07).", "Formato inválido", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Datos inválidos", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException e) {
            logger.log(java.util.logging.Level.SEVERE, "Error al generar el reporte", e);
            JOptionPane.showMessageDialog(this, "No se pudo generar el reporte.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonBuscarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new Reportes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonBuscar;
    private javax.swing.JLabel jLabelDesde;
    private javax.swing.JLabel jLabelHasta;
    private javax.swing.JLabel jLabelTotalTexto;
    private javax.swing.JLabel jLabelTotalValor;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableVentas;
    private javax.swing.JTextField jTextFieldDesde;
    private javax.swing.JTextField jTextFieldHasta;
    // End of variables declaration//GEN-END:variables
}
