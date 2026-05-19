package ufrn.br.hellorenderdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ufrn.br.hellorenderdemo.domain.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {
}
