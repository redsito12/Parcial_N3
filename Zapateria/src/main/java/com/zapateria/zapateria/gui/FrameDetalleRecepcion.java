package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import javax.swing.JOptionPane;

public class FrameDetalleRecepcion extends javax.swing.JFrame {

    public FrameDetalleRecepcion() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblRecepcion = new javax.swing.JLabel();
        lstRecepcion = new javax.swing.JComboBox<>();
        btnActualizarRecepcion = new javax.swing.JButton();
        lblMateriaPrima = new javax.swing.JLabel();
        lstLoteMateriaPrima = new javax.swing.JComboBox<>();
        btnActualizarMateriaPrima = new javax.swing.JButton();
        lblCantidadRecibida = new javax.swing.JLabel();
        txtCantidadRecibida = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Detalle Recepcion");

        lblRecepcion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblRecepcion.setText("Recepción:");

        btnActualizarRecepcion.setText("Actualizar");
        btnActualizarRecepcion.addActionListener(this::btnActualizarRecepcionActionPerformed);

        lblMateriaPrima.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMateriaPrima.setText("Lote Materia Prima:");

        btnActualizarMateriaPrima.setText("Actualizar");
        btnActualizarMateriaPrima.addActionListener(this::btnActualizarMateriaPrimaActionPerformed);

        lblCantidadRecibida.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCantidadRecibida.setText("Cantidad recibida:");

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 683, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstLoteMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(325, 325, 325)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstLoteMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed

        if (lstRecepcion.getSelectedItem() == null) {
            avisar("Seleccione: Recepción");
            return;
        }
        if (lstLoteMateriaPrima.getSelectedItem() == null) {
            avisar("Seleccione: Lote Materia Prima");
            return;
        }
        if (txtCantidadRecibida.getText().trim().isEmpty()) {
            avisar("Falta: Cantidad recibida");
            return;
        }
        try {
            DetalleRecepcion detalle = new DetalleRecepcion();

            detalle.setRecepcion(
                (RecepcionCompra) lstRecepcion.getSelectedItem()
            );

            detalle.setLote(
                (LoteMateriaPrima) lstLoteMateriaPrima.getSelectedItem()
            );
            
            double cantidad = Double.parseDouble(txtCantidadRecibida.getText().trim());

            if (cantidad <= 0) {
                avisar("La cantidad recibida debe ser mayor que cero");
                return;
            }

            detalle.setCantidadRecibida(cantidad);
            
            DataBase.listaDetalleRecepcion.add(detalle);
            
            avisar("Registro guardado en Detalle Recepcion");
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        lstRecepcion.setSelectedIndex(-1);
        lstLoteMateriaPrima.setSelectedIndex(-1);
        txtCantidadRecibida.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarRecepcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarRecepcionActionPerformed
        lstRecepcion.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaRecepcionCompra.toArray()));
        lstRecepcion.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarRecepcionActionPerformed

    private void btnActualizarMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarMateriaPrimaActionPerformed
        lstLoteMateriaPrima.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaMateriaPrima.toArray()));
        lstLoteMateriaPrima.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarMateriaPrimaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarMateriaPrima;
    private javax.swing.JButton btnActualizarRecepcion;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JLabel lblCantidadRecibida;
    private javax.swing.JLabel lblMateriaPrima;
    private javax.swing.JLabel lblRecepcion;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JComboBox<Object> lstLoteMateriaPrima;
    private javax.swing.JComboBox<Object> lstRecepcion;
    private javax.swing.JTextField txtCantidadRecibida;
    // End of variables declaration//GEN-END:variables
}
