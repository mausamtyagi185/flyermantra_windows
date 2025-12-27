<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.admin.util.ChangeParam"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags"%>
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
    <link href="${pageContext.request.contextPath}/css/gallery.css" rel="stylesheet" type="text/css" />
    <link href="${pageContext.request.contextPath}/css/facebox.css" rel="stylesheet" type="text/css" />
    <link href="${pageContext.request.contextPath}/css/tabs.css" rel="stylesheet" type="text/css" />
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
			
		  //=================validate image width & height=====================
			
			var _URL = window.URL || window.webkitURL;

			$("#file").change(function(e) {
			    var file, img;
			    $("#file_error").html("");
	        	$(".file").css("border-color","#F0F0F0");

			    if ((file = this.files[0])) {
			        img = new Image();
			        img.onload = function() {
			        	
			        	//alert(this.width + " " + this.height);
			        	if(this.width>6000){
			        	$(".fileError").css("display","block");
		        		$("#file_error").html("Image width should not be more than 6000px");
		        		$(".file").css("border-color","#FF0000");
			        	}else if(this.height<720){
				        	$(".fileError").css("display","block");
			        		$("#file_error").html("Image height should not be less than 720px");
			        		$(".file").css("border-color","#FF0000");
				        }
			        	
			            
			        };
			        img.onerror = function() {
			        	
			            //alert( "not a valid Image file: " + file.type);
			        	$(".fileError").css("display","block");
		        		$("#file_error").html("Not a valid Image file");
		        		$(".file").css("border-color","#FF0000");
			            
			        };
			       
			        img.src = _URL.createObjectURL(file);


			    }

			});
		   //===============================================================
			
			$('.delete_flyer').click(function(event){
			    event.preventDefault(); 
				return confirm("Are you sure you want to delete?");
		 });		   
			   
       });
    </script>

<script>
function validateFile() {
        	
        	$("#file_error").html("");
        	$(".file").css("border-color","#F0F0F0");
        	
        	var fileName = $("#file").val();
            var extension = fileName.split('.').pop().toUpperCase();
            var file_size = $('#file')[0].files[0].size;

            if(file_size>10485760) {
        		$(".fileError").css("display","block");
        		$("#file_error").html("File size should be less than 10MB");
        		$(".file").css("border-color","#FF0000");
        		return false;
        	} 
        	else if (extension!="PNG" && extension!="JPG" && extension!="GIF" && extension!="JPEG"){
        		$(".fileError").css("display","block");
        		$("#file_error").html("Allowed Image Types are:- PNG,JPG,JPEG and GIF");
        		$(".file").css("border-color","#FF0000");
        		return false;
            }
        	
        	return true;
        }
</script>

<style>
input:not([type]), input[type="text"], input[type="file"]
{
width: 80%;
}
select:not([id]), select[id="category"]
{
width: 83.8%;
}
</style>

 <sx:head />
</head>
<body>
    <div class="container_12">
       <%@include file="menu.jsp" %>
        <div class="grid_10">
            <div class="box round first">
              <h2>
                    Upload Flyer</h2>
                <div class="block">
            
                    <form action="uploadflyerdetails"  method="post" enctype="multipart/form-data" onsubmit="return validateFile();">
                    
                    <s:set name="sellerDetailList" value="sellerDetailList[sellerDetailList.size()-1]"/>
                    
                    <div style="width: 50%; display: inline-block; vertical-align: top;">
                    <table class="form">
                    <tr>
                            <td>
                                <label>
                                    Seller Id</label>
                            </td>
                            <td>
                            
                                <input type="text" id="sellerId" name="flyer.merchantId" value="<s:property value="#sellerDetailList.id"/>" readonly/>
                               
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Seller Name</label>
                            </td>
                            <td>
                                <input type="text" name="flyer.merchantName" id="name" value="<s:property value="#sellerDetailList.name"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Seller Type</label>
                            </td>
                            <td>
                                <input type="text" value="<s:property value="#sellerDetailList.type"/>" class="mini" readonly/>
                                <s:if test="#sellerDetailList.type.equalsIgnoreCase('Premium')">
								  <input type="hidden" name="flyer.priority" value="2"/>
								</s:if>
								<s:elseif test="#sellerDetailList.type.equalsIgnoreCase('Regular')">
								   <input type="hidden" name="flyer.priority" value="1"/>
								</s:elseif>
								<s:elseif test="#sellerDetailList.type.equalsIgnoreCase('Trial')">
								   <input type="hidden" name="flyer.priority" value="0"/>
								</s:elseif>
								<s:else>
								  <input type="hidden" name="flyer.priority" value="0"/>
								</s:else>
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Email Id</label>
                            </td>
                            <td>
                                <input type="text" id="email" value="<s:property value="#sellerDetailList.email"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Contact No</label>
                            </td>
                            <td>
                                <input type="text" id="contactNo" value="<s:property value="#sellerDetailList.contactNo"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Company Name</label>
                            </td>
                            <td>
                                <input type="text" name="flyer.merchantCompanyName" id="companyName" value="<s:property value="#sellerDetailList.companyName"/>" class="mini" readonly/>
                            </td>
                        </tr>
                        
                        <tr>
                        
                            <td>
                                <label>
                                    Company Address</label>
                            </td>
                            <td>
                            <b>
                             <s:property  value="#sellerDetailList.address"/>,<br>
                             <s:property  value="#sellerDetailList.landmark"/>,<br>
                             <s:property  value="#sellerDetailList.city"/>,
                             <s:property  value="#sellerDetailList.state"/>,<br>
                             <s:property  value="#sellerDetailList.country"/>-
                             <s:property  value="#sellerDetailList.postalCode"/>.
                            <textarea name="flyer.merchantLocation" style="display:none;">
                             <s:property  value="#sellerDetailList.address"/>,
                             <s:property  value="#sellerDetailList.landmark"/>,
                             <s:property  value="#sellerDetailList.city"/>,
                             <s:property  value="#sellerDetailList.state"/>,
                             <s:property  value="#sellerDetailList.country"/>.
                            </textarea>
                             <input type="hidden" name="flyer.merchantPostalCode" value="<s:property  value="#sellerDetailList.postalCode"/>">
                             </td>
                             </b>
                        </tr>
                        
                        </table>
                        
                        </div>
                        <div style="display: inline-block; vertical-align: top; padding-left: 4%;">
                        <table class="form">
                        <tr>
                        
                            <td>
                                <label>
                                    Company Logo&nbsp;&nbsp;</label>
                            </td>
                             
                             <td>
                             <img id="logo" src="<s:property value="#sellerDetailList.logoUrl"/>" alt="image"  style="height:50px;width:65px;"/>
                             <input type="hidden" name="flyer.merchantLogo" value="<s:property value="#sellerDetailList.logoUrl"/>"/>
                             </td>
                             
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Category</label>
                            </td>
                            <td>
                              <select id="category" name="flyer.categoryName" required>
                                <option value="" style="display: none;">Select Category</option>
                                <s:iterator value="categoryList">
                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                </s:iterator>
                              </select>
							</td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Select File</label>
                            </td>
                            <td>
                                <input type="file" class="file" id="file" name="uploadFiles.file" required/><span id="file_error" class="fileError" style="color: Red; display: none"></span>
                                
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Flyer Name</label>
                            </td>
                            <td>
                              <input type="text" placeholder="Enter Alphabets Only" pattern="^[a-zA-Z_][ a-zA-Z_]*[a-zA-Z_]$" name="flyer.flyerName" required/>
                             </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Tag Names</label>
                            </td>
                            <td>
                              <input type="text" placeholder="Enter Flyer TagNames" pattern="^[a-zA-Z_][ ,a-zA-Z0-9]*[a-zA-Z0-9_]$" name="flyer.tagNames"/>
                             </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label>
                                    Valid From</label>
                            </td>
                            <td>
                                <input name="flyer.validFrom" type="text" id="date-picker1" placeholder="MM/DD/YYYY" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Valid To</label>
                            </td>
                            <td>
                                <input name="flyer.validTo" type="text" id="date-picker2" placeholder="MM/DD/YYYY" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                            </td>
                        </tr>
                        
                        <tr>
                        <td></td>
                            <td>
                                <button class="btn btn-black">Upload</button>
                            </td>
                        </tr>
                        
                      </table>
                    </div>
                   
                    </form>
                    
                    
                     <s:if test="%{getAllFlyerList()!=null}">
                        <div class="filter-results">
                            <ul id="newList" class="gallery small">
                            <s:iterator value="allFlyerList" var="value">
                            <s:if test="%{#value.merchantId==#sellerDetailList.id}">
                             <li>
                             <div style="float: left;">
                             <a href="cropSellerFlyer?merchantId=<s:property value='#value.merchantId'/>&flyerId=<s:property value='#value.flyerId'/>&categoryName=<s:property value='#value.categoryName'/>&url=<s:property value='#value.url'/>&path=<s:property value='#value.path'/>&validFrom=<s:property value='#value.validFrom'/>&validTo=<s:property value='#value.validTo'/>" class="popup">
                             <img src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" /><br>
                             </a>
                             <s:set var="fId" value="#value.flyerId" />
                             <jsp:useBean id="fId" type="java.lang.Integer"></jsp:useBean>
                             <a href="deleteSellerFlyer?fi=<%=ChangeParam.encrypt(fId)%>" class="delete_flyer"><button>delete</button></a>
                             <a href="getSellerFlyerInfo?fi=<%=ChangeParam.encrypt(fId)%>"><button>update</button></a> 
                             </div>
                             <div style="float: right;margin-left:5px;width:112px;">
                             Flyer Id: <s:property value='#value.flyerId'/><br>
                             Name: <s:property value='#value.flyerName'/><br>
                             Category: <s:property value='#value.categoryName'/><br>
                             EXP: <s:property value='#value.validTo'/>
                             </div>
                             </li>
                             </s:if>
                             </s:iterator> 
                            </ul>
                        </div>
                        </s:if>
                    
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
