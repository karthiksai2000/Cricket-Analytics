package com.mahotsav.cricket.model;


import jakarta.persistence.*;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    private String name;
    private String registrationNumber;
    private int year;
    private String branch;
    private String section;
    private String mobileNumber;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Team getTeam() {
		return team;
	}
	public void setTeam(Team team) {
		this.team = team;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRegistrationNumber() {
		return registrationNumber;
	}
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getSection() {
		return section;
	}
	public void setSection(String section) {
		this.section = section;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public Player(Long id, Team team, String name, String registrationNumber, int year, String branch, String section,
			String mobileNumber) {
		super();
		this.id = id;
		this.team = team;
		this.name = name;
		this.registrationNumber = registrationNumber;
		this.year = year;
		this.branch = branch;
		this.section = section;
		this.mobileNumber = mobileNumber;
	}
	public Player() {
	    // No-args constructor for Hibernate
	}

    // Getters and Setters
}
