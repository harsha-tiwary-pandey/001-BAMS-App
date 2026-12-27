package com.bankingaiapp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import com.bankingaiapp.tools.BankingTools;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BankingAiApplApplicationTests {

    @Autowired
    private BankingTools bankingTools;

    @Test
    void contextLoads() {
    }

    @Test
    void bankingToolsReadSeededH2Data() {
        assertEquals("Alex Morgan has a checking account.",
                bankingTools.getAccountDetails("100001"));
        assertEquals("Current balance: $2450.75",
                bankingTools.getBalance("100001"));
        List<BankingTools.Transaction> transactions = bankingTools.getTransactionDetails("100001", 2);
        assertEquals(2, transactions.size());
        assertEquals("Grocery store", transactions.get(0).description());
        assertTrue(bankingTools.getAccountDetails("999999").startsWith("No account found"));
    }

}
