package com.kodnest.MappingProjectThreeOnetoManyHibernate;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Player {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int pid;
	@Column
	String pname;
	@Column
	String pemail;
	@Column
	int pphone;
	@Column
	float pheight;
	
	@OneToMany(mappedBy = "player", cascade = CascadeType.ALL)
	List<Game> games;
	public Player() {
		
	}
	public Player(int pid, String pname, String pemail, int pphone, float pheight, List<Game> games) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.pemail = pemail;
		this.pphone = pphone;
		this.pheight = pheight;
		this.games = games;
	}
	public Player(String pname, String pemail, int pphone, float pheight, List<Game> games) {
		super();
		this.pname = pname;
		this.pemail = pemail;
		this.pphone = pphone;
		this.pheight = pheight;
		this.games = games;
	}
	
	
	public Player(String pname, String pemail, int pphone, float pheight) {
		super();
		this.pname = pname;
		this.pemail = pemail;
		this.pphone = pphone;
		this.pheight = pheight;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPemail() {
		return pemail;
	}
	public void setPemail(String pemail) {
		this.pemail = pemail;
	}
	public int getPphone() {
		return pphone;
	}
	public void setPphone(int pphone) {
		this.pphone = pphone;
	}
	public float getPhehight() {
		return pheight;
	}
	public void setPhehight(float pheight) {
		this.pheight = pheight;
	}
	public List<Game> getGames() {
		return games;
	}
	public void setGames(List<Game> games) {
		this.games = games;
	}
	@Override
	public String toString() {
		return "Player [pid=" + pid + ", pname=" + pname + ", pemail=" + pemail + ", pphone=" + pphone + ", pheight="
				+ pheight + ", games=" + games + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(games, pemail, pheight, pid, pname, pphone);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Player other = (Player) obj;
		return Objects.equals(games, other.games) && Objects.equals(pemail, other.pemail)
				&& Float.floatToIntBits(pheight) == Float.floatToIntBits(other.pheight) && pid == other.pid
				&& Objects.equals(pname, other.pname) && pphone == other.pphone;
	}
	
	
}
