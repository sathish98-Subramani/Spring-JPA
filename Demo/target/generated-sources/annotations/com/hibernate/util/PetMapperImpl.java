package com.hibernate.util;

import com.hibernate.dto.OwnerDTO;
import com.hibernate.dto.PetDTO;
import com.hibernate.entity.DomesticPet;
import com.hibernate.entity.Owner;
import com.hibernate.entity.WildPet;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-15T20:54:23+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Microsoft)"
)
@Component
public class PetMapperImpl implements PetMapper {

    @Override
    public PetDTO wildPetToWildPetDTO(WildPet wildPet) {
        if ( wildPet == null ) {
            return null;
        }

        PetDTO petDTO = new PetDTO();

        petDTO.setOwnerDTO( ownerToOwnerDTO( wildPet.getOwner() ) );
        petDTO.setId( wildPet.getId() );
        petDTO.setName( wildPet.getName() );
        petDTO.setGender( wildPet.getGender() );
        petDTO.setType( wildPet.getType() );

        return petDTO;
    }

    @Override
    public PetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet) {
        if ( domesticPet == null ) {
            return null;
        }

        PetDTO petDTO = new PetDTO();

        petDTO.setOwnerDTO( ownerToOwnerDTO( domesticPet.getOwner() ) );
        petDTO.setId( domesticPet.getId() );
        petDTO.setName( domesticPet.getName() );
        petDTO.setGender( domesticPet.getGender() );
        petDTO.setType( domesticPet.getType() );

        return petDTO;
    }

    protected OwnerDTO ownerToOwnerDTO(Owner owner) {
        if ( owner == null ) {
            return null;
        }

        OwnerDTO ownerDTO = new OwnerDTO();

        ownerDTO.setId( owner.getId() );
        ownerDTO.setFirstName( owner.getFirstName() );
        ownerDTO.setLastName( owner.getLastName() );
        ownerDTO.setGender( owner.getGender() );
        ownerDTO.setCity( owner.getCity() );
        ownerDTO.setState( owner.getState() );
        ownerDTO.setMobileNumber( owner.getMobileNumber() );
        ownerDTO.setEmailId( owner.getEmailId() );

        return ownerDTO;
    }
}
