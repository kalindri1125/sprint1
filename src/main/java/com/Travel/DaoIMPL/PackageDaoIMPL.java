package com.Travel.DaoIMPL;

import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.Travel.Dao.PackageDAO;
import com.Travel.Entity.Package;
import com.Travel.Util.HibernateUtil;

public class PackageDaoIMPL implements PackageDAO
{
	Scanner sc = new Scanner(System.in);

	@Override
	public Package createPackage(Package package1) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			session.beginTransaction();
			session.save(package1);
			session.getTransaction().commit();

			return package1;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch (Exception e)
		{
			System.out.println(e);		
		}

		return null;
	}

	@Override
	public List<Package> getAllPackages()
	{
		try(Session session = HibernateUtil.getSession())
		{
			// Execute HQL query to retrieve all Package data
			Query<Package> query = session.createQuery("FROM Package");
			List<Package> packageList = query.list();

			return packageList;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch (Exception e)
		{
			System.out.println(e);
		}

		return null;
	}

	@Override
	public Package getPackage(int packageId)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Package package1 = session.get(Package.class, packageId);
			return package1;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}


		return null;
	}

	@Override
	public Package updatePackage(int packageId, Package updatedPackage) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			Package package1 = session.get(Package.class, packageId);

			session.beginTransaction();

			package1.setPackageId(packageId);
			package1.setTitle(updatedPackage.getTitle());
			package1.setDestination(updatedPackage.getDestination());
			package1.setSchedule(updatedPackage.getSchedule());
			package1.setStartDate(updatedPackage.getStartDate());
			package1.setEndDate(updatedPackage.getEndDate());
			package1.setPrice(updatedPackage.getPrice());
			package1.setHotels(updatedPackage.getHotels());
			package1.setBookings(updatedPackage.getBookings());

			session.saveOrUpdate(package1);
			session.getTransaction().commit();

			return package1;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}


		return null;
	}

	@Override
	public String deletePackage(int packageId)
	{
		String message = null;

		try(Session session = HibernateUtil.getSession())
		{
			Package package1 = session.get(Package.class, packageId);

			session.beginTransaction();

			System.out.println("Are you sure you want to delete?");
			String status = sc.next();

			if(status.equalsIgnoreCase("yes"))
			{
				session.delete(package1);   // data will be deleted from DB
				session.getTransaction().commit();
				session.evict(package1);    // data removed from session cache
				message = "Package deleted successfully!";
			}
			else
			{
				message = "User wants to retain this object!!";
			}
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch (Exception e) 
		{
			System.out.println(e);
		}

		return message;

	}

}
