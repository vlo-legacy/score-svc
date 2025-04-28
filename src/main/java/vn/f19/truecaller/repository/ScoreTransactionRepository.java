package vn.f19.truecaller.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.entity.ScoreTransaction;

import java.util.Optional;

@Repository
public interface ScoreTransactionRepository extends JpaRepository<ScoreTransaction, String> {

    Optional<ScoreTransaction> findByTransactionId(String txnId);

}