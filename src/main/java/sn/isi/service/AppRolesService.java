//package sn.isi.service;
//
//import org.springframework.cache.annotation.CacheConfig;
//import org.springframework.cache.annotation.CacheEvict;
//import org.springframework.cache.annotation.CachePut;
//import org.springframework.cache.annotation.Cacheable;
//import org.springframework.context.MessageSource;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import sn.isi.dao.IAppRolesRepository;
//import sn.isi.dto.AppRolesDto;
//import sn.isi.exception.EntityNotFoundException;
//import sn.isi.exception.RequestException;
//import sn.isi.mapping.AppRolesMapper;
//
//import java.util.List;
//import java.util.Locale;
//import java.util.stream.Collectors;
//import java.util.stream.StreamSupport;
//
//@Service
//@CacheConfig(cacheNames = "roles")
//public class AppRolesService {
//
//    private final IAppRolesRepository iAppRolesRepository;
//    private final AppRolesMapper appRolesMapper;
//    private final MessageSource messageSource;
//
//    public AppRolesService(IAppRolesRepository iAppRolesRepository, AppRolesMapper appRolesMapper, MessageSource messageSource) {
//        this.iAppRolesRepository = iAppRolesRepository;
//        this.appRolesMapper = appRolesMapper;
//        this.messageSource = messageSource;
//    }
//
//    @Transactional(readOnly = true)
//    public List<AppRolesDto> getAppRoles() {
//        return StreamSupport.stream(iAppRolesRepository.findAll().spliterator(), false)
//                .map(appRolesMapper::toAppRolesDto)
//                .collect(Collectors.toList());
//    }
//
//    @Cacheable(key = "#id")
//    @Transactional(readOnly = true)
//    public AppRolesDto getAppRole(int id) {
//        return appRolesMapper.toAppRolesDto(
//                iAppRolesRepository.findById(id)
//                        .orElseThrow(() ->
//                                new EntityNotFoundException(
//                                        messageSource.getMessage("role.notfound", new Object[]{id}, Locale.getDefault())
//                                ))
//        );
//    }
//
//    @Transactional
//    public AppRolesDto createAppRole(AppRolesDto appRolesDto) {
//        return appRolesMapper.toAppRolesDto(
//                iAppRolesRepository.save(appRolesMapper.fromAppRoles(appRolesDto))
//        );
//    }
//
//    @Transactional
//    public AppRolesDto updateAppRole(int id, AppRolesDto appRoles) {
//        return iAppRolesRepository.findById(id)
//                .map(entity -> {
//                    appRoles.setId(id);
//                    return appRolesMapper.toAppRolesDto(
//                            iAppRolesRepository.save(appRolesMapper.fromAppRoles(appRoles))
//                    );
//                }).orElseThrow(() -> new EntityNotFoundException(
//                        messageSource.getMessage("role.notfound", new Object[]{id}, Locale.getDefault())
//                ));
//    }
//
//    @CacheEvict(key = "#id")
//    @Transactional
//    public void deleteAppRole(int id) {
//        try {
//            iAppRolesRepository.deleteById(id);
//        } catch (Exception e) {
//            throw new RequestException(
//                    messageSource.getMessage("role.error.deletion", new Object[]{id}, Locale.getDefault()),
//                    HttpStatus.CONFLICT
//            );
//        }
//    }
//}
