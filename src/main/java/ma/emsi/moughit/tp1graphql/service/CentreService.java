package ma.emsi.moughit.tp1graphql.service;

import ma.emsi.moughit.tp1graphql.bean.Centre;
import ma.emsi.moughit.tp1graphql.repository.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {
    @Autowired
    private CentreRepository centreRepository;

    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    // RENOMMÉE pour correspondre à la QueryMapping du contrôleur
    public Centre getCentreById(Long id) {
        return centreRepository.findById(id).orElse(null);
    }
}