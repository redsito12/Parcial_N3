package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import javax.swing.JOptionPane;

public class FrameTrabajador extends javax.swing.JFrame {

    public FrameTrabajador() {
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
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblTipoDocumento = new javax.swing.JLabel();
        lstTipoDocumento = new javax.swing.JComboBox<>();
        btnActualizarTipoDocumento = new javax.swing.JButton();
        lblDocumento = new javax.swing.JLabel();
        txtDocumento = new javax.swing.JTextField();
        lblContacto = new javax.swing.JLabel();
        txtContacto = new javax.swing.JTextField();
        lblSexo = new javax.swing.JLabel();
        lstSexo = new javax.swing.JComboBox<>();
        btnActualizarSexo = new javax.swing.JButton();
        lblNivelEducativo = new javax.swing.JLabel();
        lstNivelEducativo = new javax.swing.JComboBox<>();
        btnActualizarNivelEducativo = new javax.swing.JButton();
        lblCargo = new javax.swing.JLabel();
        lstCargo = new javax.swing.JComboBox<>();
        btnActualizarCargo = new javax.swing.JButton();
        lblTurno = new javax.swing.JLabel();
        lstTurno = new javax.swing.JComboBox<>();
        btnActualizarTurno = new javax.swing.JButton();
        lblArea = new javax.swing.JLabel();
        lstArea = new javax.swing.JComboBox<>();
        btnActualizarArea = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Trabajador");
        lblNombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNombre.setText("Nombre:");
        lblApellido.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblApellido.setText("Apellido:");
        lblTipoDocumento.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTipoDocumento.setText("Tipo documento:");
        lstTipoDocumento.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarTipoDocumento.setText("Actualizar");
        btnActualizarTipoDocumento.addActionListener(this::btnActualizarTipoDocumentoActionPerformed);
        lblDocumento.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDocumento.setText("Documento:");
        lblContacto.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblContacto.setText("Contacto:");
        lblSexo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblSexo.setText("Sexo:");
        lstSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarSexo.setText("Actualizar");
        btnActualizarSexo.addActionListener(this::btnActualizarSexoActionPerformed);
        lblNivelEducativo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNivelEducativo.setText("Nivel educativo:");
        lstNivelEducativo.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarNivelEducativo.setText("Actualizar");
        btnActualizarNivelEducativo.addActionListener(this::btnActualizarNivelEducativoActionPerformed);
        lblCargo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCargo.setText("Cargo:");
        lstCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarCargo.setText("Actualizar");
        btnActualizarCargo.addActionListener(this::btnActualizarCargoActionPerformed);
        lblTurno.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTurno.setText("Turno:");
        lstTurno.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarTurno.setText("Actualizar");
        btnActualizarTurno.addActionListener(this::btnActualizarTurnoActionPerformed);
        lblArea.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblArea.setText("Área:");
        lstArea.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarArea.setText("Actualizar");
        btnActualizarArea.addActionListener(this::btnActualizarAreaActionPerformed);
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
                        .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblArea, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstArea, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarArea, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblArea, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstArea, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarArea, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        if (txtNombre.getText().trim().isEmpty()) {
            avisar("Falta: Nombre");
            return;
        }
        if (txtApellido.getText().trim().isEmpty()) {
            avisar("Falta: Apellido");
            return;
        }
        if (lstTipoDocumento.getSelectedItem() == null) {
            avisar("Seleccione: Tipo documento");
            return;
        }
        if (txtDocumento.getText().trim().isEmpty()) {
            avisar("Falta: Documento");
            return;
        }
        if (txtContacto.getText().trim().isEmpty()) {
            avisar("Falta: Contacto");
            return;
        }
        if (lstSexo.getSelectedItem() == null) {
            avisar("Seleccione: Sexo");
            return;
        }
        if (lstNivelEducativo.getSelectedItem() == null) {
            avisar("Seleccione: Nivel educativo");
            return;
        }
        if (lstCargo.getSelectedItem() == null) {
            avisar("Seleccione: Cargo");
            return;
        }
        if (lstTurno.getSelectedItem() == null) {
            avisar("Seleccione: Turno");
            return;
        }
        if (lstArea.getSelectedItem() == null) {
            avisar("Seleccione: Área");
            return;
        }
        try {
            Trabajador trabajador = new Trabajador();
            trabajador.setNombre(txtNombre.getText().trim());
            trabajador.setApellido(txtApellido.getText().trim());
            trabajador.setTipoDocumento((TipoDocumento) lstTipoDocumento.getSelectedItem());
            trabajador.setNumeroDocumento(txtDocumento.getText().trim());
            trabajador.setContacto(txtContacto.getText().trim());
            trabajador.setSexo((Sexo) lstSexo.getSelectedItem());
            trabajador.setNivelEducativo((NivelEducativo) lstNivelEducativo.getSelectedItem());
            trabajador.setCargo((Cargo) lstCargo.getSelectedItem());
            trabajador.setTurno((Turno) lstTurno.getSelectedItem());
            trabajador.setArea((AreaEmpresa) lstArea.getSelectedItem());
            DataBase.listaTrabajador.add(trabajador);
            avisar("Registro guardado en Trabajador");
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtNombre.setText("");
        txtApellido.setText("");
        lstTipoDocumento.setSelectedIndex(-1);
        txtDocumento.setText("");
        txtContacto.setText("");
        lstSexo.setSelectedIndex(-1);
        lstNivelEducativo.setSelectedIndex(-1);
        lstCargo.setSelectedIndex(-1);
        lstTurno.setSelectedIndex(-1);
        lstArea.setSelectedIndex(-1);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarTipoDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTipoDocumentoActionPerformed
        lstTipoDocumento.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaTipoDocumento.toArray()));
        lstTipoDocumento.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarTipoDocumentoActionPerformed

    private void btnActualizarSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarSexoActionPerformed
        lstSexo.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaSexo.toArray()));
        lstSexo.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarSexoActionPerformed

    private void btnActualizarNivelEducativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarNivelEducativoActionPerformed
        lstNivelEducativo.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaNivelEducativo.toArray()));
        lstNivelEducativo.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarNivelEducativoActionPerformed

    private void btnActualizarCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarCargoActionPerformed
        lstCargo.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaCargo.toArray()));
        lstCargo.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarCargoActionPerformed

    private void btnActualizarTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTurnoActionPerformed
        lstTurno.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaTurno.toArray()));
        lstTurno.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarTurnoActionPerformed

    private void btnActualizarAreaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarAreaActionPerformed
        lstArea.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaAreaEmpresa.toArray()));
        lstArea.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarAreaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JLabel lblTipoDocumento;
    private javax.swing.JComboBox<Object> lstTipoDocumento;
    private javax.swing.JButton btnActualizarTipoDocumento;
    private javax.swing.JLabel lblDocumento;
    private javax.swing.JTextField txtDocumento;
    private javax.swing.JLabel lblContacto;
    private javax.swing.JTextField txtContacto;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JComboBox<Object> lstSexo;
    private javax.swing.JButton btnActualizarSexo;
    private javax.swing.JLabel lblNivelEducativo;
    private javax.swing.JComboBox<Object> lstNivelEducativo;
    private javax.swing.JButton btnActualizarNivelEducativo;
    private javax.swing.JLabel lblCargo;
    private javax.swing.JComboBox<Object> lstCargo;
    private javax.swing.JButton btnActualizarCargo;
    private javax.swing.JLabel lblTurno;
    private javax.swing.JComboBox<Object> lstTurno;
    private javax.swing.JButton btnActualizarTurno;
    private javax.swing.JLabel lblArea;
    private javax.swing.JComboBox<Object> lstArea;
    private javax.swing.JButton btnActualizarArea;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
