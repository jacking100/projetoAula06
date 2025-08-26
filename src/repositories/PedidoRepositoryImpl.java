package repositories;

import java.io.BufferedWriter;
import java.io.FileWriter;

import entities.Pedido;
import entities.Produto;
import interfaces.PedidoRepository;

public class PedidoRepositoryImpl implements PedidoRepository {

	@Override
	public void imprimir(Pedido pedido) {
		try {
			
			var writer = new BufferedWriter(new FileWriter("pedidos.txt", true));
			
			writer.write("\n*******************************");
			writer.write("\n*********** PEDIDO ************");
			writer.write("\n*******************************");
			
			writer.write("\nID Pedido.........: " + pedido.getId());
			writer.write("\nData Pedido.......: " + pedido.getDataPedido());
			writer.write("\nStatus............: " + pedido.getStatusPedido());
			writer.write("\nValor TOtal....: R$ " + String.format("%.2f", pedido.getValor()));
			
			writer.write("\n\n--- Cliente ---");
			writer.write("\nID............: " + pedido.getCliente().getId());
			writer.write("\nNome..........: " + pedido.getCliente().getNome());
			writer.write("\nCPF...........: " + pedido.getCliente().getCpf());
			writer.write("\nMatrícula.....: " + pedido.getCliente().getMatricula());
			writer.write("\nEmail.........: " + pedido.getCliente().getEmail());
			writer.write("\nData Cadastro.: " + pedido.getCliente().getDataCriacao());
			
			writer.write("\n\n--- Produtos ---");
			for (Produto produto : pedido.getProdutos()) {
				
				writer.write("\nProduto.............: " + produto.getNome());
				writer.write("\nPreço Unit.......: R$ " + String.format("%.2f", produto.getPrecoUnitario()));
				writer.write("\nQuantidade..........: " + produto.getQuantidade());
				writer.write("\nSubtotal.........: R$ " + String.format("%.2f", produto.getPrecoUnitario() * produto.getQuantidade()));
				writer.write("\n-----------------------------------------------");
			}
			
			writer.write("\n\n--- Nota Fisal ---");
			writer.write("\nID Nota Fiscal: " + pedido.getNotaFiscal().getId());
			writer.write("\nTipo Pagamneto: " + pedido.getNotaFiscal().getTipoPagamento());
			writer.write("\nValor NF......: R$ " + String.format("%,2f", pedido.getNotaFiscal().getValorTotal()));
			
			writer.write("\n=====================================\n");
			
			writer.close();
			
			System.out.println("\nPedido gravado com sucesso!");
			
			} catch (Exception e) {
				System.out.println("\nFalha ao imprimir: " + e.getMessage());
			}
		
	}
	
	

}
