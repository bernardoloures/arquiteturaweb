package br.com.example.mensagens.controller;

import br.com.example.mensagens.model.Mensagem;
import br.com.example.mensagens.service.MensagemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    private final MensagemService service;

    public MensagemController(MensagemService service) {
        this.service = service;
    }

    // Create
    @PostMapping
    public ResponseEntity<Mensagem> criar(@RequestBody Mensagem mensagem) {
        Mensagem criada = service.criar(mensagem);
        return new ResponseEntity<>(criada, HttpStatus.CREATED);
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<Mensagem>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }

    // Read by id
    @GetMapping("/{id}")
    public ResponseEntity<Mensagem> buscar(@PathVariable int id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Mensagem> atualizar(@PathVariable int id, @RequestBody Mensagem mensagem) {
        return service.atualizar(id, mensagem)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id) {
        boolean removed = service.deletar(id);
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
