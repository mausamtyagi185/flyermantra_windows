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
    <script src="${pageContext.request.contextPath}/js/popup/jquery.facebox.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/quick-sand/jquery.quicksand.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/js/setup.js" type="text/javascript"></script>
    <!-- Load TinyMCE -->
    <script src="${pageContext.request.contextPath}/js/tiny-mce/jquery.tinymce.js" type="text/javascript"></script>
    <style type="text/css">
    .style{
     width: 80px; 
    }
    .style1{
    width: 60px;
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
	 
	 $("#getItemDetails").submit(function(){
	   
	   $("#error").empty();
	   var formInput=$(this).serialize();//alert(formInput);
	   
	   $.getJSON('getItemDetails', formInput,function(data) {
		   $('#list').empty();
		   $('#newList li').remove();
		   if(data.itemList.length!=0){
		   $.each(data.itemList,function(index, value){
			    $("#list").append('<li><div style="float: left;"><img src="'+value.url+'" width="110px" height="100px" alt="" /><br><a id="d'+value.itemId+'" href="deleteItem?itemId='+value.itemId+'" class="delete_item"><button>delete</button></a>&nbsp;<a id="u'+value.itemId+'" href="getItemInfo?itemId='+value.itemId+'"><button>update</button></a></div><div style="float: right;margin-left:5px;width:112px;">Name:'+value.itemName+'<br>Brand:'+value.brand+'<br>Price:'+value.price+'<br>Discount:'+value.discount+'<br>Category:'+value.categoryName+'<br>EXP: '+value.validTo+'</div>');
			    
	    	   $.each(data.itemIdMap,function(key, value){
				  $("#d"+key).attr("href", "deleteItem?i="+value);
				  $("#u"+key).attr("href", "getItemInfo?i="+value);
			   });
		   });
       
		   }else{
			   $("#error").append('<center><font color="red">No Record Found</font></center>');
			   //alert("No Record Found");
			   
		   }
		   
	   });

	   return false;

	 });

	 $('.delete_item').click(function(event){
		    event.preventDefault(); 
			return confirm("Are you sure you want to delete?");
	 });
	 
	 $(document).delegate('.delete_item', 'click', function(event) {
		 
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
                
                    <h2>View Items</h2>
                    <div class="block">
                    <div class="gallery-sand">

                    <div class="block ">
                    <s:if test="%{getSellerDetailList().size()!=0 && getAllFlyerList().size()!=0 && getAllItemList().size()!=0}">
                    <form id="getItemDetails">
                    <table class="form">

                        <tr>
                            <td>
                            
                                <label>
                                    Seller Id</label>
                                
                                <sx:autocompleter id="sellerId" cssClass="style" name="itemSearch.merchantId" list="sellerDetailList" listValue="id" showDownArrow="false"/>
                               &nbsp;
                               <label>
                                    Seller Name</label>
                                
                                <sx:autocompleter id="sellerName" cssClass="style" name="itemSearch.merchantName" list="sellerDetailList" listValue="name" showDownArrow="false"/>
                                
                                &nbsp;
                                <label>
                                    Flyer Id</label>
                                
                                <sx:autocompleter id="flyerId"  cssClass="style" name="itemSearch.flyerId" list="allFlyerList" listValue="flyerId" showDownArrow="false"/>
                               &nbsp;
                               <label>
                                    Flyer Name</label>
                               
                                <sx:autocompleter id="flyerName" cssClass="style" name="itemSearch.flyerName" list="allFlyerList" listValue="flyerName" showDownArrow="false"/>
                                &nbsp;
                                <label>Item Type</label>
                                &nbsp;
	                            <select id="itemType" style="width:110px;" name="itemSearch.type">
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
                                    Item Name</label>
                                <sx:autocompleter id="itemName" cssClass="style" name="itemSearch.itemName" list="allItemList" listValue="itemName" showDownArrow="false"/>
                               &nbsp;
                               <label>
                                    Brand Name</label>
                               
                                <sx:autocompleter id="brand" cssClass="style" name="itemSearch.brand" list="allItemList" listValue="brand" showDownArrow="false"/>
                                &nbsp;
                                <label>
                                    [ Price ]</label>&nbsp;From
                                <input type="number" class="style1" id="priceFrom" name="itemSearch.priceFrom" placeholder="Rs."/>To
                                <input type="number" class="style1" id="priceTo" name="itemSearch.priceTo" placeholder="Rs."/>
                               &nbsp;
                               <label>
                                    [ Discount ]</label>&nbsp;From
                                <input type="number" class="style1" id="discountFrom" name="itemSearch.discountFrom" placeholder="Rs."/>To
                                <input type="number" class="style1" id="discountTo" name="itemSearch.discountTo" placeholder="Rs."/>
                                
                                </td>
                            </tr>
                            </table>
                            <table class="form">   
                             <tr>
                                <td>
                                <label>
                                    Category</label>
                                 
                                <select id="category" name="itemSearch.categoryName" style="width:140px;">
                                <option value="all" selected>All</option>
                                <s:iterator value="categoryList">
                                <option value="<s:property value="name"/>"><s:property value="name"/></option>
                                </s:iterator>
                                </select>
                                &nbsp;
                                 <label>
                                   [ Expiry Date ]&nbsp;&nbsp;&nbsp;&nbsp;Between : </label>
                                 <input type="text" style="width:130px;" name="itemSearch.validFrom" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                 &nbsp;
                                <label>
                                    &nbsp;and &nbsp; </label>
                                <input type="text" style="width:130px;" name="itemSearch.validTo" placeholder="MM/DD/YYYY" id="date-picker2" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                
                                 &nbsp;&nbsp;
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
                        
                        <s:if test="%{getItemDetailList()!=null}">
                        <div class="filter-results">
                            <ul id="newList" class="gallery small">
                            <s:iterator value="itemDetailList" var="value">
                             <li>
                             <div style="float: left;">
                             <img src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" /><br>
                             <s:set var="id" value="#value.itemId" />
                             <jsp:useBean id="id" type="java.lang.Integer"></jsp:useBean>
                             <a class="delete_item" href="deleteItem?i=<%=ChangeParam.encrypt(id)%>"><button>delete</button></a>
                             <a href="getItemInfo?i=<%=ChangeParam.encrypt(id)%>"><button>update</button></a> 
                             </div>
                             <div style="float: right;margin-left:5px;width:112px;">
                             Name: <s:property value='#value.itemName'/><br>
                             Brand: <s:property value='#value.brand'/><br>
                             Price: <s:property value='#value.price'/><br>
                             Discount: <s:property value='#value.discount'/><br>
                             Category: <s:property value='#value.categoryName'/><br>
                             EXP: <s:property value='#value.validTo'/>
                             </div>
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
</body>
</html>
 <script type="text/javascript">
 $("#sellerId").removeAttr("initialValue");
 $("#sellerName").removeAttr("initialValue");
 $("#flyerId").removeAttr("initialValue");
 $("#flyerName").removeAttr("initialValue");
 $("#itemName").removeAttr("initialValue");
 $("#brand").removeAttr("initialValue");
 $("#price").removeAttr("initialValue");
 $("#discount").removeAttr("initialValue");
    </script>