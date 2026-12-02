package com.kms3735.threelinesfirst.data;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TodoTest {

    private static Todo todo(boolean done) {
        Todo t = new Todo();
        t.done = done;
        return t;
    }

    @Test
    public void 모두_체크해야_다_했다() {
        assertTrue(Todo.allDone(Arrays.asList(todo(true), todo(true))));
        assertFalse(Todo.allDone(Arrays.asList(todo(true), todo(false))));
    }

    @Test
    public void 할_일이_없으면_다_했다고_보지_않는다() {
        List<Todo> none = new ArrayList<>();
        assertFalse(Todo.allDone(none));
        assertFalse(Todo.allDone(0, 0));
    }
}
