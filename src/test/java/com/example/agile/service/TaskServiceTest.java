package com.example.agile.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.example.agile.entity.*;
import com.example.agile.repository.*;
import java.util.Optional;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    UserStoryRepository userStories = mock(UserStoryRepository.class);
    TaskRepository tasks = mock(TaskRepository.class);
    ProjectMemberRepository projectMembers = mock(ProjectMemberRepository.class);

    @Test
    void createsTaskWhenStoryExists() {
        // we fake/clone the repos behaviour ;
        TaskService service = new TaskService(userStories, tasks, projectMembers);
        ProductBacklog backlog = new ProductBacklog("backlog #1");
        UserStory story = new UserStory("Login ", backlog.getDefaultEpic());
        when(userStories.findById(5L)).thenReturn(Optional.of(story));
        when(tasks.save(any(Task.class))).thenAnswer(thisFunc ->
            thisFunc.getArgument(0)
        );
        Task result = service.createTask(5L, "build login form");
        assertEquals("build login form", result.getTitle());
        assertSame(story, result.getUserStory());
        verify(tasks).save(result);
    }

    @Test
    void throwWhenStoryIsMissing() {
        TaskService service = new TaskService(userStories, tasks, projectMembers);
        when(userStories.findById(2L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () ->
            service.createTask(2L, "new button")
        );
        verify(tasks, never()).save(any(Task.class));
    }
}
