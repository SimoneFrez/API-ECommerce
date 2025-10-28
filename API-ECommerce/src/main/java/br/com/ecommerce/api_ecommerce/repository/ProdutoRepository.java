package br.com.ecommerce.api_ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.ecommerce.api_ecommerce.domain.Categoria;
import br.com.ecommerce.api_ecommerce.domain.Produto;

@SuppressWarnings("unused")
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

	boolean existsByCategoria(Categoria categoria);

	List<Produto> findByPrecoLessThan(Double precoOriginal);

	List<Produto> findByEstoqueLessThan(Integer quantidade);

}
