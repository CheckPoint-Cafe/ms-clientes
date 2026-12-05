package cl.checkpoint.clientes.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "cliente")
public class Cliente {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El nombre es obligatorio")
  @Size(max = 100, message = "El nombre admite hasta 100 caracteres")
  @Column(nullable = false, length = 100)
  private String nombre;

  @NotBlank(message = "El correo es obligatorio")
  @Email(message = "El correo no tiene un formato valido")
  @Column(nullable = false, length = 120)
  private String correo;

  @Pattern(regexp = "^\\+?\\d{8,12}$", message = "El telefono debe tener entre 8 y 12 digitos")
  @Column(length = 15)
  private String telefono;

  public Long getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String value) {
    this.nombre = value;
  }

  public String getCorreo() {
    return correo;
  }

  public void setCorreo(String value) {
    this.correo = value;
  }

  public String getTelefono() {
    return telefono;
  }

  public void setTelefono(String value) {
    this.telefono = value;
  }
}
