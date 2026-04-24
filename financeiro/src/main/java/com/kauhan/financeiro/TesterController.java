package com.kauhan.financeiro;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class TesterController {

    @Autowired
    private TransacaoRepository repositorio;

    @GetMapping("/transacoes")
    public List<Transacao> listarTransacoes() {
        return repositorio.findAll();
    }

    @GetMapping("/transacoes/filtro")
    public List<Transacao> filtrarPorTipo(@RequestParam String tipo) {
        return repositorio.findByTipoIgnoreCase(tipo);
    }

    @PostMapping("/transacoes")
    public String salvarTransacao(@RequestBody Transacao nova) {
        repositorio.save(nova);
        return "Sucesso: A transação '" + nova.getTitulo() + "' foi adicionada";
    }

    @DeleteMapping("/transacoes/{id}")
    public String deleter(@PathVariable Long id){
        repositorio.deleteById(id);
        return "Transação " + id + " deletada com suvcesso!";
    }

    @PutMapping("/transacoes/{id}")
    public Transacao atualizar(@PathVariable Long id, @RequestBody Transacao transacaoAtualizada){
        return repositorio.findById(id).map(transacao -> {
            transacao.setTitulo(transacaoAtualizada.getTitulo());
            transacao.setValor(transacaoAtualizada.getValor());
            transacao.setTipo(transacaoAtualizada.getTipo());
            transacao.setCategoria(transacaoAtualizada.getCategoria());
            transacao.setData(transacaoAtualizada.getData());

            return repositorio.save(transacao);
        }).orElse(null);
    }

    @GetMapping("/transacoes/periodo")
    public List<Transacao> filtrarPorData(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {

        return repositorio.findByDataBetween(inicio, fim);
    }

}
