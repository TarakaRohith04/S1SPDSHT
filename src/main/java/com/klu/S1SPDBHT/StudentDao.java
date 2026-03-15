package com.klu.S1SPDBHT;

public interface StudentDao {
	void insert(Student s);
	void retrieve(int id);
	void update(Student s);
	void delete(int id);
}
