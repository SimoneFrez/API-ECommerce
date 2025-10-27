package br.com.ecommerce.api_ecommerce.dto;

import java.util.List;

import lombok.Data;

public class FinalizacaoCompraDTO {
    private Long clienteId;
    private String metodoPagamento;
    private Long enderecoEntregaId;
    private List<ItemPedidoDTO> itens;

    @Data
public class CheckoutRequestDTO {
    private Long clienteId;
    private List<ItemCheckoutDTO> itens;
}

@Data
public class ItemCheckoutDTO {
    private Long produtoId;
    private Integer quantidade;
}


    // Getters e setters
}

