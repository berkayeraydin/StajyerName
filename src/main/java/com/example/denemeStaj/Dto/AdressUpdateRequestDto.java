package com.example.denemeStaj.Dto;

public class AdressUpdateRequestDto {

  private Long degistirmekIstediginId;
  private String güncellemekIstediginIl;

  public Long getDegistirmekIstediginId() {
    return degistirmekIstediginId;
  }

  public void setDegistirmekIstediginId(Long degistirmekIstediginId) {
    this.degistirmekIstediginId = degistirmekIstediginId;
  }

  public String getGüncellemekIstediginIl() {
    return güncellemekIstediginIl;
  }

  public void setGüncellemekIstediginIl(String güncellemekIstediginIl) {
    this.güncellemekIstediginIl = güncellemekIstediginIl;
  }
}
