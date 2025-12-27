package com.android.api.service;




import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.json.JSONObject;

import com.admin.device.bean.Device;
import com.admin.util.HibernateUtil;



public class DeviceDbOperations {
	static Logger log = Logger.getLogger(DeviceDbOperations.class.getName());
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	public void getDetail(StringBuffer d)
	{
		
		
		factory = HibernateUtil.getSessionFactory();
		Device device=new Device();
		session = factory.getCurrentSession();
		
	    if(session==null)
	    session = factory.openSession();

        try {
          
          tx = session.beginTransaction();
		
//			System.out.println("ddd : "+d);
		String data=d.toString();
		
		 

		System.out.println("www : "+data);
		JSONObject json=new JSONObject(data);
	

		String name=json.getString("username");
		String network=json.getString("network");
		String longitude=json.getString("longitude");
		String latitude=json.getString("latitude");
		String imei=json.getString("imei");
		String cell_ID=json.getString("cell_ID");
		String cell_lac=json.getString("cell_lac");
	    String postal_code=json.getString("postal_code");
		String registration_id=json.getString("registration_id");
		 String address=json.getString("address");
		 String contactNo=json.getString("phone_number");
		Query qry=session.createQuery("from Device p where imei_no='"+imei+"'");
	

	
		if(qry.list().size()==0)
		{
	
		device.setUsername(name);
		
		device.setNetwork(network);
		device.setLat(latitude);
		device.setLng(longitude);
		device.setImei_no(imei);
		device.setReg_id(registration_id);
		device.setCell_ID(cell_ID);
		device.setCell_lac(cell_lac);
		device.setPinCode(postal_code);
		device.setAddress(address);
		device.setContactNo(contactNo);
	    session.save(device);
		  tx.commit();
		  System.out.println(json);

		  log.info("[Registration Device] - device  Added successfully");
			
		
		}
		else
		{
			try
			{
				String hql = "UPDATE Device set username = ? ,network = ? ,cell_ID = ?,cell_lac = ?, lat = ?,lng=?, PinCode=?,address=?" + 
			
		            " WHERE imei_no ='"+imei+"'";
				
			  Query query = session.createQuery(hql);
			  query.setParameter(0, name);
			  query.setParameter(1,network);
			  query.setParameter(2,cell_ID);
			  query.setParameter(3,cell_lac);
			  query.setParameter(4,latitude);
			  query.setParameter(5,longitude);
			  query.setParameter(6,postal_code);
			  query.setParameter(7,address);
			  
			  int result = query.executeUpdate();
			  tx.commit();
				 
				 log.info("[updateItemInfo] Info:-  Device Info Updated Successfully");
				 
				 System.out.println("Device updated successfully");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			  log.error("[Registration Device] - unable to update  device "+e);
			
		}
	        finally
	        {
	        	factory.close();
	        	
	        }
		}
		 
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
			  log.error("[Registration Device] - unable to insert  device ");
			
			  
		}
		
		
	}

	
	public static void main(String ar[])
	{
		
		System.out.println("hello....");
	}
}
