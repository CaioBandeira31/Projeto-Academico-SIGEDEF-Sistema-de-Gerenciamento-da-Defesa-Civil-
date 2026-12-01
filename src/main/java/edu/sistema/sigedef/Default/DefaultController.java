package edu.sistema.sigedef.Default;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
public class DefaultController {

    @Autowired 
    private PasswordEncoder passwordEncoder;


// pagina de faq
@GetMapping("faq")
public String paginaFaq() {
    return "default/faq.html";
}

// pagina inicial
@GetMapping("/")
public String paginaInicial(Model model) {
    System.out.println(passwordEncoder.encode("12345"));

    model.addAttribute("paginaAtual", "/");
    return "default/pagina-inicio.html";
}

@GetMapping("termos")
public String getMethodName() {

    return "default/termos.html";
}

@GetMapping("nova-denuncia")
public String novaDenuncia(Model container) {
    container.addAttribute("paginaAtual", "novaDenuncia");
    return "default/formulario-denuncia.html";
}

@GetMapping("informacao-denuncia")
public String informacoesDenuncia(Model container){
    return"denuncia/pagina-pesquisa-denuncia.html";
}


@GetMapping("desenvolvimento")
public String desenvolvimento() {
    return "desenvolvimento/teste.html";
}

}
