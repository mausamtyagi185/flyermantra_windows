<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ page import="com.admin.util.ChangeParam"%>
<%@ page import="com.admin.seller.bean.Seller"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>FlyerMantra</title>
	<!-- BOOTSTRAP STYLES-->

    <link rel="stylesheet" type="text/css" href="assets/css/bootstrap.css" />
    <link rel="stylesheet" type="text/css" href="assets/css/gallary.css" />
    <!-- FONTAWESOME STYLES-->
    <link href="assets/css/font-awesome.css" rel="stylesheet" />
    <!-- CUSTOM STYLES-->

    <!-- GOOGLE FONTS-->
   
    <!-- JQUERY SCRIPTS -->
    <script type="text/javascript" src="assets/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/validation/jquery.form-validator.min.js" type="text/javascript"></script>
    <!-- CUSTOM SCRIPTS -->
    <script src="assets/js/custom.js"></script>
    <script type="text/javascript" src="assets/js/moment.min.js"></script>
 
<link href="assets/css/custom.css" rel="stylesheet" />
</head>
<body>

<%@include file="seller_menu.jsp" %>

<div id="page-wrapper" >
            <div id="page-inner">
                <div class="row">
                    <div class="col-md-12">
                    <h2>Update Item Info</h2>     
                 </div>
             </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                        <div class="panel-heading">
                     
                     
	                      <form action="updatemerchantitemdetails"  method="post">
                    
                           <s:set name="itemInfoList" value="itemInfoList[itemInfoList.size()-1]"/>
                    
		                      <table class="form">
		                    
		                       <input type="hidden" name="item.itemId" value="<s:property value="#itemInfoList.itemId"/>">
		                       
		                        <tr>
		                            <td>
		                                <label>Item Name</label>
		                            </td>
		                            <td>
		                              <div class="form-group">
	                                  <input class="form-control" type="text" id="itemName" value="<s:property value="#itemInfoList.itemName"/>" placeholder="Enter Item Name" name="item.itemName" pattern="^[a-zA-Z_][ a-zA-Z_]*[a-zA-Z_]$" required/>
	                                 </div>
		                             </td>
		                        </tr>
		                        
		                        <tr>
		                           <td>
		                               <label>Tag Names</label>
		                            </td>
		                            <td>
		                               <div class="form-group">
		                                 <input class="form-control" type="text" id="tagName" name="item.tagNames" value="<s:property value="#itemInfoList.tagNames"/>" placeholder="Enter Tag Names" pattern="^[a-zA-Z_][ ,a-zA-Z0-9]*[a-zA-Z0-9_]$"/>
		                               </div>
		                           </td> 
		                        </tr>
		                        
		                        <tr>
		                            <td>
		                                <label>Brand Name</label>
		                            </td>
		                            <td>
		                               <div class="form-group">
		                                 <input class="form-control" type="text" id="brand" name="item.brand" value="<s:property value="#itemInfoList.brand"/>" placeholder="Enter Brand Name" required/>
		                               </div>
		                             </td>
		                        </tr>
		                        
		                        
		                        <tr>
		                            <td>
		                                <label>Item Price</label>
		                            </td>
		                            <td>
		                              <div class="form-group">
		                                 <input class="form-control" type="number" id="price" name="item.price" value="<s:property value="#itemInfoList.price"/>" placeholder="Enter Item Price" required/>
		                               </div>
		                             </td>
		                        </tr>
		                        
		                        
		                        <tr>
		                            <td>
		                                <label>Discount</label>
		                            </td>
		                            <td>
		                              <div class="form-group">
		                                 <input class="form-control" type="number" id="discount" name="item.discount" value="<s:property value="#itemInfoList.discount"/>" placeholder="Enter Discount" required/>
		                               </div>
		                             </td>
		                        </tr>
		                        
		                        
		                        <tr>
		                        <td></td>
		                            <td>
		                               <br> <button class="btn btn-primary">Update</button>
		                            </td>
		                        </tr>
		                        
		
		                    </table>
		                    </form>
                    
                      </div>
                    
                 </div>
            </div>
          <!-- /. ROW  -->
          <div class="row">
              <div class="col-md-12">
                  <center><p>
            All rights reserved @ 2016 FlyerMantra Inc.
        </p></center>
              </div>
          </div>
          <!-- /. ROW  -->
     </div>
       <!-- /. PAGE INNER  -->
  </div>
            
  <!-- /. PAGE WRAPPER  -->
</div>
<!-- /. WRAPPER  -->
<!-- SCRIPTS -AT THE BOTOM TO REDUCE THE LOAD TIME-->

<!-- BOOTSTRAP SCRIPTS -->
<script src="assets/js/bootstrap.min.js"></script>
<!-- METISMENU SCRIPTS -->
<script src="assets/js/jquery.metisMenu.js"></script>

</body>
</html>
