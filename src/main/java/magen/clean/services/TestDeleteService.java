package magen.clean.services;

import jakarta.transaction.Transactional;
import magen.clean.entity.magenms.TestDelete;
import magen.clean.repository.magenms.TestDeleteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TestDeleteService {

    private final TestDeleteRepository repository;

    public TestDeleteService(TestDeleteRepository repository) {
        this.repository = repository;
    }


    public List<TestDelete> getByExpiredDate(LocalDate date) {
        return repository.findByExpiredDate(date);
    }

    public List<TestDelete> getExpiredData() {
        return repository.findByExpiredDateBefore(LocalDate.now());
    }

    public List<TestDelete> getActiveData() {
        return repository.findByExpiredDateAfter(LocalDate.now());
    }


    public void delete(TestDelete entity) {
         repository.delete(entity);
    }


    @Transactional
    public int insertDummyData(int total) {

        List<TestDelete> list = new ArrayList<>();

        for (int i = 1; i <= total; i++) {
            TestDelete data = new TestDelete();

            data.setName("Product - " + i);

            // start_date = hari ini - random (1-10 hari)
            LocalDate startDate = LocalDate.now().minusDays((long) (Math.random() * 10 + 1));

            // expired_date pasti < sekarang (expired)
            LocalDate expiredDate = startDate.plusDays(1);

            data.setStartDate(startDate);
            data.setExpiredDate(expiredDate);

            list.add(data);
        }

        repository.saveAll(list);

        return total;
    }



}
