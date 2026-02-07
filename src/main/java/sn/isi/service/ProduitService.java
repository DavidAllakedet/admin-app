package sn.isi.service;

import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.isi.dao.IProduitRepository;
import sn.isi.dto.ProduitDto;
import sn.isi.exception.EntityNotFoundException;
import sn.isi.exception.RequestException;
import sn.isi.mapping.ProduitMapper;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@CacheConfig
public class ProduitService {
    private final IProduitRepository iProduitRepository;
    private final ProduitMapper ProduitMapper;
    private final MessageSource messageSource;

    public ProduitService(IProduitRepository iProduitRepository, ProduitMapper ProduitMapper, MessageSource messageSource) {
        this.iProduitRepository = iProduitRepository;
        this.ProduitMapper = ProduitMapper;
        this.messageSource = messageSource;
    }

    @Transactional(readOnly = true)
    public List<ProduitDto> getProduit() {
        return StreamSupport.stream(iProduitRepository.findAll().spliterator(), false)
                .map(ProduitMapper::toProduitDto)
                .collect(Collectors.toList());
    }

    @Cacheable(key = "#id")
    @Transactional(readOnly = true)
    public ProduitDto getProduit(int id) {
        return ProduitMapper.toProduitDto(
                iProduitRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        messageSource.getMessage("produit.notfound", new Object[]{id}, Locale.getDefault())
                                ))
        );
    }

    @Transactional
    public ProduitDto createProduit(ProduitDto ProduitDto) {
        return ProduitMapper.toProduitDto(
                iProduitRepository.save(ProduitMapper.fromProduitDto(ProduitDto))
        );
    }

    @Transactional
    public ProduitDto updateProduit(int id, ProduitDto ProduitDto) {
        return iProduitRepository.findById(id)
                .map(entity -> {
                    ProduitDto.setId(id);
                    return ProduitMapper.toProduitDto(
                            iProduitRepository.save(ProduitMapper.fromProduitDto(ProduitDto))
                    );
                }).orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage("produit.notfound", new Object[]{id}, Locale.getDefault())
                ));
    }

    @CacheEvict(key = "#id")
    @Transactional
    public void deleteProduit(int id) {
        try {
            iProduitRepository.deleteById(id);
        } catch (Exception e) {
            throw new RequestException(
                    messageSource.getMessage("produit.error.deletion", new Object[]{id}, Locale.getDefault()),
                    HttpStatus.CONFLICT
            );
        }
    }
}
