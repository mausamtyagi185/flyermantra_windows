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
    <link href="${pageContext.request.contextPath}/css/table/jquery.dataTables.min.css" rel="stylesheet" type="text/css" />
    <!--Jquery UI CSS-->
    <link href="${pageContext.request.contextPath}/css/themes/base/jquery.ui.all.css" rel="stylesheet" type="text/css" />
    <!-- BEGIN: load jquery -->
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery-1.11.3.min.js" type="text/javascript"></script>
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
			setDatePicker('#date-picker1,#date-picker2');
   
			//jquery date-picker plugin
			jQuery.browser = {};
			(function () {
			    jQuery.browser.msie = false;
			    jQuery.browser.version = 0;
			    if (navigator.userAgent.match(/MSIE ([0-9]+)\./)) {
			        jQuery.browser.msie = true;
			        jQuery.browser.version = RegExp.$1;
			    }
			})();
			
			$('#example').DataTable( {
				
		        "dom": '<"top"lf>rt<"bottom"p><"clear">'
		        
		    } );
			
			$( "#example_filter input" ).keyup(function() {
				$("#searchResult").empty();
				$("#searchResult").html($( "#example tbody tr" ).length);
			});
       });
    </script>
    
   <style type="text/css">
    .style{
     width: 100px; 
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
                    Seller Report &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[ Search Result : <span id="searchResult"><s:if test="%{getSellerList()!=null && getSellerList().size()!=0}"><s:property value="sellerList.size()"/></s:if><s:else>0</s:else></span> out of <s:property value="allSellerDetailList.size()-1"/> ]</h2>
                
                <div class="block">
                
                <s:form theme="simple" action="getSellerReport" id="sellerReport" method="post">
                <table class="form" style="width:700px;">
                <tr>
                      <td>  
                            <label>Seller Location(Zip Code)</label>
                            &nbsp;
                            <sx:autocompleter id="sellerPostalCode" cssClass="style" name="sellerSearch.postalCode" list="sellerDetailList" listValue="postalCode" showDownArrow="false"/>
                            </td>
                            <td>
                            <label>
                                Seller Type</label>
                             &nbsp;
                            <select id="type" name="sellerSearch.type" id="sellerType" class="style">
                            <option value="" selected>All</option>
                            <option value="Trial">Trial</option>
                            <option value="Regular">Regular</option>
                            <option value="Premium">Premium</option>
                            </select>
                              &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            <label>
                                Seller Category</label>
                              &nbsp;
                            <select id="type" name="sellerSearch.sellerCategory" id="sellerCategory" class="style">
                            <option value="" selected>All</option>
                            <option value="Active">Active</option>
                            <option value="Expired">Expired</option>
                            </select>
                            
                      </td>
                 </tr>
                 </table>
                 <table class="form">
                 <tr>
                            <td>
                               <label>
                                   [ Expiry Date ] &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Between : </label>
                                <input name="sellerSearch.startDate" type="text" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                 
                                <label>
                                    &nbsp;and &nbsp; </label>
                                <input name="sellerSearch.endDate" type="text" placeholder="MM/DD/YYYY" id="date-picker2" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                &nbsp;
                                <button class="btn btn-black"/>Search</button>
                            </td>
                 </tr>
                </table>
                </s:form>
                
                 <s:if test="%{getSellerList()!=null}">
                 <s:if test="%{!getSellerList().isEmpty()}">
                 
                 <table class="data display datatable" id="example">
					<thead>
						<tr>
							<th>ID</th>
							<th>Name</th>
							<th>Email-ID</th>
							<th>Contact-No</th>
							<th>Company Name</th>
							<th>Address</th>
							<th>Reg. Date</th>
							<th>Expiry Date</th>
							
						</tr>
					</thead>
					<tbody>
						<s:iterator value="sellerList">
						<tr class="odd gradeX">
							<td><s:property value="id"/></td>
							<td><s:property value="name"/></td>
							<td ><s:property value="email"/></td>
							<td ><s:property value="contactNo"/></td>
							<td><s:property value="companyName"/></td>
							<td><s:property value="address"/>,&nbsp;<s:property value="landmark"/>,&nbsp;<s:property value="city"/>,&nbsp;<s:property value="state"/>,&nbsp;-&nbsp;<s:property value="postalCode"/></td>
							<td><s:property value="regDate"/></td>
							<td><s:property value="endDate"/></td>
						</tr>
						</s:iterator>
						
					</tbody>
				</table> 
                 
                 </s:if>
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
        <p>
            Copyright <a href="#">Dan Electronics</a>. All Rights Reserved.
        </p>
    </div>
</body>
</html>
