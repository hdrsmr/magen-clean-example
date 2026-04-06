package magen.clean.step;


import lombok.extern.log4j.Log4j2;
import magen.clean.entity.magenms.TestDelete;
import magen.clean.listener.JobCompletionListener;
import magen.clean.services.TestDeleteService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.FlowBuilder;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.flow.Flow;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.DefaultTransactionAttribute;

@Configuration
@Log4j2
public class TestDeleteJobConfig {

    private static final String JOB_NAME = "Batch Clean TestDelete";
    private static final String FLOW_NAME = "Flow Clean TestDelete";
    private static final String STEP_NAME = "Step Clean TestDelete";

    private TestDeleteService testDeleteService;

    private final PlatformTransactionManager entityTransactionMagenMs;

    private Integer chunk;

    public TestDeleteJobConfig(@Qualifier("entityTransactionMagenMs") PlatformTransactionManager entityTransactionMagenMs,
                               TestDeleteService testDeleteService) {
        this.testDeleteService = testDeleteService;
        this.entityTransactionMagenMs = entityTransactionMagenMs;
        chunk = 100;

    }


    @Bean
    public TaskExecutor taskExecutor() {
        return new SimpleAsyncTaskExecutor("spring_batch");
    }

    @Bean
    public JobCompletionListener jobListener() {
        return new JobCompletionListener();
    }


    @Bean(name = "batchCleaningEmployee")
    public Job batchCleaningEmployee(final JobRepository jobRepository) throws Exception {
        return new JobBuilder(JOB_NAME, jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(flowCleanTestDelete(jobRepository))
                .end()
                .listener(jobListener())
                .build();
    }



    @Bean
    public Flow flowCleanTestDelete(final JobRepository jobRepository) throws Exception {
        return new FlowBuilder<Flow>(FLOW_NAME)
                .start(stepCleanTestDelete(jobRepository))
                .build();
    }


    @Bean
    @Transactional
    public Step stepCleanTestDelete(final JobRepository jobRepository) throws Exception {
        DefaultTransactionAttribute transactionAttribute = new DefaultTransactionAttribute();
        transactionAttribute.setIsolationLevel(TransactionDefinition.ISOLATION_READ_COMMITTED);
        return new StepBuilder(STEP_NAME, jobRepository)
                .<TestDelete, TestDelete>chunk(chunk, entityTransactionMagenMs)
                .reader(TestDeleteReader(null)) //ambil data nya
                .writer(TestDeleteWriter()) // delete
                .transactionManager(entityTransactionMagenMs)
                .transactionAttribute(transactionAttribute)
                .build();
    }


    @Bean
    @StepScope
    public ItemReader<TestDelete> TestDeleteReader( @Value("#{jobParameters['expireddate']}") String expireddate) {
        return new DataReaderTestDelete(testDeleteService,expireddate);
    }

    @Bean
    public ItemProcessor<TestDelete, TestDelete> TestDeleteProcessor() {
        return new DataProcessorTestDelete();
    }

    @Bean
    public ItemWriter<TestDelete> TestDeleteWriter() throws Exception {
        return new DataWriterTestDelete(testDeleteService);
    }
}
