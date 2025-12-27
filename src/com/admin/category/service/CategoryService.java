package com.admin.category.service;


import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import com.admin.category.bean.Category;
import com.admin.util.HibernateUtil;

public class CategoryService {

		static Logger log = Logger.getLogger(CategoryService.class.getName());
		Session session=null;
		Transaction tx = null;
		SessionFactory factory=null;
		
		public boolean addNewCategory(Category category){
			
			    factory = HibernateUtil.getSessionFactory();
				session = factory.getCurrentSession();
			    if(session==null)
			    session = factory.openSession();
				
		        try {
		          
		          tx = session.beginTransaction();
		              
		              Criteria cr = session.createCriteria(Category.class);
		              cr.add(Restrictions.eq("name", category.getName()));
		              int duplicateCategory=cr.list().size();
		               //check duplicate category
		              if(duplicateCategory==0){
					    Category newCategory = new Category();
					    newCategory.setName(category.getName());
					    
					    //Save the Category in database
				        session.save(newCategory);
		              }
				     tx.commit();
		  		     log.info("[addNewCategory] - New Category Added");
			      }catch(Exception e){
			    	if (tx!=null) tx.rollback();
			    	log.error("[addNewCategory] Exception:-  Unable to add Category",e);
			    	//e.printStackTrace();  
		  		  }
	       
		        finally
		        {
		        	factory.close();
		        	
		        }
			return true;
		}
		
		public boolean deleteOldCategory(int id){

			factory = HibernateUtil.getSessionFactory();
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	          tx = session.beginTransaction();
	          
	          Category category=(Category)session.get(Category.class,id);
	          
	          session.delete(category);
	          
	          tx.commit();
	  		  log.info("[deleteOldCategory] - Category Deleted");
		      }catch(Exception e){
		        if (tx!=null) tx.rollback();
		       log.error("[deleteOldCategory] Exception:-  Unable to Delete Category",e);
	  		// e.printStackTrace();  
	  		  }
	        finally
	        {
	        	factory.close();
	        }
	        
			return true;
		}
		
		@SuppressWarnings("unchecked")
		public  List<Category> getCategoryList(List<Category> categoryList,Category category){
			
			factory = HibernateUtil.getSessionFactory();
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	          tx = session.beginTransaction();
	          
	          categoryList = session.createCriteria(Category.class).list();
	          tx.commit();
	          
	       }catch(Exception e){
					  log.error("[getCategoryList] Exception:-  Unable to Create Category List",e);
			  			//e.printStackTrace();
			  	 }
	        finally
	        {
	        	factory.close();
	        }
				return categoryList;
			}
		
}
