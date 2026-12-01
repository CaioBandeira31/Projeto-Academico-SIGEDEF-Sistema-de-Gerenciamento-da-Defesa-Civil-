package edu.sistema.sigedef.classesProprias;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import edu.sistema.sigedef.Adm.UsuarioRepository;

@Component 
public class GeradorMatricula {

    @Autowired 
    UsuarioRepository repoUsuario;


    public String gerarMatricula() {
        SecureRandom random = new SecureRandom();
        String matricula;

        do {

            StringBuilder resultado = new StringBuilder();

            for (int i = 0; i < 7; i++) {
                resultado.append(random.nextInt(10));
            }

            matricula = resultado.toString();

        } while (repoUsuario.existeMatricula(matricula));

        return matricula;
    }

}
