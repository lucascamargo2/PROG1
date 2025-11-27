package br.feevale.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    // Agora o pedido guarda ItemPedido (item + quantidade)
    private final List<ItemPedido> itens = new ArrayList<>();
    private double total;

    public List<ItemPedido> getItens() {
        return itens;
    }

    public double getTotal() {
        return total;
    }

    /** Adiciona UMA unidade de um item ao pedido. */
    public void adicionarItem(Item item) {
        if (item == null) return;

        // Procura se já existe esse item no pedido
        for (ItemPedido ip : itens) {
            if (ip.getItem().getNome().equals(item.getNome())) {
                ip.incrementarQuantidade();
                calcularTotal();
                return;
            }
        }

        // Se ainda não existe, cria um novo registro
        itens.add(new ItemPedido(item, 1));
        calcularTotal();
    }

    /** Remove UMA unidade do item pelo nome. Se a quantidade chegar a 0, remove do pedido. */
    public void removerUmaUnidade(String nomeItem) {
        if (nomeItem == null) return;

        for (int i = 0; i < itens.size(); i++) {
            ItemPedido ip = itens.get(i);
            if (ip.getItem().getNome().equals(nomeItem)) {
                ip.decrementarQuantidade();
                if (ip.getQuantidade() <= 0) {
                    itens.remove(i);
                }
                calcularTotal();
                return;
            }
        }
    }

    /** Remove o ItemPedido inteiro (todas as unidades). Usado na tela do carrinho. */
    public void removerItemPedido(ItemPedido itemPedido) {
        if (itemPedido == null) return;
        itens.remove(itemPedido);
        calcularTotal();
    }

    private void calcularTotal() {
        total = 0.0;
        for (ItemPedido ip : itens) {
            total += ip.getSubtotal();
        }
    }

    @Override
    public String toString() {
        return "Itens: " + itens.size() + " | Total: R$ " + String.format("%.2f", total);
    }
}
