package ru.demo.sessia25.repository;

import ru.demo.sessia25.model.Student;

public class StudentDao extends BaseDao<Student> {
    public StudentDao() { super(Student.class); }
}