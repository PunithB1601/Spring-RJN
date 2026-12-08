package com.dcl.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Student;
import java.util.List;
import java.util.Optional;


@Repository
public interface StudentRepository extends CrudRepository<Student, Integer> {

	@Query("SELECT s FROM Student s WHERE s.studentName=:name")
	List<Student> getStudentsByName(String name);
	
	
}
