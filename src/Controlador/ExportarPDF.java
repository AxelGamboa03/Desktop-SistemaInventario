package Controlador;

import DAO.DAOClienteImpl;
import Modelo.Cliente;
import Vista.FormPrincipal;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.itextpdf.text.Document;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ExportarPDF {

    static private String fechaActual = "";
    static private String nombreArchivoPDFVenta = "";

    public static void generarFacturaPDF(String codigo, String numeroFactura, FormPrincipal c) throws Exception {
        DAOClienteImpl d = new DAOClienteImpl();
        Cliente cli = d.buscarCodigo(codigo);

        Date date = new Date();
        fechaActual = new SimpleDateFormat("yyyy/MM/dd").format(date);
        // Cambiar el formato de la fecha de / a _
        String fechaNueva = fechaActual.replace("/", "_");

        nombreArchivoPDFVenta = "Venta_" + cli.getNombre()+cli.getApellido() + "_" + fechaNueva + ".pdf";

        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos PDF", ".pdf");
        chooser.setFileFilter(filter);
        chooser.setDialogTitle("Guardar archivo");
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setSelectedFile(new File(nombreArchivoPDFVenta));

        // Si el usuario aprueba la selección, guarda el archivo en la ruta seleccionada
        if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = chooser.getSelectedFile();
            // Asegurarse de que el archivo tenga la extensión .pdf
            String ruta = archivoSeleccionado.getAbsolutePath();
            if (!ruta.endsWith(".pdf")) {
                ruta += ".pdf"; // Añadir la extensión si no la tiene
            }

            try (FileOutputStream fos = new FileOutputStream(ruta)) {
                Document doc = new Document();
                PdfWriter.getInstance((com.itextpdf.text.Document) doc, fos);
                doc.open();
                Image img = Image.getInstance("src/Imagenes/logo.png");
                Paragraph fecha = new Paragraph();
                //Tipo de letra - color
                Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLACK);
                fecha.add(Chunk.NEWLINE); // agregar nueva línea
                fecha.add("Factura: " + numeroFactura + "\nFecha: " + fechaActual + "\n\n");

                PdfPTable Encabezado = new PdfPTable(4);
                Encabezado.setWidthPercentage(100);
                Encabezado.getDefaultCell().setBorder(0); // quitar el borde de la tabla

                // tamaño de las celdas
                float[] ColumnaEncabezado = new float[]{20f, 30f, 70f, 40f};
                Encabezado.setWidths(ColumnaEncabezado);
                Encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);
                // agregar celdas
                Encabezado.addCell(img);

                Encabezado.addCell(""); // celda vacía
                Encabezado.addCell("RUC: 20370146994 \nNOMBRE: CORPORACION ACEROS AREQUIPA S.A. "
                        + "\nPÁGINA: www.acerosarequipa.com \nDIRECCIÓN: Car. Panamericana Sur Nro. 241 Panamericana Sur ");
                Encabezado.addCell(fecha);
                doc.add(Encabezado);

                // CUERPO
                Paragraph cliente = new Paragraph();
                cliente.add(Chunk.NEWLINE); // nueva línea
                cliente.add("Datos del cliente: " + "\n\n");
                doc.add(cliente);
                // DATOS DEL CLIENTE
                PdfPTable tablaCliente = new PdfPTable(4);
                tablaCliente.setWidthPercentage(100);
                tablaCliente.getDefaultCell().setBorder(0); // quitar bordes
                // tamaño de las celdas
                float[] ColumnaCliente = new float[]{25f, 45f, 30f, 40f};
                tablaCliente.setWidths(ColumnaCliente);
                tablaCliente.setHorizontalAlignment(Element.ALIGN_LEFT);
                PdfPCell cliente1 = new PdfPCell(new Phrase("DNI: ", negrita));
                PdfPCell cliente2 = new PdfPCell(new Phrase("Nombre: ", negrita));
                PdfPCell cliente3 = new PdfPCell(new Phrase("Teléfono: ", negrita));
                PdfPCell cliente4 = new PdfPCell(new Phrase("Dirección: ", negrita));
                // quitar bordes 
                cliente1.setBorder(0);
                cliente2.setBorder(0);
                cliente3.setBorder(0);
                cliente4.setBorder(0);
                // agregar celdas a la tabla
                tablaCliente.addCell(cliente1);
                tablaCliente.addCell(cliente2);
                tablaCliente.addCell(cliente3);
                tablaCliente.addCell(cliente4);
                tablaCliente.addCell(cli.getDni());
                tablaCliente.addCell(cli.getNombre() + " " + cli.getApellido());
                tablaCliente.addCell(cli.getTelefono());
                tablaCliente.addCell(cli.getDireccion());
                // agregar al documento
                doc.add(tablaCliente);

                // ESPACIO EN BLANCO
                Paragraph espacio = new Paragraph();
                espacio.add(Chunk.NEWLINE);
                espacio.add("");
                espacio.setAlignment(Element.ALIGN_CENTER);
                doc.add(espacio);

                // AGREGAR LOS PRODUCTOS
                PdfPTable tablaProducto = new PdfPTable(4);
                tablaProducto.setWidthPercentage(100);
                tablaProducto.getDefaultCell().setBorder(0);
                // tamaño de celdas
                float[] ColumnaProducto = new float[]{15f, 50f, 15f, 20f};
                tablaProducto.setWidths(ColumnaProducto);
                tablaProducto.setHorizontalAlignment(Element.ALIGN_LEFT);

                PdfPCell producto1 = new PdfPCell(new Phrase("Cantidad: ", negrita));
                PdfPCell producto2 = new PdfPCell(new Phrase("Descripción: ", negrita));
                PdfPCell producto3 = new PdfPCell(new Phrase("Precio Unitario: ", negrita));
                PdfPCell producto4 = new PdfPCell(new Phrase("Precio Total: ", negrita));
                // quitar bordes
                producto1.setBorder(1);
                producto2.setBorder(1);
                producto3.setBorder(1);
                producto4.setBorder(1);
                // agregar color al encabezado del producto

                producto1.setBackgroundColor(BaseColor.LIGHT_GRAY);
                producto2.setBackgroundColor(BaseColor.LIGHT_GRAY);
                producto3.setBackgroundColor(BaseColor.LIGHT_GRAY);
                producto4.setBackgroundColor(BaseColor.LIGHT_GRAY);
                // agregar celdas a la tabla
                tablaProducto.addCell(producto1);
                tablaProducto.addCell(producto2);
                tablaProducto.addCell(producto3);
                tablaProducto.addCell(producto4);

                for (int i = 0; i < c.tblTablaVenta.getRowCount(); i++) {
                    String producto = c.tblTablaVenta.getValueAt(i, 2).toString();
                    String cantidad = c.tblTablaVenta.getValueAt(i, 3).toString();
                    String precio = c.tblTablaVenta.getValueAt(i, 4).toString();
                    String total = c.tblTablaVenta.getValueAt(i, 5).toString();

                    tablaProducto.addCell(cantidad);
                    tablaProducto.addCell(producto);
                    tablaProducto.addCell(precio);
                    tablaProducto.addCell(total);
                }
                // agregar al documento
                doc.add(tablaProducto);

                // Total pagar
                Paragraph info = new Paragraph();
                info.add(Chunk.NEWLINE);
                info.add("Total a pagar: " + c.lblMontoDineroVenta.getText());
                info.setAlignment(Element.ALIGN_RIGHT);
                doc.add(info);

                // Firma
                Paragraph firma = new Paragraph();
                firma.add(Chunk.NEWLINE);
                firma.add("Cancelación y firma\n\n");
                firma.add("_______________________");
                firma.setAlignment(Element.ALIGN_CENTER);
                doc.add(firma);

                // Mensaje
                Paragraph mensaje = new Paragraph();
                mensaje.add(Chunk.NEWLINE);
                mensaje.add("¡Gracias por su compra!");
                mensaje.setAlignment(Element.ALIGN_CENTER);
                doc.add(mensaje);

                // cerrar el documento
                doc.close();
                // abrir el documento al ser generado automáticamente
                Desktop.getDesktop().open(new File(ruta));
            } catch (DocumentException | IOException e) {
                System.out.println("Error en: " + e);
            }
        }
    }
}
