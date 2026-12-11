package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.JOptionPane;

public class FramePago extends javax.swing.JFrame {

    public FramePago() {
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
        lblFactura = new javax.swing.JLabel();
        lstFactura = new javax.swing.JComboBox<>();
        btnActualizarFactura = new javax.swing.JButton();
        lblMetodoDePago = new javax.swing.JLabel();
        lstMetodoDePago = new javax.swing.JComboBox<>();
        btnActualizarMetodoDePago = new javax.swing.JButton();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblMonto = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        lblReferencia = new javax.swing.JLabel();
        txtReferencia = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Pago");
        lblFactura.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFactura.setText("Factura:");
        lstFactura.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarFactura.setText("Actualizar");
        btnActualizarFactura.addActionListener(this::btnActualizarFacturaActionPerformed);
        lblMetodoDePago.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMetodoDePago.setText("Método de pago:");
        lstMetodoDePago.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarMetodoDePago.setText("Actualizar");
        btnActualizarMetodoDePago.addActionListener(this::btnActualizarMetodoDePagoActionPerformed);
        lblFecha.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFecha.setText("Fecha (AAAA-MM-DD):");
        lblMonto.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMonto.setText("Monto:");
        lblReferencia.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblReferencia.setText("Referencia:");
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
                        .addComponent(lblFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblMetodoDePago, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstMetodoDePago, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarMetodoDePago, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblReferencia, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtReferencia, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMetodoDePago, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstMetodoDePago, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarMetodoDePago, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblReferencia, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtReferencia, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        if (lstFactura.getSelectedItem() == null) {
            avisar("Seleccione: Factura");
            return;
        }
        if (lstMetodoDePago.getSelectedItem() == null) {
            avisar("Seleccione: Método de pago");
            return;
        }
        if (txtFecha.getText().trim().isEmpty()) {
            avisar("Falta: Fecha");
            return;
        }
        if (txtMonto.getText().trim().isEmpty()) {
            avisar("Falta: Monto");
            return;
        }
        if (txtReferencia.getText().trim().isEmpty()) {
            avisar("Falta: Referencia");
            return;
        }
        try {
            Pago pago = new Pago();
            pago.setFactura((Factura) lstFactura.getSelectedItem());
            pago.setMetodoPago((MetodoPago) lstMetodoDePago.getSelectedItem());
            pago.setFecha(Date.from(
                LocalDate.parse(txtFecha.getText().trim())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
            pago.setMonto(Double.parseDouble(txtMonto.getText().trim()));
            pago.setReferencia(txtReferencia.getText().trim());
            DataBase.listaPago.add(pago);
            avisar("Registro guardado en Pago");
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        lstFactura.setSelectedIndex(-1);
        lstMetodoDePago.setSelectedIndex(-1);
        txtFecha.setText("");
        txtMonto.setText("");
        txtReferencia.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarFacturaActionPerformed
        lstFactura.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaFactura.toArray()));
        lstFactura.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarFacturaActionPerformed

    private void btnActualizarMetodoDePagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarMetodoDePagoActionPerformed
        lstMetodoDePago.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaMetodoPago.toArray()));
        lstMetodoDePago.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarMetodoDePagoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblFactura;
    private javax.swing.JComboBox<Object> lstFactura;
    private javax.swing.JButton btnActualizarFactura;
    private javax.swing.JLabel lblMetodoDePago;
    private javax.swing.JComboBox<Object> lstMetodoDePago;
    private javax.swing.JButton btnActualizarMetodoDePago;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JLabel lblReferencia;
    private javax.swing.JTextField txtReferencia;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
