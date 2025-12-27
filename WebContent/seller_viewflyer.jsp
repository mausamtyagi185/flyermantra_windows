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
     width: 45px;
     height:22px; 
   }
.style1{
    width: 70px;
    height:22px;
   }
.style3{
    height:25px;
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
    
	$("#getSellerFlyerDetails").submit(function(){
		   
		   $("#error").empty();
		   var formInput=$(this).serialize();//alert(formInput);
		   
		   $.getJSON('getSellerFlyerDetails', formInput,function(data) {
			   $('#gallery').empty();
			   if(data.flyerList.length!=0){
			   $.each(data.flyerList,function(index, value){
				   $("#gallery").append('<div class="picture"><div class="image" style="float: left;"><a href="cropMerchantImage?merchantId='+value.merchantId+'&flyerId='+value.flyerId+'&categoryName='+value.categoryName+'&url='+value.url+'&path='+value.path+'&validFrom='+value.validFrom+'&validTo='+value.validTo+'" class="popup"><img style="margin-bottom: 10px;" src="'+value.url+'" width="110px" height="100px" alt="image" /></a><br><a id="d'+value.flyerId+'" href="deleteMerchantFlyerDetails?flyerId='+value.flyerId+'" class="delete_flyer"><button>delete</button></a>&nbsp;<a id="u'+value.flyerId+'" href="getMerchantFlyerInfoDetails?flyerId='+value.flyerId+'"><button>update</button></a></div><div class="footer" style="float: left;">Flyer Id:'+value.flyerId+'<br>FName:'+value.flyerName+'<br>Category:'+value.categoryName+'<br>EXP: '+value.validTo+'</div></div>');
				      
			   });
			   
			   $.each(data.flyerIdMap,function(key, value){
				  $("#u"+key).attr("href", "getMerchantFlyerInfoDetails?fi="+value);
				  $("#d"+key).attr("href", "deleteMerchantFlyerDetails?fi="+value);
			   });
	       
			   }else{
				   $("#error").append('<center><font color="red">No Record Found</font></center>');
				   //alert("No Record Found");
				   
			   }
			   
		   });

		   return false;

		 });
	
	
	    $(document).delegate('.delete_flyer', 'click', function(event) {
			 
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
                    <h2>View Flyer</h2>     
                 </div>
             </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                    <div class="panel-heading">
                   <s:if test="%{getAllFlyerList().size()!=0}">       
                   <form id="getSellerFlyerDetails">
                    <table class="form" style="margin-bottom:5px;">

                        <tr>
                            <td>
                                <label>Flyer Id&nbsp;</label>
                                <input type="hidden" id="sellerId" name="flyerSearch.merchantId" value="<s:property value="#session['seller'].id"/>" />
                                <sx:autocompleter id="flyerId"  cssClass="style" name="flyerSearch.flyerId" list="allFlyerList" listValue="flyerId" showDownArrow="false"/>
                                </td><td>
                                <label>&nbsp;&nbsp;Flyer Name&nbsp;</label>
                                
                                <sx:autocompleter id="flyerName" cssClass="style1" name="flyerSearch.flyerName" list="allFlyerList" listValue="flyerName" showDownArrow="false"/>
                                </td><td>
                                 <label>&nbsp;&nbsp;Flyer Type&nbsp;</label>
                                
	                            <select class="style3" name="flyerSearch.type" id="flyerType" style="width:110px;">
	                            <option value="" selected>All</option>
	                            <option value="Active">Active</option>
	                            <option value="Expired">Expired</option>
	                            </select>
                                
                                <label>&nbsp;&nbsp;Category&nbsp;</label>
                                 
                                <select class="style3" id="category" name="flyerSearch.categoryName" style="width:140px;">
                                <option value="all" selected>All</option>
                                <s:iterator value="categoryList">
                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                </s:iterator>
                                </select>
                                
                               </td>
                               
                             </tr>
                             
                         </table>
                                 
                                 <label>[ Expiry Date ]&nbsp;&nbsp;Between : </label>
                                 <input class="style3" name="flyerSearch.validFrom" type="text" placeholder="MM/DD/YYYY" id="start-date" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                 
                                 <label>and &nbsp;</label>
                                 <input class="style3" name="flyerSearch.validTo" type="text" placeholder="MM/DD/YYYY" id="end-date" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                
                                 <button style="padding: 3px 8px;" type="submit" class="btn btn-primary">View</button>&nbsp;
                                 <button style="padding: 3px 8px;" type="reset" class="btn btn-primary">Reset</button>
                               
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
								              <s:if test="%{getFlyerDetailList()!=null}">
								              <s:iterator value="FlyerDetailList" var="value">
									          <div class="picture">
										            <div class="image" style="float: left;">
										                <a href="cropMerchantImage?merchantId=<s:property value='#value.merchantId'/>&flyerId=<s:property value='#value.flyerId'/>&categoryName=<s:property value='#value.categoryName'/>&url=<s:property value='#value.url'/>&path=<s:property value='#value.path'/>&validFrom=<s:property value='#value.validFrom'/>&validTo=<s:property value='#value.validTo'/>">
							                            <img style="margin-bottom: 10px;" src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" /><br>
							                            </a>
							                            <s:set var="fId" value="#value.flyerId" />
							                            <jsp:useBean id="fId" type="java.lang.Integer"></jsp:useBean>
							                            <a href="deleteMerchantFlyerDetails?fi=<%=ChangeParam.encrypt(fId)%>" class="delete_flyer"><button>delete</button></a>
							                            <a href="getMerchantFlyerInfoDetails?fi=<%=ChangeParam.encrypt(fId)%>"><button>update</button></a> 
						                            </div>
										            <div class="footer" style="float: left;">
											             Flyer Id: <s:property value='#value.flyerId'/><br>
							                             Name: <s:property value='#value.flyerName'/><br>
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
 </script>
</body>
</html>
