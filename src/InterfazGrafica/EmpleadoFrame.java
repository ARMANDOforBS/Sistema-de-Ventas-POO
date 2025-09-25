package InterfazGrafica;

import ConexDAO.Dao;
import ConexDAO.EmpleadoDAO;
import Modelo.Empleado;
import java.awt.event.ItemEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class EmpleadoFrame extends javax.swing.JInternalFrame {

    private final Dao<Empleado, Integer> dao = new EmpleadoDAO();
    private boolean insUpd = true;
    private final Empleado aux = new Empleado();

    public EmpleadoFrame() {
        initComponents();
        CargarDatos();
        initListeners();
        estadoBotones(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_usuario = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txt_apellido = new javax.swing.JTextField();
        txt_dni = new javax.swing.JTextField();
        txt_usuario = new javax.swing.JTextField();
        txt_contrasena = new javax.swing.JPasswordField();
        cbo_cargo = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        jCheckBox_ver_clave = new javax.swing.JCheckBox();
        jButton_aceptar = new javax.swing.JButton();
        jButton_cancelar = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jButton_editar = new javax.swing.JButton();
        jButton_eliminar = new javax.swing.JButton();
        jButton_agregar = new javax.swing.JButton();
        txtMensajes = new javax.swing.JLabel();

        setBorder(null);

        jLabel1.setFont(new java.awt.Font("Rockwell", 3, 36)); // NOI18N
        jLabel1.setText("Mantenimiento Empleado");

        Tabla_usuario.setAutoCreateRowSorter(true);
        Tabla_usuario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Nombre", "Apellido", "Dni", "Usuario", "Cargo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        (Tabla_usuario).setFocusable(false);
        (Tabla_usuario) = new javax.swing.JTable(){
            public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        Tabla_usuario.setRowHeight(24);
        Tabla_usuario.getTableHeader().setResizingAllowed(false);
        Tabla_usuario.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(Tabla_usuario);
        if (Tabla_usuario.getColumnModel().getColumnCount() > 0) {
            Tabla_usuario.getColumnModel().getColumn(0).setResizable(false);
            Tabla_usuario.getColumnModel().getColumn(0).setPreferredWidth(30);
            Tabla_usuario.getColumnModel().getColumn(1).setResizable(false);
            Tabla_usuario.getColumnModel().getColumn(2).setResizable(false);
            Tabla_usuario.getColumnModel().getColumn(3).setResizable(false);
            Tabla_usuario.getColumnModel().getColumn(4).setResizable(false);
            Tabla_usuario.getColumnModel().getColumn(5).setResizable(false);
        }

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("Nombre :");

        txt_nombre.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("Password :");

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("Apellido :");

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("Dni :");

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("Usuario :");

        txt_apellido.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txt_dni.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txt_usuario.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        cbo_cargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar Cargo:", "Vendedor", "Empleado", "Admistrador", "Gerente" }));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("Cargo :");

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
                .addContainerGap(41, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel12)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11)
                            .addComponent(jLabel9)
                            .addComponent(jLabel7))
                        .addGap(51, 51, 51)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_usuario, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_contrasena, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_dni, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_apellido, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_nombre, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbo_cargo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jCheckBox_ver_clave)
                        .addGap(22, 22, 22))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addComponent(jButton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(jButton_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(95, 95, 95))))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(58, 58, 58))
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9)))
                .addGap(32, 32, 32)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_dni, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addGap(27, 27, 27)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_usuario, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(29, 29, 29)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_contrasena, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel8))
                    .addComponent(jCheckBox_ver_clave))
                .addGap(31, 31, 31)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbo_cargo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton_editar.setBackground(new java.awt.Color(51, 204, 0));
        jButton_editar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton_editar.setText("Editar");
        jButton_editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_editarActionPerformed(evt);
            }
        });
        jPanel8.add(jButton_editar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, 105, 40));

        jButton_eliminar.setBackground(new java.awt.Color(255, 51, 51));
        jButton_eliminar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton_eliminar.setText("Eliminar");
        jButton_eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_eliminarActionPerformed(evt);
            }
        });
        jPanel8.add(jButton_eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 20, 105, 40));

        jButton_agregar.setBackground(new java.awt.Color(0, 204, 204));
        jButton_agregar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton_agregar.setText("Agregar");
        jButton_agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_agregarActionPerformed(evt);
            }
        });
        jPanel8.add(jButton_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 105, 40));

        txtMensajes.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        txtMensajes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMensajes.setText("Mensaje");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(93, 93, 93)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(138, 138, 138)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtMensajes, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(93, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane1))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtMensajes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(76, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_editarActionPerformed
        int fila = Tabla_usuario.getSelectedRow();
        if (fila == -1) {
            txtMensajes.setText("Seleccione una fila");
        } else {
            estadoBotones(true);
            insUpd = false;
            txt_nombre.setText(Tabla_usuario.getValueAt(fila, 1).toString());
            txt_apellido.setText(Tabla_usuario.getValueAt(fila, 2).toString());
            txt_dni.setText(Tabla_usuario.getValueAt(fila, 3).toString());
            txt_usuario.setText(Tabla_usuario.getValueAt(fila, 4).toString());
            txt_contrasena.setEnabled(false);
            cbo_cargo.setSelectedItem(Tabla_usuario.getValueAt(fila, 5).toString());
            aux.setId(Integer.valueOf(Tabla_usuario.getValueAt(fila, 0).toString()));
        }
    }//GEN-LAST:event_jButton_editarActionPerformed

    private void jButton_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_eliminarActionPerformed
        int fila = Tabla_usuario.getSelectedRow();
        if (fila == -1) {
            txtMensajes.setText("Seleccione una fila");
        } else {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    dao.delete(Integer.valueOf(Tabla_usuario.getValueAt(fila, 0).toString()));
                    CargarDatos();
                    txtMensajes.setText("Operación exitosa");
                } catch (NumberFormatException e) {
                    txtMensajes.setText(String.format("Mensaje: %s - %s", e.getMessage(), dao.getMessage()));
                }
            } else {
                txtMensajes.setText("Operación cancelada");
            }
        }
    }//GEN-LAST:event_jButton_eliminarActionPerformed

    private void jButton_agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_agregarActionPerformed
        estadoBotones(true);
        insUpd = true;
    }//GEN-LAST:event_jButton_agregarActionPerformed

    private void jButton_aceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_aceptarActionPerformed
        try {
            if (txt_nombre.getText().isEmpty()
                    || txt_apellido.getText().isEmpty()
                    || txt_dni.getText().isEmpty()
                    || txt_usuario.getText().isEmpty()
                    || (insUpd && new String(txt_contrasena.getPassword()).isEmpty())
                    || cbo_cargo.getSelectedIndex() == 0) {
                throw new IllegalArgumentException("Todos los campos son obligatorios.");
            }
            aux.setNombre(txt_nombre.getText());
            aux.setApellido(txt_apellido.getText());
            aux.setDni(txt_dni.getText());
            aux.setUsuario(txt_usuario.getText());
            if (insUpd || !new String(txt_contrasena.getPassword()).isEmpty()) {
                aux.setContrasena(new String(txt_contrasena.getPassword()));
            }
            aux.setCargo(cbo_cargo.getSelectedItem().toString());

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
        txt_nombre.setText(null);
        txt_apellido.setText(null);
        txt_dni.setText(null);
        txt_usuario.setText(null);
        txt_contrasena.setText(null);
        cbo_cargo.setSelectedIndex(0);
        CargarDatos();
    }//GEN-LAST:event_jButton_aceptarActionPerformed

    private void jButton_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_cancelarActionPerformed
        estadoBotones(false);
        txt_nombre.setText(null);
        txt_apellido.setText(null);
        txt_dni.setText(null);
        txt_usuario.setText(null);
        txt_contrasena.setText(null);
        cbo_cargo.setSelectedIndex(0);
    }//GEN-LAST:event_jButton_cancelarActionPerformed
    private void initListeners() {
        jCheckBox_ver_clave.addItemListener((ItemEvent e) -> {
            if (jCheckBox_ver_clave.isSelected()) {
                txt_contrasena.setEchoChar((char) 0);
            } else {
                txt_contrasena.setEchoChar('*');
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JTable Tabla_usuario;
    public javax.swing.JComboBox<String> cbo_cargo;
    private javax.swing.JButton jButton_aceptar;
    public javax.swing.JButton jButton_agregar;
    private javax.swing.JButton jButton_cancelar;
    public javax.swing.JButton jButton_editar;
    public javax.swing.JButton jButton_eliminar;
    public javax.swing.JCheckBox jCheckBox_ver_clave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel txtMensajes;
    public javax.swing.JTextField txt_apellido;
    public javax.swing.JPasswordField txt_contrasena;
    public javax.swing.JTextField txt_dni;
    public javax.swing.JTextField txt_nombre;
    public javax.swing.JTextField txt_usuario;
    // End of variables declaration//GEN-END:variables
    private void CargarDatos() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id");
        model.addColumn("Nombre");
        model.addColumn("Apellido");
        model.addColumn("DNI");
        model.addColumn("Usuario");
        model.addColumn("Cargo");
        try {
            dao.select().forEach(
                    t -> model.addRow(new Object[]{t.getId(), t.getNombre(), t.getApellido(), t.getDni(), t.getUsuario(), t.getCargo()})
            );
            Tabla_usuario.setModel(model);
        } catch (Exception e) {
            txtMensajes.setText(String.format("Mensaje: %s - %s", e.getMessage(), dao.getMessage()));
        }
    }

    private void estadoBotones(boolean estado) {
        txt_nombre.setEnabled(estado);
        txt_apellido.setEnabled(estado);
        txt_dni.setEnabled(estado);
        txt_usuario.setEnabled(estado);
        txt_contrasena.setEnabled(estado);
        cbo_cargo.setEnabled(estado);
        jButton_aceptar.setEnabled(estado);
        jButton_cancelar.setEnabled(estado);
        jCheckBox_ver_clave.setEnabled(estado);
        jButton_agregar.setEnabled(!estado);
        jButton_editar.setEnabled(!estado);
        jButton_eliminar.setEnabled(!estado);
    }
}
