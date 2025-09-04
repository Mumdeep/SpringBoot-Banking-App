package com.Regex.FirstSpringBootApp;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix ="mobile-service")
@Component
public class MobileService {

	
	private String customerName;
	private String mobileModel;
	private String issue;
	
	
	
	
	
	public String getCustomerName() {
		return customerName;
	}





	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}





	public String getMobileModel() {
		return mobileModel;
	}





	public void setMobileModel(String mobileModel) {
		this.mobileModel = mobileModel;
	}





	public String getIssue() {
		return issue;
	}





	public void setIssue(String issue) {
		this.issue = issue;
	}





	@Override
	public String toString() {
		return "MobileService [customerName=" + customerName + ", mobileModel=" + mobileModel + ", issue=" + issue
				+ "]";
	}
	
	
	
	
	
	
	
	
}
