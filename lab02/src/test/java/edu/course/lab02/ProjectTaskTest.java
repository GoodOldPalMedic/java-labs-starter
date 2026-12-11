package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProjectTaskTest {

    @Test
    void createsValidTaskAndChangesStatus() {
        ProjectTask task = new ProjectTask("TASK-1", "Implement feature", TaskStatus.NEW, 4);

        task.changeStatus(TaskStatus.IN_PROGRESS);

        assertEquals("TASK-1", task.getId());
        assertEquals("Implement feature", task.getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
        assertFalse(task.isCompleted());
    }

    @Test
    void detectsCompletedTask() {
        ProjectTask task = new ProjectTask("TASK-2", "Write tests", TaskStatus.DONE, 2);

        assertTrue(task.isCompleted());
    }

    @Test
    void rejectsNullOrEmptyRequiredText() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(null, "Title", TaskStatus.NEW, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("TASK-1", "  ", TaskStatus.NEW, 1));
    }

    @Test
    void rejectsNullStatusAndNegativeHours() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("TASK-1", "Title", null, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("TASK-1", "Title", TaskStatus.NEW, -1));
    }

    @Test
    void addsPositiveHours() {
        ProjectTask task = new ProjectTask("TASK-1", "Title", TaskStatus.NEW, 3);

        task.addEstimatedHours(5);

        assertEquals(8, task.getEstimatedHours());
    }

    @Test
    void rejectsNonPositiveHoursAndNullStatusChange() {
        ProjectTask task = new ProjectTask("TASK-1", "Title", TaskStatus.NEW, 3);

        assertThrows(IllegalArgumentException.class, () -> task.addEstimatedHours(0));
        assertThrows(IllegalArgumentException.class, () -> task.addEstimatedHours(-2));
        assertThrows(IllegalArgumentException.class, () -> task.changeStatus(null));
    }
}
