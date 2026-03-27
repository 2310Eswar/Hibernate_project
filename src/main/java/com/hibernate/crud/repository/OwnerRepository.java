package com.hibernate.crud.repository;

import com.hibernate.crud.enitity.Owner;

import java.util.List;

public interface OwnerRepository {
    void saveOwner(Owner owner);

    Owner findOwner(int ownerId);

    void updatePetDetails(int ownerId,String petName);

    void deleteOwner(int ownerId) ;
    List<Owner> findAllOwner();

}
