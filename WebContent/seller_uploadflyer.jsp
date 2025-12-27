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
                    <h2>Upload Flyer</h2>     
                 </div>
             </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                        <div class="panel-heading">
                          
                   <form id="upload_form" action="uploadsellerflyerdetails"  method="post" enctype="multipart/form-data" onsubmit="return validateFile();">
                    
                   <div style="width: 48%; display: inline-block; vertical-align: top;">
                                
                               <s:set var="seller" value="#session['seller']" />
                                
                                <input type="hidden" id="sellerId" name="flyer.merchantId" value="<s:property value="#seller.id"/>" />
                                <input type="hidden" id="sellerName" name="flyer.merchantName" value="<s:property value="#seller.name"/>" />
                                <input type="hidden" name="flyer.merchantCompanyName" id="companyName" value="<s:property value="#seller.companyName"/>"/>
                                <input type="hidden" name="flyer.merchantLogo" id="merchantLogo" value="<s:property value="#seller.logoUrl"/>"/>
                                
                                <textarea name="flyer.merchantLocation" style="display:none;">
	                              <s:property value="#seller.address"/>,
	                              <s:property value="#seller.landmark"/>,
	                              <s:property value="#seller.city"/>,
	                              <s:property value="#seller.state"/>,
	                              <s:property value="#seller.country"/>.
	                            </textarea>
	                             
	                             <input type="hidden" name="flyer.merchantPostalCode" value="<s:property value="#seller.postalCode"/>">
	                             
							    <s:if test="#seller.type.equalsIgnoreCase('Premium')">
								  <input type="hidden" name="flyer.priority" value="2"/>
								</s:if>
								<s:elseif test="#seller.type.equalsIgnoreCase('Regular')">
								   <input type="hidden" name="flyer.priority" value="1"/>
								</s:elseif>
								<s:elseif test="#seller.type.equalsIgnoreCase('Trial')">
								   <input type="hidden" name="flyer.priority" value="0"/>
								</s:elseif>
								<s:else>
								  <input type="hidden" name="flyer.priority" value="0"/>
								</s:else>
							    
                        <table class="form">
                        
                        <tr>
                            <td>
                                <label>Category</label>
                            </td>
                            <td>
                              <div class="form-group">
                                 <select class="form-control" id="category" name="flyer.categoryName" required>
                                     <option value="" style="display: none;">Select Category</option>
                                     <option value="" >Select Category</option>
                                     <s:iterator value="categoryList">
                                     <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                     </s:iterator>
                                 </select>
                             </div>
							</td>
                        </tr>
                        <tr>
                            <td>
                                <label>Select File</label>
                            </td>
                            <td>
                                <div class="form-group">
                                    <input class="file" type="file" id="file" name="uploadFiles.file" required//>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>Flyer Name</label>
                            </td>
                            <td>
                             <div class="form-group">
                                  <input class="form-control" type="text" id="flyerName" name="flyer.flyerName" placeholder="Enter Alphabets Only" pattern="^[a-zA-Z_][ a-zA-Z_]*[a-zA-Z_]$" required/>
                             </div>
                             </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>Tag Names</label>
                            </td>
                            <td>
                             <div class="form-group">
                                 <input class="form-control" type="text" id="tagName" name="flyer.tagNames" placeholder="Enter Flyer TagNames" pattern="^[a-zA-Z_][ ,a-zA-Z0-9]*[a-zA-Z0-9_]$" />
                              </div>
                             </td>
                        </tr>
                        
                      </table>
                    </div>
                    <div style="width: 48%;display: inline-block; vertical-align: top; padding-left: 1%;">
                    <table class="form">
                        
                        <tr>
                            <td>
                                <label>Valid From</label>
                            </td>
                            <td>
                              <div class="form-group">
                                    <input class="form-control" type="text" id="start-date" name="flyer.validFrom" placeholder="MM/DD/YYYY" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                               </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>Valid To</label>
                            </td>
                            <td>
                            <div class="form-group">
                                <input class="form-control" type="text" id="end-date" name="flyer.validTo" placeholder="MM/DD/YYYY" pattern="^\d{2}\/\d{2}\/\d{4}$" required />
                            </div>
                            </td>
                        </tr>
                        
                        <tr>
                        <td></td>
                            <td>
                                <button type="submit" class="btn btn-primary">Upload</button>
                            </td>
                        </tr>
                        <tr>
                        <td></td>
                            <td>
                            <br><span id="file_error" class="fileError" style="color: Red; display: none"></span>
                            </td>
                        </tr>
                        
                      </table>
                    </div>
                    
                    </form>
                    
                        </div>
                        <div class="panel-body">
                            <div class="row">
                                <div class="col-md-12">
                                  
						         <div class="gallery">
								              <s:if test="%{getAllFlyerList()!=null}">
								              <s:iterator value="allFlyerList" var="value">
									          <div class="picture">
										            <div class="image" style="float: left;">
										                <a href="cropMerchantFlyer?merchantId=<s:property value='#value.merchantId'/>&flyerId=<s:property value='#value.flyerId'/>&categoryName=<s:property value='#value.categoryName'/>&url=<s:property value='#value.url'/>&path=<s:property value='#value.path'/>&validFrom=<s:property value='#value.validFrom'/>&validTo=<s:property value='#value.validTo'/>">
							                            <img style="margin-bottom: 10px;" src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" /><br>
							                            </a>
							                            <s:set var="fId" value="#value.flyerId" />
							                            <jsp:useBean id="fId" type="java.lang.Integer"></jsp:useBean>
							                            <a href="deleteMerchantFlyer?fi=<%=ChangeParam.encrypt(fId)%>" class="delete_flyer"><button>delete</button></a>
							                            <a href="getMerchantFlyerInfo?fi=<%=ChangeParam.encrypt(fId)%>"><button>update</button></a> 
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
		  //=================validate image width & height=====================
			
			var _URL = window.URL || window.webkitURL;

			$("#file").change(function(e) {
			    var file, img;
			    $("#file_error").html("");
	        	$(".file").css("border","#F0F0F0 1px solid");

			    if ((file = this.files[0])) {
			        img = new Image();
			        img.onload = function() {
			        	
			        	//alert(this.width + " " + this.height);
			        	if(this.width>6000){
			        	$(".fileError").css("display","block");
		        		$("#file_error").html("Image width should not be more than 6000px");
		        		$(".file").css("border-color","#FF0000");
			        	}else if(this.height<720){
				        	$(".fileError").css("display","block");
			        		$("#file_error").html("Image height should not be less than 720px");
			        		$(".file").css("border-color","#FF0000");
				        }
			        	
			            
			        };
			        img.onerror = function() {
			        	
			            //alert( "not a valid Image file: " + file.type);
			        	$(".fileError").css("display","block");
		        		$("#file_error").html("Not a valid Image file");
		        		$(".file").css("border-color","#FF0000");
			            
			        };
			       
			        img.src = _URL.createObjectURL(file);


			    }

			});
		   //===============================================================
			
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

<script>
function validateFile() {
        	
        	$("#file_error").html("");
        	$(".file").css("border-color","#F0F0F0");
        	
        	var fileName = $("#file").val();
            var extension = fileName.split('.').pop().toUpperCase();
            var file_size = $('#file')[0].files[0].size;

            if(file_size>10485760) {
        		$(".fileError").css("display","block");
        		$("#file_error").html("File size should be less than 10MB");
        		$(".file").css("border-color","#FF0000");
        		return false;
        	} 
        	else if (extension!="PNG" && extension!="JPG" && extension!="GIF" && extension!="JPEG"){
        		$(".fileError").css("display","block");
        		$("#file_error").html("Allowed Image Types are:- PNG,JPG,JPEG and GIF");
        		$(".file").css("border-color","#FF0000");
        		return false;
            }
        	else if((document.getElementById('start-date').value).localeCompare(document.getElementById('end-date').value)==0){
	        	$(".fileError").css("display","block");
        		$("#file_error").html(" (Valid From) and (Valid To) must have different dates");
        		$('#start-date').css("border-color","#FF0000");
        		$('#end-date').css("border-color","#FF0000");
		  	    return false;  
	    	}
        	
        	return true;
        }
</script>
 
</body>
</html>
