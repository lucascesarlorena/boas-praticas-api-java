package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.model.Adocao;
import br.com.alura.adopet.api.repository.AdocaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdocaoService {
    @Autowired
    private AdocaoRepository adocaoRepository;


    public void solicitar(Adocao adocao) {

    }


}
