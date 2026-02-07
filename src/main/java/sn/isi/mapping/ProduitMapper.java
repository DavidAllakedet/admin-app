package sn.isi.mapping;

import org.mapstruct.Mapper;
import sn.isi.dto.ProduitDto;
import sn.isi.entities.ProduitEntity;

@Mapper
public interface ProduitMapper {
    ProduitDto toProduitDto(ProduitEntity produitEntity);

    ProduitEntity fromProduitDto(ProduitDto produitDto);
}
