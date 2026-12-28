
package com.codealpha.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void newTaskShouldNotBeCompleted() {
        Task task = new Task("Learn AWS");

        assertEquals("Learn AWS", task.getDescription());
        assertFalse(task.isCompleted());
    }

    @Test
    void taskShouldBeMarkedCompleted() {
        Task task = new Task("Learn Docker");

        task.markCompleted();

        assertTrue(task.isCompleted());
    }
}

