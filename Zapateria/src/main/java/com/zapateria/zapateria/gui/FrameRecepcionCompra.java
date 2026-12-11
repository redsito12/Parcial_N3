package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.JOptionPane;

public class FrameRecepcionCompra extends javax.swing.JFrame {

    public FrameRecepcionCompra() {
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
        lblOrdenDeCompra = new javax.swing.JLabel();
        lstOrdenDeCompra = new javax.swing.JComboBox<>();
        btnActualizarOrdenDeCompra = new javax.swing.JButton();
        lblBodega = new javax.swing.JLabel();
        lstBodega = new javax.swing.JComboBox<>();
        btnActualizarBodega = new javax.swing.JButton();
        lblFechaRecepcion = new javax.swing.JLabel();
        txtFechaRecepcion = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Recepcion Compra");
        lblOrdenDeCompra.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblOrdenDeCompra.setText("Orden de compra:");
        lstOrdenDeCompra.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarOrdenDeCompra.setText("Actualizar");
        btnActualizarOrdenDeCompra.addActionListener(this::btnActualizarOrdenDeCompraActionPerformed);
        lblBodega.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblBodega.setText("Bodega:");
        lstBodega.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarBodega.setText("Actualizar");
        btnActualizarBodega.addActionListener(this::btnActualizarBodegaActionPerformed);
        lblFechaRecepcion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaRecepcion.setText("Fecha recepción (AAAA-MM-DD):");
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
                        .addComponent(lblOrdenDeCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstOrdenDeCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarOrdenDeCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(lblOrdenDeCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstOrdenDeCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarOrdenDeCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        if (lstOrdenDeCompra.getSelectedItem() == null) {
            avisar("Seleccione: Orden de compra");
            return;
        }
        if (lstBodega.getSelectedItem() == null) {
            avisar("Seleccione: Bodega");
            return;
        }
        if (txtFechaRecepcion.getText().trim().isEmpty()) {
            avisar("Falta: Fecha recepción");
            return;
        }
        try {
            RecepcionCompra recepcionCompra = new RecepcionCompra();
            recepcionCompra.setOrdenCompra((OrdenCompra) lstOrdenDeCompra.getSelectedItem());
            recepcionCompra.setBodega((Bodega) lstBodega.getSelectedItem());
            
            recepcionCompra.setFechaRecepcion(Date.from(
                LocalDate.parse(txtFechaRecepcion.getText().trim())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
            
            DataBase.listaRecepcionCompra.add(recepcionCompra);
            avisar("Registro guardado en Recepcion Compra");
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        lstOrdenDeCompra.setSelectedIndex(-1);
        lstBodega.setSelectedIndex(-1);
        txtFechaRecepcion.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarOrdenDeCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarOrdenDeCompraActionPerformed
        lstOrdenDeCompra.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaOrdenCompra.toArray()));
        lstOrdenDeCompra.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarOrdenDeCompraActionPerformed

    private void btnActualizarBodegaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarBodegaActionPerformed
        lstBodega.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaBodega.toArray()));
        lstBodega.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarBodegaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblOrdenDeCompra;
    private javax.swing.JComboBox<Object> lstOrdenDeCompra;
    private javax.swing.JButton btnActualizarOrdenDeCompra;
    private javax.swing.JLabel lblBodega;
    private javax.swing.JComboBox<Object> lstBodega;
    private javax.swing.JButton btnActualizarBodega;
    private javax.swing.JLabel lblFechaRecepcion;
    private javax.swing.JTextField txtFechaRecepcion;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
