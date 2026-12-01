package edu.sistema.sigedef.Adm;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller 
public class AdmController {

    @Autowired
    UsuarioRepository repoUsuario;

    @GetMapping("dashboard")
    public String paginaDashboard(@RequestParam(required = false) String pesquisa, Model model) {
        List<Usuario> usuarios;

        if (pesquisa != null && !pesquisa.trim().isEmpty()) {
        usuarios = repoUsuario.pesquisarUsuario(pesquisa);
        } else {
        usuarios = repoUsuario.listarUsuarios();
        }
        
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("paginaAtual", "dashboard");
        model.addAttribute("pesquisa", pesquisa);
    return "adm/pagina-dashboard.html";
    }



}
