package br.com.menezesjuan.loottracker.dto;

import br.com.menezesjuan.loottracker.model.Jogo;
import br.com.menezesjuan.loottracker.model.StatusJogo;

/**
 * O que eu aceito no corpo do POST /jogos.
 *
 * Uso um DTO de entrada (e não a entidade Jogo direto) por dois
 * motivos: quem chama a API não escolhe o id — quem gera é o banco —
 * e eu posso mudar a tabela sem quebrar o contrato da API, e
 * vice-versa. As validações dos campos entram no Dia 5.
 *
 * Record porque é só um pacote de dados imutável: o Java gera
 * construtor, acessores, equals/hashCode e toString para mim.
 */
public record JogoRequest(
        String titulo,
        String plataforma,
        StatusJogo status,
        Integer nota,
        String curiosidadeHistorica) {

    /** Converte o pedido na entidade que vai para o banco. */
    public Jogo paraEntidade() {
        return new Jogo(titulo, plataforma, status, nota, curiosidadeHistorica);
    }
}
