package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import utec.marv.proyecto1yuju_proy5.event.ProgressUpdatedEvent;
import utec.marv.proyecto1yuju_proy5.event.TransactionCompletedEvent;
import utec.marv.proyecto1yuju_proy5.event.UserRegisteredEvent;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventListener {
    private final EmailService emailService;

    @Async("applicationTaskExecutor")
    @TransactionalEventListener
    public void onUserRegistered(UserRegisteredEvent event) {
        emailService.sendEmail(event.email(), "Welcome to StudyHub",
                "Hi " + event.firstName() + ", your account is ready.");
    }

    @Async("applicationTaskExecutor")
    @TransactionalEventListener
    public void onTransactionCompleted(TransactionCompletedEvent event) {
        emailService.sendEmail(event.buyerEmail(), "Material purchase confirmed",
                "Your access to " + event.materialTitle() + " was confirmed for " + event.amount() + ".");
    }

    @Async("applicationTaskExecutor")
    @TransactionalEventListener
    public void onProgressUpdated(ProgressUpdatedEvent event) {
        log.info("Progress event for user {}: streak={}, goals={}",
                event.userId(), event.currentStreak(), event.completedGoals());
    }
}
