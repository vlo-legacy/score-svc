package vn.f19.vlo.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.f19.vlo.app.domain.entity.Score;

import java.util.Optional;

@Repository
public interface ScoreRepository extends JpaRepository<Score, String> {

    Optional<Score> findByPhone(String phone);

}