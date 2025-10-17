package br.com.example.mensagens.service;

import br.com.example.mensagens.model.Mensagem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MensagemService {

    private final List<Mensagem> mensagens = new ArrayList<>();
    private final AtomicInteger seq = new AtomicInteger(0);

    public MensagemService() {
        // opcional: inserir algumas mensagens iniciais
        mensagens.add(new Mensagem(seq.incrementAndGet(), "Olá, primeira mensagem"));
        mensagens.add(new Mensagem(seq.incrementAndGet(), "Segunda mensagem"));
    }

    public List<Mensagem> listarTodas() {
        return mensagens;
    }

    public Optional<Mensagem> buscarPorId(int id) {
        return mensagens.stream().filter(m -> m.getId() == id).findFirst();
    }

    public Mensagem criar(Mensagem mensagem) {
        int id = seq.incrementAndGet();
        mensagem.setId(id);
        mensagens.add(mensagem);
        return mensagem;
    }

    public Optional<Mensagem> atualizar(int id, Mensagem nova) {
        Optional<Mensagem> opt = buscarPorId(id);
        opt.ifPresent(m -> {
            m.setTexto(nova.getTexto());
        });
        return opt;
    }

    public boolean deletar(int id) {
        return mensagens.removeIf(m -> m.getId() == id);
    }
}
