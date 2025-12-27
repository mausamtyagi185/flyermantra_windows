<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.admin.util.ChangeParam"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags" %>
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
    <script src="${pageContext.request.contextPath}/js/popup/jquery.facebox.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/quick-sand/jquery.quicksand.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/setup.js" type="text/javascript"></script>
    <!-- Load TinyMCE -->
    <script src="${pageContext.request.contextPath}/js/tiny-mce/jquery.tinymce.js" type="text/javascript"></script>
    <style type="text/css">
    .style{
     width: 80px; 
    }
    #date-picker1, #date-picker2{
    width: 140px;
    }
    </style>
    <script type="text/javascript">
      $(document).ready(function () {
			setSidebarHeight();
			setupGallery();
			setDatePicker('#date-picker1, #date-picker2');
			});
    </script>

 <script>
 $(document).ready(function(){
	
	 $("#getFlyerDetails").submit(function(){
	   
	   $("#error").empty();
	   var formInput=$(this).serialize();//alert(formInput);
	   
	   $.getJSON('getFlyerDetails', formInput,function(data) {
		   $('#list').empty();
		   $('#newList li').remove();
		   if(data.flyerList.length!=0){
		   $.each(data.flyerList,function(index, value){
			   $("#list").append('<li><div style="float: left;"><a href="cropImage?merchantId='+value.merchantId+'&flyerId='+value.flyerId+'&categoryName='+value.categoryName+'&url='+value.url+'&path='+value.path+'&validFrom='+value.validFrom+'&validTo='+value.validTo+'" class="popup"><img src="'+value.url+'" width="110px" height="100px" alt="" /></a><br><a id="d'+value.flyerId+'" href="deleteFlyer?flyerId='+value.flyerId+'" class="delete_flyer"><button>delete</button></a>&nbsp;<a id="u'+value.flyerId+'" href="getFlyerInfo?flyerId='+value.flyerId+'"><button>update</button></a></div><div style="float: right;margin-left:5px;width:112px;">Flyer Id:'+value.flyerId+'<br>FName:'+value.flyerName+'<br>SName:'+value.merchantName+'<br>Category:'+value.categoryName+'<br>EXP: '+value.validTo+'</div>');
			      
		   });
		      
		   $.each(data.flyerIdMap,function(key, value){
			  $("#u"+key).attr("href", "getFlyerInfo?fi="+value);
			  $("#d"+key).attr("href", "deleteFlyer?fi="+value);
		   });
       
		   }else{
			   $("#error").append('<center><font color="red">No Record Found</font></center>');
			   //alert("No Record Found");
			   
		   }
		   
	   });

	   return false;

	 });
	 
	 $('.delete_flyer').click(function(event){
		    event.preventDefault(); 
			return confirm("Are you sure you want to delete?");
	 });
	 
	 $(document).delegate('.delete_flyer', 'click', function(event) {
		 
		 event.preventDefault();  
		 
		 var href=$(this).attr('href');
		 
         if (confirm("Are you sure you want to delete?")) {
               window.open(href, '_self');
         }
         return false;
     });
	 
 });
 
</script>
 <sx:head />
</head>
<body>
    <div class="container_12">
                 
         <%@include file="menu.jsp" %>
        
        <div class="grid_10">
            <div class="box round first">
                
                    <h2>View Flyer</h2>
                    <div class="block">
                    <div class="gallery-sand">

                    <div class="block">
                    <s:if test="%{getSellerDetailList().size()!=0 && getAllFlyerList().size()!=0}">
                    <form id="getFlyerDetails">
                    <table class="form">
                        <tr>
                            <td>
                            
                                <label>
                                    Seller Id</label>
                                
                                <sx:autocompleter id="sellerId" cssClass="style" name="flyerSearch.merchantId" list="sellerDetailList" listValue="id" showDownArrow="false"/>
                               &nbsp;
                               <label>
                                    Seller Name</label>
                                
                                <sx:autocompleter id="sellerName" cssClass="style" name="flyerSearch.merchantName" list="sellerDetailList" listValue="name" showDownArrow="false"/>
                                
                                &nbsp;
                                <label>
                                    Flyer Id</label>
                                
                                <sx:autocompleter id="flyerId"  cssClass="style" name="flyerSearch.flyerId" list="allFlyerList" listValue="flyerId" showDownArrow="false"/>
                               &nbsp;
                               <label>
                                    Flyer Name</label>
                                
                                <sx:autocompleter id="flyerName" cssClass="style" name="flyerSearch.flyerName" list="allFlyerList" listValue="flyerName" showDownArrow="false"/>
                                &nbsp;
                                <label>Flyer Type</label>
                                &nbsp;
	                            <select name="flyerSearch.type" id="flyerType" style="width:110px;">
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
                                    Category</label>
                                  
                                <select id="category" name="flyerSearch.categoryName" style="width:140px;">
                                <option value="all" selected>All</option>
                                <s:iterator value="categoryList">
                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                </s:iterator>
                                </select>
                                &nbsp;
                                 <label>
                                     [ Expiry Date ]&nbsp;&nbsp;Between : </label>
                                 <input name="flyerSearch.validFrom" type="text" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                 &nbsp;
                                <label>
                                    and &nbsp;</label>
                                <input name="flyerSearch.validTo" type="text" placeholder="MM/DD/YYYY" id="date-picker2" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                &nbsp;
                                <button class="btn btn-black">View</button>
                            </td>
                        </tr>
                    </table>
                    </form>
                  </s:if>
                  <s:else>
                  <center><span style="color:red;margin-top:20px;">No Record Available!!!</span></center>
                  </s:else>
                  </div>
                        <div id="error"></div>
                        <!-- Small Gallery Content: Start -->
                        <div class="filter-results">
                            <ul id="list" class="gallery small">
                                <!-- Small Gallery Image: Start -->
                            </ul>
                        </div>
                        <!-- Small Gallery Content: End -->
                        
                        <s:if test="%{getFlyerDetailList()!=null}">
                        <div class="filter-results">
                            <ul id="newList" class="gallery small">
                            <s:iterator value="FlyerDetailList" var="value">
                             <li>
                             <div style="float: left;">
                             <a href="cropImage?merchantId=<s:property value='#value.merchantId'/>&flyerId=<s:property value='#value.flyerId'/>&categoryName=<s:property value='#value.categoryName'/>&url=<s:property value='#value.url'/>&path=<s:property value='#value.path'/>&validFrom=<s:property value='#value.validFrom'/>&validTo=<s:property value='#value.validTo'/>" class="popup">
                             <img src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" />
                             </a><br>
                             <s:set var="fId" value="#value.flyerId" />
                             <jsp:useBean id="fId" type="java.lang.Integer"></jsp:useBean>
                             <a href="deleteFlyer?fi=<%=ChangeParam.encrypt(fId)%>" class="delete_flyer"><button>delete</button></a>
                             <a href="getFlyerInfo?fi=<%=ChangeParam.encrypt(fId)%>"><button>update</button></a> 
                             </div>
                             <div style="float: right;margin-left:5px;width:112px;">
                             Flyer Id: <s:property value='#value.flyerId'/><br>
                             FName: <s:property value='#value.flyerName'/><br>
                             SName: <s:property value='#value.merchantName'/><br>
                             Category: <s:property value='#value.categoryName'/><br>
                             EXP: <s:property value='#value.validTo'/></div>
                             </li>
                             </s:iterator> 
                            </ul>
                        </div>
                        </s:if>
                    </div>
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
 $("#sellerName").removeAttr("initialValue");
 $("#flyerId").removeAttr("initialValue");
 $("#flyerName").removeAttr("initialValue");
 </script>
</body>
</html>
