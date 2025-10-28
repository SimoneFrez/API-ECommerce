package br.com.ecommerce.api_ecommerce.repository;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import br.com.ecommerce.api_ecommerce.domain.StatusPedido;

import br.com.ecommerce.api_ecommerce.domain.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
         // Buscar todos os pedidos de um cliente específico
    List<Pedido> findByClienteId(Long clienteId);

<<<<<<< HEAD
    // Buscar pedidos feitos em uma data específica
    List<Pedido> findByDataPedido(LocalDate dataPedido);

    // Buscar pedidos com valor total maior que um valor X
    List<Pedido> findByTotalGreaterThan(Double total);

    // Buscar pedidos ordenados por data decrescente (mais recentes primeiro)
    List<Pedido> findAllByOrderByDataPedidoDesc();
=======

    @Query("SELECT COUNT(p) FROM Pedido p WHERE p.dataPedido = :data")
    Long countPedidosPorData(@Param("data") LocalDate data);

    @Query("SELECT COALESCE(SUM(p.ValorTotal), 0) FROM Pedido p WHERE p.dataPedido = :data")
    Double sumValorTotalPorData(@Param("data") LocalDate data);

    @Query("SELECT COUNT(p) FROM Pedido p WHERE p.dataPedido = :data AND p.status = :status")
    Long countPedidosPorDataEStatus(@Param("data") LocalDate data, @Param("status") StatusPedido status);

    @Query("SELECT COUNT(p) FROM Pedido p WHERE p.dataPedido = :data AND p.status = 'AGUARDANDO_PAGAMENTO'")
    Long countPedidosPendentesPorData(@Param("data") LocalDate data);
>>>>>>> origin/main
}
