package com.To_do_list.To_DO_List.Service;

import com.To_do_list.To_DO_List.Model_classes.Task;
import com.To_do_list.To_DO_List.Repo.Task_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class Task_Service  {

    @Autowired
    private Task_repository repo;

    public void addTaskService(Task task){
        repo.addTask(task);
    }

    public List<Task> getAllTasks(){
        return repo.getAllTask();
    }

    public void deleteTaskService(String  taskname){
        repo.deleteTask(taskname);
    }
}
