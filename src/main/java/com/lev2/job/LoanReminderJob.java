package com.lev2.job;

import com.lev2.entity.Loan;
import com.lev2.service.services.LoanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Service
public class LoanReminderJob {
    private final LoanService loanService;

    public LoanReminderJob(LoanService loanService) {
        this.loanService = loanService;
    }


    @Scheduled(cron = "0 0 9 * * *")
    public void sendReminders(){
        var loans = this.loanService.findOverdueLoans();
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failureCount = new AtomicInteger(0);

       try(var ex = Executors.newVirtualThreadPerTaskExecutor()){
           for(Loan loan : loans){
               ex.execute(()->{
                   try {
                       log.info("Reminder sent for loan: {}" , loan.getId() );
                       successCount.incrementAndGet();
                   }catch (Exception exc){
                        failureCount.incrementAndGet();
                      log.error(
                               "Failed to send reminder for loan: {}" ,loan.getId()
                       );
                   }
               });
           }
       }
    }
}
