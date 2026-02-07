package sn.isi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.isi.dto.AppUserDto;
import sn.isi.service.AppUserService;

import java.util.List;

public class AppUserController {
    private AppUserService appUserService;

    @GetMapping
    public List<AppUserDto> getAppUser() {
        return appUserService.getAppUser();
    }

    @GetMapping("/{id}")
    public AppUserDto getAppUser(@PathVariable("id") int id) {
        return appUserService.getAppRole(id);
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public AppUserDto createAppUser(@Valid @RequestBody AppUserDto appUser) {
        return appUserService.createAppUser(appUser);
    }

    @PutMapping("/{id}")
    public AppUserDto updateAppUser(@PathVariable("id") int id, @Valid @RequestBody AppUserDto appUser) {
        return appUserService.updateAppUser(id, appUser);
    }

    @DeleteMapping("/{id}")
    public void deleteAppUser(@PathVariable("id") int id) {
        appUserService.deleteAppUser(id);
    }
}
