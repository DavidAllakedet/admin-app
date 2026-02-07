package sn.isi.mapping;

import org.mapstruct.Mapper;
import sn.isi.dto.AppRolesDto;
import sn.isi.entities.AppRolesEntity;

@Mapper(componentModel = "spring") // injection Spring automatique
public interface AppRolesMapper {

    // Entity -> DTO
    AppRolesDto toAppRolesDto(AppRolesEntity appRolesEntity);

    // DTO -> Entity
    AppRolesEntity fromAppRolesDto(AppRolesDto appRolesDto);
}
