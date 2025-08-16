package com.example.spring_github_actions;

import org.junit.jupiter.api.Test;

import static com.example.spring_github_actions.App.add;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    public void testAdd(){
        assertEquals(5,add(3,2));
    }
}
