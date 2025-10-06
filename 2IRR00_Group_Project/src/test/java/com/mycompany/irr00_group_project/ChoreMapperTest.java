// src/test/java/com/mycompany/irr00_group_project/mapper/ChoreMapperTest.java
package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.model.Chore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ChoreMapperTest {
    /// Test-only CSV file
    private static final Path TEST_CSV = Paths.get(
            "src","test","java","com","mycompany","irr00_group_project","chores_test.csv"
    );

    /// Subclass to override file path
    private static class TestChoreMapper extends ChoreMapper {
        @Override
        protected String getFilePath() {
            return TEST_CSV.toString();
        }
    }

    private ChoreMapper mapper;

    @BeforeEach
    void setUp() throws Exception {
        /// Initialize CSV with header only
        String header = String.join(",",
                "apartmentId", "name", "difficulty", "description",
                "assignedTenant", "daysToReset", "deadline", "recurrent", "finished"
        ) + System.lineSeparator();
        Files.writeString(TEST_CSV, header,StandardOpenOption.TRUNCATE_EXISTING);
        /// Instantiate mapper to use test CSV
        mapper = new TestChoreMapper();
    }

    @Test
    void testGetChoreByIDEmpty() {
        assertNull(mapper.getChoreByID("someChore", "someApt"));
    }

    @Test
    void testGetChoreByIDAfterAppend() throws Exception {
        /// Append one chore row
        String apartmentId   = "1";
        String name          = "WashDishes";
        int difficulty       = 2;
        String description   = "Clean all dishes";
        String tenantId      = "20";
        int daysToReset      = 7;
        LocalDate deadline   = LocalDate.of(2025, 6, 18);
        boolean recurrent     = true;
        boolean finished      = false;
        String row = String.join(",",
                apartmentId,
                name,
                String.valueOf(difficulty),
                description,
                tenantId,
                String.valueOf(daysToReset),
                deadline.toString(),
                String.valueOf(recurrent),
                String.valueOf(finished)
        ) + System.lineSeparator();
        Files.writeString(
                TEST_CSV,
                row,
                StandardOpenOption.APPEND
        );

        /// Retrieve via mapper
        Chore chore = mapper.getChoreByID(name, apartmentId);
        assertNotNull(chore);
        assertEquals(apartmentId, chore.getApartmentId());
        assertEquals(name,        chore.getName());
        assertEquals(difficulty,  chore.getDifficulty());
        assertEquals(description,  chore.getDescription());
        /// assignedTenant may be null (no TenantMapper setup)
        assertNull(chore.getAssignedTenant());
        assertEquals(daysToReset, chore.getDaysToReset());
        assertEquals(deadline,    chore.getDeadline());
        assertEquals(recurrent,   chore.isRecurrent());
        assertFalse(chore.isFinished());
    }

    @Test
    void testDeleteById() throws Exception {
        /// Append two chore rows
        String base = String.join(",",
                "2","TakeOutTrash","2","Take out trash","23","3","2025-08-08","false","false"
        ) + System.lineSeparator();
        String keep = String.join(",",
                "3","WashDishes","5","Wash the dishes please","100","7","2025-08-10","true","false"
        ) + System.lineSeparator();
        Files.writeString(TEST_CSV, base + keep,
                StandardOpenOption.APPEND
        );

        /// Delete the first chore
        mapper.deleteById("TakeOutTrash", "2");

        /// First should be gone
        assertNull(mapper.getChoreByID("TakeOutTrash", "2"));
        /// Second should still exist
        Chore remaining = mapper.getChoreByID("WashDishes", "3");
        assertNotNull(remaining);
        assertEquals("WashDishes", remaining.getName());
    }
}
