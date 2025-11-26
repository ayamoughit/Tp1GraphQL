package ma.emsi.moughit.tp1graphql.mappers;

import ma.emsi.moughit.tp1graphql.bean.Centre;
import ma.emsi.moughit.tp1graphql.bean.Etudiant;
import ma.emsi.moughit.tp1graphql.dto.EtudiantDTO;
import ma.emsi.moughit.tp1graphql.repository.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ma.emsi.moughit.tp1graphql.bean.Genre;
import ma.emsi.moughit.tp1graphql.repository.CentreRepository;


@Component
public class DtoToEtudiant {


    @Autowired
    CentreRepository centreRepository;

    public void toEtudiant(Etudiant et, EtudiantDTO dto) {
        if (dto != null) {
            et.setNom(dto.nom());
            et.setPrenom(dto.prenom());
            et.setGenre(dto.genre());

            // L'erreur disparaîtra ici car centreRepository existe maintenant
            Centre centre = centreRepository.findById(Long.valueOf(dto.centreId())).orElse(null);
            et.setCentre(centre);
        }
    }
}
