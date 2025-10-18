package it.nesea.nservices.pet.mapper;

import it.nesea.nservices.pet.dto.PetDto;
import it.nesea.nservices.pet.entity.Pet;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface PetMapper {

    // DTO -> Entity: createdAt lo gestisce l'entity/DB
    @Mapping(target = "createdAt", ignore = true)
    Pet toEntity(PetDto dto);

    // Entity -> DTO: il DTO non espone createdAt, non serve ignore
    PetDto toDto(Pet entity);

    // Patch: non sovrascrivere i null e non toccare createdAt
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromDto(PetDto dto, @MappingTarget Pet entity);

}
