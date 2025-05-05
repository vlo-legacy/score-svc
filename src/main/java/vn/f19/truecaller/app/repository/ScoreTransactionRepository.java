package vn.f19.truecaller.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.domain.entity.ScoreTransaction;

import java.util.Optional;

@Repository
public interface ScoreTransactionRepository extends JpaRepository<ScoreTransaction, String> {

    Optional<ScoreTransaction> findByTransactionId(String txnId);

}