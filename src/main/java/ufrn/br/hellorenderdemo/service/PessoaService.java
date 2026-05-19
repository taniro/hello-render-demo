package ufrn.br.hellorenderdemo.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import ufrn.br.hellorenderdemo.domain.Pessoa;
import ufrn.br.hellorenderdemo.repository.PessoaRepository;

import java.util.List;

@Service
public class PessoaService {
    PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    public List<Pessoa> getAllPessoas() {
        return pessoaRepository.findAll();
    }

    @Transactional
    public void create(Pessoa pessoa) {
        pessoaRepository.save(pessoa);
    }
}
