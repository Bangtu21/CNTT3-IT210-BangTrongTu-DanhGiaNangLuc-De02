package spring_boot.dgnlde02.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import spring_boot.dgnlde02.model.Artifact;
import org.springframework.data.domain.Pageable;


@Repository
public interface ArtifactRepository extends JpaRepository<Artifact,Long> {
    @Query("SELECT a FROM Artifact a WHERE LOWER(a.name) " +
            "LIKE LOWER(CONCAT('%', :k, '%')) OR LOWER(a.origin) " +
            "LIKE LOWER(CONCAT('%', :k, '%'))")
    Page<Artifact> searchByKeyword(@Param("k") String k, Pageable p);
}
