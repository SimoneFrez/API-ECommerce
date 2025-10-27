package br.com.ecommerce.api_ecommerce.dto;

public class CheckoutResponseDTO {
    private Long pedidoId;
    private Double total;
    private String mensagem;

    public CheckoutResponseDTO(Long pedidoId, Double total, String mensagem) {
        this.pedidoId = pedidoId;
        this.total = total;
        this.mensagem = mensagem;
    }

    public Long getPedidoId() { return pedidoId; }
    public Double getTotal() { return total; }
    public String getMensagem() { return mensagem; }
}
