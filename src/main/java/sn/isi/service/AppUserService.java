package sn.isi.service;

import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.isi.dao.IAppUserRepository;
import sn.isi.dto.AppUserDto;
import sn.isi.exception.EntityNotFoundException;
import sn.isi.exception.RequestException;
import sn.isi.mapping.AppUserMapper;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@CacheConfig
public class AppUserService {
    private final IAppUserRepository iAppUserRepository;
    private final AppUserMapper appUserMapper;
    private final MessageSource messageSource;

    public AppUserService(IAppUserRepository iAppUserRepository, AppUserMapper appUserMapper, MessageSource messageSource) {
        this.iAppUserRepository = iAppUserRepository;
        this.appUserMapper = appUserMapper;
        this.messageSource = messageSource;
    }

    @Transactional(readOnly = true)
    public List<AppUserDto> getAppUser() {
        return StreamSupport.stream(iAppUserRepository.findAll().spliterator(), false)
                .map(appUserMapper::toAppUserDto)
                .collect(Collectors.toList());
    }

    @Cacheable(key = "#id")
    @Transactional(readOnly = true)
    public AppUserDto getAppRole(int id) {
        return appUserMapper.toAppUserDto(
                iAppUserRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        messageSource.getMessage("user.notfound", new Object[]{id}, Locale.getDefault())
                                ))
        );
    }

    @Transactional
    public AppUserDto createAppUser(AppUserDto appUserDto) {
        return appUserMapper.toAppUserDto(
                iAppUserRepository.save(appUserMapper.fromAppUserDto(appUserDto))
        );
    }

    @Transactional
    public AppUserDto updateAppUser(int id, AppUserDto appUserDto) {
        return iAppUserRepository.findById(id)
                .map(entity -> {
                    appUserDto.setId(id);
                    return appUserMapper.toAppUserDto(
                            iAppUserRepository.save(appUserMapper.fromAppUserDto(appUserDto))
                    );
                }).orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage("user.notfound", new Object[]{id}, Locale.getDefault())
                ));
    }

    @CacheEvict(key = "#id")
    @Transactional
    public void deleteAppUser(int id) {
        try {
            iAppUserRepository.deleteById(id);
        } catch (Exception e) {
            throw new RequestException(
                    messageSource.getMessage("user.error.deletion", new Object[]{id}, Locale.getDefault()),
                    HttpStatus.CONFLICT
            );
        }
    }
}
