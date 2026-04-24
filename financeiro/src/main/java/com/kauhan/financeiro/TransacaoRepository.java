package com.kauhan.financeiro;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    // Filtra por tipo (Entrada ou Saída
    List<Transacao> findByTipo(String tipo);

    // Filtra por categoria
    List<Transacao> findByCategoria(String categoria);

    // Filtra entre duas datas
    List<Transacao> findByDataBetween(LocalDate inicio, LocalDate fim);

    // O "IgnoreCase" faz o Spring ignorar se é maiúsculo ou minúsculo
    List<Transacao> findByTipoIgnoreCase(String tipo);
}
