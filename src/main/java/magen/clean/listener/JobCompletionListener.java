package magen.clean.listener;

import lombok.extern.log4j.Log4j2;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

@Log4j2
public class JobCompletionListener implements JobExecutionListener {
	
	@Override
	public void beforeJob(JobExecution jobExecution) {
		log.info("**********************************");
		log.info("Starting at "+jobExecution.getStartTime());
		log.info("**********************************");
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		long excutionTime = jobExecution.getEndTime().getSecond()-jobExecution.getStartTime().getSecond();
		log.info("****************************************");
		log.info("Finish execution job with status job ["+jobExecution.getExitStatus().getExitCode()+"]");
		log.info("Finish at "+jobExecution.getEndTime());
		log.info("Execution time: "+Long.toString(excutionTime)+" ms");
		log.info("****************************************");
	}

}