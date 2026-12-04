package posPD;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Credit extends AuthorizedPayment {

	private String cardType;
	private String accNumber;
	private LocalDate expireDate;

	public Credit() {

	}

	/**
	 * 
	 * @param amount
	 * @param cardType
	 * @param accNumber
	 * @param expireDate
	 */
	public Credit(Sale mySale, String amount, String cardType, String accNumber, String expireDate) {
		setCardType(cardType);
		setAccNumber(accNumber);
		setExpireDate(expireDate);
		mySale.addPayment(this);
	}

//	CARD TYPE
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	
//	ACCOUNT NUMBER
	public String getAccNumber() {
		return accNumber;
	}
	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}
	
//	EXPIRE DATE
	public LocalDate getExpireDate() {
		return expireDate;
	}
	public void setExpireDate(LocalDate expireDate) {
		this.expireDate = expireDate;
	}
	public void setExpireDate(String expireDate) {
		this.expireDate = LocalDate.parse(expireDate, DateTimeFormatter.ofPattern("M/d/yyyy"));
	}

	public Boolean isAuthorized() {
		// TODO - implement Credit.isAuthorized
		throw new UnsupportedOperationException();
	}

	public String toString() {
		// TODO - implement Credit.toString
		throw new UnsupportedOperationException();
	}

}