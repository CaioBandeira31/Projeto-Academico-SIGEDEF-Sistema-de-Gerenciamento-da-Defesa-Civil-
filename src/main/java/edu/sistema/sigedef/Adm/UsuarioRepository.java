package edu.sistema.sigedef.Adm;



import java.util.Optional;


import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository 
public class UsuarioRepository {

    @PersistenceContext
    private EntityManager em;


    @Transactional
    public void novoUsuario(Usuario usuario){
        Query query = em.createNativeQuery("insert into usuario (matricula, nome, data_nascimento, CPF, papel, senha) values (:matricula, :nome, :data_nascimento, :cpf, :papel, :senha)");
        query.setParameter("matricula", usuario.getMatricula());
        query.setParameter("nome", usuario.getNome());
        query.setParameter("data_nascimento", usuario.getDataNascimento());
        query.setParameter("cpf", usuario.getCpf());
        query.setParameter("papel", usuario.getRole());
        query.setParameter("senha", usuario.getSenha());

        query.executeUpdate();
    }

    public Usuario buscarUm(String matricula){
        Usuario usuario = new Usuario();
        Query query = em.createNativeQuery("Select * from usuario where matricula = :matricula", Usuario.class);
        query.setParameter("matricula", matricula);
        usuario = (Usuario) query.getSingleResult();
        return usuario;
    }

    // O MÉTODO ABAIXO FAZ O MESMO QUE O MÉTODO ACIMA, PORÉM RETORNA UMA LISTA DE USUÁRIOS COM APENAS UM USUÁRIO OU RETORNA UMA LISTA VAZIA

    public Optional<Usuario> buscarListaUm(String matricula){
        Query query = em.createNativeQuery("Select * from usuario where matricula = :matricula", Usuario.class);
        query.setParameter("matricula", matricula);
        
        try {
            Usuario usuario = (Usuario) query.getSingleResult();
            return Optional.of(usuario);    
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }
}
