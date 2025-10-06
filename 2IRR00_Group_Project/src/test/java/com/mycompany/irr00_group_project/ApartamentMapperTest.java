package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.CashCalculator;
import com.mycompany.irr00_group_project.model.Apartment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ApartmentMapperTest {

    private static final Path TEST_CSV = Paths.get(
            "src","test","java","com","mycompany","irr00_group_project",
            "apartments_test.csv"
    );

    private static class TestApartmentMapper extends ApartmentMapper {
        @Override
        protected String getFilePath() {
            return TEST_CSV.toString();
        }
    }

    private ApartmentMapper mapper;

    @BeforeEach
    void setUp() throws Exception {
        /// initialize the test CSV with only the header line
        Files.createDirectories(TEST_CSV.getParent());
        Files.writeString(
                TEST_CSV,
                "apartmentID\n",
                StandardOpenOption.TRUNCATE_EXISTING
        );
        mapper = new TestApartmentMapper();
    }

    @Test
    void testExtractAvailableApartmentsEmpty() {
        List<String> ok = mapper.extractAvailableApartments();
        assertNotNull(ok);
        assertTrue(ok.isEmpty());
    }

    @Test
    void testExtractAvailableApartmentsAfterAppend() throws Exception {
        Files.writeString(
                TEST_CSV,
                "1\n",
                StandardOpenOption.APPEND
        );

        List<String> ok = mapper.extractAvailableApartments();
        assertEquals(1, ok.size());
        assertEquals("1", ok.get(0));
    }

    @Test
    void testAddApartment() {
        /// now use the real Apartment model and CashCalculator(List<Account>)
        Apartment apt = new Apartment(
                "2",
                Collections.emptyList(), /// no tenants
                Collections.emptyList(), /// no chores
                new CashCalculator(Collections.emptyList())
        );
        mapper.addApartment(apt);

        List<String> out = mapper.extractAvailableApartments();
        assertEquals(1, out.size());
        assertEquals("2", out.get(0));
    }
}
