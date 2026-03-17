package ru.perm.v.freemarker.entity;

import java.util.Objects;

public class Employee {
	private Long n = -1L;
	private String name = "";
	private String location = "";

	public Employee(Long n, String name, String location) {
		this.n = n;
		this.name = name;
		this.location = location;
	}

	public Long getN() {
		return n;
	}

	public void setN(Long n) {
		this.n = n;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Employee)) return false;
		Employee employee = (Employee) o;
		return Objects.equals(n, employee.n) && Objects.equals(name, employee.name) && Objects.equals(location, employee.location);
	}

	@Override
	public int hashCode() {
		return Objects.hash(n, name, location);
	}

	@Override
	public String toString() {
		return "Employee{" +
				"n=" + n +
				", name='" + name + '\'' +
				", location='" + location + '\'' +
				'}';
	}
}
