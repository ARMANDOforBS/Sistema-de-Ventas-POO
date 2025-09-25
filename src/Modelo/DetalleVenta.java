package Modelo;

public class DetalleVenta {

    private Integer id;
    private Integer cantidad;
    private Double precioVenta;
    private Integer id_venta;
    private Integer id_producto;
    private String nombreProducto;
    private String numSerie;
    private String fecha;

    public DetalleVenta() {
    }

    public DetalleVenta(Integer id, Integer cantidad, Double precioVenta, Integer id_venta, Integer id_producto, String nombreProducto, String numSerie, String fecha) {
        this.id = id;
        this.cantidad = cantidad;
        this.precioVenta = precioVenta;
        this.id_venta = id_venta;
        this.id_producto = id_producto;
        this.nombreProducto = nombreProducto;
        this.numSerie = numSerie;
        this.fecha = fecha;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(Double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Integer getId_venta() {
        return id_venta;
    }

    public void setId_venta(Integer id_venta) {
        this.id_venta = id_venta;
    }

    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
