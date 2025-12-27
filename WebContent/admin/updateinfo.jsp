<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib uri="/struts-tags"  prefix="s"%>
    <%@ taglib prefix="sx" uri="/struts-dojo-tags" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta http-equiv="content-type" content="text/html; charset=utf-8" />
    <title>Dashboard | Seller Portal</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/reset.css" media="screen" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/text.css" media="screen" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/grid.css" media="screen" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/layout.css" media="screen" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/nav.css" media="screen" />
    <!--[if IE 6]><link rel="stylesheet" type="text/css" href="css/ie6.css" media="screen" /><![endif]-->
    <!--[if IE 7]><link rel="stylesheet" type="text/css" href="css/ie.css" media="screen" /><![endif]-->
    <link href="${pageContext.request.contextPath}/css/fancy-button/fancy-button.css" rel="stylesheet" type="text/css" />
    <!--Jquery UI CSS-->
    <link href="${pageContext.request.contextPath}/css/themes/base/jquery.ui.all.css" rel="stylesheet" type="text/css" />
    <!-- BEGIN: load jquery -->
    <script src="${pageContext.request.contextPath}/js/jquery-1.6.4.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/validation/jquery.form-validator.min.js" type="text/javascript"></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.core.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.widget.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.accordion.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.effects.core.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.effects.slide.min.js" type="text/javascript"></script>
    <!-- END: load jquery -->
    <!--jQuery Date Picker-->
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.widget.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.datepicker.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.progressbar.min.js" type="text/javascript"></script>
    <!-- jQuery dialog related-->
    <script src="${pageContext.request.contextPath}/js/jquery-ui/external/jquery.bgiframe-2.1.2.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.mouse.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.draggable.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.position.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.resizable.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.dialog.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.effects.core.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.effects.blind.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.effects.explode.min.js" type="text/javascript"></script>
    <!-- jQuery dialog end here-->
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.accordion.min.js" type="text/javascript"></script>
    <!--Fancy Button-->
    <script src="${pageContext.request.contextPath}/js/fancy-button/fancy-button.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/setup.js" type="text/javascript"></script>
    <!-- Load TinyMCE -->
    <script src="${pageContext.request.contextPath}/js/tiny-mce/jquery.tinymce.js" type="text/javascript"></script>
    
    <script type="text/javascript">
       $(document).ready(function () {
          setSidebarHeight();
          setDatePicker('date-picker'); 
		});
    </script>

<script type="text/javascript">
        var specialKeys = new Array();
        specialKeys.push(8); //Backspace
        function IsNumericContact(e) {
            var keyCode = e.which ? e.which : e.keyCode
            var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
            document.getElementById("contactNo").style.display = ret ? "none" : "inline";
            return ret;
        }
        
        function IsNumericPostalCode(e) {
            var keyCode = e.which ? e.which : e.keyCode
            var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
            document.getElementById("postalCode").style.display = ret ? "none" : "inline";
            return ret;
        }
        
function validateFile() {
        	
        	$("#file_error").html("");
        	$(".file").css("border-color","#F0F0F0");
        	
        	var fileName = $("#file").val();
            var extension = fileName.split('.').pop().toUpperCase();
            var file_size = $('#file')[0].files[0].size;
        	
            if(fileName.length > 0){
        	
        	if(file_size>10485760) {
        		$(".fileError").css("display","block");
        		$(".fileError").css("display","inline");
        		$("#file_error").html("File size should be less than 10MB");
        		$(".file").css("border-color","#FF0000");
        		return false;
        	} 
        	else if (extension!="PNG" && extension!="JPG" && extension!="GIF" && extension!="JPEG"){
        		$(".fileError").css("display","block");
        		$(".fileError").css("display","inline");
        		$("#file_error").html("Allowed Image Types are:- PNG,JPG,JPEG and GIF");
        		$(".file").css("border-color","#FF0000");
        		return false;
              }
        	
             }
        	return true;
        }
</script>
<sx:head />
</head>
<body>
    <div class="container_12">
       <%@include file="menu.jsp" %>
        <div class="grid_8">
            <div class="box round first">
                <h2>
                    Update Information</h2>
                <div class="block ">
                
                <form action="updateInfo" method="post" enctype="multipart/form-data" onsubmit="return validateFile();">
                    
                    <table class="form">
                        <tr>
                            <td>
                                <label>
                                    Seller Id</label>
                            </td>
                            <td>
                            
                                <input type="text" id="sellerId" name="seller.id" class="mini" value="<s:property value="sellerDetailList[0].id"/>"  readonly/>
                                
                            </td>
                        </tr>
                       <tr>
                            <td>
                                <label>
                                    Seller Name</label>
                            </td>
                            <td>
                                <input type="text" placeholder="Enter Alphabets Only" pattern="^[a-zA-Z_][ a-zA-Z_]*[a-zA-Z_]$" id="name" name="seller.name" value="<s:property value="sellerDetailList[0].name"/>" class="mini" required/>
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Email Id</label>
                            </td>
                            <td>
                                <input type="text" id='email' placeholder="eg - xyz@yahoo.com" pattern="([\w-\._]+)@((?:[a-zA-Z_]+\.)+)([a-zA-Z_]{2,4})" name="seller.email" value="<s:property value="sellerDetailList[0].email"/>" class="mini" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Contact No</label>
                            </td>
                            <td>
                               <input type="text" name="seller.contactNo" required maxlength="10" pattern="^\d{10,}$" value="<s:property value="sellerDetailList[0].contactNo"/>"
									placeholder="Enter Ten Digit Mob. No." onkeypress="return IsNumericContact(event);" ondrop="return false;" 
									onpaste="return false;"/><span id="contactNo" style="color: Red; display: none">* Input digits (0 - 9)</span>
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Address</label>
                            </td>
                            <td>
                            <input type="text" name="seller.address" size="45" value="<s:property value="sellerDetailList[0].address"/>" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Land Mark</label>
                            </td>
                            <td>
                            <input type="text" name="seller.landmark" size="30" value="<s:property value="sellerDetailList[0].landmark"/>" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    City</label>
                            </td>
                            <td>
                            <select name="seller.city" required>
                                <option value="<s:property value="sellerDetailList[0].city"/>" style="display: none;" selected="selected"><s:property value="sellerDetailList[0].city"/></option>
                                <option value="Gurgaon">Gurgaon</option>
                                <option value="Delhi">Delhi</option>
                                
                             </select>
                            
                            
                          
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    State</label>
                            </td>
                            <td>

                          
                            <select name="seller.state" required>
                                <option value="<s:property value="sellerDetailList[0].state"/>" style="display: none;" selected="selected"><s:property value="sellerDetailList[0].state"/></option>
                                <option value="Haryana">Haryana</option>
                                <option value="Delhi">Delhi</option>
                                
                             </select>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Country</label>
                            </td>
                            <td>
                             <select name="seller.country" required>
                              <option value="<s:property value="sellerDetailList[0].country"/>" style="display: none;" selected="selected"><s:property value="sellerDetailList[0].country"/></option>
                              
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Postal Code</label>
                            </td>
                            <td>
                            <input type="text" name="seller.postalCode" value="<s:property value="sellerDetailList[0].postalCode"/>" placeholder="Six digit Numeric value" required maxlength="6" pattern="^\d{6,}$" onkeypress="return IsNumericPostalCode(event);" ondrop="return false;" 
									onpaste="return false;"/><span id="postalCode" style="color: Red; display: none">* Input digits (0 - 9)</span>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Location(Lat,Long)</label>
                            </td>
                            <td>
                            <input type="text" placeholder="Latitude,Longitude" name="seller.latLong" value="<s:property value="sellerDetailList[0].latLong"/>" pattern="^[0-9._][,0-9._]*[0-9._]$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Company Name</label>
                            </td>
                            <td>
                                <input type="text" id="companyName" name="seller.companyName" value="<s:property  value="sellerDetailList[0].companyName"/>" class="mini" required/>
                            </td>
                        </tr>
                        <tr>
                        
                            <td>
                                <label>
                                    Company Logo</label>
                            </td>
                             
                             <td><img id="logo" src="<s:property  value="sellerDetailList[0].logoUrl"/>" alt="image"  style="height:50px;width:50px;"/>&nbsp;<input name="fileUploads.file" type="file" class="file" id="file"/><span id="file_error" class="fileError" style="color: Red; display: none"></span></td>
                             
                        </tr>

                        <tr>
                        <td></td>
                            <td>
                            <button class="btn btn-black"/>Update</button>
                            </td>
                        </tr>
                        

                    </table>
                   </form>
                </div>
            </div>
        </div>

        <div class="clear">
        </div>
    </div>
    <div class="clear">
    </div>
    <div id="site_info">
         <center><p>
            All rights reserved @ 2016 FlyerMantra Inc.
        </p></center>
    </div>
</body>
</html>
