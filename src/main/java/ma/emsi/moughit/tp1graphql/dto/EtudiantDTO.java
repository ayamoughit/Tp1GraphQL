package ma.emsi.moughit.tp1graphql.dto;

import ma.emsi.moughit.tp1graphql.bean.Genre;

public record EtudiantDTO(
        String nom,
        String prenom,
        Genre genre,
        Long centreId
) {
}
