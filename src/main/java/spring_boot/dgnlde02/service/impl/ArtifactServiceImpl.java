package spring_boot.dgnlde02.service.impl;

import org.springframework.stereotype.Service;
import spring_boot.dgnlde02.model.Artifact;
import spring_boot.dgnlde02.repository.ArtifactRepository;
import spring_boot.dgnlde02.service.ArtifactService;

import java.util.List;

@Service
public class ArtifactServiceImpl implements ArtifactService {
    private final ArtifactRepository artifactRepository;

    public ArtifactServiceImpl(ArtifactRepository artifactRepository) {
        this.artifactRepository = artifactRepository;
    }
    @Override
    public List<Artifact> findAll() {
        return artifactRepository.findAll();
    }

    @Override
    public Artifact insertArtifact(Artifact artifact) {
        return artifactRepository.save(artifact);
    }

    @Override
    public void deleteArtifact(Long id) {
        artifactRepository.deleteById(id);
    }

    @Override
    public Artifact findArtifactById(Long id) {
        return null;
    }


}
