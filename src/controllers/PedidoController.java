package controllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;

import com.github.javafaker.Faker;

import entities.Cliente;
import entities.NotaFiscal;
import entities.Pedido;
import entities.Produto;
import enums.StatusPedido;
import interfaces.PedidoRepository;
import repositories.PedidoRepositoryImpl;

public class PedidoController {
	
	private PedidoRepository pedidoRepository = new PedidoRepositoryImpl();
	private Faker faker = new Faker(Locale.of("pt", "BR"));
	
	public void gerarPedido() {
		
		var pedido = new Pedido();
		var cliente = new Cliente();
		var produtos = new ArrayList<Produto>();
		var notaFiscal = new NotaFiscal();
		
		pedido.setId(UUID.randomUUID());
		cliente.setNome(faker.name().fullName());
		cliente.setCpf(faker.expression("#{numerify '###.###.###-##'}"));
		cliente.setMatricula(faker.expression("#{numerify '####'}"));
		cliente.setMatricula(faker.internet().emailAddress());
		pedido.setDataPedido(LocalDate.now());
		
		for(var i = 0; i < 4; i++) {
			
			var produto = new Produto();
			produto.setId(UUID.randomUUID());
			produto.setNome(faker.commerce().productName());
			produto.setPrecoUnitario(faker.number().randomDouble(2, 100, 1000));
			produto.setQuantidade(faker.number().randomDigit());
			
			produtos.add(produto);
			
		}
		
		var valorTotal = produtos
				.stream()
				.mapToDouble(p -> p.getPrecoUnitario()
						* p.getQuantidade())
				.sum();
		
		notaFiscal.setId(UUID.randomUUID());
		notaFiscal.setTipoPagamento("Cartão de crédito");
		notaFiscal.setValorTotal(valorTotal);
		
		pedido.setId(UUID.randomUUID());
		pedido.setDataPedido(LocalDate.now());
		pedido.setStatusPedido(StatusPedido.Realizado);
		pedido.setValor(valorTotal);
		pedido.setCliente(cliente);
		pedido.setProdutos(produtos);
		pedido.setNotaFiscal(notaFiscal);
		
		pedidoRepository.imprimir(pedido);
	}

}
