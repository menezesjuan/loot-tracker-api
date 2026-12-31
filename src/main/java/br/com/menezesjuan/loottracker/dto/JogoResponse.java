package br.com.menezesjuan.loottracker.dto;

import br.com.menezesjuan.loottracker.model.Jogo;
import br.com.menezesjuan.loottracker.model.StatusJogo;

/**
 * O que a API devolve sobre um jogo.
 *
 * Espelho do JogoRequest, mas com o id: na saída ele importa, porque
 * é com ele que o cliente busca, edita e exclui o jogo depois
 * (Dia 4). Separar entrada e saída me deixa evoluir cada lado sem
 * arrastar o outro.
 */
public record JogoResponse(
        Long id,
        String titulo,
        String plataforma,
        StatusJogo status,
        Integer nota,
        String curiosidadeHistorica) {

    /** Monta a resposta a partir da entidade vinda do banco. */
    public static JogoResponse de(Jogo jogo) {
        return new JogoResponse(
                jogo.getId(),
                jogo.getTitulo(),
                jogo.getPlataforma(),
                jogo.getStatus(),
                jogo.getNota(),
                jogo.getCuriosidadeHistorica());
    }
}
