package com.api.constants;

public enum ServiceLocation {
	
	SERVICE_LOCATION_A(0),
	SERVICE_LOCATION_B(1);
	
	int code;
	ServiceLocation(int code) {
		this.code=code;
	}
	
	public int getCode() {
		return code;
	}
}
