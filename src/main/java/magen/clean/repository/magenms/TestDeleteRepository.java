package magen.clean.repository.magenms;

import magen.clean.entity.magenms.TestDelete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TestDeleteRepository extends JpaRepository<TestDelete, Long> {

    // 🔹 Exact match
    List<TestDelete> findByExpiredDate(LocalDate expiredDate);

    // 🔹 Lebih kecil dari (sudah expired)
    List<TestDelete> findByExpiredDateBefore(LocalDate date);

    // 🔹 Lebih besar dari (belum expired)
    List<TestDelete> findByExpiredDateAfter(LocalDate date);
}
