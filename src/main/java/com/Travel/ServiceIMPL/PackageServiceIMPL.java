package com.Travel.ServiceIMPL;

import java.util.List;

import com.Travel.Dao.PackageDAO;
import com.Travel.DaoIMPL.PackageDaoIMPL;
import com.Travel.Entity.Package;
import com.Travel.Service.PackageService;

public class PackageServiceIMPL implements PackageService
{
	PackageDAO packageDAO = new PackageDaoIMPL();

	@Override
	public Package createPackage(Package package1)
	{
		return packageDAO.createPackage(package1);
	}

	@Override
	public List<Package> getAllPackages()
	{
		return packageDAO.getAllPackages();
	}

	@Override
	public Package getPackage(int packageId) 
	{
		return packageDAO.getPackage(packageId);
	}

	@Override
	public Package updatePackage(int packageId, Package updatedPackage)
	{
		return packageDAO.updatePackage(packageId, updatedPackage);
	}

	@Override
	public String deletePackage(int packageId) 
	{
		return packageDAO.deletePackage(packageId);
	}

}
