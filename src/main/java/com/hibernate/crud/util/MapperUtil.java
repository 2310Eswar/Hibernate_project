package com.hibernate.crud.util;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.enitity.Owner;

public class MapperUtil {
    public static Owner DtoToEntity(OwnerDTO ownerDTO){
        Owner owner=new Owner();

        owner.setId(ownerDTO.getId());
        owner.setFirstName(ownerDTO.getFirstName());
        owner.setLastName(ownerDTO.getLastName());
        owner.setGender(ownerDTO.getGender());
        owner.setCity(ownerDTO.getCity());
        owner.setState(ownerDTO.getState());
        owner.setEmailId(ownerDTO.getEmailId());
        owner.setMobileNumber(ownerDTO.getMobileNumber());
        owner.setPetId(ownerDTO.getPetId());
        owner.setPetName(ownerDTO.getPetName());
        owner.setPetGender(ownerDTO.getPetGender());
        owner.setPetBirthDate(ownerDTO.getPetBirthDate());
        owner.setPetType(ownerDTO.getPetType());
        return owner;

    }
    public static OwnerDTO EntitytoDto(Owner owner){
        OwnerDTO ownerDTO=new OwnerDTO();
        ownerDTO.setId(owner.getId());
        ownerDTO.setFirstName(owner.getFirstName());
        ownerDTO.setLastName(owner.getLastName());
        ownerDTO.setGender(owner.getGender());
        ownerDTO.setCity(owner.getCity());
        ownerDTO.setState(owner.getState());
        ownerDTO.setEmailId(owner.getEmailId());
        ownerDTO.setMobileNumber(owner.getMobileNumber());
        ownerDTO.setPetId(owner.getPetId());
        ownerDTO.setPetName(owner.getPetName());
        ownerDTO.setPetGender(owner.getPetGender());
        ownerDTO.setPetBirthDate(owner.getPetBirthDate());
        ownerDTO.setPetType(owner.getPetType());
        return ownerDTO;

    }
}
