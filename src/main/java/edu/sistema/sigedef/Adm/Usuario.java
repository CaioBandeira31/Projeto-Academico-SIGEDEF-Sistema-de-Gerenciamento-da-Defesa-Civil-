package edu.sistema.sigedef.Adm;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name="usuario")
public class Usuario {

    @Id
    private String matricula;

    @Column(name = "nome")
    private  String nome;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;

    @Column(unique = true, name = "cpf")
    private String cpf;

    @Column(name = "role")
    private String role;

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

    public Usuario (String matricula, String nome, LocalDate dataNascimento, String cpf, String role, String senha, byte[] foto, String fotoMimeType){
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

    public void setRole(String role) {
        this.role = role;
    }
    public String getRole() {
        return role;
    }

    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public void setFoto(byte[] foto) {
        this.foto = foto;
    }
    public byte[] getFoto() {
        return foto;
    }

    public String getFotoMimeType() {
        return fotoMimeType;
    }
    public void setFotoMimeType(String fotoMimeType) {
        this.fotoMimeType = fotoMimeType;
    }

    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }


    

}
