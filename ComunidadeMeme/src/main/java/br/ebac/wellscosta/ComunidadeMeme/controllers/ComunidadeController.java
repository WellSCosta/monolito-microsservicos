package br.ebac.wellscosta.ComunidadeMeme.controllers;


import br.ebac.wellscosta.ComunidadeMeme.services.ComunidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/memelandia")
public class ComunidadeController {

    @Autowired
    private ComunidadeService comunidadeService;


        @GetMapping("/memeDoDia")
        public Object MemeDoDia(){
            return comunidadeService.MemeDoDia();
        }
}
