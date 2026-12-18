package com.bellianno.backend.model;

//    Estados de un pedido desde que se confirma la compra hasta que llega al cliente (HU-ADM-04).
//    El pago tiene su propio estado (EstadoPago), por eso aquí no hay "pendiente de pago"
public enum EstadoPedido {
    CONFIRMADO, PREPARACION, ENVIADO, ENTREGADO, CANCELADO
}
