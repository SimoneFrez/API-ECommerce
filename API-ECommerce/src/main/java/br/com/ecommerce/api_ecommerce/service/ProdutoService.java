package br.com.ecommerce.api_ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.ecommerce.api_ecommerce.domain.Categoria;
import br.com.ecommerce.api_ecommerce.domain.Produto;
import br.com.ecommerce.api_ecommerce.dto.ProdutoDTO;
import br.com.ecommerce.api_ecommerce.repository.CategoriaRepository;
import br.com.ecommerce.api_ecommerce.repository.ProdutoRepository;

@Service
public class ProdutoService {
	@Autowired
	private ProdutoRepository produtoRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	// cria um produto
	public Produto inserir(ProdutoDTO produtoDTO) {
		Categoria categoria = categoriaRepository.findById(produtoDTO.getCategoriaId())
				.orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));
		Produto produto = new Produto();
		produto.setNome(produtoDTO.getNome());
		produto.setDescricao(produtoDTO.getDescricao());
		produto.setEstoque(produtoDTO.getEstoque());
		produto.setPreco(produtoDTO.getPreco());
		produto.setCategoria(categoria);
		return produtoRepository.save(produto);
	}

	// lista todos os produtos
	public List<ProdutoDTO> listar() {
		return produtoRepository.findAll().stream().map(p -> {
			ProdutoDTO produtoDTO = new ProdutoDTO();
			produtoDTO.setId(p.getId());
			produtoDTO.setNome(p.getNome());
			produtoDTO.setDescricao(p.getDescricao());
			produtoDTO.setPreco(p.getPreco());
			produtoDTO.setEstoque(p.getEstoque());
			produtoDTO.setCategoriaId(p.getCategoria().getId());
			produtoDTO.setCategoriaNome(p.getCategoria().getNome());
			return produtoDTO;
		}).toList();
	}

	// atualiza um produto
	public Produto atualizar(Long id, ProdutoDTO produtoDTO) {
		Produto produto = produtoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));

		Categoria categoria = categoriaRepository.findById(produtoDTO.getCategoriaId())
				.orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

		produto.setNome(produtoDTO.getNome());
		produto.setDescricao(produtoDTO.getDescricao());
		produto.setPreco(produtoDTO.getPreco());
		produto.setEstoque(produtoDTO.getEstoque());
		produto.setCategoria(categoria);

		return produtoRepository.save(produto);
	}

	// lista um produto
	public ProdutoDTO listarPorId(Long id) {
		Produto produto = produtoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado!"));

		ProdutoDTO produtoDTO = new ProdutoDTO();
		produtoDTO.setId(produto.getId());
		produtoDTO.setNome(produto.getNome());
		produtoDTO.setDescricao(produto.getDescricao());
		produtoDTO.setPreco(produto.getPreco());
		produtoDTO.setCategoriaId(produto.getCategoria().getId());
		produtoDTO.setCategoriaNome(produto.getCategoria().getNome());
		return produtoDTO;
	}

	// deleta um produto
	public void deletar(Long id) {
		Produto produto = produtoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));
		produtoRepository.delete(produto);
	}

	// lista produtos em promoção (quando o preço atual é menor que o original)
	public List<ProdutoDTO> listarEmPromocao() {
		return produtoRepository.findAll().stream()
				.filter(p -> p.getPrecoOriginal() != null && p.getPreco() < p.getPrecoOriginal()).map(p -> {
					ProdutoDTO dto = new ProdutoDTO();
					dto.setId(p.getId());
					dto.setNome(p.getNome());
					dto.setDescricao(p.getDescricao());
					dto.setPreco(p.getPreco());
					dto.setEstoque(p.getEstoque());
					dto.setCategoriaId(p.getCategoria().getId());
					dto.setCategoriaNome(p.getCategoria().getNome());
					return dto;
				}).toList();
	}

	// lista produtos com estoque abaixo do limite informado
	public List<ProdutoDTO> listarEstoqueBaixo(Integer limite) {
		return produtoRepository.findAll().stream().filter(p -> p.getEstoque() != null && p.getEstoque() < limite)
				.map(p -> {
					ProdutoDTO dto = new ProdutoDTO();
					dto.setId(p.getId());
					dto.setNome(p.getNome());
					dto.setDescricao(p.getDescricao());
					dto.setPreco(p.getPreco());
					dto.setEstoque(p.getEstoque());
					dto.setCategoriaId(p.getCategoria().getId());
					dto.setCategoriaNome(p.getCategoria().getNome());
					return dto;
				}).toList();
	}

	// ✅ adiciona esse método pra corrigir o erro do controller
	public List<ProdutoDTO> listarPromocoes(Double precoMaximo, Integer quantidadeMinima) {
		return produtoRepository.findAll().stream().filter(p -> {
			boolean ok = true;
			if (precoMaximo != null) {
				ok = ok && p.getPreco() <= precoMaximo;
			}
			if (quantidadeMinima != null) {
				ok = ok && p.getEstoque() >= quantidadeMinima;
			}
			return ok;
		}).map(p -> {
			ProdutoDTO dto = new ProdutoDTO();
			dto.setId(p.getId());
			dto.setNome(p.getNome());
			dto.setDescricao(p.getDescricao());
			dto.setPreco(p.getPreco());
			dto.setEstoque(p.getEstoque());
			dto.setCategoriaId(p.getCategoria().getId());
			dto.setCategoriaNome(p.getCategoria().getNome());
			return dto;
		}).toList();
	}

}
