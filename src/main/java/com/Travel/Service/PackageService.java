package com.Travel.Service;

import java.util.List;

import com.Travel.Entity.Package;

public interface PackageService
{
	Package createPackage(Package package1);	
	List<Package> getAllPackages();
	Package getPackage(int packageId);
	Package updatePackage(int packageId, Package updatedPackage);
	String deletePackage(int packageId);
}
