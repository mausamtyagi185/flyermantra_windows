<%@taglib uri="/struts-tags"  prefix="s"%>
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
    <!-- CUSTOM SCRIPTS -->
    <script src="assets/js/custom.js"></script>
    <script type="text/javascript" src="assets/js/moment.min.js"></script>'
    <script>
 function  checkPassword()
 {
 var userPassword=document.getElementById("userPassword").value;
 var oldPassword=document.getElementById("oldPassword").value;
 var newPassword=document.getElementById("newPassword").value;
 var confirmPassword=document.getElementById("confirmPassword").value;
 
 if(userPassword==oldPassword)
	 {
	 if(newPassword!=confirmPassword)
		 {
		
		 alert("new Password and Confirm Password should be same");
		//jAlert('This is a custom alert box', 'Alert Dialog');
		 return false;
		 }
	
	 return true;
	 }
 alert("Current Password is not Valid");
return false;
 
 
 
 
 }
 </script>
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
                     <h2>Seller Page</h2>   
                         <h5>Welcome <s:property value="#session.seller.name"/>  </h5>
                       
                    </div>
                </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                        <div class="panel-heading">
                          <center> Company Registration Page</center>
                        </div>
                        <div class="panel-body">
                            <div class="row">
                                <div class="col-md-6 col-md-offset-3">
 <!-- -form update    -->
              <s:if test="%{getSuccessResult()!=null}">
                          <span style="color:green;font-size:14px;margin-left:120px;"><s:property value="successResult"/></span><br><br>
                            </s:if> 
   <form role="form" action="ChangePasswordAction" method="post" enctype="multipart/form-data">
   
     <input type="hidden" value="<s:property value="#session.seller.id"/>" name="seller.id" id="userID"/>
     <input type="hidden" value="<s:property value="#session.seller.userPassword"/>" name="seller.userPassword" id="userPassword"/>
     
                                        <div class="form-group">
                                            <label> Current Password</label>
                                            <input class="form-control"  placeholder="Enter Old Password" id="oldPassword" type="password" required/>
                                          
                                        </div>
                                        <div class="form-group">
                                            <label>New Password</label>
                                            <input class="form-control" placeholder="Enter Old Password" name="newPassword" id="newPassword" type="password" required/>
                                        </div>
                                             <div class="form-group">
                                            <label>Confirm Password</label>
                                            <input class="form-control" placeholder="Enter New Password" id="confirmPassword" type="password" required />
                                        </div>
                                             
                                         <button type="submit" class="btn btn-primary" onclick="return checkPassword();">Submit Button</button>
                                        <button type="reset" class="btn btn-primary">Reset Button</button>
                                        
                                        </form>
 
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
   
</body>
</html>