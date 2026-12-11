package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import javax.swing.JOptionPane;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class FrameContrato extends javax.swing.JFrame {

    public FrameContrato() {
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
        lblTrabajador = new javax.swing.JLabel();
        lstTrabajador = new javax.swing.JComboBox<>();
        btnActualizarTrabajador = new javax.swing.JButton();
        lblTipoContrato = new javax.swing.JLabel();
        lstTipoContrato = new javax.swing.JComboBox<>();
        btnActualizarTipoContrato = new javax.swing.JButton();
        lblFechaInicio = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblFechaFin = new javax.swing.JLabel();
        txtFechaFin = new javax.swing.JTextField();
        lblSalarioPactado = new javax.swing.JLabel();
        txtSalarioPactado = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Contrato");
        lblTrabajador.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTrabajador.setText("Trabajador:");
        lstTrabajador.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarTrabajador.setText("Actualizar");
        btnActualizarTrabajador.addActionListener(this::btnActualizarTrabajadorActionPerformed);
        lblTipoContrato.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTipoContrato.setText("Tipo contrato:");
        lstTipoContrato.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarTipoContrato.setText("Actualizar");
        btnActualizarTipoContrato.addActionListener(this::btnActualizarTipoContratoActionPerformed);
        lblFechaInicio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaInicio.setText("Fecha inicio (AAAA-MM-DD):");
        lblFechaFin.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaFin.setText("Fecha fin (AAAA-MM-DD):");
        lblSalarioPactado.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblSalarioPactado.setText("Salario pactado:");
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
                        .addComponent(lblTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSalarioPactado, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtSalarioPactado, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(lblTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSalarioPactado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalarioPactado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        if (lstTrabajador.getSelectedItem() == null) {
            avisar("Seleccione: Trabajador");
            return;
        }
        if (lstTipoContrato.getSelectedItem() == null) {
            avisar("Seleccione: Tipo contrato");
            return;
        }
        if (txtFechaInicio.getText().trim().isEmpty()) {
            avisar("Falta: Fecha inicio");
            return;
        }
        if (txtFechaFin.getText().trim().isEmpty()) {
            avisar("Falta: Fecha fin");
            return;
        }
        if (txtSalarioPactado.getText().trim().isEmpty()) {
            avisar("Falta: Salario pactado");
            return;
        }
        try {
            Contrato contrato = new Contrato();
            contrato.setTrabajador((Trabajador) lstTrabajador.getSelectedItem());
            contrato.setTipoContrato((TipoContrato) lstTipoContrato.getSelectedItem());
            LocalDate fechaIni = LocalDate.parse(txtFechaInicio.getText().trim());

            Date fecha = Date.from(
                fechaIni.atStartOfDay(ZoneId.systemDefault()).toInstant()
            );

            contrato.setFechaInicio(fecha);
            
            LocalDate fechaFin = LocalDate.parse(txtFechaFin.getText().trim());
            Date fechas = Date.from(
                fechaFin.atStartOfDay(ZoneId.systemDefault()).toInstant()
            );
            
            contrato.setFechaFin(fechas);
            
            contrato.setSalarioPactado(Double.parseDouble(txtSalarioPactado.getText().trim()));
            
            DataBase.listaContrato.add(contrato);
            
            avisar("Registro guardado en Contrato");
            
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        lstTrabajador.setSelectedIndex(-1);
        lstTipoContrato.setSelectedIndex(-1);
        txtFechaInicio.setText("");
        txtFechaFin.setText("");
        txtSalarioPactado.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarTrabajadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTrabajadorActionPerformed
        lstTrabajador.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaTrabajador.toArray()));
        lstTrabajador.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarTrabajadorActionPerformed

    private void btnActualizarTipoContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTipoContratoActionPerformed
        lstTipoContrato.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaTipoContrato.toArray()));
        lstTipoContrato.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarTipoContratoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JComboBox<Object> lstTrabajador;
    private javax.swing.JButton btnActualizarTrabajador;
    private javax.swing.JLabel lblTipoContrato;
    private javax.swing.JComboBox<Object> lstTipoContrato;
    private javax.swing.JButton btnActualizarTipoContrato;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JLabel lblFechaFin;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JLabel lblSalarioPactado;
    private javax.swing.JTextField txtSalarioPactado;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
