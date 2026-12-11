package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.JOptionPane;

public class FrameOrdenProduccion extends javax.swing.JFrame {

    public FrameOrdenProduccion() {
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
        lblVarianteZapato = new javax.swing.JLabel();
        lstVarianteZapato = new javax.swing.JComboBox<>();
        btnActualizarVarianteZapato = new javax.swing.JButton();
        lblTrabajador = new javax.swing.JLabel();
        lstTrabajador = new javax.swing.JComboBox<>();
        btnActualizarTrabajador = new javax.swing.JButton();
        lblPedido = new javax.swing.JLabel();
        lstPedido = new javax.swing.JComboBox<>();
        btnActualizarPedido = new javax.swing.JButton();
        lblEtapa = new javax.swing.JLabel();
        lstEtapa = new javax.swing.JComboBox<>();
        btnActualizarEtapa = new javax.swing.JButton();
        lblFechaInicio = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblFechaEstimada = new javax.swing.JLabel();
        txtFechaEstimada = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        lstEstado = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Orden Produccion");
        lblVarianteZapato.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVarianteZapato.setText("Variante zapato:");
        lstVarianteZapato.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarVarianteZapato.setText("Actualizar");
        btnActualizarVarianteZapato.addActionListener(this::btnActualizarVarianteZapatoActionPerformed);
        lblTrabajador.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTrabajador.setText("Trabajador:");
        lstTrabajador.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarTrabajador.setText("Actualizar");
        btnActualizarTrabajador.addActionListener(this::btnActualizarTrabajadorActionPerformed);
        lblPedido.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPedido.setText("Pedido (opcional):");
        lstPedido.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarPedido.setText("Actualizar");
        btnActualizarPedido.addActionListener(this::btnActualizarPedidoActionPerformed);
        lblEtapa.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblEtapa.setText("Etapa:");
        lstEtapa.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarEtapa.setText("Actualizar");
        btnActualizarEtapa.addActionListener(this::btnActualizarEtapaActionPerformed);
        lblFechaInicio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaInicio.setText("Fecha inicio (AAAA-MM-DD):");
        lblFechaEstimada.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFechaEstimada.setText("Fecha estimada (AAAA-MM-DD):");
        lblCantidad.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCantidad.setText("Cantidad:");
        lblEstado.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblEstado.setText("Estado:");
        lstEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] { "Programada", "En proceso", "Terminada", "Pausada" }));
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
                        .addComponent(lblVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFechaEstimada, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtFechaEstimada, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(lblVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaEstimada, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaEstimada, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        if (lstVarianteZapato.getSelectedItem() == null) {
            avisar("Seleccione: Variante zapato");
            return;
        }
        if (lstTrabajador.getSelectedItem() == null) {
            avisar("Seleccione: Trabajador");
            return;
        }
        if (lstEtapa.getSelectedItem() == null) {
            avisar("Seleccione: Etapa");
            return;
        }
        if (txtFechaInicio.getText().trim().isEmpty()) {
            avisar("Falta: Fecha inicio");
            return;
        }
        if (txtFechaEstimada.getText().trim().isEmpty()) {
            avisar("Falta: Fecha estimada");
            return;
        }
        if (txtCantidad.getText().trim().isEmpty()) {
            avisar("Falta: Cantidad");
            return;
        }
        if (lstEstado.getSelectedItem() == null) {
            avisar("Seleccione: Estado");
            return;
        }
        try {
            OrdenProduccion ordenProduccion = new OrdenProduccion();
            ordenProduccion.setVarianteZapato((VarianteZapato) lstVarianteZapato.getSelectedItem());
            ordenProduccion.setTrabajador((Trabajador) lstTrabajador.getSelectedItem());
            ordenProduccion.setPedido((Pedido) lstPedido.getSelectedItem());
            ordenProduccion.agregarEtapa((EtapaProduccion) lstEtapa.getSelectedItem());
            
            ordenProduccion.setFechaInicio(Date.from(
                LocalDate.parse(txtFechaInicio.getText().trim())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
            
            ordenProduccion.setFechaEstimadaEntrega(Date.from(
                LocalDate.parse(txtFechaEstimada.getText().trim())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
            
            ordenProduccion.setCantidad(Integer.parseInt(txtCantidad.getText().trim()));
            ordenProduccion.setEstado((String) lstEstado.getSelectedItem());
            DataBase.listaOrdenProduccion.add(ordenProduccion);
            avisar("Registro guardado en Orden Produccion");
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        lstVarianteZapato.setSelectedIndex(-1);
        lstTrabajador.setSelectedIndex(-1);
        lstPedido.setSelectedIndex(-1);
        lstEtapa.setSelectedIndex(-1);
        txtFechaInicio.setText("");
        txtFechaEstimada.setText("");
        txtCantidad.setText("");
        lstEstado.setSelectedIndex(-1);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarVarianteZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarVarianteZapatoActionPerformed
        lstVarianteZapato.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaVarianteZapato.toArray()));
        lstVarianteZapato.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarVarianteZapatoActionPerformed

    private void btnActualizarTrabajadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTrabajadorActionPerformed
        lstTrabajador.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaTrabajador.toArray()));
        lstTrabajador.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarTrabajadorActionPerformed

    private void btnActualizarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarPedidoActionPerformed
        lstPedido.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaPedido.toArray()));
        lstPedido.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarPedidoActionPerformed

    private void btnActualizarEtapaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarEtapaActionPerformed
        lstEtapa.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaEtapaProduccion.toArray()));
        lstEtapa.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarEtapaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVarianteZapato;
    private javax.swing.JComboBox<Object> lstVarianteZapato;
    private javax.swing.JButton btnActualizarVarianteZapato;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JComboBox<Object> lstTrabajador;
    private javax.swing.JButton btnActualizarTrabajador;
    private javax.swing.JLabel lblPedido;
    private javax.swing.JComboBox<Object> lstPedido;
    private javax.swing.JButton btnActualizarPedido;
    private javax.swing.JLabel lblEtapa;
    private javax.swing.JComboBox<Object> lstEtapa;
    private javax.swing.JButton btnActualizarEtapa;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JLabel lblFechaEstimada;
    private javax.swing.JTextField txtFechaEstimada;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JComboBox<Object> lstEstado;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
