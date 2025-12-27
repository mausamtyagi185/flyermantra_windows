<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%> 
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags" %>
 
 <!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
      <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Around U </title>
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
                        
                           <center> Seller Home</center>
                        </div>
                        <div class="panel-body">
                            <div class="row">
                                <div class="col-md-6 col-md-offset-3">
                                
                                
<!--                                 Request Payment Form  -->
                                        <s:if test="%{getSuccessResult()!=null}">
                          <span style="color:green;font-size:14px;margin-left:120px;"><s:property value="successResult"/></span><br><br>
                            </s:if> 
                                       <form role="RequestPayment" action="RequestPayment" method="post">
                                        <div class="form-group">
                                            <label> Seller ID</label>
                                            <input class="form-control" required  name="seller.id" value="<s:property value="#session.seller.id"/>"readonly>
                                          
                                        </div>

                                            <div class="form-group">
                                            <label>Company Name</label>
                                            <input class="form-control" required  name="seller.name" value="<s:property value="#session.seller.companyName"/>" readonly>
                                          
                                        </div>
                                         <div class="form-group">
                                            <label>Seller Type</label>
                                            <select class="form-control" name="seller.type" required>
                                                <option value="">--select--</option>
                                                <option value="Trial">Trial</option>
                                                 <option value="Premium">Premium</option>
                                                 <option value="Regular">Regular</option>
                                                
                                               
                                            </select>
                                         
                                        </div>
                                        
                                            <div class="form-group">
                                            <label> Start Date</label>
                                            <input class="form-control" type="text" id="start-date" name="seller.startDate" value="<s:property value='#session.seller.startDate'/>" required />
                                          
                                        </div>
                                         <div class="form-group">
                                            <label>End Date</label>
                                            <input class="form-control" type="text" id="end-date" name="seller.endDate" value="<s:property value='#session.seller.endDate'/>"required />
                                                       
                                           </div>
                                            <div class="form-group">
                                            <label>Total Amount</label>
                                            <input class="form-control" onfocus=" calculateAmount();" name="payment.amount" readlonly>
                                          </div>
                                     
                                          <button type="submit" class="btn btn-primary">Submit</button>
                                   
                             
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
       
