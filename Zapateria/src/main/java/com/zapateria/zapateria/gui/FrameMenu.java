package com.zapateria.zapateria.gui;

import com.zapateria.zapateria.DataBase.DataBase;
import com.zapateria.zapateria.entidades.*;


public class FrameMenu extends javax.swing.JFrame {

    public FrameMenu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblModulo1 = new javax.swing.JLabel();
        btnTipoDocumento = new javax.swing.JButton();
        btnDepartamento = new javax.swing.JButton();
        btnCiudad = new javax.swing.JButton();
        btnCategoriaCliente = new javax.swing.JButton();
        btnCliente = new javax.swing.JButton();
        btnDireccionEnvio = new javax.swing.JButton();
        lblModulo2 = new javax.swing.JLabel();
        btnSexo = new javax.swing.JButton();
        btnNivelEducativo = new javax.swing.JButton();
        btnCargo = new javax.swing.JButton();
        btnTurno = new javax.swing.JButton();
        btnAreaEmpresa = new javax.swing.JButton();
        btnTipoContrato = new javax.swing.JButton();
        btnTrabajador = new javax.swing.JButton();
        btnContrato = new javax.swing.JButton();
        btnNomina = new javax.swing.JButton();
        lblModulo3 = new javax.swing.JLabel();
        btnModeloZapato = new javax.swing.JButton();
        btnVarianteZapato = new javax.swing.JButton();
        btnMateriaPrima = new javax.swing.JButton();
        btnFichaTecnica = new javax.swing.JButton();
        btnEtapaProduccion = new javax.swing.JButton();
        btnOrdenProduccion = new javax.swing.JButton();
        lblModulo4 = new javax.swing.JLabel();
        btnProveedor = new javax.swing.JButton();
        btnBodega = new javax.swing.JButton();
        btnOrdenCompra = new javax.swing.JButton();
        btnRecepcionCompra = new javax.swing.JButton();
        btnDetalleRecepcion = new javax.swing.JButton();
        btnLoteMateriaPrima = new javax.swing.JButton();
        lblModulo5 = new javax.swing.JLabel();
        btnEstadoPedido = new javax.swing.JButton();
        btnPedido = new javax.swing.JButton();
        btnDetallePedido = new javax.swing.JButton();
        btnFactura = new javax.swing.JButton();
        btnMetodoPago = new javax.swing.JButton();
        btnPago = new javax.swing.JButton();
        btnDevolucion = new javax.swing.JButton();
        btnNotaCredito = new javax.swing.JButton();
        btnVehiculo = new javax.swing.JButton();
        btnEnvio = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("MENÚ");
        lblModulo1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblModulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblModulo1.setText("Clientes");
        btnTipoDocumento.setText("TipoDocumento");
        btnTipoDocumento.addActionListener(this::btnTipoDocumentoActionPerformed);
        btnDepartamento.setText("Departamento");
        btnDepartamento.addActionListener(this::btnDepartamentoActionPerformed);
        btnCiudad.setText("Ciudad");
        btnCiudad.addActionListener(this::btnCiudadActionPerformed);
        btnCategoriaCliente.setText("CategoriaCliente");
        btnCategoriaCliente.addActionListener(this::btnCategoriaClienteActionPerformed);
        btnCliente.setText("Cliente");
        btnCliente.addActionListener(this::btnClienteActionPerformed);
        btnDireccionEnvio.setText("DireccionEnvio");
        btnDireccionEnvio.addActionListener(this::btnDireccionEnvioActionPerformed);
        lblModulo2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblModulo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblModulo2.setText("Personal");
        btnSexo.setText("Sexo");
        btnSexo.addActionListener(this::btnSexoActionPerformed);
        btnNivelEducativo.setText("NivelEducativo");
        btnNivelEducativo.addActionListener(this::btnNivelEducativoActionPerformed);
        btnCargo.setText("Cargo");
        btnCargo.addActionListener(this::btnCargoActionPerformed);
        btnTurno.setText("Turno");
        btnTurno.addActionListener(this::btnTurnoActionPerformed);
        btnAreaEmpresa.setText("AreaEmpresa");
        btnAreaEmpresa.addActionListener(this::btnAreaEmpresaActionPerformed);
        btnTipoContrato.setText("TipoContrato");
        btnTipoContrato.addActionListener(this::btnTipoContratoActionPerformed);
        btnTrabajador.setText("Trabajador");
        btnTrabajador.addActionListener(this::btnTrabajadorActionPerformed);
        btnContrato.setText("Contrato");
        btnContrato.addActionListener(this::btnContratoActionPerformed);
        btnNomina.setText("Nomina");
        btnNomina.addActionListener(this::btnNominaActionPerformed);
        lblModulo3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblModulo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblModulo3.setText("Producción");
        btnModeloZapato.setText("ModeloZapato");
        btnModeloZapato.addActionListener(this::btnModeloZapatoActionPerformed);
        btnVarianteZapato.setText("VarianteZapato");
        btnVarianteZapato.addActionListener(this::btnVarianteZapatoActionPerformed);
        btnMateriaPrima.setText("MateriaPrima");
        btnMateriaPrima.addActionListener(this::btnMateriaPrimaActionPerformed);
        btnFichaTecnica.setText("FichaTecnica");
        btnFichaTecnica.addActionListener(this::btnFichaTecnicaActionPerformed);
        btnEtapaProduccion.setText("EtapaProduccion");
        btnEtapaProduccion.addActionListener(this::btnEtapaProduccionActionPerformed);
        btnOrdenProduccion.setText("OrdenProduccion");
        btnOrdenProduccion.addActionListener(this::btnOrdenProduccionActionPerformed);
        lblModulo4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblModulo4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblModulo4.setText("Compras");
        btnProveedor.setText("Proveedor");
        btnProveedor.addActionListener(this::btnProveedorActionPerformed);
        btnBodega.setText("Bodega");
        btnBodega.addActionListener(this::btnBodegaActionPerformed);
        btnOrdenCompra.setText("OrdenCompra");
        btnOrdenCompra.addActionListener(this::btnOrdenCompraActionPerformed);
        btnRecepcionCompra.setText("RecepcionCompra");
        btnRecepcionCompra.addActionListener(this::btnRecepcionCompraActionPerformed);
        btnDetalleRecepcion.setText("DetalleRecepcion");
        btnDetalleRecepcion.addActionListener(this::btnDetalleRecepcionActionPerformed);
        btnLoteMateriaPrima.setText("LoteMateriaPrima");
        btnLoteMateriaPrima.addActionListener(this::btnLoteMateriaPrimaActionPerformed);
        lblModulo5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblModulo5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblModulo5.setText("Ventas");
        btnEstadoPedido.setText("EstadoPedido");
        btnEstadoPedido.addActionListener(this::btnEstadoPedidoActionPerformed);
        btnPedido.setText("Pedido");
        btnPedido.addActionListener(this::btnPedidoActionPerformed);
        btnDetallePedido.setText("DetallePedido");
        btnDetallePedido.addActionListener(this::btnDetallePedidoActionPerformed);
        btnFactura.setText("Factura");
        btnFactura.addActionListener(this::btnFacturaActionPerformed);
        btnMetodoPago.setText("MetodoPago");
        btnMetodoPago.addActionListener(this::btnMetodoPagoActionPerformed);
        btnPago.setText("Pago");
        btnPago.addActionListener(this::btnPagoActionPerformed);
        btnDevolucion.setText("Devolucion");
        btnDevolucion.addActionListener(this::btnDevolucionActionPerformed);
        btnNotaCredito.setText("NotaCredito");
        btnNotaCredito.addActionListener(this::btnNotaCreditoActionPerformed);
        btnVehiculo.setText("Vehiculo");
        btnVehiculo.addActionListener(this::btnVehiculoActionPerformed);
        btnEnvio.setText("Envio");
        btnEnvio.addActionListener(this::btnEnvioActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 948, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblModulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDepartamento, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCategoriaCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDireccionEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblModulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAreaEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnNomina, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblModulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnModeloZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnFichaTecnica, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEtapaProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnOrdenProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblModulo4, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnOrdenCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRecepcionCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDetalleRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnLoteMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblModulo5, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEstadoPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDetallePedido, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPago, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDevolucion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnNotaCredito, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblModulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnDepartamento, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnCategoriaCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnDireccionEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblModulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnAreaEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnNomina, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblModulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnModeloZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnFichaTecnica, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnEtapaProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnOrdenProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblModulo4, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnOrdenCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnRecepcionCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnDetalleRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnLoteMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblModulo5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnEstadoPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnDetallePedido, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnPago, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnDevolucion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnNotaCredito, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)))
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTipoDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoDocumentoActionPerformed
        new FrameTipoDocumento().setVisible(true);
    }//GEN-LAST:event_btnTipoDocumentoActionPerformed

    private void btnDepartamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepartamentoActionPerformed
        new FrameDepartamento().setVisible(true);
    }//GEN-LAST:event_btnDepartamentoActionPerformed

    private void btnCiudadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCiudadActionPerformed
        new FrameCiudad().setVisible(true);
    }//GEN-LAST:event_btnCiudadActionPerformed

    private void btnCategoriaClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCategoriaClienteActionPerformed
        new FrameCategoriaCliente().setVisible(true);
    }//GEN-LAST:event_btnCategoriaClienteActionPerformed

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        new FrameCliente().setVisible(true);
    }//GEN-LAST:event_btnClienteActionPerformed

    private void btnDireccionEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDireccionEnvioActionPerformed
        new FrameDireccionEnvio().setVisible(true);
    }//GEN-LAST:event_btnDireccionEnvioActionPerformed

    private void btnSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSexoActionPerformed
        new FrameSexo().setVisible(true);
    }//GEN-LAST:event_btnSexoActionPerformed

    private void btnNivelEducativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNivelEducativoActionPerformed
        new FrameNivelEducativo().setVisible(true);
    }//GEN-LAST:event_btnNivelEducativoActionPerformed

    private void btnCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargoActionPerformed
        new FrameCargo().setVisible(true);
    }//GEN-LAST:event_btnCargoActionPerformed

    private void btnTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTurnoActionPerformed
        new FrameTurno().setVisible(true);
    }//GEN-LAST:event_btnTurnoActionPerformed

    private void btnAreaEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAreaEmpresaActionPerformed
        new FrameAreaEmpresa().setVisible(true);
    }//GEN-LAST:event_btnAreaEmpresaActionPerformed

    private void btnTipoContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoContratoActionPerformed
        new FrameTipoContrato().setVisible(true);
    }//GEN-LAST:event_btnTipoContratoActionPerformed

    private void btnTrabajadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrabajadorActionPerformed
        new FrameTrabajador().setVisible(true);
    }//GEN-LAST:event_btnTrabajadorActionPerformed

    private void btnContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContratoActionPerformed
        new FrameContrato().setVisible(true);
    }//GEN-LAST:event_btnContratoActionPerformed

    private void btnNominaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNominaActionPerformed
        new FrameNomina().setVisible(true);
    }//GEN-LAST:event_btnNominaActionPerformed

    private void btnModeloZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModeloZapatoActionPerformed
        new FrameModeloZapato().setVisible(true);
    }//GEN-LAST:event_btnModeloZapatoActionPerformed

    private void btnVarianteZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVarianteZapatoActionPerformed
        new FrameVarianteZapato().setVisible(true);
    }//GEN-LAST:event_btnVarianteZapatoActionPerformed

    private void btnMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMateriaPrimaActionPerformed
        new FrameMateriaPrima().setVisible(true);
    }//GEN-LAST:event_btnMateriaPrimaActionPerformed

    private void btnFichaTecnicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFichaTecnicaActionPerformed
        new FrameFichaTecnica().setVisible(true);
    }//GEN-LAST:event_btnFichaTecnicaActionPerformed

    private void btnEtapaProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEtapaProduccionActionPerformed
        new FrameEtapaProduccion().setVisible(true);
    }//GEN-LAST:event_btnEtapaProduccionActionPerformed

    private void btnOrdenProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenProduccionActionPerformed
        new FrameOrdenProduccion().setVisible(true);
    }//GEN-LAST:event_btnOrdenProduccionActionPerformed

    private void btnProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedorActionPerformed
        new FrameProveedor().setVisible(true);
    }//GEN-LAST:event_btnProveedorActionPerformed

    private void btnBodegaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBodegaActionPerformed
        new FrameBodega().setVisible(true);
    }//GEN-LAST:event_btnBodegaActionPerformed

    private void btnOrdenCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenCompraActionPerformed
        new FrameOrdenCompra().setVisible(true);
    }//GEN-LAST:event_btnOrdenCompraActionPerformed

    private void btnRecepcionCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecepcionCompraActionPerformed
        new FrameRecepcionCompra().setVisible(true);
    }//GEN-LAST:event_btnRecepcionCompraActionPerformed

    private void btnDetalleRecepcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalleRecepcionActionPerformed
        new FrameDetalleRecepcion().setVisible(true);
    }//GEN-LAST:event_btnDetalleRecepcionActionPerformed

    private void btnLoteMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoteMateriaPrimaActionPerformed
        new FrameLoteMateriaPrima().setVisible(true);
    }//GEN-LAST:event_btnLoteMateriaPrimaActionPerformed

    private void btnEstadoPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoPedidoActionPerformed
        new FrameEstadoPedido().setVisible(true);
    }//GEN-LAST:event_btnEstadoPedidoActionPerformed

    private void btnPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidoActionPerformed
        new FramePedido().setVisible(true);
    }//GEN-LAST:event_btnPedidoActionPerformed

    private void btnDetallePedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetallePedidoActionPerformed
        new FrameDetallePedido().setVisible(true);
    }//GEN-LAST:event_btnDetallePedidoActionPerformed

    private void btnFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturaActionPerformed
        new FrameFactura().setVisible(true);
    }//GEN-LAST:event_btnFacturaActionPerformed

    private void btnMetodoPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMetodoPagoActionPerformed
        new FrameMetodoPago().setVisible(true);
    }//GEN-LAST:event_btnMetodoPagoActionPerformed

    private void btnPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagoActionPerformed
        new FramePago().setVisible(true);
    }//GEN-LAST:event_btnPagoActionPerformed

    private void btnDevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolucionActionPerformed
        new FrameDevolucion().setVisible(true);
    }//GEN-LAST:event_btnDevolucionActionPerformed

    private void btnNotaCreditoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotaCreditoActionPerformed
        new FrameNotaCredito().setVisible(true);
    }//GEN-LAST:event_btnNotaCreditoActionPerformed

    private void btnVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVehiculoActionPerformed
        new FrameVehiculo().setVisible(true);
    }//GEN-LAST:event_btnVehiculoActionPerformed

    private void btnEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnvioActionPerformed
        new FrameEnvio().setVisible(true);
    }//GEN-LAST:event_btnEnvioActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblModulo1;
    private javax.swing.JButton btnTipoDocumento;
    private javax.swing.JButton btnDepartamento;
    private javax.swing.JButton btnCiudad;
    private javax.swing.JButton btnCategoriaCliente;
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnDireccionEnvio;
    private javax.swing.JLabel lblModulo2;
    private javax.swing.JButton btnSexo;
    private javax.swing.JButton btnNivelEducativo;
    private javax.swing.JButton btnCargo;
    private javax.swing.JButton btnTurno;
    private javax.swing.JButton btnAreaEmpresa;
    private javax.swing.JButton btnTipoContrato;
    private javax.swing.JButton btnTrabajador;
    private javax.swing.JButton btnContrato;
    private javax.swing.JButton btnNomina;
    private javax.swing.JLabel lblModulo3;
    private javax.swing.JButton btnModeloZapato;
    private javax.swing.JButton btnVarianteZapato;
    private javax.swing.JButton btnMateriaPrima;
    private javax.swing.JButton btnFichaTecnica;
    private javax.swing.JButton btnEtapaProduccion;
    private javax.swing.JButton btnOrdenProduccion;
    private javax.swing.JLabel lblModulo4;
    private javax.swing.JButton btnProveedor;
    private javax.swing.JButton btnBodega;
    private javax.swing.JButton btnOrdenCompra;
    private javax.swing.JButton btnRecepcionCompra;
    private javax.swing.JButton btnDetalleRecepcion;
    private javax.swing.JButton btnLoteMateriaPrima;
    private javax.swing.JLabel lblModulo5;
    private javax.swing.JButton btnEstadoPedido;
    private javax.swing.JButton btnPedido;
    private javax.swing.JButton btnDetallePedido;
    private javax.swing.JButton btnFactura;
    private javax.swing.JButton btnMetodoPago;
    private javax.swing.JButton btnPago;
    private javax.swing.JButton btnDevolucion;
    private javax.swing.JButton btnNotaCredito;
    private javax.swing.JButton btnVehiculo;
    private javax.swing.JButton btnEnvio;
    // End of variables declaration//GEN-END:variables
}
