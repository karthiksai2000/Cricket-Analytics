package com.mahotsav.cricket.model;

import jakarta.persistence.*;

@Entity
public class QualifierPool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String poolName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPoolName() {
		return poolName;
	}

	public void setPoolName(String poolName) {
		this.poolName = poolName;
	}

	public Team getTeam() {
		return team;
	}

	public void setTeam(Team team) {
		this.team = team;
	}

	public QualifierPool(Long id, String poolName, Team team) {
		super();
		this.id = id;
		this.poolName = poolName;
		this.team = team;
	}
  public QualifierPool() {
	  
  }
    // Getters and Setters
}
