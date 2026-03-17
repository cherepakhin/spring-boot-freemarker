package ru.perm.v.freemarker.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Team {

	private Long n =-1L;
	private String name = "";
	private List<Employee> members = new ArrayList<Employee>();

	public Team() {
		super();
	}

	public Team(Long n, String name, List<Employee> members) {
		this.n = n;
		this.name = name;
		this.members = members;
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

	public List<Employee> getMembers() {
		return members;
	}

	public void setMembers(List<Employee> members) {
		this.members = members;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Team)) return false;
		Team team = (Team) o;
		return Objects.equals(n, team.n) && Objects.equals(name, team.name) && Objects.equals(members, team.members);
	}

	@Override
	public int hashCode() {
		return Objects.hash(n, name, members);
	}

	@Override
	public String toString() {
		return "Team{" +
				"n=" + n +
				", name='" + name + '\'' +
				", members=" + members +
				'}';
	}
}
