package com.mahotsav.cricket.model;

import jakarta.persistence.*;

@Entity
public class PromotionResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    public PromotionResult(Long id, Team team, int position) {
		super();
		this.id = id;
		this.team = team;
		this.position = position;
	}

	private int position;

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

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}
  public PromotionResult() {
	  
  }
    // Getters and Setters
}
