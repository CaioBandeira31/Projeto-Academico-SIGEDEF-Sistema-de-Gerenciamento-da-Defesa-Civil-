package edu.sistema.sigedef.Adm;



import java.util.Optional;

import java.util.List;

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
        Query query = em.createNativeQuery("insert into usuario (matricula, nome, data_nascimento, CPF, papel, senha, foto, foto_mime_type, email, cargo) values (:matricula, :nome, :data_nascimento, :cpf, :papel, :senha, :foto, :fotoMimeType, :email, :cargo)");
        query.setParameter("matricula", usuario.getMatricula());
        query.setParameter("nome", usuario.getNome());
        query.setParameter("data_nascimento", usuario.getDataNascimento());
        query.setParameter("cpf", usuario.getCpf());
        query.setParameter("papel", usuario.getRole().getRole());
        query.setParameter("senha", usuario.getSenha());
        query.setParameter("foto", usuario.getFoto());
        query.setParameter("email", usuario.getEmail());
        query.setParameter("cargo", usuario.getCargo());
        query.setParameter("fotoMimeType", usuario.getFotoMimeType());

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
    @Transactional
    public void atualizarFoto(String matricula, byte[] foto, String fotoMimeType) {

        Query query = em.createNativeQuery( "UPDATE usuario SET foto = :foto, foto_mime_type = :tipo WHERE matricula = :matricula");
        query.setParameter("foto", foto);
        query.setParameter("tipo", fotoMimeType);
        query.setParameter("matricula", matricula);
        query.executeUpdate();
    }

    public boolean existeMatricula(String matricula) {

        Query query = em.createNativeQuery(
            "SELECT COUNT(*) FROM usuario WHERE matricula = :matricula"
        );

        query.setParameter("matricula", matricula);

        Number quantidade = (Number) query.getSingleResult();

    return quantidade.intValue() > 0;
    }

    public boolean existeCpf(String cpf) {
        Query query = em.createNativeQuery(
            "SELECT COUNT(*) FROM usuario WHERE CPF = :cpf"
        );

        query.setParameter("cpf", cpf);

        Number quantidade = (Number) query.getSingleResult();

    return quantidade.intValue() > 0;
    }

    public List<Usuario> listarUsuarios(){
        Query query = em.createNativeQuery("select * from usuario", Usuario.class);
        List<Usuario> usuarios =  query.getResultList();

        return usuarios;
    }

    @Transactional
    public  void excluirUm(String matricula){
        Query query = em.createNativeQuery("delete from usuario where matricula = :matricula");
        query.setParameter("matricula", matricula);
        query.executeUpdate();
    }


    public List<Usuario> pesquisarUsuario(String pesquisa) {
        Query query = em.createNativeQuery("SELECT * FROM usuario WHERE matricula LIKE :pesquisa OR nome LIKE :pesquisa", Usuario.class);
        query.setParameter("pesquisa", "%" + pesquisa + "%");
        List<Usuario> resultado = query.getResultList();
    return resultado;
    }

}
