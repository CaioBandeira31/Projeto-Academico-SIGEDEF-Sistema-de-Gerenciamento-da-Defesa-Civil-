package edu.sistema.sigedef.Adm;

public enum UsuarioRole {
  ADMIN("ADMIN"),
  AGENT("AGENT");


  private String role;

  UsuarioRole(String role){
    this.role = role;
  }

  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role;
  }

}
