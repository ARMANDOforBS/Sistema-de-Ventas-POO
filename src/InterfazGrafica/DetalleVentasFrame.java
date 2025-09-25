package InterfazGrafica;

import ConexDAO.DetalleVentaDAO;
import Modelo.DetalleVenta;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DetalleVentasFrame extends javax.swing.JInternalFrame {

    private final DetalleVentaDAO detalleventaDAO;

    public DetalleVentasFrame() {
        detalleventaDAO = new DetalleVentaDAO();
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_detalleVenta = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        btn_buscarFecha = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        dch_hastaFecha = new com.toedter.calendar.JDateChooser();
        dch_desdeFecha = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        textf_ingresosTotales = new javax.swing.JLabel();

        setBorder(null);

        tabla_detalleVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id Venta", "Num. Serie", "Fecha", "Nombre del Producto", "Cantidad", "Precio Unitario", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabla_detalleVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tabla_detalleVenta.setRowHeight(24);
        tabla_detalleVenta.getTableHeader().setResizingAllowed(false);
        tabla_detalleVenta.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tabla_detalleVenta);
        if (tabla_detalleVenta.getColumnModel().getColumnCount() > 0) {
            tabla_detalleVenta.getColumnModel().getColumn(0).setResizable(false);
            tabla_detalleVenta.getColumnModel().getColumn(0).setPreferredWidth(8);
            tabla_detalleVenta.getColumnModel().getColumn(1).setResizable(false);
            tabla_detalleVenta.getColumnModel().getColumn(1).setPreferredWidth(10);
            tabla_detalleVenta.getColumnModel().getColumn(2).setResizable(false);
            tabla_detalleVenta.getColumnModel().getColumn(3).setResizable(false);
            tabla_detalleVenta.getColumnModel().getColumn(3).setPreferredWidth(150);
            tabla_detalleVenta.getColumnModel().getColumn(4).setResizable(false);
            tabla_detalleVenta.getColumnModel().getColumn(4).setPreferredWidth(10);
            tabla_detalleVenta.getColumnModel().getColumn(5).setResizable(false);
            tabla_detalleVenta.getColumnModel().getColumn(6).setResizable(false);
        }

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Consulta Venta", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        btn_buscarFecha.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_buscarFecha.setText("Buscar");
        btn_buscarFecha.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btn_buscarFecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_buscarFechaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Hasta:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Desde:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(dch_desdeFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(dch_hastaFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addComponent(btn_buscarFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dch_desdeFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dch_hastaFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(btn_buscarFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(32, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Ingresos Totales:");

        textf_ingresosTotales.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        textf_ingresosTotales.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        textf_ingresosTotales.setText("- - - - -");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(164, 164, 164)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(textf_ingresosTotales, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 926, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(210, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(textf_ingresosTotales, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(92, 92, 92))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_buscarFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_buscarFechaActionPerformed
        Date desdeDate = dch_desdeFecha.getDate();
        Date hastaDate = dch_hastaFecha.getDate();
        if (desdeDate == null || hastaDate == null) {
            mostrarMensaje("Por favor, ingrese ambas fechas: 'Desde' y 'Hasta'.");
            return;
        }
        String desde = formatearFecha(desdeDate);
        String hasta = formatearFecha(hastaDate);
        List<DetalleVenta> detallesVentas = detalleventaDAO.listarVentasPorFecha(desde, hasta);
        DefaultTableModel model = (DefaultTableModel) tabla_detalleVenta.getModel();
        model.setRowCount(0);

        double totalIngresos = 0;
        DecimalFormat df = new DecimalFormat("#.00");
        for (DetalleVenta detalle : detallesVentas) {
            Double precioVenta = detalle.getPrecioVenta();
            if (precioVenta == null) {
                precioVenta = 0.0;
            }
            double total = detalle.getCantidad() * precioVenta;
            model.addRow(new Object[]{
                detalle.getId_venta(),
                detalle.getNumSerie(),
                detalle.getFecha(),
                detalle.getNombreProducto(),
                detalle.getCantidad(),
                df.format(precioVenta),
                df.format(total)
            });
            totalIngresos += total;
        }
        textf_ingresosTotales.setText(df.format(totalIngresos));
    }//GEN-LAST:event_btn_buscarFechaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_buscarFecha;
    private com.toedter.calendar.JDateChooser dch_desdeFecha;
    private com.toedter.calendar.JDateChooser dch_hastaFecha;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabla_detalleVenta;
    private javax.swing.JLabel textf_ingresosTotales;
    // End of variables declaration//GEN-END:variables

    private String formatearFecha(Date fecha) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(fecha);
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
