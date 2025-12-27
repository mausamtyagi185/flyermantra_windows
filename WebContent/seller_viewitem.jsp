<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ page import="com.admin.util.ChangeParam"%>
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

 <style type="text/css">
    .style{
     width: 95px;
     height:22px; 
   }
.style1{
    width: 118px;
    height:22px;
   }
.style3{
    height:25px;
    width:140px;
   }
</style>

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

<script type="text/javascript">
       
$(document).ready(function () {
	
	$('#start-date').val('');
	$('#end-date').val('');
	
	$("#getMerchantItemDetails").submit(function(){
		   
	   $("#error").empty();
	   
	   var formInput=$(this).serialize();//alert(formInput);
	   
	   $.getJSON('getMerchantItemDetails', formInput,function(data) {
		   $('#gallery').empty();
		   if(data.itemList.length!=0){
		   $.each(data.itemList,function(index, value){
			    $("#gallery").append('<div class="picture"><div class="image" style="float: left;"><img style="margin-bottom: 10px;" src="'+value.url+'" width="110px" height="100px" alt="image" /><br><a id="d'+value.itemId+'" href="deleteMerchantItem?itemId='+value.itemId+'" class="delete_item"><button>delete</button></a>&nbsp;<a id="u'+value.itemId+'" href="getMerchantItemInfo?itemId='+value.itemId+'"><button>update</button></a></div><div class="footer" style="float: left;">Name:'+value.itemName+'<br>Brand:'+value.brand+'<br>Price:'+value.price+'<br>Discount:'+value.discount+'<br>Category:'+value.categoryName+'<br>EXP: '+value.validTo+'</div></div>');
			    
	    	   $.each(data.itemIdMap,function(key, value){
				  $("#d"+key).attr("href", "deleteMerchantItem?i="+value);
				  $("#u"+key).attr("href", "getMerchantItemInfo?i="+value);
			   });
		   });
       
		   }else{
			   $("#error").append('<center><font color="red">No Record Found</font></center>');
			   //alert("No Record Found");
			   
		   }
		   
	   });

	   return false;

	 });
	
	 
	
	 
	 
	 $(document).delegate('.delete_item', 'click', function(event) {
		 
		 event.preventDefault();  
		 
		 var href=$(this).attr('href');
		 
      if (confirm("Are you sure you want to delete?")) {
            window.open(href, '_self');
      }
      return false;
     });		   
	   
 });
       
</script>
    
<sx:head />
</head>
<body>

<%@include file="seller_menu.jsp" %>

<div id="page-wrapper" >
            <div id="page-inner">
                <div class="row">
                    <div class="col-md-12">
                    <h2>View Item</h2>     
                 </div>
             </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                    <div class="panel-heading">
                   <s:if test="%{getAllFlyerList().size()!=0 && getAllItemList().size()!=0}">       
                   <form id="getMerchantItemDetails">
                    <table class="form">

                        <tr>
                            <td>
                                
                                <label>Flyer Id</label>&nbsp;&nbsp;
                                <input type="hidden" id="sellerId" name="itemSearch.merchantId" value="<s:property value="#session['seller'].id"/>" />
                                <sx:autocompleter id="flyerId"  cssClass="style" name="itemSearch.flyerId" list="allFlyerList" listValue="flyerId" showDownArrow="false"/>
                                </td><td>
                                &nbsp;&nbsp;&nbsp;&nbsp;
                                <label>Flyer Name</label>
                                &nbsp;&nbsp;
                                <sx:autocompleter id="flyerName" cssClass="style1" name="itemSearch.flyerName" list="allFlyerList" listValue="flyerName" showDownArrow="false"/>
                                </td><td>
                                &nbsp;&nbsp;&nbsp;&nbsp;
                                <label>Item Type</label>
                                &nbsp;&nbsp;
                                <select style="width:190px;" class="style3" id="itemType" name="itemSearch.type">
	                            <option value="" selected>All</option>
	                            <option value="Active">Active</option>
	                            <option value="Expired">Expired</option>
	                            </select>
	                            </td>
                                </tr>
                               </table>
                               
                             <table class="form" style="margin-top:5px;">   
                              <tr>
                                <td>
	                            <label>Category</label>
                                &nbsp;&nbsp;
                                <select class="style3" id="category" name="itemSearch.categoryName">
                                <option value="all" selected>All</option>
                                <s:iterator value="categoryList">
                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                </s:iterator>
                                </select>
                                </td>
                                <td>
                                &nbsp;&nbsp;&nbsp;&nbsp;
                                <label>Item Name</label>
                                &nbsp;&nbsp;
                                <sx:autocompleter id="itemName" cssClass="style1" name="itemSearch.itemName" list="allItemList" listValue="itemName" showDownArrow="false"/>
                                &nbsp;&nbsp;&nbsp;&nbsp;
                                <label>Brand Name</label>
                                &nbsp;&nbsp;
                                <sx:autocompleter id="brand" cssClass="style1" name="itemSearch.brand" list="allItemList" listValue="brand" showDownArrow="false"/>
                                
                                </td>
                            </tr>
                            </table>
                            <table class="form" style="margin-top:7px;">   
                             <tr>
                                <td>
                                 <label>[ Price ]</label>&nbsp;&nbsp;From&nbsp;
                                 <input type="number" class="style" id="priceFrom" name="itemSearch.priceFrom" placeholder="Rs."/>&nbsp;To&nbsp;
                                 <input type="number" class="style" id="priceTo" name="itemSearch.priceTo" placeholder="Rs."/>
                                 &nbsp;&nbsp;&nbsp;&nbsp;
                                 <label>[ Discount ]</label>&nbsp;&nbsp;From&nbsp;
                                 <input type="number" class="style" id="discountFrom" name="itemSearch.discountFrom" placeholder="Rs."/>&nbsp;To&nbsp;
                                 <input type="number" class="style" id="discountTo" name="itemSearch.discountTo" placeholder="Rs."/>
                                 </td></tr>
                                 </table>
                                 
                                 <table class="form" style="margin-top:5px;">   
                                 <tr><td>
                                 <label>[ Expiry Date ]&nbsp;&nbsp;&nbsp;&nbsp;Between : </label>
                                 <input class="style3" type="text" style="width:130px;" name="itemSearch.validFrom" placeholder="MM/DD/YYYY" id="start-date" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                 &nbsp;
                                 <label>&nbsp;and &nbsp; </label>
                                 <input class="style3" type="text" style="width:130px;" name="itemSearch.validTo" placeholder="MM/DD/YYYY" id="end-date" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                
                                 &nbsp;&nbsp;
                                 <button style="padding: 3px 8px;" type="submit" class="btn btn-primary">View</button>&nbsp;
                                 <button style="padding: 3px 8px;" type="reset" class="btn btn-primary">Reset</button>
                            </td>
                        </tr>
                    </table>
                    </form>
                    </s:if>
                    <s:else>
                     <center><span style="color:red;margin-top:20px;">No Record Available!!!</span></center>
                    </s:else>
                        </div>
                        <div class="panel-body">
                            <div class="row">
                                <div class="col-md-12">
                                  
                                 <div id="error"></div>
                                  
						         <div class="gallery" id="gallery">
								        
								              <s:if test="%{getItemDetailList()!=null}">
								              <s:iterator value="itemDetailList" var="value">
									          <div class="picture">
										            <div class="image" style="float: left;">
										                 <img style="margin-bottom: 10px;" src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" /><br>
							                             <s:set var="id" value="#value.itemId" />
							                             <jsp:useBean id="id" type="java.lang.Integer"></jsp:useBean>
							                             <a class="delete_item" href="deleteMerchantItem?i=<%=ChangeParam.encrypt(id)%>"><button>delete</button></a>
							                             <a href="getMerchantItemInfo?i=<%=ChangeParam.encrypt(id)%>"><button>update</button></a> 
						                            </div>
										            <div class="footer" style="float: left;">
											             Name: <s:property value='#value.itemName'/><br>
							                             Brand: <s:property value='#value.brand'/><br>
							                             Price: <s:property value='#value.price'/><br>
							                             Discount: <s:property value='#value.discount'/><br>
							                             Category: <s:property value='#value.categoryName'/><br>
							                             EXP: <s:property value='#value.validTo'/>
						                            </div>
									          </div>
									          </s:iterator> 
									          </s:if>
									                             
						          </div>
                               
                            </div>
                        </div>
                    </div>
                     <!-- End Form Elements -->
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
 $("#flyerId").removeAttr("initialValue");
 $("#flyerName").removeAttr("initialValue");
 $("#itemName").removeAttr("initialValue");
 $("#brand").removeAttr("initialValue");
    </script>
</body>
</html>
