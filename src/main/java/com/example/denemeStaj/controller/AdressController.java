package com.example.denemeStaj.controller;

import com.example.denemeStaj.Dto.AdressUpdateRequestDto;
import com.example.denemeStaj.Entity.AdressEntity;
import com.example.denemeStaj.IService.IAdressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdressController {

  @Autowired
  protected IAdressService iAdressService;


  @GetMapping(value = "/adressAll")
  public List<AdressEntity> inquireUser() {
    List<AdressEntity> adress = iAdressService.addressAll();
    return adress;
  }

  @PostMapping(value = "/adressUpdate")
  public String adressUpdate(@RequestBody AdressUpdateRequestDto adressUpdateRequestDto) {
    return iAdressService.adressUpdate(adressUpdateRequestDto);
  }

  @GetMapping(value = "/adressAllIsActv")
  public List<AdressEntity> adressAllIsActv() {
    List<AdressEntity> adress = iAdressService.adressAllIsActv();
    return adress;
  }


}
