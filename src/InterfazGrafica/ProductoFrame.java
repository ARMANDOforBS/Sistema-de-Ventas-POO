package InterfazGrafica;

import ConexDAO.CategoriaDAO;
import ConexDAO.Dao;
import ConexDAO.ProductoDAO;
import ConexDAO.ProveedorDAO;
import Modelo.Categoria;
import Modelo.Producto;
import Modelo.Proveedor;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProductoFrame extends javax.swing.JInternalFrame {

    private final Dao<Producto, Integer> dao = new ProductoDAO();
    private boolean insUpd = true;
    ProductoDAO prod = new ProductoDAO();
    private final Producto aux = new Producto();

    public ProductoFrame() {
        initComponents();
        CargarDatos();
        cargarCategoriasActivas();
        cargarProveedoresActivos();
        estadoBotones(false);
    }

    public final void cargarCategoriasActivas() {
        CategoriaDAO ctrlCategoria = new CategoriaDAO();
        List<Categoria> categoriasActivas = ctrlCategoria.listarCategoriasActivas();
        cbo_categoria.removeAllItems();
        cbo_categoria.addItem("Seleccione una categoria:");
        for (Categoria categoria : categoriasActivas) {
            cbo_categoria.addItem(categoria.getNombre());
        }
    }

    public final void cargarProveedoresActivos() {
        ProveedorDAO ctrlproveedor = new ProveedorDAO();
        List<Proveedor> proveedoresActivos = ctrlproveedor.listarProveedoresActivos();
        cbo_proveedor.removeAllItems();
        cbo_proveedor.addItem("Seleccione un proveedor:");
        for (Proveedor proveedor : proveedoresActivos) {
            cbo_proveedor.addItem(proveedor.getNombre());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txt_descripcion = new javax.swing.JTextField();
        txt_precio = new javax.swing.JTextField();
        txt_marca = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        cbo_proveedor = new javax.swing.JComboBox<>();
        cbo_categoria = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        jButton_aceptar = new javax.swing.JButton();
        jButton_cancelar = new javax.swing.JButton();
        spn_stock = new javax.swing.JSpinner();
        jPanel8 = new javax.swing.JPanel();
        jbutton_editar = new javax.swing.JButton();
        btnEliminarPro = new javax.swing.JButton();
        jbutton_agregar = new javax.swing.JButton();
        txtMensajes = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_producto = new javax.swing.JTable();

        setBorder(null);

        jLabel1.setFont(new java.awt.Font("Rockwell", 3, 36)); // NOI18N
        jLabel1.setText("Mantenimiento Producto");

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("Nombre :");

        txt_nombre.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("Proveedor :");

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("Descripcion :");

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("Precio :");

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("Stock :");

        txt_descripcion.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txt_precio.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txt_marca.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel14.setText("Categoria :");

        cbo_proveedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un proveedor:" }));

        cbo_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una categoria:" }));
        cbo_categoria.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel12.setText("Marca :");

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

        spn_stock.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(26, 35, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(spn_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_descripcion, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                            .addComponent(txt_nombre)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel10)
                            .addComponent(jLabel14)
                            .addComponent(jLabel8))
                        .addGap(48, 48, 48)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbo_proveedor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbo_categoria, 0, 175, Short.MAX_VALUE)
                            .addComponent(txt_precio)
                            .addComponent(txt_marca))))
                .addContainerGap(36, Short.MAX_VALUE))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(jButton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(jButton_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(25, 25, 25)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txt_descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(spn_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_precio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addGap(28, 28, 28)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txt_marca, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_categoria, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cbo_proveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbutton_editar.setBackground(new java.awt.Color(51, 204, 0));
        jbutton_editar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jbutton_editar.setText("Editar");
        jbutton_editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbutton_editarActionPerformed(evt);
            }
        });
        jPanel8.add(jbutton_editar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 100, 40));

        btnEliminarPro.setBackground(new java.awt.Color(255, 51, 51));
        btnEliminarPro.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btnEliminarPro.setText("Eliminar");
        btnEliminarPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarProActionPerformed(evt);
            }
        });
        jPanel8.add(btnEliminarPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, 100, 40));

        jbutton_agregar.setBackground(new java.awt.Color(0, 204, 204));
        jbutton_agregar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jbutton_agregar.setText("Agregar");
        jbutton_agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbutton_agregarActionPerformed(evt);
            }
        });
        jPanel8.add(jbutton_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 100, 40));

        txtMensajes.setFont(new java.awt.Font("Verdana", 0, 11)); // NOI18N
        txtMensajes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMensajes.setText("Mensaje");

        Tabla_producto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Nombre", "Descripcion", "Stock", "Precio", "Marca", "Categoria", "Proveedor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        (Tabla_producto).setFocusable(false);
        (Tabla_producto) = new javax.swing.JTable(){
            public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        Tabla_producto.setInheritsPopupMenu(true);
        Tabla_producto.setRowHeight(24);
        Tabla_producto.getTableHeader().setResizingAllowed(false);
        Tabla_producto.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(Tabla_producto);
        if (Tabla_producto.getColumnModel().getColumnCount() > 0) {
            Tabla_producto.getColumnModel().getColumn(0).setPreferredWidth(30);
            Tabla_producto.getColumnModel().getColumn(0).setMaxWidth(30);
            Tabla_producto.getColumnModel().getColumn(2).setPreferredWidth(150);
            Tabla_producto.getColumnModel().getColumn(3).setPreferredWidth(30);
            Tabla_producto.getColumnModel().getColumn(4).setPreferredWidth(30);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(188, 188, 188)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 443, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(txtMensajes, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 775, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(58, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtMensajes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 580, Short.MAX_VALUE)))
                .addContainerGap(66, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbutton_agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbutton_agregarActionPerformed
        estadoBotones(true);
        insUpd = true;
    }//GEN-LAST:event_jbutton_agregarActionPerformed

    private void btnEliminarProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarProActionPerformed
        int fila = Tabla_producto.getSelectedRow();
        if (fila == -1) {
            txtMensajes.setText("Seleccione una fila");
        } else {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    String resultado = dao.delete(Integer.valueOf(Tabla_producto.getValueAt(fila, 0).toString()));
                    CargarDatos();
                    txtMensajes.setText(resultado);
                } catch (NumberFormatException e) {
                    txtMensajes.setText(String.format("Mensaje: %s - %s", e.getMessage(), dao.getMessage()));
                }
            } else {
                txtMensajes.setText("Operación cancelada");
            }
        }
    }//GEN-LAST:event_btnEliminarProActionPerformed

    private void jbutton_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbutton_editarActionPerformed
        int fila = Tabla_producto.getSelectedRow();
        if (fila == -1) {
            txtMensajes.setText("Seleccione una fila");
        } else {
            estadoBotones(true);
            insUpd = false;
            txt_nombre.setText(Tabla_producto.getValueAt(fila, 1).toString());
            txt_descripcion.setText(Tabla_producto.getValueAt(fila, 2).toString());
            txt_precio.setText(Tabla_producto.getValueAt(fila, 3).toString());
            spn_stock.setValue(Tabla_producto.getValueAt(fila, 4));
            txt_marca.setText(Tabla_producto.getValueAt(fila, 5).toString());
            cbo_categoria.setSelectedItem(Tabla_producto.getValueAt(fila, 6).toString());
            cbo_proveedor.setSelectedItem(Tabla_producto.getValueAt(fila, 7).toString());
            aux.setId(Integer.valueOf(Tabla_producto.getValueAt(fila, 0).toString()));
        }
    }//GEN-LAST:event_jbutton_editarActionPerformed

    private void jButton_aceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_aceptarActionPerformed
        try {
            if (txt_nombre.getText().isEmpty()
                    || txt_precio.getText().isEmpty()
                    || txt_marca.getText().isEmpty()) {
                txtMensajes.setText("Error: Todos los campos deben estar llenos");
                return;
            }
            try {
                aux.setPrecio(Double.parseDouble(txt_precio.getText()));
            } catch (NumberFormatException e) {
                txtMensajes.setText("Error: El precio debe ser un número válido");
                return;
            }
            aux.setNombre(txt_nombre.getText());
            aux.setDescripcion(txt_descripcion.getText());
            aux.setStock((Integer) spn_stock.getValue());
            aux.setMarca(txt_marca.getText());
            String categoriaSeleccionada = cbo_categoria.getSelectedItem().toString();
            if ("Seleccione una categoría".equals(categoriaSeleccionada)) {
                throw new IllegalArgumentException("Debe seleccionar una categoría válida");
            }
            aux.setId_categoria(prod.obtenerIdCategoria(categoriaSeleccionada));
            String proveedorSeleccionado = cbo_proveedor.getSelectedItem().toString();
            if ("Seleccione un proveedor".equals(proveedorSeleccionado)) {
                throw new IllegalArgumentException("Debe seleccionar un proveedor válido");
            }
            aux.setId_proveedor(prod.obtenerIdProveedor(proveedorSeleccionado));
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
            txtMensajes.setText("Error: " + e.getMessage());
            System.err.println(String.format("Error: %s", dao.getMessage()));
        }

        estadoBotones(false);
        txt_nombre.setText(null);
        txt_descripcion.setText(null);
        txt_precio.setText(null);
        spn_stock.setValue(0);
        txt_marca.setText(null);
        cbo_categoria.setSelectedIndex(0);
        cbo_proveedor.setSelectedIndex(0);
        CargarDatos();
    }//GEN-LAST:event_jButton_aceptarActionPerformed

    private void jButton_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_cancelarActionPerformed
        estadoBotones(false);
        txt_nombre.setText(null);
        txt_descripcion.setText(null);
        txt_precio.setText(null);
        spn_stock.setValue(0);
        txt_marca.setText(null);
        cbo_categoria.setSelectedIndex(0);
        cbo_proveedor.setSelectedIndex(0);
    }//GEN-LAST:event_jButton_cancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabla_producto;
    public javax.swing.JButton btnEliminarPro;
    private javax.swing.JComboBox<String> cbo_categoria;
    private javax.swing.JComboBox<String> cbo_proveedor;
    private javax.swing.JButton jButton_aceptar;
    private javax.swing.JButton jButton_cancelar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JButton jbutton_agregar;
    public javax.swing.JButton jbutton_editar;
    private javax.swing.JSpinner spn_stock;
    private javax.swing.JLabel txtMensajes;
    private javax.swing.JTextField txt_descripcion;
    private javax.swing.JTextField txt_marca;
    private javax.swing.JTextField txt_nombre;
    private javax.swing.JTextField txt_precio;
    // End of variables declaration//GEN-END:variables
    public final void CargarDatos() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id");
        model.addColumn("Nombre");
        model.addColumn("Descripción");
        model.addColumn("Precio");
        model.addColumn("Stock");
        model.addColumn("Marca");
        model.addColumn("Categoría");
        model.addColumn("Proveedor");
        try {
            dao.select().forEach(
                    t -> model.addRow(new Object[]{t.getId(), t.getNombre(), t.getDescripcion(), t.getPrecio(), t.getStock(), t.getMarca(), t.getCategoriaNombre(), t.getProveedorNombre()})
            );
            Tabla_producto.setModel(model);
        } catch (Exception e) {
            txtMensajes.setText(String.format("Mensaje: %s - %s", e.getMessage(), dao.getMessage()));
        }
    }

    private void estadoBotones(boolean estado) {
        txt_nombre.setEnabled(estado);
        txt_descripcion.setEnabled(estado);
        txt_precio.setEnabled(estado);
        spn_stock.setEnabled(estado);
        txt_marca.setEnabled(estado);
        cbo_categoria.setEnabled(estado);
        cbo_proveedor.setEnabled(estado);
        jButton_aceptar.setEnabled(estado);
        jButton_cancelar.setEnabled(estado);
        jbutton_agregar.setEnabled(!estado);
        jbutton_editar.setEnabled(!estado);
        btnEliminarPro.setEnabled(!estado);
    }
}
