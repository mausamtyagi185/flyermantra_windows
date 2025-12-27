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
                    Promotion Page</h2>
                <div class="block ">
                
                    <s:if test="%{getSuccessResult()!=null}">
                      <span style="color:green;font-size:14px;margin-left:120px;"><s:property value="successResult"/></span><br><br>
                    </s:if> 
                    
                    <form action="Promotion" id="promotion" method="post" enctype="multipart/form-data" onsubmit="return validateFile();">
                    <table class="form">
                      <tr>
                            <td>
                                <label>
                                    Title</label>
                            </td>
                            <td>
                            <input type="text" name="promo.title" required/>

                            </td>
                        </tr>
                      
                        <tr>
                            <td>
                                <label>
                                    Messages</label>
                            </td>
                            <td>
                           <textarea rows="5" cols="25" name="promo.msg" required></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Promotion Image</label>
                            </td>
                            <td>
                            <input type="file" class="file" id="file" name="fileupload.file" required/><span id="file_error" class="fileError" style="color: Red; display: none"></span>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Flyer Name</label>
                            </td>
                            <td>
                             <select id="flyerId" name="promo.flyerId" style="width:140px;" required>
                                <option value="" style="display:none;" selected>Select flyer</option>
                                <s:iterator value="allFlyerList">
                                <option value="<s:property value="flyerId"/>"><s:property value="flyerId"/>-<s:property value="flyerName"/></option>
                                </s:iterator>
                             </select>
                            </td>
                        </tr>
                      
                        <tr>
                        <td></td>
                            <td> 
                            <button class="btn btn-black"/>Send Promotion</button>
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
