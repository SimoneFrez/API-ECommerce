package br.com.ecommerce.api_ecommerce.entity;

@Entity
@Table(name = "tb_item_pedido")
@Data @NoArgsConstructor @AllArgsConstructor
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;

    private Integer quantidade;
    private Double preco;
}