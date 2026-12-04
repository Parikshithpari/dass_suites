package com.example.demo.enums;

public enum Guests 
{
	ONE_GUEST("1 Guest"),
	TWO_GUESTS("2 Guests"),
	THREE_GUESTS("3 Guests"),
	FOUR_GUESTS("4 Guests");
	
	private final String label;
	
	Guests(String label)
	{
		this.label = label;
	}
	
	public String getLabel()
	{
		return label;
	}
	
}
