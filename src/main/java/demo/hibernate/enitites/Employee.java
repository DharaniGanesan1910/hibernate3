package demo.hibernate.enitites;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
  @Id
  private int id;
  private String name;
  private Date DOJ;
  public Employee() {
	super();
  }
  public Employee(int id, String name, Date dOJ) {
	super();
	this.id = id;
	this.name = name;
	DOJ = dOJ;
  }
  public int getId() {
	return id;
  }
  public void setId(int id) {
	this.id = id;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public Date getDOJ() {
	return DOJ;
  }
  public void setDOJ(Date dOJ) {
	DOJ = dOJ;
  }
  @Override
  public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", DOJ=" + DOJ + "]";
  }
}
