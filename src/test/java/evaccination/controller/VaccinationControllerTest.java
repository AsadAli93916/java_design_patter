package evaccination.controller;

import evaccination.model.Child;
import evaccination.model.VaccinationRecord;
import evaccination.model.Vaccine;
import evaccination.observer.ReminderService;
import evaccination.view.ConsoleView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VaccinationControllerTest {

    @Mock
    private ConsoleView mockView;

    @Mock
    private ReminderService mockReminderService;

    private VaccinationController controller;
    private Child child;

    @BeforeEach
    void setUp() {
        controller = new VaccinationController(mockView, mockReminderService);
        child = new Child("Test Child", "12345", 5);
    }

    @Test
    void testVaccinateChild_ShouldCreateVaccineAndAddRecord() {
        // Arrange
        String vaccineType = "MMR";

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert
        // Verify that the child has one vaccination record
        assertEquals(1, child.getRecords().size());

        // Verify the record contains the correct vaccine
        VaccinationRecord record = child.getRecords().get(0);
        assertNotNull(record);
        assertEquals("MMR", record.getVaccine().getName());
        assertEquals(LocalDate.now(), record.getDate());
    }

    @Test
    void testVaccinateChild_ShouldCallViewShowMessage() {
        // Arrange
        String vaccineType = "Polio";

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert
        // Verify that view.showMessage() was called with the correct message
        verify(mockView, times(1)).showMessage(
                "Vaccinated " + child.getName() + " with " + "Polio"
        );
    }

    @Test
    void testVaccinateChild_ShouldNotifyObservers() {
        // Arrange
        String vaccineType = "Hepatitis";

        // Act
        controller.vaccinateChild(child, vaccineType);

        // Assert
        // Verify that reminderService.notifyObservers() was called with the correct message
        verify(mockReminderService, times(1)).notifyObservers(
                "Reminder: Next dose for " + child.getName()
        );
    }

    @Test
    void testVaccinateChild_ShouldHandleMultipleVaccinations() {
        // Arrange
        String vaccineType1 = "MMR";
        String vaccineType2 = "Polio";

        // Act
        controller.vaccinateChild(child, vaccineType1);
        controller.vaccinateChild(child, vaccineType2);

        // Assert
        // Verify that the child has two vaccination records
        assertEquals(2, child.getRecords().size());
        
        // Verify both records are present
        assertEquals("MMR", child.getRecords().get(0).getVaccine().getName());
        assertEquals("Polio", child.getRecords().get(1).getVaccine().getName());

        // Verify view was called twice
        verify(mockView, times(2)).showMessage(anyString());
        
        // Verify reminder service was called twice
        verify(mockReminderService, times(2)).notifyObservers(anyString());
    }

    @Test
    void testGetAvailableVaccines_ShouldReturnSupportedVaccines() {
        // Act
        var vaccines = controller.getAvailableVaccines();

        // Assert
        assertNotNull(vaccines);
        assertEquals(3, vaccines.size());
        assertTrue(vaccines.contains("Polio"));
        assertTrue(vaccines.contains("MMR"));
        assertTrue(vaccines.contains("Hepatitis"));
    }
}
