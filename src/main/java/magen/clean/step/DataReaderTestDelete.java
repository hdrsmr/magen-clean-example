package magen.clean.step;


import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import magen.clean.entity.magenms.TestDelete;
import magen.clean.repository.magenms.TestDeleteRepository;
import magen.clean.services.TestDeleteService;
import magen.clean.util.SyncUtils;
import org.springframework.batch.item.ItemReader;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Log4j2
public class DataReaderTestDelete implements ItemReader<TestDelete> {

    private int nextEntityIndex;
    private List<TestDelete> list;

    private TestDeleteService testDeleteService;
    private String expireddate;

    public DataReaderTestDelete(TestDeleteService testDeleteService, String expireddate) {
        super();
        this.testDeleteService = testDeleteService;
        this.expireddate = expireddate;
        initialize();
    }


    private void initialize() {
        list = new ArrayList<>();
        list.addAll(readData());

        nextEntityIndex = 0;
    }


    @Override
    public TestDelete read() throws Exception {
        TestDelete testDelete = null;

        if (nextEntityIndex < list.size()) {
            testDelete = list.get(nextEntityIndex);
            nextEntityIndex++;
        }

        return testDelete;
    }


    @Transactional
    protected List<TestDelete> readData() {
        List<TestDelete> testDeleteList = new ArrayList<>();


        LocalDate dateExpired = LocalDate.parse(expireddate);
        log.info("ExpiredDate after Parsing: {} ",expireddate);

        try {
            testDeleteList = testDeleteService.getExpiredData();
            log.info("Hasil Data nya testDelete==> {} ",testDeleteList.size());

        } catch (Exception e) {
            String errMsg = SyncUtils.StackTraceToString(e);
            log.warn(errMsg);
        }
        return testDeleteList;
    }
}
