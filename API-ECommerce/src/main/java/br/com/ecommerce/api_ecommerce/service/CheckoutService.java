package br.com.ecommerce.api_ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import br.com.ecommerce.api_ecommerce.repository.*;
import br.com.ecommerce.api_ecommerce.entity.*;
import br.com.ecommerce.api_ecommerce.dto.*;

@Service
public class CheckoutService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    public CheckoutResponseDTO finalizarCompra(CheckoutRequestDTO request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setDataPedido(new Date());
        pedidoRepository.save(pedido);

        double total = 0;

        for (CheckoutRequestDTO.ItemDTO itemReq : request.getItens()) {
            Produto produto = produtoRepository.findById(itemReq.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(itemReq.getQuantidade());
            item.setPreco(produto.getPreco() * itemReq.getQuantidade());
            itemPedidoRepository.save(item);

            total += item.getPreco();
        }

        pedido.setTotal(total);
        pedidoRepository.save(pedido);

        return new CheckoutResponseDTO(pedido.getId(), total, "Pedido finalizado com sucesso!");
    }
}
