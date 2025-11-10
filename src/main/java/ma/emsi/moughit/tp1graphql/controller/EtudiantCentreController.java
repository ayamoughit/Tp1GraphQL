package ma.emsi.moughit.tp1graphql.controller;

import ma.emsi.moughit.tp1graphql.bean.Centre;
import ma.emsi.moughit.tp1graphql.bean.Etudiant;
import ma.emsi.moughit.tp1graphql.dto.EtudiantDTO;
import ma.emsi.moughit.tp1graphql.service.CentreService;
import ma.emsi.moughit.tp1graphql.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EtudiantCentreController {
    @Autowired
    EtudiantService etudiantService;
    @Autowired
    CentreService centreService;

    @QueryMapping(name = "centres")
    public List<Centre> centres() {
        return centreService.centres();
    }

    @QueryMapping(name = "listEtudiants")
    public List<Etudiant> listEtudiants() {
        return etudiantService.getStudents();
    }

    @QueryMapping(name = "getCentreById")
    public Centre getCentreById(@Argument Long id) {
        return centreService.getCentre(id);
    }

    @QueryMapping(name = "getEtudiantById")
    public Etudiant getEtudiantById(@Argument Long id) {
        return etudiantService.getEtudiant(id);
    }

    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDTO etudiantDTO) {
        return etudiantService.addEtudiant(etudiantDTO);
    }

    @MutationMapping
    public String suppEtudiant(@Argument Long id) {
        return etudiantService.deleteEtudiant(id);
    }

    @MutationMapping
    public Etudiant updateEtudiant(@Argument Long id, @Argument EtudiantDTO etudiantDTO) {
        return etudiantService.updateEtudiant(id, etudiantDTO);
    }
}
