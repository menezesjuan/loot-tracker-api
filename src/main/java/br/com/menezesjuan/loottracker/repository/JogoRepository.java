package br.com.menezesjuan.loottracker.repository;

import br.com.menezesjuan.loottracker.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acesso ao banco para a entidade Jogo.
 *
 * Só de estender JpaRepository eu já ganho save, findAll, findById,
 * deleteById e companhia — o Spring Data gera a implementação em
 * tempo de execução. Os filtros por status e nota entram depois,
 * como métodos derivados do nome.
 */
public interface JogoRepository extends JpaRepository<Jogo, Long> {
}
