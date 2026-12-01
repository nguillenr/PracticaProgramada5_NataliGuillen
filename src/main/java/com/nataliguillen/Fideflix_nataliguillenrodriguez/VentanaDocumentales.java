package com.nataliguillen.Fideflix_nataliguillenrodriguez;

import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class VentanaDocumentales extends javax.swing.JFrame {

    // Atributos
    private int idSeleccionado = -1;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaDocumentales.class.getName());

    public VentanaDocumentales() {
        initComponents();

        // Configurar tabla
        tblDocumentales.setColumnSelectionAllowed(false);
        tblDocumentales.setRowSelectionAllowed(true);
        tblDocumentales.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableModel modelo = (DefaultTableModel) tblDocumentales.getModel();
        modelo.setRowCount(0);
    }

    // Obtener datos del documental
    private Documental obtenerDocumental() {

        String titulo = txtTitulo.getText().trim();
        String genero = txtGenero.getText().trim();
        String duracionTexto = txtDuracion.getText().trim();
        String clasificacion = txtClasificacion.getText().trim();
        String tema = txtTema.getText().trim();

        // Validar campos
        if (titulo.isEmpty() || genero.isEmpty() || duracionTexto.isEmpty()
                || clasificacion.isEmpty() || tema.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Por favor, complete todos los campos.");
            return null;
        }

        // Validar duración
        int duracion;

        try {
            duracion = Integer.parseInt(duracionTexto);

            if (duracion <= 0) {
                JOptionPane.showMessageDialog(this,
                        "La duración debe ser mayor que cero.");
                return null;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "La duración debe ser un número entero válido.");
            return null;
        }

        return new Documental(titulo, genero, duracion, clasificacion, tema);
    }

    // Limpiar campos
    private void limpiarCampos() {

        txtTitulo.setText("");
        txtGenero.setText("");
        txtDuracion.setText("");
        txtClasificacion.setText("");
        txtTema.setText("");

        idSeleccionado = -1;
        tblDocumentales.clearSelection();
    }

    // Cargar documentales
    private void cargarDocumentales() {

        String respuesta = Cliente.listarDocumentales();

        // Validar respuesta
        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (!respuesta.equals("OK") && !respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this, respuesta);
            return;
        }

        String[] datos = respuesta.split("\\|", -1);

        if ((datos.length - 1) % 6 != 0) {
            JOptionPane.showMessageDialog(this,
                    "Respuesta incorrecta del servidor.");
            return;
        }

        // Obtener modelo de la tabla
        DefaultTableModel modelo = (DefaultTableModel) tblDocumentales.getModel();

        modelo.setRowCount(0);
        limpiarCampos();

        // Agregar registros
        try {
            for (int i = 1; i < datos.length; i += 6) {

                modelo.addRow(new Object[]{
                    Integer.parseInt(datos[i]),
                    datos[i + 1],
                    datos[i + 2],
                    Integer.parseInt(datos[i + 3]),
                    datos[i + 4],
                    datos[i + 5]
                });
            }

        } catch (NumberFormatException e) {
            modelo.setRowCount(0);
            JOptionPane.showMessageDialog(this,
                    "Error en los datos recibidos.");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        txtGenero = new javax.swing.JTextField();
        txtDuracion = new javax.swing.JTextField();
        txtClasificacion = new javax.swing.JTextField();
        txtTema = new javax.swing.JTextField();
        btnGuardarDocumental = new javax.swing.JButton();
        btnVolverMenu = new javax.swing.JButton();
        btnVerDocumentales = new javax.swing.JButton();
        btnActualizarDocumental = new javax.swing.JButton();
        btnEliminarDocumental = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDocumentales = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DOCUMENTALES – FIDEFLIX");

        jLabel2.setText("Titulo:");

        jLabel3.setText("Genero:");

        jLabel4.setText("Duracion (minutos):");

        jLabel5.setText("Clasificacion:");

        jLabel6.setText("Tema:");

        btnGuardarDocumental.setText("Guardar documental");
        btnGuardarDocumental.addActionListener(this::btnGuardarDocumentalActionPerformed);

        btnVolverMenu.setText("Volver al menu");
        btnVolverMenu.addActionListener(this::btnVolverMenuActionPerformed);

        btnVerDocumentales.setText("Ver documentales registrados");
        btnVerDocumentales.addActionListener(this::btnVerDocumentalesActionPerformed);

        btnActualizarDocumental.setText("Actualizar documental");
        btnActualizarDocumental.addActionListener(this::btnActualizarDocumentalActionPerformed);

        btnEliminarDocumental.setText("Eliminar documental");
        btnEliminarDocumental.addActionListener(this::btnEliminarDocumentalActionPerformed);

        tblDocumentales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Titulo", "Genero", "Duracion", "Clasificacion", "Tema"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDocumentales.getTableHeader().setReorderingAllowed(false);
        tblDocumentales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDocumentalesMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblDocumentales);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardarDocumental)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                        .addComponent(btnActualizarDocumental)
                        .addGap(65, 65, 65)
                        .addComponent(btnEliminarDocumental))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTema)
                            .addComponent(txtClasificacion)
                            .addComponent(txtDuracion)
                            .addComponent(txtGenero)
                            .addComponent(txtTitulo, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(157, 157, 157))
            .addGroup(layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(btnVerDocumentales)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVolverMenu)
                .addGap(97, 97, 97))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtClasificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(txtTema, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarDocumental)
                    .addComponent(btnEliminarDocumental)
                    .addComponent(btnActualizarDocumental))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVerDocumentales)
                    .addComponent(btnVolverMenu))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarDocumentalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarDocumentalActionPerformed
        // Obtener documental
        Documental documental = obtenerDocumental();

        if (documental == null) {
            return;
        }

        // Registrar documental
        String respuesta = Cliente.registrarDocumental(documental);

        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this,
                    "Documental registrado correctamente.");

            limpiarCampos();
            cargarDocumentales();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }
    }//GEN-LAST:event_btnGuardarDocumentalActionPerformed

    private void btnVolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverMenuActionPerformed
        // TODO add your handling code here:

        //Abrir nuevamente la ventana principal
        VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
        ventanaPrincipal.setVisible(true);

        //Cerrar únicamente la ventana de documentales
        this.dispose();

    }//GEN-LAST:event_btnVolverMenuActionPerformed

    private void btnVerDocumentalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDocumentalesActionPerformed
        // Consultar documentales
        cargarDocumentales();
    }//GEN-LAST:event_btnVerDocumentalesActionPerformed

    private void btnActualizarDocumentalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarDocumentalActionPerformed
        // Validar selección
        if (idSeleccionado == -1
                || tblDocumentales.getSelectedRow() == -1
                || idSeleccionado != (int) tblDocumentales.getValueAt(
                        tblDocumentales.getSelectedRow(), 0)) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione un documental de la tabla.");
            return;
        }

        // Obtener documental
        Documental documental = obtenerDocumental();

        if (documental == null) {
            return;
        }

        documental.setId(idSeleccionado);

        // Actualizar documental
        String respuesta = Cliente.actualizarDocumental(documental);

        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this,
                    "Documental actualizado correctamente.");

            limpiarCampos();
            cargarDocumentales();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }
    }//GEN-LAST:event_btnActualizarDocumentalActionPerformed

    private void btnEliminarDocumentalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarDocumentalActionPerformed
        // Validar selección
        if (idSeleccionado == -1
                || tblDocumentales.getSelectedRow() == -1
                || idSeleccionado != (int) tblDocumentales.getValueAt(
                        tblDocumentales.getSelectedRow(), 0)) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione un documental de la tabla.");
            return;
        }

        // Confirmar eliminación
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar el documental seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        // Eliminar documental
        String respuesta = Cliente.eliminarDocumental(idSeleccionado);

        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this,
                    "Documental eliminado correctamente.");

            limpiarCampos();
            cargarDocumentales();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }
    }//GEN-LAST:event_btnEliminarDocumentalActionPerformed

    private void tblDocumentalesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDocumentalesMouseClicked
        // Obtener fila seleccionada
        int fila = tblDocumentales.getSelectedRow();

        if (fila == -1) {
            limpiarCampos();
            return;
        }

        // Obtener identificador
        idSeleccionado = (int) tblDocumentales.getValueAt(fila, 0);

        // Cargar datos en los campos
        txtTitulo.setText(tblDocumentales.getValueAt(fila, 1).toString());
        txtGenero.setText(tblDocumentales.getValueAt(fila, 2).toString());
        txtDuracion.setText(tblDocumentales.getValueAt(fila, 3).toString());
        txtClasificacion.setText(tblDocumentales.getValueAt(fila, 4).toString());
        txtTema.setText(tblDocumentales.getValueAt(fila, 5).toString());
    }//GEN-LAST:event_tblDocumentalesMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaDocumentales().setVisible(true));

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarDocumental;
    private javax.swing.JButton btnEliminarDocumental;
    private javax.swing.JButton btnGuardarDocumental;
    private javax.swing.JButton btnVerDocumentales;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblDocumentales;
    private javax.swing.JTextField txtClasificacion;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtTema;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
