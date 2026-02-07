package sn.isi.mapping;

import org.mapstruct.Mapper;
import sn.isi.dto.AppRolesDto;
import sn.isi.entities.AppRolesEntity;
@Mapper

public interface AppRolesMapper {
    AppRolesDto toAppRolesDto(AppRolesEntity appRolesEntity);

    AppRolesEntity fromAppUserDto(AppRolesDto appRolesDto);

    AppRolesEntity fromAppRoles(AppRolesDto appRolesDto);
}
