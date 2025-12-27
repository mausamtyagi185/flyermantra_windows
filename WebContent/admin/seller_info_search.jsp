<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.admin.util.ChangeParam"%>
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
    <link href="${pageContext.request.contextPath}/css/table/jquery.dataTables.min.css" rel="stylesheet" type="text/css" />
    <!--Jquery UI CSS-->
    <link href="${pageContext.request.contextPath}/css/themes/base/jquery.ui.all.css" rel="stylesheet" type="text/css" />
    <!-- BEGIN: load jquery -->
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery-1.11.3.min.js" type="text/javascript"></script>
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
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.sortable.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/table/jquery.dataTables.min.js" type="text/javascript"></script>
    <!-- END: load jquery -->
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/table/table.js"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.accordion.min.js" type="text/javascript"></script>
    <!--Fancy Button-->
    <script src="${pageContext.request.contextPath}/js/fancy-button/fancy-button.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/setup.js" type="text/javascript"></script>
    <!-- Load TinyMCE -->
    <script src="${pageContext.request.contextPath}/js/tiny-mce/jquery.tinymce.js" type="text/javascript"></script>
    
    <script type="text/javascript">
       $(document).ready(function () {
			setSidebarHeight();
			setDatePicker('date-picker');
			$('#example').DataTable( {
		        "dom": '<"top"lf>rt<"bottom"p><"clear">'
		    } );
       });
    </script>
    
  <script type="text/javascript">
	  var specialKeys = new Array();
	  specialKeys.push(8); //Backspace
	  function IsNumericContact(e) {
	      var keyCode = e.which ? e.which : e.keyCode
	      var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
	      document.getElementById("contact").style.display = ret ? "none" : "inline";
	      return ret;
	  }
	  function IsNumericId(e) {
	      var keyCode = e.which ? e.which : e.keyCode
	      var ret = ((keyCode >= 48 && keyCode <= 57) || specialKeys.indexOf(keyCode) != -1);
	      document.getElementById("sid").style.display = ret ? "none" : "inline";
	      return ret;
	  }
	  
  </script>

 <sx:head />
</head>
<body>
    <div class="container_12">
       <%@include file="menu.jsp" %>
        <div class="grid_10">
            <div class="box round first">
              <h2>
                    Update Seller Info</h2>
                <div class="block ">
                
                <s:form theme="simple" action="getSellerInfoById" id="sellerInfoById" method="post">
                <table class="form">
                <tr>
                    <td>
                        <label>Enter Seller Id</label>
                    <input type="text" style="margin-left:60px;" id="sellerID" name="sellerId" required maxlength="9"
									placeholder="Enter Numbers only" onkeypress="return IsNumericId(event);" ondrop="return false;" 
									onpaste="return false;"/>
                    <button class="btn btn-black"/>Search</button>
                    <span id="sid" style="color: Red; display: none">* Input digits (0 - 9)</span>
                   </td>
                  </td>
                </tr>
                </table>
                </s:form>
                
                <s:form theme="simple" action="getSellerInfoByByContactNo" id="sellerInfoByContactNo" method="post">
                <table class="form">
                <tr>
                  <td>
                       <label>Enter Contact No</label>
                    <input type="text" style="margin-left:45px;" id="contactNO" name="contactNo" required maxlength="10" pattern="^\d{10,}$"
									placeholder="Enter Ten Digit Mob. No." onkeypress="return IsNumericContact(event);" ondrop="return false;" 
									onpaste="return false;"/>
                    <button class="btn btn-black"/>Search</button>
                    <span id="contact" style="color: Red; display: none">* Input digits (0 - 9)</span>
                   </td>
                  </td>
                </tr>
                </table>
                </s:form>
                
                <s:form theme="simple" action="getSellerInfoByByName" id="sellerInfoByName" method="post">
                <table class="form">
                <tr>
                  <td>
                       <label>Enter Seller Name</label>
                    <input type="text" style="margin-left:40px;" id="name" name="name" placeholder="Enter Alphabets Only" pattern="^[a-zA-Z_][ a-zA-Z_]*$" required/>
                    <button class="btn btn-black"/>Search</button>
                   </td>
                  </td>
                </tr>
                </table>
                </s:form>
                
                 <s:if test="%{getSellerDetailList()!=null && !getSellerDetailList().isEmpty()}">
                 
                 <table class="data display datatable" id="example">
					<thead>
						<tr>
							<th>ID</th>
							<th>Name</th>
							<th>Email-ID</th>
							<th>Contact-No</th>
							<th>Company Name</th>
							<th>Logo</th>
							<th>Reg. Date</th>
							<th>Expiry Date</th>
							<th>Upload</th>
						</tr>
					</thead>
					<tbody>
						<s:iterator value="sellerDetailList">
						<tr class="odd gradeX">
							<td><s:property value="id"/></td>
							<td><s:property value="name"/></td>
							<td ><s:property value="email"/></td>
							<td ><s:property value="contactNo"/></td>
							<td><s:property value="companyName"/></td>
							<td><img src="<s:property value="logoUrl"/>" height="25px" width="25"></td>
							<td ><s:property value="regDate"/></td>
							<td ><s:property value="endDate"/></td>
							<s:set var="sid" value="id"/>
							<jsp:useBean id="sid" type="java.lang.Integer"/>
                            <td ><a href="updateSellerInfo?si=<%= ChangeParam.encrypt(sid)%>">update</a></td>
						</tr>
						</s:iterator>
						
					</tbody>
				</table> 
                 
                 </s:if>
                 
                 <s:elseif test="%{getSellerDetailList().size==0}">
                  <center><div id="error" Style="color:red;">No Record Found</div></center>
                 </s:elseif>
                    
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
