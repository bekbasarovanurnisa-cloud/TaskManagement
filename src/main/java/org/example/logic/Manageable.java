package org.example.logic;

public interface Manageable <T>{
    void addTask(T item);
    void deleteTask(int id);

}
