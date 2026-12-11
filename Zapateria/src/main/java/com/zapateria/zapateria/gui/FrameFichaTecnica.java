package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;
import javax.swing.JOptionPane;

public class FrameFichaTecnica extends javax.swing.JFrame {

    public FrameFichaTecnica() {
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
        lblMateriaPrima = new javax.swing.JLabel();
        lstMateriaPrima = new javax.swing.JComboBox<>();
        btnActualizarMateriaPrima = new javax.swing.JButton();
        lblCantidadRequerida = new javax.swing.JLabel();
        txtCantidadRequerida = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Ficha Tecnica");
        lblVarianteZapato.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVarianteZapato.setText("Variante zapato:");
        lstVarianteZapato.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarVarianteZapato.setText("Actualizar");
        btnActualizarVarianteZapato.addActionListener(this::btnActualizarVarianteZapatoActionPerformed);
        lblMateriaPrima.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMateriaPrima.setText("Materia prima:");
        lstMateriaPrima.setModel(new javax.swing.DefaultComboBoxModel<>(new Object[] {  }));
        btnActualizarMateriaPrima.setText("Actualizar");
        btnActualizarMateriaPrima.addActionListener(this::btnActualizarMateriaPrimaActionPerformed);
        lblCantidadRequerida.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCantidadRequerida.setText("Cantidad requerida:");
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
                        .addComponent(lblMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lstMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnActualizarMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCantidadRequerida, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtCantidadRequerida, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(lblMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lstMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCantidadRequerida, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidadRequerida, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        if (lstMateriaPrima.getSelectedItem() == null) {
            avisar("Seleccione: Materia prima");
            return;
        }
        if (txtCantidadRequerida.getText().trim().isEmpty()) {
            avisar("Falta: Cantidad requerida");
            return;
        }
        try {
            VarianteZapato variante = (VarianteZapato) lstVarianteZapato.getSelectedItem();

            FichaTecnica ficha = new FichaTecnica();

            ficha.setVarianteZapato(variante);

            ficha.setMateriaPrima((MateriaPrima) lstMateriaPrima.getSelectedItem());

            double cantidad = Double.parseDouble(
                txtCantidadRequerida.getText().trim()
            );

            if (cantidad <= 0) {
                avisar("La cantidad requerida debe ser mayor que cero");
                return;
            }

            ficha.setCantidadRequerida(cantidad);

            variante.agregarFichaTecnica(ficha);
            DataBase.listaFichaTecnica.add(ficha);

            avisar("Registro guardado en Ficha Técnica");
            
        } catch (NumberFormatException e) {
            avisar("Revise los campos numéricos");
        } catch (java.time.format.DateTimeParseException e) {
            avisar("Las fechas deben ser AAAA-MM-DD");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        lstVarianteZapato.setSelectedIndex(-1);
        lstMateriaPrima.setSelectedIndex(-1);
        txtCantidadRequerida.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarVarianteZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarVarianteZapatoActionPerformed
        lstVarianteZapato.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaVarianteZapato.toArray()));
        lstVarianteZapato.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarVarianteZapatoActionPerformed

    private void btnActualizarMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarMateriaPrimaActionPerformed
        lstMateriaPrima.setModel(new javax.swing.DefaultComboBoxModel<>(DataBase.listaMateriaPrima.toArray()));
        lstMateriaPrima.setSelectedIndex(-1);
    }//GEN-LAST:event_btnActualizarMateriaPrimaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVarianteZapato;
    private javax.swing.JComboBox<Object> lstVarianteZapato;
    private javax.swing.JButton btnActualizarVarianteZapato;
    private javax.swing.JLabel lblMateriaPrima;
    private javax.swing.JComboBox<Object> lstMateriaPrima;
    private javax.swing.JButton btnActualizarMateriaPrima;
    private javax.swing.JLabel lblCantidadRequerida;
    private javax.swing.JTextField txtCantidadRequerida;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    // End of variables declaration//GEN-END:variables
}
