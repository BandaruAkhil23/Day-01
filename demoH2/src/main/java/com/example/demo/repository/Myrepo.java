package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.employee;

public interface Myrepo extends JpaRepository<employee, Integer> {

}
