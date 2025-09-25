package InterfazGrafica;

import ConexDAO.Dao;
import ConexDAO.ProveedorDAO;
import Modelo.Proveedor;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProveedorFrame extends javax.swing.JInternalFrame {

    private final Dao<Proveedor, Integer> dao = new ProveedorDAO();
    private boolean insUpd = true;
    private final Proveedor aux = new Proveedor();

    public ProveedorFrame() {
        initComponents();
        CargarDatos();
        estadoBotones(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txt_ruc = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        txt_direccion = new javax.swing.JTextField();
        txt_telefono = new javax.swing.JTextField();
        cbo_estado = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        jButton_aceptar = new javax.swing.JButton();
        jButton_cancelar = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jbutton_editar = new javax.swing.JButton();
        jbutton_eliminar = new javax.swing.JButton();
        jButton_agregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_proveedor = new javax.swing.JTable();
        txtMensajes = new javax.swing.JLabel();

        setBorder(null);

        jLabel1.setFont(new java.awt.Font("Rockwell", 3, 36)); // NOI18N
        jLabel1.setText("Mantenimiento Proveedor");

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("Ruc:");

        txt_ruc.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("Nombre:");

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("Direccion:");

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("Telefono:");

        txt_nombre.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txt_direccion.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txt_telefono.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        cbo_estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel12.setText("Estado:");

        jButton_aceptar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_aceptar.setText("Aceptar");
        jButton_aceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_aceptarActionPerformed(evt);
            }
        });

        jButton_cancelar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_cancelar.setText("Cancelar");
        jButton_cancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_cancelarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(39, 39, 39))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel12)
                            .addComponent(jLabel7)
                            .addComponent(jLabel9))
                        .addGap(37, 37, 37)))
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txt_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_estado, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_ruc, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_nombre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(jButton_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txt_ruc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txt_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txt_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(cbo_estado, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbutton_editar.setBackground(new java.awt.Color(51, 204, 0));
        jbutton_editar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jbutton_editar.setText("Editar");
        jbutton_editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbutton_editarActionPerformed(evt);
            }
        });
        jPanel8.add(jbutton_editar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 100, 40));

        jbutton_eliminar.setBackground(new java.awt.Color(255, 51, 51));
        jbutton_eliminar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jbutton_eliminar.setText("Eliminar");
        jbutton_eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbutton_eliminarActionPerformed(evt);
            }
        });
        jPanel8.add(jbutton_eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, 100, 40));

        jButton_agregar.setBackground(new java.awt.Color(0, 204, 204));
        jButton_agregar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton_agregar.setText("Agregar");
        jButton_agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_agregarActionPerformed(evt);
            }
        });
        jPanel8.add(jButton_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 100, 40));

        Tabla_proveedor.setAutoCreateRowSorter(true);
        Tabla_proveedor.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Tabla_proveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Ruc", "Nombre", "Telefono", "Direccion", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        (Tabla_proveedor).setFocusable(false);
        (Tabla_proveedor) = new javax.swing.JTable(){
            public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        Tabla_proveedor.setRowHeight(24);
        Tabla_proveedor.getTableHeader().setResizingAllowed(false);
        Tabla_proveedor.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(Tabla_proveedor);
        if (Tabla_proveedor.getColumnModel().getColumnCount() > 0) {
            Tabla_proveedor.getColumnModel().getColumn(0).setMaxWidth(50);
        }

        txtMensajes.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        txtMensajes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMensajes.setText("Mensaje");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txtMensajes, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 683, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(82, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 464, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(173, 173, 173))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtMensajes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(90, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbutton_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbutton_editarActionPerformed
        int fila = Tabla_proveedor.getSelectedRow();
        if (fila == -1) {
            txtMensajes.setText("Seleccione una fila");
        } else {
            estadoBotones(true);
            insUpd = false;
            txt_ruc.setText(Tabla_proveedor.getValueAt(fila, 1).toString());
            txt_nombre.setText(Tabla_proveedor.getValueAt(fila, 2).toString());
            txt_telefono.setText(Tabla_proveedor.getValueAt(fila, 3).toString());
            txt_direccion.setText(Tabla_proveedor.getValueAt(fila, 4).toString());
            cbo_estado.setSelectedItem(Tabla_proveedor.getValueAt(fila, 5).toString());
            aux.setId(Integer.valueOf(Tabla_proveedor.getValueAt(fila, 0).toString()));
        }
    }//GEN-LAST:event_jbutton_editarActionPerformed

    private void jbutton_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbutton_eliminarActionPerformed
        int fila = Tabla_proveedor.getSelectedRow();
        if (fila == -1) {
            txtMensajes.setText("Seleccione una fila");
        } else {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    Integer id = Integer.valueOf(Tabla_proveedor.getValueAt(fila, 0).toString());
                    String resultado = dao.delete(id);
                    if (resultado.equals("Operación exitosa")) {
                        CargarDatos();
                    }
                    txtMensajes.setText(resultado);
                } catch (Exception e) {
                    System.err.println(String.format("Mensaje: %s - %s", e.getMessage(), dao.getMessage()));
                }
            } else {
                txtMensajes.setText("Operación cancelada");
            }
        }
    }//GEN-LAST:event_jbutton_eliminarActionPerformed

    private void jButton_agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_agregarActionPerformed
        estadoBotones(true);
        insUpd = true;
    }//GEN-LAST:event_jButton_agregarActionPerformed

    private void jButton_aceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_aceptarActionPerformed
        try {
            if (txt_ruc.getText().isEmpty()
                    || txt_nombre.getText().isEmpty()
                    || txt_telefono.getText().isEmpty()
                    || txt_direccion.getText().isEmpty()
                    || cbo_estado.getSelectedItem() == null) {
                throw new IllegalArgumentException("Todos los campos son obligatorios.");
            }
            aux.setRuc(txt_ruc.getText());
            aux.setNombre(txt_nombre.getText());
            aux.setTelefono(txt_telefono.getText());
            aux.setDireccion(txt_direccion.getText());
            aux.setEstado(cbo_estado.getSelectedItem().toString());
            if (insUpd) {
                aux.setId(null);
                dao.insert(aux);
            } else {
                dao.update(aux);
            }
            txtMensajes.setText("Operación exitosa");
        } catch (IllegalArgumentException e) {
            txtMensajes.setText("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(String.format("Error: %s - %s", e.getMessage(), dao.getMessage()));
        }
        estadoBotones(false);
        txt_ruc.setText(null);
        txt_nombre.setText(null);
        txt_telefono.setText(null);
        txt_direccion.setText(null);
        cbo_estado.setSelectedIndex(0);
        CargarDatos();
    }//GEN-LAST:event_jButton_aceptarActionPerformed

    private void jButton_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_cancelarActionPerformed
        estadoBotones(false);
        txt_ruc.setText(null);
        txt_nombre.setText(null);
        txt_telefono.setText(null);
        txt_direccion.setText(null);
        cbo_estado.setSelectedIndex(0);
    }//GEN-LAST:event_jButton_cancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabla_proveedor;
    private javax.swing.JComboBox<String> cbo_estado;
    private javax.swing.JButton jButton_aceptar;
    public javax.swing.JButton jButton_agregar;
    private javax.swing.JButton jButton_cancelar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JButton jbutton_editar;
    public javax.swing.JButton jbutton_eliminar;
    private javax.swing.JLabel txtMensajes;
    private javax.swing.JTextField txt_direccion;
    private javax.swing.JTextField txt_nombre;
    private javax.swing.JTextField txt_ruc;
    private javax.swing.JTextField txt_telefono;
    // End of variables declaration//GEN-END:variables
    private void CargarDatos() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id");
        model.addColumn("Ruc");
        model.addColumn("Nombre");
        model.addColumn("Teléfono");
        model.addColumn("Dirección");
        model.addColumn("Estado");
        try {
            dao.select().forEach(
                    t -> model.addRow(new Object[]{t.getId(), t.getRuc(), t.getNombre(), t.getTelefono(), t.getDireccion(), t.getEstado()})
            );
            Tabla_proveedor.setModel(model);
        } catch (Exception e) {
            txtMensajes.setText(String.format("Mensaje: %s - %s", e.getMessage(), dao.getMessage()));
        }
    }

    private void estadoBotones(boolean estado) {
        txt_ruc.setEnabled(estado);
        txt_nombre.setEnabled(estado);
        txt_telefono.setEnabled(estado);
        txt_direccion.setEnabled(estado);
        cbo_estado.setEnabled(estado);
        jButton_aceptar.setEnabled(estado);
        jButton_cancelar.setEnabled(estado);
        jButton_agregar.setEnabled(!estado);
        jbutton_editar.setEnabled(!estado);
        jbutton_eliminar.setEnabled(!estado);
    }
}
