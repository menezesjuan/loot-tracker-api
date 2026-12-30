package br.com.menezesjuan.loottracker.model;

/**
 * Em que ponto estou com cada jogo do catálogo.
 *
 * Uso um enum (e não uma String solta) para o banco só aceitar
 * valores conhecidos: nada de "zerado", "ZERADO " e "Zerado"
 * convivendo como se fossem status diferentes.
 */
public enum StatusJogo {
    QUERO_JOGAR,
    JOGANDO,
    ZERADO,
    ABANDONADO
}
