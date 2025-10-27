package br.com.ecommerce.api_ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.ecommerce.api_ecommerce.domain.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
         // Buscar todos os pedidos de um cliente específico
    List<Pedido> findByClienteId(Long clienteId);

    // Buscar pedidos feitos em uma data específica
    List<Pedido> findByDataPedido(LocalDate dataPedido);

    // Buscar pedidos com valor total maior que um valor X
    List<Pedido> findByTotalGreaterThan(Double total);

    // Buscar pedidos ordenados por data decrescente (mais recentes primeiro)
    List<Pedido> findAllByOrderByDataPedidoDesc();
}
