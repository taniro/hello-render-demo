package ufrn.br.hellorenderdemo.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ufrn.br.hellorenderdemo.domain.Pessoa;
import ufrn.br.hellorenderdemo.service.PessoaService;

import java.util.List;

@Controller
public class TemplateController {

    PessoaService service;

    public TemplateController(PessoaService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String getIndexPage(Model model) {

        List<Pessoa> pessoas = service.getAllPessoas();
        model.addAttribute("pessoas", pessoas);

        return "index.html";
    }


    @GetMapping("/create")
    public String createPessoa() {

        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Nome");
        pessoa.setIdade(19);
        pessoa.setSexo("Sexo");
        service.create(pessoa);

        return "redirect:/";
    }
}
