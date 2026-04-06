package magen.clean.step;


import lombok.extern.log4j.Log4j2;
import magen.clean.entity.magenms.TestDelete;
import magen.clean.services.TestDeleteService;
import magen.clean.util.SyncUtils;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.lang.NonNull;

import java.util.List;

@Log4j2
public class DataWriterTestDelete implements ItemWriter<TestDelete> {


    private TestDeleteService testDeleteService;


    public DataWriterTestDelete(TestDeleteService testDeleteService) {
        this.testDeleteService = testDeleteService;
    }

    @Override
    public void write(@NonNull Chunk<? extends TestDelete> chunk) throws Exception {

        try {
            List<TestDelete> testDeleteList = (List<TestDelete>) chunk.getItems();
            if (null != testDeleteList) {
                for (TestDelete testDelete : testDeleteList) {
                    log.info("Delete testDelete ={}", testDelete);
                    testDeleteService.delete(testDelete);
                }
            }
        } catch (Exception e) {
            String errMsg = SyncUtils.StackTraceToString(e);
            log.warn(errMsg);
        }

    }
}
