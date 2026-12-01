package com.nataliguillen.Fideflix_nataliguillenrodriguez;

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class VentanaSeries extends javax.swing.JFrame {

    // Atributos
    private int idSeleccionado = -1;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaSeries.class.getName());

    /**
     * Creates new form VentanaSeries
     */
    public VentanaSeries() {
        initComponents();

        // Configurar tabla
        tblSeries.setColumnSelectionAllowed(false);
        tblSeries.setRowSelectionAllowed(true);
        tblSeries.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableModel modelo = (DefaultTableModel) tblSeries.getModel();
        modelo.setRowCount(0);
    }
    // Obtener datos de la serie

    private Serie obtenerSerie() {

        String titulo = txtTitulo.getText().trim();
        String genero = txtGenero.getText().trim();
        String duracionTexto = txtDuracion.getText().trim();
        String clasificacion = txtClasificacion.getText().trim();
        String temporadasTexto = txtTemporadas.getText().trim();

        // Validar campos
        if (titulo.isEmpty() || genero.isEmpty()
                || duracionTexto.isEmpty()
                || clasificacion.isEmpty()
                || temporadasTexto.isEmpty()) {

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

        // Validar temporadas
        int numeroTemporadas;

        try {
            numeroTemporadas = Integer.parseInt(temporadasTexto);

            if (numeroTemporadas <= 0) {
                JOptionPane.showMessageDialog(this,
                        "El número de temporadas debe ser mayor que cero.");
                return null;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El número de temporadas debe ser un número entero válido.");
            return null;
        }

        return new Serie(titulo, genero, duracion,
                clasificacion, numeroTemporadas);
    }
    // Limpiar campos

    private void limpiarCampos() {

        txtTitulo.setText("");
        txtGenero.setText("");
        txtDuracion.setText("");
        txtClasificacion.setText("");
        txtTemporadas.setText("");

        idSeleccionado = -1;
        tblSeries.clearSelection();
    }
    // Cargar series

    private void cargarSeries() {

        String respuesta = Cliente.listarSeries();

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
        DefaultTableModel modelo = (DefaultTableModel) tblSeries.getModel();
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
                    Integer.parseInt(datos[i + 5])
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
        txtDuracion = new javax.swing.JTextField();
        txtTitulo = new javax.swing.JTextField();
        txtGenero = new javax.swing.JTextField();
        txtClasificacion = new javax.swing.JTextField();
        txtTemporadas = new javax.swing.JTextField();
        btnGuardarSerie = new javax.swing.JButton();
        btnVolverMenu = new javax.swing.JButton();
        btnVerSeries = new javax.swing.JButton();
        btnActualizarSerie = new javax.swing.JButton();
        btnEliminarSerie = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSeries = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("SERIES – FIDEFLIX");

        jLabel2.setText("Titulo:");

        jLabel3.setText("Genero:");

        jLabel4.setText("Duracion (minutos):");

        jLabel5.setText("Clasificacion:");

        jLabel6.setText("Temporadas:");

        btnGuardarSerie.setText("Guardar serie");
        btnGuardarSerie.addActionListener(this::btnGuardarSerieActionPerformed);

        btnVolverMenu.setText("Volver al menu");
        btnVolverMenu.addActionListener(this::btnVolverMenuActionPerformed);

        btnVerSeries.setText("Ver series registradas");
        btnVerSeries.addActionListener(this::btnVerSeriesActionPerformed);

        btnActualizarSerie.setText("Actualizar serie");
        btnActualizarSerie.addActionListener(this::btnActualizarSerieActionPerformed);

        btnEliminarSerie.setText("Eliminar serie");
        btnEliminarSerie.addActionListener(this::btnEliminarSerieActionPerformed);

        tblSeries.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Titulo", "Genero", "Duracion", "Clasificacion", "Temporadas"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class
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
        tblSeries.getTableHeader().setReorderingAllowed(false);
        tblSeries.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSeriesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSeries);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(193, 193, 193))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 117, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTitulo)
                            .addComponent(txtGenero)
                            .addComponent(txtDuracion)
                            .addComponent(txtClasificacion)
                            .addComponent(txtTemporadas))
                        .addGap(24, 24, 24))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardarSerie)
                        .addGap(104, 104, 104)
                        .addComponent(btnActualizarSerie)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminarSerie)
                        .addContainerGap())))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addComponent(btnVerSeries)
                        .addGap(18, 18, 18)
                        .addComponent(btnVolverMenu))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 466, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtClasificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTemporadas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarSerie)
                    .addComponent(btnActualizarSerie)
                    .addComponent(btnEliminarSerie))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVerSeries)
                    .addComponent(btnVolverMenu))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarSerieActionPerformed

        // Obtener datos
        Serie serie = obtenerSerie();

        if (serie == null) {
            return;
        }

        // Registrar serie
        String respuesta = Cliente.registrarSerie(serie);

        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this,
                    "Serie registrada correctamente.");

            limpiarCampos();
            cargarSeries();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }

    }//GEN-LAST:event_btnGuardarSerieActionPerformed

    private void btnVolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverMenuActionPerformed
        // TODO add your handling code here:

        //Abrir nuevamente la ventana principal
        VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
        ventanaPrincipal.setVisible(true);

        //Cerrar únicamente la ventana de series
        this.dispose();

    }//GEN-LAST:event_btnVolverMenuActionPerformed

    private void btnVerSeriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerSeriesActionPerformed
        // Consultar series
        cargarSeries();

    }//GEN-LAST:event_btnVerSeriesActionPerformed

    private void btnActualizarSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarSerieActionPerformed

        // Validar selección
        if (idSeleccionado == -1
                || tblSeries.getSelectedRow() == -1
                || idSeleccionado != (int) tblSeries.getValueAt(
                        tblSeries.getSelectedRow(), 0)) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione una serie de la tabla.");
            return;
        }

        // Obtener datos
        Serie serie = obtenerSerie();

        if (serie == null) {
            return;
        }

        serie.setId(idSeleccionado);

        // Actualizar serie
        String respuesta = Cliente.actualizarSerie(serie);

        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this,
                    "Serie actualizada correctamente.");

            limpiarCampos();
            cargarSeries();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }

    }//GEN-LAST:event_btnActualizarSerieActionPerformed

    private void btnEliminarSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarSerieActionPerformed

        // Validar selección
        if (idSeleccionado == -1
                || tblSeries.getSelectedRow() == -1
                || idSeleccionado != (int) tblSeries.getValueAt(
                        tblSeries.getSelectedRow(), 0)) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione una serie de la tabla.");
            return;
        }

        // Confirmar eliminación
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar la serie seleccionada?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        // Eliminar serie
        String respuesta = Cliente.eliminarSerie(idSeleccionado);

        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {
            JOptionPane.showMessageDialog(this,
                    "Serie eliminada correctamente.");

            limpiarCampos();
            cargarSeries();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }

    }//GEN-LAST:event_btnEliminarSerieActionPerformed

    private void tblSeriesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSeriesMouseClicked

        // Obtener fila seleccionada
        int fila = tblSeries.getSelectedRow();

        if (fila == -1) {
            limpiarCampos();
            return;
        }

        // Obtener datos de la serie
        idSeleccionado = (int) tblSeries.getValueAt(fila, 0);

        txtTitulo.setText(tblSeries.getValueAt(fila, 1).toString());
        txtGenero.setText(tblSeries.getValueAt(fila, 2).toString());
        txtDuracion.setText(tblSeries.getValueAt(fila, 3).toString());
        txtClasificacion.setText(tblSeries.getValueAt(fila, 4).toString());
        txtTemporadas.setText(tblSeries.getValueAt(fila, 5).toString());

    }//GEN-LAST:event_tblSeriesMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new VentanaSeries().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarSerie;
    private javax.swing.JButton btnEliminarSerie;
    private javax.swing.JButton btnGuardarSerie;
    private javax.swing.JButton btnVerSeries;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblSeries;
    private javax.swing.JTextField txtClasificacion;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtTemporadas;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
