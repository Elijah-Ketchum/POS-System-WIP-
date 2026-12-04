package posPD;

import java.util.*;

public class Cashier {

	private ArrayList<Session> sessions;
	
	private Person person;
	private String number;
	private String password;
	
	public Cashier() {
		sessions = new ArrayList<Session>();
	}
	/**
	 * 
	 * @param number
	 * @param person
	 * @param password
	 */
	public Cashier(Person person, String number, String password) {
		this();
		setPerson(person);
		setNumber(number);
		person.setCashier(this);
		setPassword(password);
	}
	
//	Person
	public Person getPerson() {
		return this.person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	
//	NUMBER
	public String getNumber() {
		return this.number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	
//	PASSWORD
	public String getPassword() {
		return this.password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
//	SESSIONS
	/**
	 * 
	 * @param session
	 */
	public void addSession(Session session) {
		
		getSessions().add(session);
	}
	/**
	 * 
	 * @param session
	 */
	public void removeSession(Session session) {
		if (session != null) {
			getSessions().remove(session);
		}
	}
	public ArrayList<Session> getSessions() {
		return this.sessions;
	}
	
	/**
	 * 
	 * @param password
	 */
	public Boolean isAuthorized(String password) {
		if (this.password == password) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public String testString() {
		return getNumber() + " " + getPerson().toString();
	}
	
	public String toString() {
		return getNumber() + " - " + getPerson();
	}

}