package com.smartridebookingsystem.main;
import com.smartridebookingsystem.model.*;
import com.smartridebookingsystem.service.RideService;
public class MainApp {
	
  public static void main(String args[]){
	  
	  Ride r[]=new Ride[3];
	  r[0]=new MiniRide(1,50.0,10.0);
	  r[1]=new PrimeRide(2,75.0,10.0);
	  r[2]=new PoolRide(3,40.0,10.0);
	  System.out.println();
	  for(Ride r1:r)
	  {
	  System.out.println("Ride ID: "+r1.getRideId()+" | Fare: "+r1.calculateFare());
	  }
	  System.out.println();
	  RideService rs=new RideService();
	  System.out.println("Total Revenue: "+rs.calculateTotalRevenue(r));
	  System.out.println();
	  System.out.println("Highest Fair Raid: ");
	  System.out.println("Ride ID: "+rs.findHighestFareRide(r).getRideId()+" | Fare: "+rs.findHighestFareRide(r).calculateFare());
  }
  
}
