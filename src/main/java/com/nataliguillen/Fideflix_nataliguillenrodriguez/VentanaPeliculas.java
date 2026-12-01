package com.nataliguillen.Fideflix_nataliguillenrodriguez;

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class VentanaPeliculas extends javax.swing.JFrame {

    // Atributos
    private int idSeleccionado = -1;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPeliculas.class.getName());

    // Constructor
    public VentanaPeliculas() {
        initComponents();

        // Configurar tabla
        tblPeliculas.setColumnSelectionAllowed(false);
        tblPeliculas.setRowSelectionAllowed(true);
        tblPeliculas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableModel modelo
                = (DefaultTableModel) tblPeliculas.getModel();

        modelo.setRowCount(0);
    }

    // Obtener datos de la película
    private Pelicula obtenerPelicula() {

        String titulo = txtTitulo.getText().trim();
        String genero = txtGenero.getText().trim();
        String duracionTexto = txtDuracion.getText().trim();
        String clasificacion = txtClasificacion.getText().trim();
        String director = txtDirector.getText().trim();

        // Validar campos
        if (titulo.isEmpty() || genero.isEmpty()
                || duracionTexto.isEmpty()
                || clasificacion.isEmpty()
                || director.isEmpty()) {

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

        return new Pelicula(titulo, genero, duracion,
                clasificacion, director);
    }

    // Limpiar campos
    private void limpiarCampos() {

        txtTitulo.setText("");
        txtGenero.setText("");
        txtDuracion.setText("");
        txtClasificacion.setText("");
        txtDirector.setText("");

        idSeleccionado = -1;
        tblPeliculas.clearSelection();
    }

    // Cargar películas
    private void cargarPeliculas() {

        String respuesta = Cliente.listarPeliculas();

        // Validar respuesta
        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (!respuesta.equals("OK")
                && !respuesta.startsWith("OK|")) {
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
        DefaultTableModel modelo
                = (DefaultTableModel) tblPeliculas.getModel();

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
        txtDirector = new javax.swing.JTextField();
        btnGuardarPelicula = new javax.swing.JButton();
        btnVolverMenu = new javax.swing.JButton();
        btnVerPeliculas = new javax.swing.JButton();
        btnActualizarPelicula = new javax.swing.JButton();
        btnEliminarPelicula = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPeliculas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("PELÍCULAS – FIDEFLIX");

        jLabel2.setText("Titulo:");

        jLabel3.setText("Genero:");

        jLabel4.setText("Duracion (minutos):");

        jLabel5.setText("Clasificacion:");

        jLabel6.setText("Director:");

        txtTitulo.addActionListener(this::txtTituloActionPerformed);

        btnGuardarPelicula.setText("Guardar pelicula");
        btnGuardarPelicula.addActionListener(this::btnGuardarPeliculaActionPerformed);

        btnVolverMenu.setText("Volver al menu");
        btnVolverMenu.addActionListener(this::btnVolverMenuActionPerformed);

        btnVerPeliculas.setText("Ver peliculas registradas");
        btnVerPeliculas.addActionListener(this::btnVerPeliculasActionPerformed);

        btnActualizarPelicula.setText("Actualizar pelicula");
        btnActualizarPelicula.addActionListener(this::btnActualizarPeliculaActionPerformed);

        btnEliminarPelicula.setText("Eliminar pelicula");
        btnEliminarPelicula.addActionListener(this::btnEliminarPeliculaActionPerformed);

        tblPeliculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Titulo", "Genero", "Duracion", "Clasificacion", "Director"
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
        tblPeliculas.setColumnSelectionAllowed(true);
        tblPeliculas.getTableHeader().setReorderingAllowed(false);
        tblPeliculas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPeliculasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPeliculas);
        tblPeliculas.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardarPelicula)
                        .addGap(61, 61, 61)
                        .addComponent(btnActualizarPelicula)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminarPelicula))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 533, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(131, 131, 131)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addContainerGap()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 287, Short.MAX_VALUE)
                                    .addComponent(txtGenero)
                                    .addComponent(txtDuracion)
                                    .addComponent(txtClasificacion)
                                    .addComponent(txtDirector)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(198, 198, 198)
                                .addComponent(btnVolverMenu))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(168, 168, 168)
                                .addComponent(btnVerPeliculas)))
                        .addGap(0, 0, Short.MAX_VALUE)))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtClasificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtDirector, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarPelicula)
                    .addComponent(btnActualizarPelicula)
                    .addComponent(btnEliminarPelicula))
                .addGap(18, 18, 18)
                .addComponent(btnVerPeliculas)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVolverMenu)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTituloActionPerformed

    private void btnGuardarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarPeliculaActionPerformed

        // Obtener datos
        Pelicula pelicula = obtenerPelicula();

        if (pelicula == null) {
            return;
        }

        // Registrar película
        String respuesta = Cliente.registrarPelicula(pelicula);

        // Validar respuesta
        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {

            JOptionPane.showMessageDialog(this,
                    "Película registrada correctamente.");

            limpiarCampos();
            cargarPeliculas();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }

    }//GEN-LAST:event_btnGuardarPeliculaActionPerformed

    private void btnVolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverMenuActionPerformed
        // TODO add your handling code here:

        //Abrir nuevamente la ventana principal
        VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
        ventanaPrincipal.setVisible(true);

        //Cerrar únicamente la ventana de películas
        this.dispose();

    }//GEN-LAST:event_btnVolverMenuActionPerformed

    private void btnVerPeliculasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerPeliculasActionPerformed
        // Consultar películas
        cargarPeliculas();

    }//GEN-LAST:event_btnVerPeliculasActionPerformed

    private void btnActualizarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarPeliculaActionPerformed
        // Validar selección
        if (idSeleccionado == -1
                || tblPeliculas.getSelectedRow() == -1
                || idSeleccionado != (int) tblPeliculas.getValueAt(
                        tblPeliculas.getSelectedRow(), 0)) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione una película de la tabla.");
            return;
        }

        // Obtener datos
        Pelicula pelicula = obtenerPelicula();

        if (pelicula == null) {
            return;
        }

        pelicula.setId(idSeleccionado);

        // Actualizar película
        String respuesta = Cliente.actualizarPelicula(pelicula);

        // Validar respuesta
        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {

            JOptionPane.showMessageDialog(this,
                    "Película actualizada correctamente.");

            limpiarCampos();
            cargarPeliculas();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }
    }//GEN-LAST:event_btnActualizarPeliculaActionPerformed

    private void btnEliminarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarPeliculaActionPerformed
        // Validar selección
        if (idSeleccionado == -1
                || tblPeliculas.getSelectedRow() == -1
                || idSeleccionado != (int) tblPeliculas.getValueAt(
                        tblPeliculas.getSelectedRow(), 0)) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione una película de la tabla.");
            return;
        }

        // Confirmar eliminación
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar la película seleccionada?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        // Eliminar película
        String respuesta = Cliente.eliminarPelicula(idSeleccionado);

        // Validar respuesta
        if (respuesta == null) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo comunicar con el servidor.");
            return;
        }

        if (respuesta.startsWith("OK|")) {

            JOptionPane.showMessageDialog(this,
                    "Película eliminada correctamente.");

            limpiarCampos();
            cargarPeliculas();

        } else {
            JOptionPane.showMessageDialog(this, respuesta);
        }
    }//GEN-LAST:event_btnEliminarPeliculaActionPerformed

    private void tblPeliculasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPeliculasMouseClicked
        // Obtener fila seleccionada
        int fila = tblPeliculas.getSelectedRow();

        if (fila == -1) {
            limpiarCampos();
            return;
        }

        // Obtener identificador
        idSeleccionado = (int) tblPeliculas.getValueAt(fila, 0);

        // Cargar datos en los campos
        txtTitulo.setText(tblPeliculas.getValueAt(fila, 1).toString());
        txtGenero.setText(tblPeliculas.getValueAt(fila, 2).toString());
        txtDuracion.setText(tblPeliculas.getValueAt(fila, 3).toString());
        txtClasificacion.setText(tblPeliculas.getValueAt(fila, 4).toString());
        txtDirector.setText(tblPeliculas.getValueAt(fila, 5).toString());
    }//GEN-LAST:event_tblPeliculasMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new VentanaPeliculas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarPelicula;
    private javax.swing.JButton btnEliminarPelicula;
    private javax.swing.JButton btnGuardarPelicula;
    private javax.swing.JButton btnVerPeliculas;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPeliculas;
    private javax.swing.JTextField txtClasificacion;
    private javax.swing.JTextField txtDirector;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
