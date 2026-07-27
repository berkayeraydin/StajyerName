package com.example.denemeStaj.IService;

import com.example.denemeStaj.Dto.AdressUpdateRequestDto;
import com.example.denemeStaj.Entity.AdressEntity;

import java.util.List;

public interface IAdressService {
  List<AdressEntity> addressAll();

  String adressUpdate(AdressUpdateRequestDto adressUpdateRequestDto);

  List<AdressEntity> adressAllIsActv();
}
