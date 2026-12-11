package com.api.constants;

public enum Platform {
	
	FD(2),ENG(1),QC(3),SUP(4);
	int code;
	Platform(int code){
		this.code= code;
	}
	public int getCode() {
		return code;
	}

}
