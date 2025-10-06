package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.model.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class AccountMapperTest {

    private static final Path TEST_CSV = Paths.get(
            "src", "test", "java",
            "com", "mycompany", "irr00_group_project",
            "account_test.csv"
    );

    private AccountMapper mapper;

    @BeforeEach
    void setUp() throws Exception {
        /// initialize with only header row
        String header = String.join(",",
                "ApartmentId", "tenantId", "JoinDate",
                "FirstName", "LastName", "email", "passwordHash"
        );
        Files.write(
                TEST_CSV,
                Collections.singleton(header),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
        mapper = new AccountMapper(TEST_CSV.toString());
    }

    @Test
    void testGetLastIdAfterSingleAppend() throws Exception {
        /// append exactly one row with tenantId="1"
        String row = String.join(",",
                "A", "1", "2025-09-09",
                "tud", "poe", "tudy@gmail.com", "papa"
        );
        Files.write(
                TEST_CSV,
                Collections.singleton(row),
                StandardOpenOption.APPEND
        );
        assertEquals("2", mapper.getLastId());
    }

    @Test
    void testRegisterAndFindById() throws Exception {
        /// create hash and append via registerAccount
        String raw    = "abc123";
        String hash   = mapper.createHash(raw);
        Account in    = new Account(
                "69", "42",
                LocalDate.of(2025, 5, 10),
                "rege", "pe", "sate@gm.com", hash
        );
        mapper.registerAccount(in);

        Account ok = mapper.findById("sate@gm.com");
        assertNotNull(ok);
        assertEquals("sate@gm.com", ok.getEmail());
        assertEquals("42",ok.getId());
    }

    @Test
    void testVerifyLoginAgainstRealHash() throws Exception {
        String raw  = "parola";
        String hash = mapper.createHash(raw);
        String line = "Apt,7,2025-06-01,Bob,re,bob@x.com," + hash;
        Files.writeString(
                TEST_CSV,
                line + System.lineSeparator(),
                StandardCharsets.UTF_8,
                StandardOpenOption.APPEND
        );

        assertTrue(mapper.verifyLogin("bob@x.com", raw));
    }


    @Test
    void testDoesEmailExist() throws Exception {
        String hash = mapper.createHash("pw");
        String row = String.join(",",
                "AptX", "1", "2021-02-02",
                "pETER", "Parker", "jane@ex.com", hash
        );
        Files.write(
                TEST_CSV,
                Collections.singleton(row),
                StandardCharsets.UTF_8,
                StandardOpenOption.APPEND
        );
        assertTrue(mapper.doesEmailExist("jane@ex.com"));
        assertFalse(mapper.doesEmailExist("no@ex.com"));
    }
}
