package spring_boot.dgnlde02.service;

import spring_boot.dgnlde02.model.Artifact;

import java.util.List;

public interface ArtifactService {
    List<Artifact> findAll();
    Artifact insertArtifact(Artifact artifact);
    void deleteArtifact(Long id);
    Artifact findArtifactById(Long id);
}
