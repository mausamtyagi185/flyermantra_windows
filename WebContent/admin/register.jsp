<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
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
			setDatePicker('#date-picker1, #date-picker2'); 
			
		});
       
    </script>
    <script type="text/javascript">
        var specialKeys = new Array();
        specialKeys.push(8); //Backspace
        function IsNumericContact(e) {
            var keyCode = e.which ? e.which : e.keyCode
            var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
            document.getElementById("contact").style.display = ret ? "none" : "inline";
            return ret;
        }
        function IsNumericAmount(e) {
            var keyCode = e.which ? e.which : e.keyCode
            var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
            document.getElementById("amount").style.display = ret ? "none" : "inline";
            return ret;
        }
        function IsNumericPostalCode(e) {
            var keyCode = e.which ? e.which : e.keyCode
            var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
            document.getElementById("postalCode").style.display = ret ? "none" : "inline";
            return ret;
        }
       
        $(document).ready(function(){
	          
			 $("#email").blur(function(){
			 
				 $("#check_duplicate").html("");
		         $(".email").css("border-color","#F0F0F0");
		         $(".check_duplicate").css("display","none");
		         
			   var formInput=$('#register #email').serialize();//alert(formInput);
			   
			   $.getJSON('checkDuplicateEmail', formInput,function(data) {
				  
				   if(data.result!=0){
					    $(".check_duplicate").css("display","block");
		        		$(".check_duplicate").css("display","inline");
		        		$("#check_duplicate").html("This Email Id is Already Registered.");
		        		$(".email").css("border-color","#FF0000");
				   }
			   });
		
			   return false;

		 	});
	
		 });
    		 
        function validateFile() {
        	
        	$("#file_error").html("");
        	$(".file").css("border-color","#F0F0F0");
        	
        	var fileName = $("#file").val();
            var extension = fileName.split('.').pop().toUpperCase();
            var file_size = $('#file')[0].files[0].size;
        	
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
        	
        	return true;
        }
        
</script>

</head>
<body>
    <div class="container_12">
         <%@include file="menu.jsp" %>
        <div class="grid_8">
            <div class="box round first">
                 <h2>
                    Register/Add Seller</h2>
                <div class="block ">
                    <form action="register" id="register" method="post" enctype="multipart/form-data" onsubmit="return validateFile();">
                    <table class="form">
                    <tr>
                            <td>
                                <label>
                                    Seller Name</label>
                            </td>
                            <td>
                            <input type="text" placeholder="Enter Alphabets Only" name="seller.name" pattern="^[a-zA-Z_][ a-zA-Z_]*[a-zA-Z_]$" required/>

                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Email Id</label>
                            </td>
                            <td>
                            <input type="email" id='email' class="email" placeholder="eg - xyz@yahoo.com" name="seller.email" pattern="([\w-\._]+)@((?:[a-zA-Z_]+\.)+)([a-zA-Z_]{2,4})" onblur="check_duplicateEmail();" required/><span id="check_duplicate" class="check_duplicate" style="color: Red; display: none"></span>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Contact No</label>
                            </td>
                            <td>
                            <input type="text" name="seller.contactNo" required maxlength="10" pattern="^\d{10,}$"
									placeholder="Enter Ten Digit Mob. No." onkeypress="return IsNumericContact(event);" ondrop="return false;" 
									onpaste="return false;"/><span id="contact" style="color: Red; display: none">* Input digits (0 - 9)</span>
                            
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Address</label>
                            </td>
                            <td>
                            <input type="text" name="seller.address" size="45" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Land Mark</label>
                            </td>
                            <td>
                            <input type="text" name="seller.landmark" size="30" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    City</label>
                            </td>
                            <td>
                            <select name="seller.city" required>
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
                            <option value="India">India</option>
                            </select>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Postal Code</label>
                            </td>
                            <td>
                            <input type="text" placeholder="Six digit Numeric value" name="seller.postalCode" required maxlength="6" pattern="^\d{6,}$" onkeypress="return IsNumericPostalCode(event);" ondrop="return false;" 
									onpaste="return false;"/><span id="postalCode" style="color: Red; display: none">* Input digits (0 - 9)</span>
                            </td>
                        </tr>
                         <tr>
                            <td>
                                <label>
                                    Location(Lat,Long)</label>
                            </td>
                            <td>
                            <input type="text" placeholder="Latitude,Longitude" name="seller.latLong" pattern="^[0-9._][,0-9._]*[0-9._]$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Seller Type</label>
                            </td>
                            <td>
                                <select id="type" name="seller.type" id="sellerType" required>
                                <option value="" style="display: none;">Select Type</option>
                                <option value="Trial">Trial</option>
                                <option value="Regular">Regular</option>
                                <option value="Premium">Premium</option>
                                </select>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Company Name</label>
                            </td>
                            <td>
                            <input type="text" name="seller.companyName" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Company Logo</label>
                            </td>
                            <td> 
                            <input type="file" class="file" id="file" name="fileUploads.file" required/><span id="file_error" class="fileError" style="color: Red; display: none"></span>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Start Date</label>
                            </td>
                            <td>
                                 <input name="seller.startDate" type="text" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    End Date</label>
                            </td>
                            <td>
                               <input name="seller.endDate" type="text" placeholder="MM/DD/YYYY" id="date-picker2"  pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Payable Amount</label>
                            </td>
                            <td>
                            <input type="text" name="payment.amount" required maxlength="15"
									placeholder="Enter Numbers Only" onkeypress="return IsNumericAmount(event);" ondrop="return false;" 
									onpaste="return false;"/>  RS. <span id="amount" style="color: Red; display: none">* Input digits (0 - 9)</span>
                            </td>
                        </tr>
                        <tr>
                        <td></td>
                            <td> 
                            <button class="btn btn-black"/>Register</button>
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
