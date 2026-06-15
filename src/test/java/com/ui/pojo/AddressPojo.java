package com.ui.pojo;

public class AddressPojo {

	private String company;
	private String addressLine1;
	private String addressLine2;
	private String city;
	private String postcode;
	private String homePhoneNo;;
	private String mobileNo;
	private String state;
	private String addressAlias;
	private String others;
	
	
	public AddressPojo(String company, String addressLine1, String addressLine2, String city, String postcode,
			String homePhoneNo, String mobileNo, String state, String addressAlias, String others) {
		super();
		this.company = company;
		this.addressLine1 = addressLine1;
		this.addressLine2 = addressLine2;
		this.city = city;
		this.postcode = postcode;
		this.homePhoneNo = homePhoneNo;
		this.mobileNo = mobileNo;
		this.state = state;
		this.addressAlias = addressAlias;
		this.others = others;
	}
	
	public String getCompany() {
		return company;
	}
	public String getAddressLine1() {
		return addressLine1;
	}
	public String getAddressLine2() {
		return addressLine2;
	}
	public String getCity() {
		return city;
	}
	public String getPostcode() {
		return postcode;
	}
	public String getHomePhoneNo() {
		return homePhoneNo;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public String getState() {
		return state;
	}
	public String getAddressAlias() {
		return addressAlias;
	}
	public String getOthers() {
		return others;
	}
	@Override
	public String toString() {
		return "AddressPojo [company=" + company + ", addressLine1=" + addressLine1 + ", addressLine2=" + addressLine2
				+ ", city=" + city + ", postcode=" + postcode + ", homePhoneNo=" + homePhoneNo + ", mobileNo="
				+ mobileNo + ", state=" + state + ", addressAlias=" + addressAlias + ", others=" + others + "]";
	}
	
	
}
