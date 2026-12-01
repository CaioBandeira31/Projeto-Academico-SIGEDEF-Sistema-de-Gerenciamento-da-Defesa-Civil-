package edu.sistema.sigedef.Adm;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

// O SpringSecurity exige que a classe de usuario seja implementada da UserDetails
// Consequentemente haverá métodos obrigatórios
@Entity
@Table(name="usuario")
public class Usuario implements  UserDetails {

    @Id
    private String matricula;

    @Column(name = "nome")
    private  String nome;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;

    @Column(unique = true, name = "cpf")
    private String cpf;

    @Column(name = "papel")
    @Enumerated(EnumType.STRING)
    private  UsuarioRole role;

    @Column(name = "senha")
    private String senha;

    @Lob
    @Column(name="foto")
    private byte[] foto;

    @Column(name = "foto_mime_type")
    private String fotoMimeType;

    @Column(name = "email")
    private String email;

    @Column(name = "cargo")
    private String cargo;


    protected Usuario (){

    }

    public Usuario (String matricula, String nome, LocalDate dataNascimento, String cpf, UsuarioRole role, String senha, byte[] foto, String fotoMimeType){
        this.matricula = matricula;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.role = role;
        this.senha = senha;
        this.foto = foto;
        this.fotoMimeType = fotoMimeType;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setRole(UsuarioRole role) {
        this.role = role;
    }
    public UsuarioRole getRole() {
        return role;
    }

    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public void setFoto(byte[] foto) {
        this.foto = foto;
    }
    public byte[] getFoto() {
        return foto;
    }

    public void setFotoMimeType(String fotoMimeType) {
        this.fotoMimeType = fotoMimeType;
    }
    public String getFotoMimeType() {
        return fotoMimeType;
    }
    // MÉTODOS DA IMPLEMENTAÇÃO

    // ESSE MÉTODO QUE REALIZA OS PAPÉIS
    @Override 
    public Collection< ? extends GrantedAuthority> getAuthorities() {
        if (this.role == UsuarioRole.ADMIN) {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"));
        } else if (this.role == UsuarioRole.AGENT) {
            return List.of(new SimpleGrantedAuthority("ROLE_AGENT"));
        } else {
            return List.of(new SimpleGrantedAuthority("ROLE_ANONYMOUS"));
        }
    }
    
    @Override
    public String getUsername() {
        return matricula;
    }

    @Override
    public String getPassword() {
        return senha;
    }

    @Override 
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override 
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override 
    public boolean isEnabled() {
        return true;
    }


}
