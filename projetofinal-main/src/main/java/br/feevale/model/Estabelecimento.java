package br.feevale.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estabelecimento {

    private final List<Atendimento> atendimentos = new ArrayList<>();
    private int proximoNumero = 1;

    public int gerarNumero() {
        return proximoNumero++;
    }
        public Atendimento ultimoAtendimento() {
            if (atendimentos.isEmpty()) return null;
            return atendimentos.get(atendimentos.size() - 1);
        }

    public Atendimento registrarAtendimento(Pedido pedido) {

        // Validação correta
        if (pedido == null || pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Pedido vazio.");
        }

        Atendimento a = new Atendimento(gerarNumero(), pedido);
        atendimentos.add(a);
        return a;
    }

    public List<Atendimento> listarAtendimentos() {
        return Collections.unmodifiableList(atendimentos);
    }
}
