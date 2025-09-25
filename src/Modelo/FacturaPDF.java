package Modelo;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.property.HorizontalAlignment;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.layout.property.VerticalAlignment;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class FacturaPDF {

    private static final String RUC_TIENDA = "12345678901";
    private static final String NOMBRE_TIENDA = "ElectroniXpress S.A.";
    private static final String TELEFONO_TIENDA = "123-456-789";
    private static final String DIRECCION_TIENDA = "Av. Principal 123, Ciudad";
    private static final DeviceRgb COLOR_PRIMARIO = new DeviceRgb(0, 123, 255);
    private static final DeviceRgb COLOR_SECUNDARIO = new DeviceRgb(240, 240, 240);
    private static final String RUTA_LOGO = "src/Imagenes/logo2.png";

    public static void generarPDF(Venta venta, Cliente cliente, Empleado empleado, List<DetalleVenta> detalles) throws FileNotFoundException{
        String rutaArchivo = "src/Ventas/Venta_" + venta.getNum_serie() + ".pdf";
        File directorio = new File("ventas");
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        PdfWriter writer = new PdfWriter(rutaArchivo);
        PdfDocument pdf = new PdfDocument(writer);
        try (Document document = new Document(pdf, PageSize.A4)) {
            document.setMargins(36, 36, 36, 36);

            agregarEncabezado(document);
            agregarInformacionVenta(document, venta, cliente, empleado);
            agregarTablaProductos(document, detalles);
            agregarPieFactura(document, calcularTotalVenta(detalles));
            agregarLineaFirma(document);
            System.out.println("El PDF se ha generado correctamente en: " + rutaArchivo);
            abrirPDF(rutaArchivo);
        } catch (Exception e) {
            System.out.println("No se pudo generar PDF");
        }
    }

    private static void agregarEncabezado(Document document) throws IOException {
        Paragraph titulo = new Paragraph("FACTURA")
                .setBold()
                .setFontSize(15)
                .setFontColor(ColorConstants.WHITE)
                .setCharacterSpacing(5f)
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(5)
                .setBackgroundColor(COLOR_PRIMARIO)
                .setWidth(510)
                .setHorizontalAlignment(HorizontalAlignment.CENTER);
        document.add(titulo);

        Table table = new Table(UnitValue.createPercentArray(new float[]{3, 1}));
        table.setWidth(UnitValue.createPercentValue(100));

        Cell cellInfo = new Cell();
        cellInfo.add(new Paragraph(NOMBRE_TIENDA).setBold().setFontSize(18).setFontColor(COLOR_PRIMARIO));
        cellInfo.add(new Paragraph("RUC: " + RUC_TIENDA).setFontSize(10));
        cellInfo.add(new Paragraph("Teléfono: " + TELEFONO_TIENDA).setFontSize(10));
        cellInfo.add(new Paragraph("Dirección: " + DIRECCION_TIENDA).setFontSize(10));
        cellInfo.setBorder(Border.NO_BORDER);
        cellInfo.setVerticalAlignment(VerticalAlignment.MIDDLE);

        Cell cellLogo = new Cell();
        Image logo = new Image(ImageDataFactory.create(RUTA_LOGO));
        logo.setWidth(120);
        cellLogo.add(logo);
        cellLogo.setBorder(Border.NO_BORDER);
        cellLogo.setPaddingLeft(30);
        cellLogo.setTextAlignment(TextAlignment.RIGHT);
        cellLogo.setVerticalAlignment(VerticalAlignment.TOP);

        table.addCell(cellInfo);
        table.addCell(cellLogo);

        document.add(table);
    }

    private static void agregarInformacionVenta(Document document, Venta venta, Cliente cliente, Empleado empleado) {
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 1}));
        table.setWidth(UnitValue.createPercentValue(100));
        

        Cell cellCliente = new Cell();
        cellCliente.add(new Paragraph("Información del Cliente").setBold().setFontColor(COLOR_PRIMARIO));
        cellCliente.add(new Paragraph("Nombre: " + cliente.getNombre() + " " + cliente.getApellido()));
        cellCliente.add(new Paragraph("DNI: " + cliente.getDni()));
        cellCliente.add(new Paragraph("Teléfono: " + cliente.getTelefono()));
        cellCliente.add(new Paragraph("Dirección: " + cliente.getDireccion()));
        cellCliente.setBackgroundColor(COLOR_SECUNDARIO);
        cellCliente.setBorder(Border.NO_BORDER);
        cellCliente.setPadding(10);

        Cell cellVenta = new Cell();
        cellVenta.add(new Paragraph("Detalles de la Venta").setBold().setFontColor(COLOR_PRIMARIO));
        cellVenta.add(new Paragraph("Número de Serie: " + venta.getNum_serie()));
        cellVenta.add(new Paragraph("Fecha: " + venta.getFecha()));
        cellVenta.add(new Paragraph("Empleado: " + empleado.getNombre() + " " + empleado.getApellido()));
        cellVenta.setBackgroundColor(COLOR_SECUNDARIO);
        cellVenta.setBorder(Border.NO_BORDER);
        cellVenta.setPadding(10);

        table.addCell(cellCliente);
        table.addCell(cellVenta);

        document.add(table);
        document.add(new Paragraph("\n"));
    }

    private static void agregarTablaProductos(Document document, List<DetalleVenta> detalles) {
        Table table = new Table(UnitValue.createPercentArray(new float[]{3, 1, 1, 1}));
        table.setWidth(UnitValue.createPercentValue(100));

        String[] headers = {"Producto", "Cantidad", "Precio Unitario", "Total"};
        for (String header : headers) {
            Cell cell = new Cell();
            cell.add(new Paragraph(header).setBold());
            cell.setBackgroundColor(COLOR_PRIMARIO);
            cell.setFontColor(ColorConstants.WHITE);
            cell.setBorder(new SolidBorder(ColorConstants.WHITE, 1));
            cell.setPadding(5);
            table.addHeaderCell(cell);
        }

        for (DetalleVenta detalle : detalles) {
            table.addCell(createCell(detalle.getNombreProducto()));
            table.addCell(createCell(String.valueOf(detalle.getCantidad())));
            table.addCell(createCell(String.format("$%.2f", detalle.getPrecioVenta())));
            double totalDetalle = detalle.getCantidad() * detalle.getPrecioVenta();
            table.addCell(createCell(String.format("$%.2f", totalDetalle)));
        }

        document.add(table);
    }

    private static Cell createCell(String content) {
        Cell cell = new Cell();
        cell.add(new Paragraph(content));
        cell.setBorder(new SolidBorder(COLOR_SECUNDARIO, 1));
        cell.setPadding(5);
        return cell;
    }

    private static void agregarPieFactura(Document document, double totalVenta) {
        Table table = new Table(UnitValue.createPercentArray(new float[]{4, 1}));
        table.setWidth(UnitValue.createPercentValue(100));

        Cell cellTotal = new Cell(1, 2);
        cellTotal.add(new Paragraph("Total").setBold().setFontSize(14));
        cellTotal.setTextAlignment(TextAlignment.RIGHT);
        cellTotal.setBorder(Border.NO_BORDER);
        cellTotal.setPadding(5);
        table.addCell(cellTotal);

        Cell cellValorTotal = new Cell(1, 2);
        cellValorTotal.add(new Paragraph(String.format("$%.2f", totalVenta)).setBold().setFontSize(14).setFontColor(COLOR_PRIMARIO));
        cellValorTotal.setTextAlignment(TextAlignment.RIGHT);
        cellValorTotal.setBorder(new SolidBorder(COLOR_PRIMARIO, 2));
        cellValorTotal.setBackgroundColor(COLOR_SECUNDARIO);
        cellValorTotal.setPadding(5);
        table.addCell(cellValorTotal);

        document.add(new Paragraph("\n"));
        document.add(table);

        Paragraph agradecimiento = new Paragraph("¡Gracias por su compra!")
                .setTextAlignment(TextAlignment.CENTER)
                .setFontColor(COLOR_PRIMARIO)
                .setFontSize(12)
                .setBold()
                .setPaddingTop(20);
        document.add(agradecimiento);
    }

    private static void agregarLineaFirma(Document document) {
        Table table = new Table(UnitValue.createPercentArray(new float[]{1}));
        table.setWidth(UnitValue.createPercentValue(50));
        table.setHorizontalAlignment(HorizontalAlignment.CENTER);

        Cell cellFirma = new Cell();
        cellFirma.setBorderTop(new SolidBorder(ColorConstants.BLACK, 1));
        cellFirma.setBorderBottom(Border.NO_BORDER);
        cellFirma.setBorderLeft(Border.NO_BORDER);
        cellFirma.setBorderRight(Border.NO_BORDER);
        cellFirma.setHeight(40);
        cellFirma.add(new Paragraph("Firma del Cliente").setFontSize(10).setTextAlignment(TextAlignment.CENTER));
        table.addCell(cellFirma);

        document.add(new Paragraph("\n\n"));
        document.add(table);
    }

    private static double calcularTotalVenta(List<DetalleVenta> detalles) {
        return detalles.stream()
                .mapToDouble(detalle -> detalle.getCantidad() * detalle.getPrecioVenta())
                .sum();
    }

    private static void abrirPDF(String rutaArchivo) {
        try {
            File pdfFile = new File(rutaArchivo);
            if (java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().open(pdfFile);
            } else {
                System.out.println("El sistema no soporta la apertura automática de archivos.");
            }
        } catch (IOException e) {
            System.out.println("No se pudo abrir el archivo PDF: " + e.getMessage());
        }
    }
}
