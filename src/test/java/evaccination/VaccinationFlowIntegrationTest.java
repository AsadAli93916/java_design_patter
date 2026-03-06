package evaccination;

import evaccination.controller.VaccinationController;
import evaccination.decorator.EmailNotification;
import evaccination.decorator.SMSNotification;
import evaccination.model.Child;
import evaccination.model.VaccinationRecord;
import evaccination.model.Vaccine;
import evaccination.observer.Observer;
import evaccination.observer.ReminderService;
import evaccination.view.ConsoleView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VaccinationFlowIntegrationTest {

    private VaccinationController controller;
    private ConsoleView view;
    private ReminderService reminderService;
    private List<String> capturedNotifications;
    private Child child;

    @BeforeEach
    void setUp() {
        // Create real instances (no mocks)
        view = new ConsoleView();
        reminderService = new ReminderService();
        capturedNotifications = new ArrayList<>();

        // Create a test observer to capture notifications
        Observer baseObserver = message -> capturedNotifications.add(message);
        Observer smsObserver = new SMSNotification(baseObserver);
        Observer emailObserver = new EmailNotification(baseObserver);

        reminderService.addObserver(smsObserver);
        reminderService.addObserver(emailObserver);

        // Create controller with real dependencies
        controller = new VaccinationController(view, reminderService);

        // Create a test child
        child = new Child("Integration Test Child", "TEST001", 3);
    }

    @Test
    void testCompleteVaccinationFlow_WithMMR() {
        // Arrange
        String vaccineType = "MMR";

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert - Verify child has vaccination record
        List<VaccinationRecord> records = child.getRecords();
        assertEquals(1, records.size(), "Child should have exactly one vaccination record");

        // Assert - Verify record details
        VaccinationRecord record = records.get(0);
        assertNotNull(record, "Vaccination record should not be null");
        
        Vaccine vaccine = record.getVaccine();
        assertNotNull(vaccine, "Vaccine should not be null");
        assertEquals("MMR", vaccine.getName(), "Vaccine name should be MMR");
        assertEquals(1, vaccine.getDoseNumber(), "Dose number should be 1");
        
        assertEquals(LocalDate.now(), record.getDate(), "Record date should be today");

        // Assert - Verify notifications were sent
        assertFalse(capturedNotifications.isEmpty(), "Notifications should have been captured");
        assertTrue(capturedNotifications.stream().anyMatch(msg -> 
            msg.contains("Reminder: Next dose for " + child.getName())
        ), "Should contain reminder notification for the child");
    }

    @Test
    void testCompleteVaccinationFlow_WithPolio() {
        // Arrange
        String vaccineType = "Polio";

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert
        assertEquals(1, child.getRecords().size());
        VaccinationRecord record = child.getRecords().get(0);
        assertEquals("Polio", record.getVaccine().getName());
        assertEquals(LocalDate.now(), record.getDate());
        
        // Verify notification was triggered
        assertFalse(capturedNotifications.isEmpty());
    }

    @Test
    void testCompleteVaccinationFlow_WithHepatitis() {
        // Arrange
        String vaccineType = "Hepatitis";

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert
        assertEquals(1, child.getRecords().size());
        VaccinationRecord record = child.getRecords().get(0);
        assertEquals("Hepatitis B", record.getVaccine().getName());
        assertEquals(LocalDate.now(), record.getDate());
        
        // Verify notification was triggered
        assertFalse(capturedNotifications.isEmpty());
    }

    @Test
    void testMultipleVaccinations_ShouldCreateMultipleRecords() {
        // Arrange
        String vaccineType1 = "MMR";
        String vaccineType2 = "Polio";
        String vaccineType3 = "Hepatitis";

        // Act
        controller.vaccinateChild(child, vaccineType1);
        controller.vaccinateChild(child, vaccineType2);
        controller.vaccinateChild(child, vaccineType3);

        // Assert
        List<VaccinationRecord> records = child.getRecords();
        assertEquals(3, records.size(), "Child should have three vaccination records");

        // Verify all vaccines are present
        List<String> vaccineNames = records.stream()
                .map(r -> r.getVaccine().getName())
                .toList();
        
        assertTrue(vaccineNames.contains("MMR"));
        assertTrue(vaccineNames.contains("Polio"));
        assertTrue(vaccineNames.contains("Hepatitis B"));

        // Verify all records have today's date
        records.forEach(record -> 
            assertEquals(LocalDate.now(), record.getDate(), 
                "All records should have today's date")
        );

        // Verify notifications were sent for each vaccination
        assertEquals(3, capturedNotifications.size(), 
            "Should have received 3 reminder notifications");
    }

    @Test
    void testObserverNotifications_ShouldBeTriggered() {
        // Arrange
        String vaccineType = "MMR";
        int initialNotificationCount = capturedNotifications.size();

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert
        assertTrue(capturedNotifications.size() > initialNotificationCount, 
            "At least one notification should have been captured");
        
        // Verify the notification message format
        String expectedMessage = "Reminder: Next dose for " + child.getName();
        assertTrue(capturedNotifications.stream().anyMatch(msg -> 
            msg.contains(expectedMessage)
        ), "Notification should contain reminder message for the child");
    }

    @Test
    void testGetAvailableVaccines_Integration() {
        // Act
        var availableVaccines = controller.getAvailableVaccines();

        // Assert
        assertNotNull(availableVaccines);
        assertEquals(3, availableVaccines.size());
        assertTrue(availableVaccines.contains("Polio"));
        assertTrue(availableVaccines.contains("MMR"));
        assertTrue(availableVaccines.contains("Hepatitis"));
    }
}
