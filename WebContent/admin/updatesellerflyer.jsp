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
			setDatePicker('#date-picker1'); 
			setDatePicker('#date-picker2');
       });
       
    </script>

 <sx:head />
</head>
<body>
    <div class="container_12">
       <%@include file="menu.jsp" %>
        <div class="grid_8">
            <div class="box round first">
              <h2>
                    Update Flyer Info</h2>
                <div class="block">
            
                    <form action="updatesellerflyerdetails"  method="post">
                    
                    <s:set name="flyerInfoList" value="flyerInfoList[flyerInfoList.size()-1]"/>
                    
                    <table class="form">
                    
                       <input type="hidden" name="flyer.flyerId" value="<s:property value="#flyerInfoList.flyerId"/>">
                       <input type="hidden" name="flyer.merchantId" value="<s:property value="#flyerInfoList.merchantId"/>">
                       
                        <tr>
                            <td>
                                <label>
                                    Category</label>
                            </td>
                            <td>
                              <select id="category" name="flyer.categoryName" required>
                                <option value="<s:property value="#flyerInfoList.categoryName"/>" style="display:none;"><s:property value="#flyerInfoList.categoryName"/></option>
                                <s:iterator value="categoryList">
                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                </s:iterator>
                              </select>
							</td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Flyer Name</label>
                            </td>
                            <td>
                              <input type="text" value="<s:property value="#flyerInfoList.flyerName"/>" placeholder="Enter Flyer Name" name="flyer.flyerName"  required/>
                             </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Tag Names</label>
                            </td>
                            <td>
                              <input type="text" value="<s:property value="#flyerInfoList.tagNames"/>" placeholder="Enter Flyer TagNames" pattern="^[a-zA-Z_][ ,a-zA-Z0-9]*[a-zA-Z0-9_]$" name="flyer.tagNames"/>
                             </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Valid From</label>
                            </td>
                            <td>
                                <input name="flyer.validFrom" type="text" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$" value="<s:property value="#flyerInfoList.validFrom"/>" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Valid To</label>
                            </td>
                            <td>
                                <input name="flyer.validTo" type="text" placeholder="MM/DD/YYYY" id="date-picker2" pattern="^\d{2}\/\d{2}\/\d{4}$" value="<s:property value="#flyerInfoList.validTo"/>" required/>
                            </td>
                        </tr>
                        
                        <tr>
                        <td></td>
                            <td>
                                <button class="btn btn-black">Update</button>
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
