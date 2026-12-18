package com.bellianno.backend.model;

//    Estado del pago de un pedido. Si falla se puede reintentar
public enum EstadoPago {
    PENDIENTE, ACEPTADO, FALLIDO, REEMBOLSADO
}
