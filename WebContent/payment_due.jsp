<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags" %>
 <!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
      <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>FlyerMantra </title>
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
                        <h5>Welcome <s:property value="#session.seller.name"/> , Love to see you back. </h5>
                       
                    </div>
                </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                        <div class="panel-heading">
                        
                           <center> Subscription Alert !!!</center>
                        </div>
                        <div class="panel-body">
                            <div class="row">
                                <div class="col-md-12">
                                      <div class="message" style="height:150px; width:auto;border:solid #E9967A 2px; margin-left:10%; margin-right:10%">
                                      
                                        <div id="img" style="height:50px; width:70px;float:left;"><img src="images/payment.jpg" style="height:50px; width:50px;"/></div>
                                         
                                                          <center> <h3><font color="red">Payment Status : Pending.</font> </h3>
                                                              <div style="margin-left:75px;"><b>Note:- </b>Please make payment to enjoy this service.<br>
                                                              For more assistance please contact administrator.</div>
                                                          </center>
                                         
                                      </div>
                                      
 
 
 
 
 
 
 
 
 
 
 
 
 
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