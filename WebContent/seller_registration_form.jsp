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
                             <center><h1 style="color:red; font-size:15px;"><s:property value="#session.msgReg"/> </h1> </center>
                                <div class="col-md-6 col-md-offset-3">
                                              <s:if test="%{getSuccessResult()!=null}">
                          <span style="color:green;font-size:14px;margin-left:120px;"><s:property value="successResult"/></span><br><br>
                            </s:if> 
                                  
                                    <form role="SellerRegister" action="SellerRegister" method="post" enctype="multipart/form-data">
                                  
                                      <div class="form-group">
                                            <label> Seller ID</label>
                                            <input class="form-control" required  name="seller.id" value="<s:property value="#session.seller.id"/>" readonly />
                                          
                                        </div>
                                    
                                        <div class="form-group">
                                            <label> Seller Name</label>
                                            <input class="form-control" required  name="seller.name" value="<s:property value='#session.seller.name'/>"/>
                                          
                                        </div>
                                        <div class="form-group">
                                            <label>Email Address</label>
                                            <input class="form-control" placeholder="Please Enter Email" name="seller.email" value="<s:property value='#session.seller.email'/>"required />
                                        </div>
                                        <div class="form-group">
                                           
                                           
                                        </div>
                                         <div class="form-group">
                                            <label> Company Name</label>
                                            <input class="form-control"   name="seller.companyName" value="<s:property value='#session.seller.companyName'/>"required/>
                                          
                                        </div>
                                        <div class="form-group">
                                            <label> Contact Number</label>
                                            <input class="form-control" name="seller.contactNo" required value="<s:property value='#session.seller.contactNo'/>"/>
                                          
                                        </div>
                                            <div class="form-group">
                                            <label>Company Address</label>
                                            <textarea class="form-control" rows="3" name="seller.address" required><s:property value="#session.seller.address"/></textarea>
                                        </div>
                                        <div class="form-group">
                                            <label>City</label>
                                            <select class="form-control" name="seller.city" required>
                                                <option value="<s:property value="#session.seller.city"/>"><s:property value="#session.seller.city"/></option>
                                                <option value="Gurgaon">Gurgaon</option>
                                                <option value="Delhi">Delhi</option>
                                               <option value="Noida">Noida</option>
                                            </select>
                                        </div>
                                        
                                        <div class="form-group">
                                            <label>State</label>
                                            <select class="form-control" name="seller.state"  required>
                                                 <option value="<s:property value="#session.seller.state"/>"><s:property value="#session.seller.state"/></option>
                                                
                                                <option value="Haryana">Haryana</option>
                                                <option value="Delhi">Delhi</option>
                                             
                                            </select>
                                        </div>
                                          <div class="form-group" >
                                            <label>Location(Lat,Long)</label>
                                            <input class="form-control" name="seller.latLong" value="<s:property value='#session.seller.latLong'/>"required  />
                                          
                                        </div>
                                              <div class="form-group" >
                                            <label>Postal Code</label>
                                            <input class="form-control" name="seller.postalCode" value="<s:property value='#session.seller.postalCode'/>"required  />
                                          
                                        </div>
                                        <div class="form-group">
                                            <label>Company Logo</label>
                                              <img id="logo" src="<s:property  value="#session.seller.logoUrl"/>" alt="image"  style="height:50px;width:50px;"/>&nbsp;<input type="file" name="fileUploads.file"/>
                                        </div>
                                         
                                       
                                        
                                 
                                        
                                        
                                  
                                        <button type="submit" class="btn btn-primary">Submit</button>
                                        <button type="reset" class="btn btn-primary">Reset</button>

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
 <script type="text/javascript">
  $(function() {
	  $(function() {
		    $('#start-date').daterangepicker({
		        singleDatePicker: true,
		        showDropdowns: true
		    }, 
		    function(start, end, label) {
		       // var years = moment().diff(start, 'years');
		       // alert("You are " + years + " years old.");
		    });
		});
  });
  $(function() {
	  $(function() {
		    $('#end-date').daterangepicker({
		        singleDatePicker: true,
		        showDropdowns: true
		    }, 
		    function(start, end, label) {
		       // var years = moment().diff(start, 'years');
		       // alert("You are " + years + " years old.");
		    });
		});
  });
  
  function calculateAmount()
  { 
	  
	
	  var sdate=document.getElementById("start-date").value;
	  var edate=document.getElementById("end-date").value;
	  var year = moment().diff(sdate, edate);
	
	  if(year>1)
		  {
		  document.getElementById("amt").value="500";
		  }
	  else
		  {
		  document.getElementById("amt").value="0";
		  }
	  
  }
  </script>  
</body>
</html>
              