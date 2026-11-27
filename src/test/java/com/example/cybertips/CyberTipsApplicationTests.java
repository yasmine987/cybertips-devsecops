package com.example.cybertips;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CyberTipsApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void applicationStarts() {
        CyberTipsApplication.main(
            new String[]{"--server.port=0"}
        );
    }
}