package com.admin.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.device.bean.Device;
import com.admin.seller.bean.Seller;



public class DeviceList {

	
	static Logger log = Logger.getLogger(DeviceList.class.getName());
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = HibernateUtil.getSessionFactory();
	
	
	public List<String> getAllDevice()
	{
		ArrayList<String> DeviceID=new ArrayList<String>();
	
		
		try {
			session = factory.getCurrentSession();
			
     	if(session==null)
     	
			    session = factory.openSession();
			
			    	 tx = session.beginTransaction();
			        
			      	Query qry = session.createQuery("from Device p");
			        List l = qry.list();
			          Iterator it = l.iterator();
			      while (it.hasNext()) {
				 Object obc = (Object) it.next();
				Device devicebean=(Device) obc;
		             DeviceID.add(devicebean.getReg_id());
			      }
			      tx.commit();
     	}
     	catch(Exception e)
		{
			System.out.println(e);
			
		}
        finally
        {
        	factory.close();
        	
        }      return DeviceID;
		
		
	}
	public static void main(String ar[])
	{
		System.out.println(new DeviceList().getAllDevice().size());
	}
}
