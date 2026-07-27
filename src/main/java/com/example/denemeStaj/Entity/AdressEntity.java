package com.example.denemeStaj.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "adress")
public class AdressEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "il")
  private String il;

  @Column(name = "ilce")
  private String ilce;

  @Column(name = "posta_kodu")
  private String postaKodu;

  @Column(name = "is_actv")
  private Integer isActv;

  @Column(name = "cdate")
  private LocalDateTime cdate;

  @Column(name = "udate")
  private LocalDateTime udate;

  // Getter ve Setter'lar
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getIl() {
    return il;
  }

  public void setIl(String il) {
    this.il = il;
  }

  public String getIlce() {
    return ilce;
  }

  public void setIlce(String ilce) {
    this.ilce = ilce;
  }

  public String getPostaKodu() {
    return postaKodu;
  }

  public void setPostaKodu(String postaKodu) {
    this.postaKodu = postaKodu;
  }

  public Integer getIsActv() {
    return isActv;
  }

  public void setIsActv(Integer isActv) {
    this.isActv = isActv;
  }

  public LocalDateTime getCdate() {
    return cdate;
  }

  public void setCdate(LocalDateTime cdate) {
    this.cdate = cdate;
  }

  public LocalDateTime getUdate() {
    return udate;
  }

  public void setUdate(LocalDateTime udate) {
    this.udate = udate;
  }
}