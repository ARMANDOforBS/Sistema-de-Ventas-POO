package InterfazGrafica;

import Modelo.FacturaPDF;
import ConexDAO.*;
import Modelo.*;
import java.io.IOException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class VentaFrame extends javax.swing.JInternalFrame {

    private final String seleccionar_cliente_prompt = "Seleccione cliente:";
    private final String seleccionar_producto_prompt = "Seleccione producto:";
    private final double tasa_igv = 0.18;
    private final String formato_fecha = "dd/MM/yyyy";
    private final String prefijo_serie = "V";
    private final int longitud_numero_serie = 4;
    private int filaSeleccionada = -1;

    private final ClienteDAO clienteDAO;
    private final ProductoDAO productoDAO;
    private final VentaDAO ventaDAO;
    private final EmpleadoDAO empleadoDAO;
    private final DetalleVentaDAO detalleVentaDAO;
    private Empleado empleado;

    public VentaFrame(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado no puede ser null");
        }
        this.empleado = empleado;
        this.clienteDAO = new ClienteDAO();
        this.productoDAO = new ProductoDAO();
        this.ventaDAO = new VentaDAO();
        this.empleadoDAO = new EmpleadoDAO();
        this.detalleVentaDAO = new DetalleVentaDAO();
        initComponents();
        initializeFrame();
    }

    private void initializeFrame() {
        cargarClientes();
        cargarProductos();
        mostrarNombreEmpleado();
        inicializarModeloTablaVentas();
        mostrarFechaActual();
        configureTextFields();
        generarSerie();
    }

    public void cargarClientes() {
        List<Cliente> clientes = clienteDAO.listarNombresClientes();
        jComboBox_cliente.removeAllItems();
        jComboBox_cliente.addItem(seleccionar_cliente_prompt);
        clientes.forEach(cliente -> jComboBox_cliente.addItem((cliente.getNombre() + " " + cliente.getApellido())));
    }

    public void cargarProductos() {
        List<Producto> productos = productoDAO.listarNombresProductos();
        jComboBox_producto.removeAllItems();
        jComboBox_producto.addItem(seleccionar_producto_prompt);
        productos.forEach(producto -> jComboBox_producto.addItem(producto.getNombre()));
    }

    private void mostrarNombreEmpleado() {
        if (empleado != null && txt_nombreEmpleado != null) {
            txt_nombreEmpleado.setText(empleado.getNombre() + " " + empleado.getApellido());
        }
    }

    private void mostrarFechaActual() {
        LocalDate today = LocalDate.now();
        String formattedDate = today.format(DateTimeFormatter.ofPattern(formato_fecha));
        txt_fechaVenta.setText(formattedDate);
    }

    private void generarSerie() {
        String serie = ventaDAO.nroSerieVentas();
        if (serie == null || serie.isEmpty()) {
            txt_numSerie.setText(prefijo_serie + "0001");
        } else {
            int increment = Integer.parseInt(serie.substring(1)) + 1;
            txt_numSerie.setText(String.format(prefijo_serie + "%0" + longitud_numero_serie + "d", increment));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txt_fechaVenta = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jComboBox_cliente = new javax.swing.JComboBox<>();
        txt_clienteBuscarDNI = new javax.swing.JTextField();
        jButton_busca_cliente = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox_producto = new javax.swing.JComboBox<>();
        txt_productoBuscar = new javax.swing.JTextField();
        jButton_busca_producto = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_precioProducto = new javax.swing.JTextField();
        txt_stockProducto = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        spn_cantidadProducto = new javax.swing.JSpinner();
        jLabel11 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_ventas = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txt_nombreEmpleado = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txt_igv = new javax.swing.JTextField();
        txt_totalPagar = new javax.swing.JTextField();
        btn_registrarVenta = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        txt_montoBase = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txt_efectivo = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txt_cambio = new javax.swing.JTextField();
        btn_calcularCambio = new javax.swing.JButton();
        jButton_agregarTabla = new javax.swing.JButton();
        btn_nuevaVenta = new javax.swing.JButton();
        btn_eliminarVenta = new javax.swing.JButton();
        txt_numSerie = new javax.swing.JTextField();
        btn_editarVenta1 = new javax.swing.JButton();
        txt_mensaje = new javax.swing.JLabel();

        setBorder(null);

        txt_fechaVenta.setFont(new java.awt.Font("DialogInput", 1, 18)); // NOI18N
        txt_fechaVenta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txt_fechaVenta.setText("Fecha: --/--/--");
        txt_fechaVenta.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Fecha:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 10))); // NOI18N

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Cliente:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Nombre");

        jComboBox_cliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione Cliente:" }));
        jComboBox_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox_clienteActionPerformed(evt);
            }
        });

        txt_clienteBuscarDNI.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Buscar por Dni:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 9))); // NOI18N

        jButton_busca_cliente.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton_busca_cliente.setText("Buscar");
        jButton_busca_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_busca_clienteActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Dni:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(txt_clienteBuscarDNI, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton_busca_cliente))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(61, 61, 61)
                        .addComponent(jComboBox_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jComboBox_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_clienteBuscarDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_busca_cliente)
                    .addComponent(jLabel5))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Producto:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Nombre");

        jComboBox_producto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione Producto:" }));
        jComboBox_producto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox_productoActionPerformed(evt);
            }
        });

        txt_productoBuscar.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Buscar por Id:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 9))); // NOI18N

        jButton_busca_producto.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton_busca_producto.setText("Buscar");
        jButton_busca_producto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_busca_productoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Precio:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Stock:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Cantidad:");

        spn_cantidadProducto.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("Id:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(18, 18, 18)
                        .addComponent(txt_productoBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton_busca_producto))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)
                        .addComponent(jComboBox_producto, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_stockProducto, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                            .addComponent(txt_precioProducto)
                            .addComponent(spn_cantidadProducto, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox_producto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_productoBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_busca_producto)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txt_precioProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txt_stockProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(spn_cantidadProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel6.setText("Punto de Venta \"ElectroniXpress\" ");

        tabla_ventas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id Prod.", "Nombre Producto", "Cantidad", "Precio Unitario", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabla_ventas.setFocusable(false);
        tabla_ventas = new javax.swing.JTable(){
            public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tabla_ventas.setRowHeight(24);
        tabla_ventas.getTableHeader().setResizingAllowed(false);
        tabla_ventas.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tabla_ventas);
        if (tabla_ventas.getColumnModel().getColumnCount() > 0) {
            tabla_ventas.getColumnModel().getColumn(0).setResizable(false);
            tabla_ventas.getColumnModel().getColumn(0).setPreferredWidth(10);
            tabla_ventas.getColumnModel().getColumn(1).setResizable(false);
            tabla_ventas.getColumnModel().getColumn(1).setPreferredWidth(200);
            tabla_ventas.getColumnModel().getColumn(2).setResizable(false);
            tabla_ventas.getColumnModel().getColumn(2).setPreferredWidth(10);
            tabla_ventas.getColumnModel().getColumn(3).setResizable(false);
            tabla_ventas.getColumnModel().getColumn(3).setPreferredWidth(10);
            tabla_ventas.getColumnModel().getColumn(4).setResizable(false);
            tabla_ventas.getColumnModel().getColumn(4).setPreferredWidth(15);
        }

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Empleado:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Nombre");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txt_nombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txt_nombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Venta:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Total a Pagar:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("IGV (18%):");

        txt_igv.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txt_igv.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        txt_totalPagar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txt_totalPagar.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        btn_registrarVenta.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_registrarVenta.setText("Registrar venta");
        btn_registrarVenta.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        btn_registrarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrarVentaActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setText("SubTotal:");

        txt_montoBase.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txt_montoBase.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("Efectivo:");

        txt_efectivo.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txt_efectivo.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("Cambio");

        txt_cambio.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txt_cambio.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        btn_calcularCambio.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        btn_calcularCambio.setText("—");
        btn_calcularCambio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_calcularCambioActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txt_cambio, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel13))
                                .addGap(41, 41, 41)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_montoBase, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txt_totalPagar)
                                        .addComponent(txt_igv, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(txt_efectivo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addComponent(btn_calcularCambio, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(99, 99, 99)
                        .addComponent(btn_registrarVenta)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txt_montoBase, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txt_igv, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txt_totalPagar, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txt_efectivo, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_calcularCambio, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txt_cambio, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btn_registrarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jButton_agregarTabla.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_agregarTabla.setText("Agregar");
        jButton_agregarTabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_agregarTablaActionPerformed(evt);
            }
        });

        btn_nuevaVenta.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_nuevaVenta.setText("Nuevo");
        btn_nuevaVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nuevaVentaActionPerformed(evt);
            }
        });

        btn_eliminarVenta.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_eliminarVenta.setText("Eliminar");
        btn_eliminarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminarVentaActionPerformed(evt);
            }
        });

        txt_numSerie.setFont(new java.awt.Font("DialogInput", 1, 18)); // NOI18N
        txt_numSerie.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_numSerie.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Numero Serie:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 10))); // NOI18N

        btn_editarVenta1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_editarVenta1.setText("Editar");
        btn_editarVenta1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_editarVenta1ActionPerformed(evt);
            }
        });

        txt_mensaje.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_mensaje.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txt_mensaje.setText("Mensaje");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(txt_fechaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txt_numSerie, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(308, 308, 308)
                                .addComponent(jLabel6))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 750, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jButton_agregarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addComponent(btn_editarVenta1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(btn_eliminarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(btn_nuevaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addGap(38, 38, 38))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(txt_mensaje, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(6, 6, 6)))
                                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addGap(0, 99, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_numSerie, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(txt_fechaVenta)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btn_editarVenta1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn_eliminarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn_nuevaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txt_mensaje, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(jButton_agregarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(150, 150, 150))))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_busca_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_busca_clienteActionPerformed
        String dniBuscar = txt_clienteBuscarDNI.getText().trim();
        if (dniBuscar.isEmpty()) {
            mostrarMensaje("Por favor, ingrese un DNI de cliente para buscar.");
            return;
        }
        Cliente cliente = clienteDAO.buscarClienteDni(dniBuscar);
        if (cliente != null) {
            actualizarCamposCliente(cliente);
            jComboBox_cliente.setSelectedItem(cliente.getNombre() + " " + cliente.getApellido());
        } else {
            mostrarMensaje("Cliente no encontrado.");
            txt_clienteBuscarDNI.setText("");
        }
    }//GEN-LAST:event_jButton_busca_clienteActionPerformed

    private void jButton_busca_productoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_busca_productoActionPerformed
        String productoBuscar = txt_productoBuscar.getText().trim();
        if (productoBuscar.isEmpty()) {
            mostrarMensaje("Por favor, ingrese un ID de producto para buscar.");
            return;
        }
        Producto producto = productoDAO.buscarProductoId(productoBuscar);
        if (producto != null && producto.getId() != null) {
            actualizarCamposProducto(producto);
            jComboBox_producto.setSelectedItem(producto.getNombre());
        } else {
            mostrarMensaje("Producto no encontrado.");
            limpiarCamposProducto();
        }
    }//GEN-LAST:event_jButton_busca_productoActionPerformed

    private void jComboBox_productoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox_productoActionPerformed
        String nombreProducto = (String) jComboBox_producto.getSelectedItem();
        if (!"Seleccione producto:".equals(nombreProducto)) {
            Producto producto = productoDAO.obtenerProductoPorNombre(nombreProducto);
            if (producto != null) {
                actualizarCamposProducto(producto);
            }
        } else {
            limpiarCamposProducto();
        }
    }//GEN-LAST:event_jComboBox_productoActionPerformed

    private void jComboBox_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox_clienteActionPerformed
        String nombreCliente = (String) jComboBox_cliente.getSelectedItem();
        if (!"Seleccione cliente:".equals(nombreCliente)) {
            Cliente cliente = clienteDAO.obtenerClientePorNombre(nombreCliente);
            if (cliente != null) {
                actualizarCamposCliente(cliente);
            }
        } else {
            txt_clienteBuscarDNI.setText("");
        }
    }//GEN-LAST:event_jComboBox_clienteActionPerformed

    private void jButton_agregarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_agregarTablaActionPerformed
        String nombreProducto = (String) jComboBox_producto.getSelectedItem();
        if (seleccionar_producto_prompt.equals(nombreProducto)) {
            mostrarMensaje("Por favor, seleccione un producto.");
            return;
        }
        Producto producto = productoDAO.obtenerProductoPorNombre(nombreProducto);
        int cantidad = (Integer) spn_cantidadProducto.getValue();
        if (producto == null || cantidad <= 0) {
            mostrarMensaje("Producto o cantidad inválidos.");
            return;
        }
        if (producto.getStock() < cantidad) {
            mostrarMensaje("No hay suficiente stock para el producto: " + producto.getNombre());
            return;
        }
        if (filaSeleccionada != -1) {
            actualizarFilaExistente(producto, cantidad);
            mostrarMensaje("Operación exitosa. El producto ha sido actualizado.");
        } else {
            agregarFilaATablaVentas(producto, cantidad);
        }
        limpiarCamposProducto();
        filaSeleccionada = -1;
    }//GEN-LAST:event_jButton_agregarTablaActionPerformed

    private void btn_registrarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrarVentaActionPerformed
        try {
            if (!validarCamposVenta()) {
                return;
            }
            Venta venta = crearVenta();
            String mensaje = ventaDAO.insert(venta);
            if (mensaje == null || mensaje.isEmpty()) {
                registrarDetallesVenta(venta.getId());
                List<DetalleVenta> detalles = detalleVentaDAO.listarDetallesPorVenta(venta.getId());
                Cliente cliente = clienteDAO.get(venta.getId_cliente());
                empleado = empleadoDAO.get(venta.getId_empleado());
                FacturaPDF.generarPDF(venta, cliente, empleado, detalles);
                mostrarMensaje("Venta registrada con éxito.");
                limpiarCampos();
            } else {
                mostrarMensaje("Error al registrar la venta: " + mensaje);
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("Error en el registro de la venta: " + e.getMessage());
        } catch (IOException ex) {
            Logger.getLogger(VentaFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btn_registrarVentaActionPerformed

    private void btn_nuevaVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nuevaVentaActionPerformed
        limpiarCampos();
        mostrarMensaje("Los campos han sido limpiados.");
    }//GEN-LAST:event_btn_nuevaVentaActionPerformed

    private void btn_eliminarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarVentaActionPerformed
        filaSeleccionada = tabla_ventas.getSelectedRow();
        if (filaSeleccionada == -1) {
            mostrarMensaje("Por favor, selecciona un producto para eliminar.");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tabla_ventas.getModel();
        if (filaSeleccionada < modelo.getRowCount()) {
            modelo.removeRow(filaSeleccionada);
            calcularTotalesYActualizarCampos();
            mostrarMensaje("Operación exitosa. El producto ha sido eliminado.");
        } else {
            mostrarMensaje("Índice de fila no válido. Verifique la fila seleccionada.");
        }
        filaSeleccionada = -1;
    }//GEN-LAST:event_btn_eliminarVentaActionPerformed

    private void btn_calcularCambioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_calcularCambioActionPerformed
        try {
            double total = Double.parseDouble(txt_totalPagar.getText());
            double efectivo = Double.parseDouble(txt_efectivo.getText());
            if (efectivo < total) {
                txt_cambio.setText("Efectivo insuficiente");
                return;
            }
            double cambio = efectivo - total;
            txt_cambio.setText(String.format("%.2f", cambio));
        } catch (NumberFormatException e) {
            txt_cambio.setText("Entrada inválida");
        }
    }//GEN-LAST:event_btn_calcularCambioActionPerformed

    private void btn_editarVenta1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editarVenta1ActionPerformed
        int fila = tabla_ventas.getSelectedRow();
        if (fila == -1) {
            mostrarMensaje("Seleccione una fila para editar.");
            return;
        }
        String nombreProducto = tabla_ventas.getValueAt(fila, 1).toString();
        int cantidad = (Integer) tabla_ventas.getValueAt(fila, 2);
        String precioUnitario = tabla_ventas.getValueAt(fila, 3).toString();
        jComboBox_producto.setSelectedItem(nombreProducto);
        spn_cantidadProducto.setValue(cantidad);
        txt_precioProducto.setText(precioUnitario);
        filaSeleccionada = fila;
    }//GEN-LAST:event_btn_editarVenta1ActionPerformed

    private void actualizarFilaExistente(Producto producto, int cantidad) {
        DefaultTableModel modelo = (DefaultTableModel) tabla_ventas.getModel();
        if (filaSeleccionada >= 0 && filaSeleccionada < modelo.getRowCount()) {
            modelo.setValueAt(producto.getId(), filaSeleccionada, 0);
            modelo.setValueAt(producto.getNombre(), filaSeleccionada, 1);
            modelo.setValueAt(cantidad, filaSeleccionada, 2);
            modelo.setValueAt(producto.getPrecio(), filaSeleccionada, 3);
            modelo.setValueAt(cantidad * producto.getPrecio(), filaSeleccionada, 4);
            calcularTotalesYActualizarCampos();
        } else {
            mostrarMensaje("Índice de fila no válido. Verifique la fila seleccionada.");
        }
    }

    private boolean validarCamposVenta() {
        String nombreCliente = (String) jComboBox_cliente.getSelectedItem();
        if (nombreCliente == null || nombreCliente.equals(seleccionar_cliente_prompt)) {
            mostrarMensaje("Seleccione un cliente válido.");
            return false;
        }
        String numSerie = txt_numSerie.getText();
        String totalText = txt_totalPagar.getText();
        if (numSerie.isEmpty() || totalText.isEmpty()) {
            mostrarMensaje("Por favor, complete todos los campos.");
            return false;
        }
        return true;
    }

    public Venta crearVenta() {
        String numSerie = txt_numSerie.getText();
        double total = Double.parseDouble(txt_totalPagar.getText());
        String fecha = LocalDate.now().toString();
        String nombreCliente = (String) jComboBox_cliente.getSelectedItem();
        Cliente cliente = clienteDAO.obtenerClientePorNombre(nombreCliente);
        Venta venta = new Venta();
        venta.setNum_serie(numSerie);
        venta.setTotal(total);
        venta.setFecha(fecha);
        venta.setId_cliente(cliente.getId());
        venta.setId_empleado(empleado.getId());
        return venta;
    }

    private void registrarDetallesVenta(Integer idVenta) {
        if (idVenta == null) {
            mostrarMensaje("Error: ID de la venta no se asignó correctamente.");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tabla_ventas.getModel();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            DetalleVenta detalleVenta = crearDetalleVenta(modelo, i, idVenta);
            String detalleMensaje = detalleVentaDAO.insert(detalleVenta);
            if (detalleMensaje != null && !detalleMensaje.isEmpty()) {
                mostrarMensaje("Error al registrar detalle de venta: " + detalleMensaje);
                return;
            }
            int idProducto = detalleVenta.getId_producto();
            Producto producto = productoDAO.buscarProductoId(String.valueOf(idProducto));
            if (producto == null) {
                mostrarMensaje("Error: No se pudo encontrar el producto con ID: " + idProducto);
                return;
            }
            int stockActual = producto.getStock();
            int nuevaCantidad = stockActual - detalleVenta.getCantidad();
            String stockMensaje = productoDAO.actualizarStock(idProducto, nuevaCantidad);
            if (stockMensaje != null && !stockMensaje.isEmpty()) {
                mostrarMensaje("Error en la actualización del stock: " + stockMensaje);
                return;
            }
        }
    }

    private DetalleVenta crearDetalleVenta(DefaultTableModel modelo, int fila, Integer idVenta) {
        int cantidad = Integer.parseInt(modelo.getValueAt(fila, 2).toString());
        double precioVenta = Double.parseDouble(modelo.getValueAt(fila, 3).toString());
        int idProducto = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
        DetalleVenta detalleVenta = new DetalleVenta();
        detalleVenta.setCantidad(cantidad);
        detalleVenta.setPrecioVenta(precioVenta);
        detalleVenta.setId_venta(idVenta);
        detalleVenta.setId_producto(idProducto);
        return detalleVenta;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_calcularCambio;
    private javax.swing.JButton btn_editarVenta1;
    private javax.swing.JButton btn_eliminarVenta;
    private javax.swing.JButton btn_nuevaVenta;
    private javax.swing.JButton btn_registrarVenta;
    private javax.swing.JButton jButton_agregarTabla;
    private javax.swing.JButton jButton_busca_cliente;
    private javax.swing.JButton jButton_busca_producto;
    private javax.swing.JComboBox<String> jComboBox_cliente;
    private javax.swing.JComboBox<String> jComboBox_producto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner spn_cantidadProducto;
    public javax.swing.JTable tabla_ventas;
    private javax.swing.JTextField txt_cambio;
    private javax.swing.JTextField txt_clienteBuscarDNI;
    private javax.swing.JTextField txt_efectivo;
    private javax.swing.JLabel txt_fechaVenta;
    private javax.swing.JTextField txt_igv;
    private javax.swing.JLabel txt_mensaje;
    private javax.swing.JTextField txt_montoBase;
    private javax.swing.JTextField txt_nombreEmpleado;
    private javax.swing.JTextField txt_numSerie;
    private javax.swing.JTextField txt_precioProducto;
    private javax.swing.JTextField txt_productoBuscar;
    private javax.swing.JTextField txt_stockProducto;
    private javax.swing.JTextField txt_totalPagar;
    // End of variables declaration//GEN-END:variables

    private void actualizarCamposProducto(Producto producto) {
        if (producto != null && producto.getId() != null) {
            txt_productoBuscar.setText(String.valueOf(producto.getId()));
            txt_precioProducto.setText(String.valueOf(producto.getPrecio()));
            txt_stockProducto.setText(String.valueOf(producto.getStock()));
        } else {
            limpiarCamposProducto();
        }
    }

    private void actualizarCamposCliente(Cliente cliente) {
        if (cliente != null) {
            txt_clienteBuscarDNI.setText(cliente.getDni());
        } else {
            txt_clienteBuscarDNI.setText("");
        }
    }

    private void inicializarModeloTablaVentas() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id Prod.");
        model.addColumn("Nombre Producto");
        model.addColumn("Cantidad");
        model.addColumn("Precio Unitario");
        model.addColumn("Total");
        tabla_ventas.setModel(model);
    }

    private void agregarFilaATablaVentas(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            mostrarMensaje("Producto o cantidad inválidos.");
            return;
        }
        DefaultTableModel model = (DefaultTableModel) tabla_ventas.getModel();
        double precioConIgv = producto.getPrecio();
        double totalConIgv = precioConIgv * cantidad;
        DecimalFormat df = new DecimalFormat("#.00");
        model.addRow(new Object[]{
            producto.getId(),
            producto.getNombre(),
            cantidad,
            df.format(precioConIgv),
            df.format(totalConIgv)
        });
        calcularTotalesYActualizarCampos();
    }

    private void calcularTotalesYActualizarCampos() {
        DefaultTableModel model = (DefaultTableModel) tabla_ventas.getModel();
        double totalConIgv = 0.0;
        DecimalFormat df = new DecimalFormat("#.00");
        for (int i = 0; i < model.getRowCount(); i++) {
            try {
                totalConIgv += Double.parseDouble(model.getValueAt(i, 4).toString());
            } catch (NumberFormatException e) {
                mostrarMensaje("Error al convertir el valor de la tabla.");
                return;
            }
        }
        double totalSinIgv = totalConIgv / (1 + tasa_igv);
        double iva = totalConIgv - totalSinIgv;
        txt_totalPagar.setText(df.format(totalConIgv));
        txt_igv.setText(df.format(iva));
        txt_montoBase.setText(df.format(totalSinIgv));
    }

    private void mostrarMensaje(String mensaje) {
        txt_mensaje.setText(mensaje);
    }

    private void configureTextFields() {
        JTextField[] readOnlyFields = {
            txt_totalPagar, txt_igv, txt_montoBase, txt_precioProducto,
            txt_stockProducto, txt_nombreEmpleado, txt_cambio, txt_numSerie
        };
        for (JTextField field : readOnlyFields) {
            field.setEditable(false);
            field.setFocusable(false);
        }
    }

    private void limpiarCampos() {
        limpiarCamposProducto();
        jComboBox_cliente.setSelectedIndex(0);
        txt_clienteBuscarDNI.setText("");
        ((DefaultTableModel) tabla_ventas.getModel()).setRowCount(0);
        txt_totalPagar.setText("");
        txt_efectivo.setText("");
        txt_cambio.setText("");
        txt_igv.setText("");
        txt_montoBase.setText("");
        generarSerie();
    }

    private void limpiarCamposProducto() {
        jComboBox_producto.setSelectedIndex(0);
        txt_productoBuscar.setText("");
        txt_precioProducto.setText("");
        txt_stockProducto.setText("");
        spn_cantidadProducto.setValue(1);
    }
}
