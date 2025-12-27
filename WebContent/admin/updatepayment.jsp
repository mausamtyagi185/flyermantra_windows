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
          setDatePicker('#date-picker1, #date-picker2');
		});
    </script>
 
<script type="text/javascript">
        var specialKeys = new Array();
        specialKeys.push(8); //Backspace
        
        function IsNumericAmount(e) {
            var keyCode = e.which ? e.which : e.keyCode
            var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
            document.getElementById("error").style.display = ret ? "none" : "inline";
            return ret;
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
                    Update Payment</h2>
                <div class="block ">
                
                <form action="updatePaymentInfo" method="post">
                    <table class="form">
                    
                    <s:set name="sellerPaymentList" value="sellerPaymentDetailList[sellerPaymentDetailList.size()-1]"/>
                    
                    <tr>
                            <td>
                                <label>
                                    Seller Id</label>
                            </td>
                            <td>
                            
                                <input type="text" id="name" name="seller.id" value="<s:property value="#sellerPaymentList.seller.id"/>" class="mini" readonly/>
                                
                            </td>
                        </tr>
                        
                       <tr>
                            <td>
                                <label>
                                    Seller Name</label>
                            </td>
                            <td>
                                <input type="text" id="name" name="seller.name" value="<s:property value="#sellerPaymentList.seller.name"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Email Id</label>
                            </td>
                            <td>
                                <input type="text" id="email" name="seller.email" value="<s:property value="#sellerPaymentList.seller.email"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Contact No</label>
                            </td>
                            <td>
                                <input type="text" id="contactNo" name="seller.contactNo" value="<s:property  value="#sellerPaymentList.seller.contactNo"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Company Name</label>
                            </td>
                            <td>
                                <input type="text" id="companyName" name="seller.companyName" value="<s:property  value="#sellerPaymentList.seller.companyName"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        <tr>
                        
                            <td>
                                <label>
                                    Company Logo</label>
                            </td>
                             
                             <td>
                             <img id="logo" src="<s:property  value="#sellerPaymentList.seller.logoUrl"/>" alt="image"  style="height:50px;width:50px;"/>
                             </td>
                             
                        </tr>
                        
                        <tr>
                        
                            <td>
                                <label>
                                    Company Address</label>
                            </td>
                            <td>
                            <b>
                             <s:property  value="#sellerPaymentList.seller.address"/><br>
                             <s:property  value="#sellerPaymentList.seller.landmark"/><br>
                             <s:property  value="#sellerPaymentList.seller.city"/>,
                             <s:property  value="#sellerPaymentList.seller.state"/>-
                             <s:property  value="#sellerPaymentList.seller.postalCode"/>
                             </td>
                             </b>
                        </tr>

                        <tr>
                            <td>
                                <label>
                                    Payment Status</label>
                            </td>
                            <td>
                              <b><s:property  value="#sellerPaymentList.paymentStatus"/></b>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Seller Type</label>
                            </td>
                            <td>
                                <select id="type" name="seller.type" id="sellerType" required>
                                <option value="<s:property  value="#sellerPaymentList.seller.type"/>" style="display: none;" selected="selected"><s:property  value="#sellerPaymentList.seller.type"/></option>
                                <option value="Trial">Trial</option>
                                <option value="Regular">Regular</option>
                                <option value="Premium">Premium</option>
                                </select>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Start Date</label>
                            </td>
                            <td>
                                 <input name="seller.startDate" value="<s:property  value="#sellerPaymentList.seller.startDate"/>" type="text" id="date-picker1"  placeholder="MM/DD/YYYY" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Expiry Date</label>
                            </td>
                            <td>
                              <input name="seller.endDate" value="<s:property  value="#sellerPaymentList.seller.endDate"/>" type="text" id="date-picker2" placeholder="MM/DD/YYYY" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Payable Amount</label>
                            </td>
                            <td>
                            <input type="text" id="amount" name="payment.amount" required maxlength="15" value="<s:property  value="#sellerPaymentList.amount"/>"
									placeholder="Enter Numbers Only" onkeypress="return IsNumericAmount(event);" ondrop="return false;" 
									onpaste="return false;"/>  RS. <span id="error" style="color: Red; display: none">* Input digits (0 - 9)</span>
                            </td>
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
