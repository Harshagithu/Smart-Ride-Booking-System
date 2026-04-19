package com.smartridebookingsystem.model;

public class PrimeRide extends Ride {
	public PrimeRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}

	@Override
	public double calculateFare() {
		double  Fare = getBaseFare() + (getDistance() * 15);
		Fare+=50;
		return Fare;

	}
}
