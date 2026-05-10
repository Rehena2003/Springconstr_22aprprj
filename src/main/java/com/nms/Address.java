package com.nms;

public class Address {
	private int houseno;
	private String locality;
	private String city;
	public Address(int houseno, String locality, String city) {
		this.houseno = houseno;
		this.locality = locality;
		this.city = city;
	}
	public int getHouseno() {
		return houseno;
	}
	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}
	public String getLocality() {
		return locality;
	}
	public void setLocality(String locality) {
		this.locality = locality;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Address [houseno=" + houseno + ", locality=" + locality + ", city=" + city + "]";
	}

}