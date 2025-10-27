package br.com.ecommerce.api_ecommerce.dto;

import java.util.List;

public class CheckoutRequestDTO {
    private Long clienteId;
    private List<ItemDTO> itens; // produtos e quantidades

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public List<ItemDTO> getItens() { return itens; }
    public void setItens(List<ItemDTO> itens) { this.itens = itens; }

    public static class ItemDTO {
        private Long produtoId;
        private Integer quantidade;

        public Long getProdutoId() { return produtoId; }
        public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }

        public Integer getQuantidade() { return quantidade; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    }
}
