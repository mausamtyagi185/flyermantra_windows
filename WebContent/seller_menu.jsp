<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
 
<script>


$(document).ready(function () {
$('#Detail').click(function() {
	
	
 	$('#myForm').submit();
	
	});
	
});
</script>


<div id="wrapper">
    <nav class="navbar navbar-default navbar-cls-top " role="navigation" style="margin-bottom: 0">
        <div class="navbar-header">
            <button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".sidebar-collapse">
                <span class="sr-only">Toggle navigation</span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
            </button>
            <a class="navbar-brand" href="seller_home.jsp">FlyerMantra</a> 
        </div>
  <div style="color: white;
padding: 15px 50px 5px 50px;
float: right;
font-size: 16px;">  <a href="LogoutAction" class="btn btn-danger square-btn-adjust">Logout</a> </div>
        </nav>   
           <!-- /. NAV TOP  -->
            <nav class="navbar-default navbar-side" role="navigation">
            <div class="sidebar-collapse">
                <ul class="nav" id="main-menu">
				<li class="text-center">
                    <img src=" <s:property value="#session.seller.logoUrl"/>" alt="image"  style="height:100px;width:100px;"/>
                         <form action="ViewPaymentAction" method="post" id="myForm">
                         <input type="hidden" value="<s:property value="#session.seller.id"/>" id="aa" name="sellerId"/>
                         </form>
                         
                    
					</li>
				
                    <li>
                        <a href="#"><i class="fa fa-user fa-3x"></i> Seller Detail<span class="fa arrow"></span></a>
                        <ul class="nav nav-second-level">
                            <li>
                                <a href="SellerRegisterAction.action">Update Information</a>
                            </li>
                            <li>
                                <a href="ChangePassword.action">Change Password</a>
                            </li>
                        </ul>
                      </li>  
                    <li>
                        <a href="#"><i class="fa fa-cc-visa fa-3x"></i> Payment<span class="fa arrow"></span></a>
                        
                        <ul class="nav nav-second-level">
                            <li>
                                <a href="#" id="Detail">Payment Detail</a>
                            </li>
                            <li>
                                <a href="RequestPaymentAction.action">Payment Request</a>
                            </li>
                        </ul>
                      </li>  <li>
                        <a href="#"><i class="fa fa-image fa-3x"></i> Flyer<span class="fa arrow"></span></a>
                        <ul class="nav nav-second-level">
                              <li>
                                <a href="SellerUploadFlyer.action">Upload Flyer</a>
                            </li>
                            <li>
                                <a href="viewsellerflyer.action">View Flyer</a>
                            </li>
                            <li>
                                <a href="viewselleritem.action">View Item</a>
                            </li>
                        </ul>
                      </li>  
               	
                </ul>
               
            </div>
            
        </nav>  
        
 <!-- /. NAV SIDE  -->