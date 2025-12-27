<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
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
    <!-- FONTAWESOME STYLES-->
    <link href="assets/css/font-awesome.css" rel="stylesheet" />
    <!-- CUSTOM STYLES-->

    <!-- GOOGLE FONTS-->
   
   
    <!-- JQUERY SCRIPTS -->
    <script type="text/javascript" src="assets/js/jquery.min.js"></script>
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
                     <h2>Seller Page</h2>   
                       <h5>Welcome <s:property value="#session.seller.name"/></h5>
                       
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
 
   <form role="form" action="UpdateCompany" method="post" enctype="multipart/form-data">
                                        <div class="form-group">
                                            <label> Seller ID</label>
                                            <input class="form-control" required  name="seller.id" value="<s:property value="#session.seller.id"/>" readonly/>
                                          
                                        </div>
                                        <div class="form-group">
                                            <label>Seller Name</label>
                                            <input class="form-control" placeholder="Seller Name" name="seller.name" value="<s:property value="#session.seller.name"/>" readonly />
                                        </div>
                                             <div class="form-group">
                                            <label>Email Address</label>
                                            <input class="form-control" placeholder="PLease Enter Email" name="seller.email" value="<s:property value='#session.seller.email'/>"  required />
                                        </div>
                                              <div class="form-group">
                                            <label>Contact Number</label>
                                            <input class="form-control" placeholder="Contact Number" name="seller.contactNo" value="<s:property value='#session.seller.contactNo'/>" required />
                                        </div>
                                              <div class="form-group">
                                            <label>Company Name</label>
                                            <input class="form-control" placeholder="Company Name" name="seller.companyName" value="<s:property  value="#session.seller.companyName"/>" required />
                                        </div>
                                          <div class="form-group">
                                            <label>Company Logo</label>
                                            <img id="logo" src="<s:property  value="#session.seller.logoUrl"/>" alt="image"  style="height:50px;width:50px;"/>&nbsp;<input name="fileUploads.file" type="file"/>
<!--                                             <input type="file" value="sellerDetails[0].logoUrl" alt="image"  style="height:50px;width:50px;"/>&nbsp;<input name="seller.uploadFiles.file" /> -->
                                        </div>
                                        
                                         <button type="submit" class="btn btn-primary">Submit Button</button>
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