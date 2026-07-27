package com.example.denemeStaj.Service;

import com.example.denemeStaj.Dto.AdressResponse;
import com.example.denemeStaj.Dto.AdressUpdateRequestDto;
import com.example.denemeStaj.Entity.AdressEntity;
import com.example.denemeStaj.IService.IAdressService;
import com.example.denemeStaj.Repository.AdressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdressServiceImpl implements IAdressService {

  @Autowired
  protected AdressRepository adressRepository;

  @Override
  public List<AdressEntity> addressAll() {
    return adressRepository.findAll();
  }

  @Override
  public String adressUpdate(AdressUpdateRequestDto adressUpdateRequestDto) {
    Long degistirmekIstediginId = adressUpdateRequestDto.getDegistirmekIstediginId();
    String güncellemekIstediginIl = adressUpdateRequestDto.getGüncellemekIstediginIl();

    AdressEntity adressEntity = adressRepository.getReferenceById(degistirmekIstediginId);
    adressEntity.setIl(güncellemekIstediginIl);
    adressRepository.save(adressEntity);

    return "Başarıyla değiştirilmiştir.";
  }

  @Override
  public List<AdressEntity> adressAllIsActv() {
    return adressRepository.findByIsActv(1L);
  }
}
