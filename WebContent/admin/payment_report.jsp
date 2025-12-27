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
       });
    </script>
     
 <sx:head />
</head>
<body>
    <div class="container_12">
       <%@include file="menu.jsp" %>
        <div class="grid_10">
            <div class="box round first">
              <h2>
                    Payment Report &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[ Total Amount : <s:property value="totalAmount"/> ]</h2>
                
                <div class="block">
                
                
                <table class="form" style="width:750px;">
                <tr>
                  <td>
                    <s:form theme="simple" action="getSellerPaymentReportById" id="sellerPaymentReportById" method="post">
                        <label>Seller Id</label> &nbsp;
                        <sx:autocompleter id="sellerId" cssStyle="width:150px;" name="sellerId" list="sellerDetailList" listValue="id" showDownArrow="false"/>&nbsp;
                        </td><td>
                        <button class="btn btn-black"/>Search</button>
                    </s:form>
                     </td><td>
                    <s:form theme="simple" action="getSellerPaymentReportByStatus" id="sellerPaymentReportByStatus" method="post">
	                    <label>
                               &nbsp;&nbsp;&nbsp; Payment Status</label>
                              &nbsp;
                             <select id="type" style="width:150px;" name="status" id="sellerType">
	                            <option value="All" selected>All</option>
	                            <option value="Paid">Paid</option>
	                            <option value="Pending">Pending</option>
                             </select>&nbsp;
	                    <button class="btn btn-black"/>Search</button>
                     </s:form>
                  </td>
                </tr>
                </table>
                
                <table class="form">
                  <tr>
                     <td>
                         <s:form theme="simple" action="getSellerPaymentReportByPaymentDate" id="sellerPaymentReportByDate" method="post">
                     
                               <label>
                                   [ Payment Date ] &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Between : </label>
                                <input name="startDate" type="text" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                                 
                                <label>
                                    &nbsp;and &nbsp; </label>
                                <input name="endDate" type="text" placeholder="MM/DD/YYYY" id="date-picker2" pattern="^\d{2}\/\d{2}\/\d{4}$" required/>
                                &nbsp;
                                <button class="btn btn-black"/>Search</button>
                            
                          </s:form>
                      </td>
                   </tr>
                </table>
                
                
                 <s:if test="%{getSellerPaymentDetailList()!=null}">
                 <s:if test="%{!getSellerPaymentDetailList().isEmpty()}">
                 
                 <table class="data display datatable" id="example">
					<thead>
						<tr>
							<th>ID</th>
							<th>Name</th>
							<th>Email-ID</th>
							<th>Contact-No</th>
							<th>Company Name</th>
							<th>Reg. Date</th>
							<th>Exp. Date</th>
							<th>Payment Date</th>
							<th>Amount</th>
							<th>Status</th>
						</tr>
					</thead>
					<tbody>
						<s:iterator value="sellerPaymentDetailList">
						<tr class="odd gradeX">
							<td><s:property value="seller.id"/></td>
							<td><s:property value="seller.name"/></td>
							<td ><s:property value="seller.email"/></td>
							<td ><s:property value="seller.contactNo"/></td>
							<td><s:property value="seller.companyName"/></td>
							<td ><s:property value="seller.regDate"/></td>
							<td ><s:property value="seller.endDate"/></td>
							<td><s:property value="paymentDate"/></td>
							<td ><s:property value="amount"/></td>
							<td ><s:property value="paymentStatus"/></td>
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
        <center><p>
            All rights reserved @ 2016 FlyerMantra Inc.
        </p></center>
    </div>
    
 <script type="text/javascript">
 $("#sellerId").removeAttr("initialValue");
 </script>
    
</body>
</html>
