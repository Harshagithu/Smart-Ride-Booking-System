package com.smartridebookingsystem.model;

public class PoolRide extends Ride {
	public PoolRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}

	@Override
	public double calculateFare() {
		double Fare = getBaseFare() + (getDistance() * 8);
		Fare*=0.2;
		return Fare;

	}
}
