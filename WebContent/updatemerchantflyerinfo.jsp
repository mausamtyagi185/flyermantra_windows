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
 
<!-- Include Date Range Picker -->
<script type="text/javascript" src="assets/js/daterangepicker.js"></script>
<link rel="stylesheet" type="text/css" href="assets/css/daterangepicker.css" />
<link href="assets/css/custom.css" rel="stylesheet" />
</head>
<body>

<%@include file="seller_menu.jsp" %>

<div id="page-wrapper" >
            <div id="page-inner">
                <div class="row">
                    <div class="col-md-12">
                    <h2>Update Flyer Info</h2>     
                 </div>
             </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                        <div class="panel-heading">
                     
                     
	                      <form action="updatemerchantflyerinfodetails"  method="post">
	                    
	                      <s:set name="flyerInfoList" value="flyerInfoList[flyerInfoList.size()-1]"/>
	                    
	                      <table class="form">
	                    
	                       <input type="hidden" name="flyer.flyerId" value="<s:property value="#flyerInfoList.flyerId"/>">
	                       <input type="hidden" name="flyer.merchantId" value="<s:property value="#flyerInfoList.merchantId"/>">
	                       
	                        <tr>
	                            <td>
	                            
	                             <label>Category</label>
	                             </td><td>
	                            <div class="form-group">
                                 <select class="form-control" id="category" name="flyer.categoryName" required>
                                    <option value="<s:property value="#flyerInfoList.categoryName"/>" style="display:none;"><s:property value="#flyerInfoList.categoryName"/></option>
	                                <s:iterator value="categoryList">
	                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
	                                </s:iterator>
                                 </select>
                                </div>
	                            
	                                
	                            </td>
	                            
	                        </tr>
	                        
	                        <tr>
	                            <td>
	                                <label>Flyer Name</label>
	                            </td>
	                            <td>
	                             <div class="form-group">
                                  <input class="form-control" type="text" id="flyerName" value="<s:property value="#flyerInfoList.flyerName"/>" placeholder="Enter Flyer Name" name="flyer.flyerName" pattern="^[a-zA-Z_][ a-zA-Z_]*[a-zA-Z_]$" required/>
                                 </div>
	                             </td>
	                        </tr>
	                        <tr>
	                            <td>
	                                <label>Tag Names</label>
	                            </td>
	                            <td>
	                             <div class="form-group">
                                  <input class="form-control" type="text" id="tagName" name="flyer.tagNames" value="<s:property value="#flyerInfoList.tagNames"/>" placeholder="Enter Flyer TagNames" pattern="^[a-zA-Z_][ ,a-zA-Z0-9]*[a-zA-Z0-9_]$"/>
                                 </div>
	                             </td>
	                        </tr>
	                        <tr>
	                            <td>
	                                <label>Valid From</label>
	                            </td>
	                            <td>
	                              <div class="form-group">
	                                <input class="form-control" name="flyer.validFrom" type="text" placeholder="MM/DD/YYYY" id="start-date" pattern="^\d{2}\/\d{2}\/\d{4}$" value="<s:property value="#flyerInfoList.validFrom"/>" required/>
	                              </div>
	                            </td>
	                        </tr>
	                        <tr>
	                            <td>
	                                <label>Valid To</label>
	                            </td>
	                            <td>
	                             <div class="form-group">
	                                <input class="form-control" name="flyer.validTo" type="text" placeholder="MM/DD/YYYY" id="end-date" pattern="^\d{2}\/\d{2}\/\d{4}$" value="<s:property value="#flyerInfoList.validTo"/>" required/>
	                             </div>
	                            </td>
	                        </tr>
	                        
	                        <tr>
	                        <td></td>
	                            <td>
	                                <button class="btn btn-primary">Update</button>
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
<script type="text/javascript">

	    $(function() {
	    	
            $('#start-date').daterangepicker({
		        singleDatePicker: true,
		        showDropdowns: true
		    }); 
            
		    $('#end-date').daterangepicker({
		        singleDatePicker: true,
		        showDropdowns: true
		    });
		    
		});
  
 </script> 
 
</body>
</html>
