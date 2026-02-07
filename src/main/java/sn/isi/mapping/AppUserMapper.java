package sn.isi.mapping;

import org.mapstruct.Mapper;
import sn.isi.dto.AppUserDto;
import sn.isi.entities.AppUserEntity;
@Mapper
public interface AppUserMapper {

    AppUserDto toAppUserDto(AppUserEntity appUserEntity);

    AppUserEntity fromAppUserDto(AppUserDto appUserDto);
}
