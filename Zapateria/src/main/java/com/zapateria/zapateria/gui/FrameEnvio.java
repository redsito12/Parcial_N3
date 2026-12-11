package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import javax.swing.JOptionPane;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class FrameEnvio extends javax.swing.JFrame {

    public FrameEnvio() {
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
        lblNumeroDeGuia = new javax.swing.JLabel();
        txtNumeroDeGuia = new javax.swing.JTextField();
        lblPedido = new javax.swing.JLabel();
        lstPedido = new javax.swing.JComboBox<>();
        btnActualizarPedido = new javax.swing.JButton();
        lblVehiculo = new javax.swing.JLabel();
        lstVehiculo = new javax.swing.JComboBox<>();
        btnActualizarVehiculo = new javax.swing.JButton();
        lblFechaEnvio = new javax.swing.JLabel();
        txtFechaEnvio = new javax.swing.JTextField();
        lblFechaEntrega = new javax.swing.JLabel();
        txtFechaEntrega = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        txtEstado = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Envio");
        lblNumeroDeGuia.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNumeroDeGuia.setText("Número de guía:");
        lblPedido.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPedido.setText("Pedido:");
        lstPedido.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarPedido.setText("Actualizar");
        btnActualizarPedido.addActionListener(this::btnActualizarPedidoActionPerformed);
        lblVehiculo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVehiculo.setText("Vehículo:");
        lstVehiculo.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarVehiculo.setText("Actualizar");
        btnActualizarVehiculo.addActionListener(this::btnActualizarVehiculoActionPerformed);
        lblFechaEnvio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaEnvio.setText("Fecha envío (AAAA-MM-DD):");
        lblFechaEntrega.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaEntrega.setText("Fecha entrega (AAAA-MM-DD):");
        lblEstado.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblEstado.setText("Estado:");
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
                        .addComponent(lblNumeroDeGuia, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtNumeroDeGuia, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(lblNumeroDeGuia, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNumeroDeGuia, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        if (txtNumeroDeGuia.getText().trim().isEmpty()) {
            avisar("Falta: Número de guía");
            return;
        }
        if (lstPedido.getSelectedItem() == null) {
            avisar("Seleccione: Pedido");
            return;
        }
        if (lstVehiculo.getSelectedItem() == null) {
            avisar("Seleccione: Vehículo");
            return;
        }
        if (txtFechaEnvio.getText().trim().isEmpty()) {
            avisar("Falta: Fecha envío");
            return;
        }
        if (txtFechaEntrega.getText().trim().isEmpty()) {
            avisar("Falta: Fecha entrega");
            return;
        }
        if (txtEstado.getText().trim().isEmpty()) {
            avisar("Falta: Estado");
            return;
        }
        try {
            Envio envio = new Envio();
            envio.setNumeroGuia(txtNumeroDeGuia.getText().trim());
            envio.setPedido((Pedido) lstPedido.getSelectedItem());
            envio.setVehiculo((Vehiculo) lstVehiculo.getSelectedItem());
            
            envio.setFechaEnvio(Date.from(
                LocalDate.parse(txtFechaEnvio.getText().trim())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
            
            envio.setFechaEntrega(Date.from(
                LocalDate.parse(txtFechaEntrega.getText().trim())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
            
            envio.setEstado(txtEstado.getText().trim());
            DataBase.listaEnvio.add(envio);
            avisar("Registro guardado en Envio");
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtNumeroDeGuia.setText("");
        lstPedido.setSelectedIndex(-1);
        lstVehiculo.setSelectedIndex(-1);
        txtFechaEnvio.setText("");
        txtFechaEntrega.setText("");
        txtEstado.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarPedidoActionPerformed
        lstPedido.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaPedido.toArray()));
        lstPedido.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarPedidoActionPerformed

    private void btnActualizarVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarVehiculoActionPerformed
        lstVehiculo.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaVehiculo.toArray()));
        lstVehiculo.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarVehiculoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblNumeroDeGuia;
    private javax.swing.JTextField txtNumeroDeGuia;
    private javax.swing.JLabel lblPedido;
    private javax.swing.JComboBox<Object> lstPedido;
    private javax.swing.JButton btnActualizarPedido;
    private javax.swing.JLabel lblVehiculo;
    private javax.swing.JComboBox<Object> lstVehiculo;
    private javax.swing.JButton btnActualizarVehiculo;
    private javax.swing.JLabel lblFechaEnvio;
    private javax.swing.JTextField txtFechaEnvio;
    private javax.swing.JLabel lblFechaEntrega;
    private javax.swing.JTextField txtFechaEntrega;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JTextField txtEstado;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
