package magen.clean.step;

import lombok.extern.log4j.Log4j2;
import magen.clean.entity.magenms.TestDelete;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.lang.NonNull;

@Log4j2
public class DataProcessorTestDelete implements ItemProcessor<TestDelete, TestDelete> {


    @Override
    public TestDelete process(@NonNull TestDelete item) throws Exception {
        log.info("Data Processor TestDelete==> {} ", item);
        return item;
    }
}
