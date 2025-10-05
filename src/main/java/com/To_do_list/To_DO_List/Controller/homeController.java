package com.To_do_list.To_DO_List.Controller;

import com.To_do_list.To_DO_List.Model_classes.Task;
import com.To_do_list.To_DO_List.Service.Task_Service;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class homeController {

//    @Autowired
//    private List<Task> tasks = new ArrayList<>();
    @Autowired
    private Task_Service service;

    @RequestMapping("/")
    public String home(Model model){
        model.addAttribute("tasks", service.getAllTasks());
        return "index.jsp";
    }

    @RequestMapping("add_task")
    public String add_task(Task task){
        service.addTaskService(task);
//        tasks.add(task);
//        System.out.println("task added: " + task.getName());
        return "redirect:/";
    }

    @RequestMapping("delete_task")
    public String delete_task(@RequestParam("name") String taskname)
    {
        service.deleteTaskService(taskname);
        return "redirect:/";
    }
}
