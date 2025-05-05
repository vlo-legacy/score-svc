package vn.f19.truecaller.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.domain.entity.Score;

import java.util.Optional;

@Repository
public interface ScoreRepository extends JpaRepository<Score, String> {

    Optional<Score> findByPhone(String phone);

}