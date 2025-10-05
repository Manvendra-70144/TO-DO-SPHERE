package com.To_do_list.To_DO_List.Repo;

import com.To_do_list.To_DO_List.Model_classes.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class Task_repository {

//    List<Task> tasks = new ArrayList<>();
//
//    public List<Task> getAllTask(){
//        return tasks;
//
//    }
//
//    public void addTask(Task task){
//        tasks.add(task);
//        System.out.println(tasks);
//    }

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // this method add Tasks into the Tasks table in the Database
    public void addTask(Task task){

        String query = "INSERT INTO TASKS(Tasks) VALUES(?)";
        jdbc.update(query, task.getName() );
        System.out.println( "Congrats Task Addedddd :)" );
    }

    // this methods fetch fata & show all the task from the Database on the main page in list form
    public List<Task> getAllTask() {

        List<Task> all_tasks= new ArrayList<>();
        String query = "SELECT TASKS FROM TASKS";
        RowMapper<Task> mapper= (ResultSet rs, int rowNum) -> {
                Task t = new Task();
                t.setName(rs.getString(1));
                return t;
        };
        return  jdbc.query(query, mapper);
    }

    // this method delete task from the tasks table from the database
    public void deleteTask(String taskname){
        String query = "DELETE FROM TASKS WHERE TASKS = ?";
        jdbc.update(query, taskname);
    }
}
