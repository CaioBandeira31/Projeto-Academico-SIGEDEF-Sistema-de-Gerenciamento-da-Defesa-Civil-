package edu.sistema.sigedef.Adm;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.aspectj.weaver.loadtime.Agent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.sistema.sigedef.classesProprias.GeradorMatricula;
import edu.sistema.sigedef.classesProprias.GeradorSenha;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.MediaType;



@Controller
public class UsuarioController  {
    
    @Autowired 
    PasswordEncoder passwordEncoder;

    @Autowired
    UsuarioRepository repoUsuario;
    @Autowired
    GeradorMatricula geradorMatricula;
    @Autowired 
    GeradorSenha geradorSenha;

    @PostMapping("cadastrar-usuario")
    public String postMethodName(@RequestParam String nome, @RequestParam LocalDate dataNascimento, @RequestParam String cpf, @RequestParam("role") String role, @RequestParam MultipartFile foto, RedirectAttributes visao, @RequestParam String cargo ) throws IOException {
        
        String matricula = geradorMatricula.gerarMatricula();
        Usuario usuario = new Usuario();
        String email;
        usuario.setMatricula(matricula);
        usuario.setNome(nome);
        usuario.setDataNascimento(dataNascimento);
        usuario.setCpf(cpf);
        if (role == "AGENTE") {
            usuario.setRole(UsuarioRole.AGENT);
        }else{
            usuario.setRole(UsuarioRole.ADMIN);
        }
        usuario.setSenha(passwordEncoder.encode(geradorSenha.gerarSenha()));
        email = matricula+"@sigedef.gov.br";
        usuario.setEmail(email);
        usuario.setCargo(cargo);

        usuario.setFoto(foto.getBytes());
        usuario.setFotoMimeType(foto.getContentType());

        if (repoUsuario.existeCpf(cpf)) {
        visao.addFlashAttribute(
            "erroCpf", "Este CPF já está cadastrado."
        );

        return "redirect:/dashboard";
        }



        repoUsuario.novoUsuario(usuario);

        return "redirect:/dashboard";
    }


    @GetMapping("/usuario/foto/{matricula}")
    public ResponseEntity<byte[]> buscarFoto(@PathVariable String matricula) {

        Usuario usuario = repoUsuario.buscarUm(matricula);

        if (usuario.getFoto() == null) {
            return ResponseEntity.notFound().build();
        }

    return ResponseEntity.ok().contentType(MediaType.parseMediaType(usuario.getFotoMimeType())).body(usuario.getFoto());
    }
    
    @GetMapping("excluir/usuario/{matricula}")
    public String getMethodName(@PathVariable String matricula) {
        repoUsuario.excluirUm(matricula);

        return"redirect:/dashboard";
    }  

}
