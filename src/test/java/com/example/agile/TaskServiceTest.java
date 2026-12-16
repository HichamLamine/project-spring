package com.example.agile;

import com.example.agile.repository.*;
import com.example.agile.entity.*;
public class TaskServiceTest {

    UserStoryRepository user_stories = mock(UserStoryRepository.class);
    UserStory story  = new UserStory("add button ", new ProductBacklog("backlog #1"))
    when(user_stories.findById(5L)).thenReturn(Optional.of(story));
}
