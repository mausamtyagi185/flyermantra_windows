<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.admin.util.ChangeParam"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags"%>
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
     
	   $("#gePromotionDetails").submit(function(){
	   
	   $("#error").empty();
       var formInput=$(this).serialize();//alert(formInput);
	   
	   $.getJSON('gePromotionDetailList', formInput,function(data) {
		   $('#list').empty();
		   $('#newList li').remove();
		   if(data.promotionList.length!=0){
			$.each(data.promotionList,function(index, value){
			    $("#list").append('<li><img src="'+value.url+'" width="110px" height="100px" alt="" /><br><a id="d'+value.id+'" href="deletePromotion?promotionId='+value.id+'" class="delete_promotion"><button>delete</button></a>&nbsp;<a id="u'+value.id+'" href="getPromotionInfo?promotionId='+value.id+'"><button>re-send</button></a>');
			    
			    $.each(data.promoIdMap,function(key, value){
					  $("#d"+key).attr("href", "deletePromotion?pi="+value);
					  $("#u"+key).attr("href", "getPromotionInfo?pi="+value);
				   });
			});
		   
		   }else{
			   $("#error").append('<center><font color="red">No Record Found</font></center>');
			   //alert("No Record Found");
			   
		   }
       
	   });

	   return false;

	 });
	   
	 
	 $('.delete_promotion').click(function(event){
		    event.preventDefault(); 
			return confirm("Are you sure you want to delete?");
	 });
	 
	 $(document).delegate('.delete_promotion', 'click', function(event) {
		 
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
                
                    <h2>View Promotions</h2>
                    <div class="block">
                    <div class="gallery-sand">

                    <div class="block">
                    <form id="gePromotionDetails">
                    <table class="form">

                        <tr>
                              <td>
                                 <label>
                                    &nbsp;From : </label>
                                 <input name="promotionSearch.startDate" type="text" placeholder="MM/DD/YYYY" id="date-picker1" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                 
                                <label>
                                    &nbsp;To : </label>
                                <input name="promotionSearch.endDate" type="text" placeholder="MM/DD/YYYY" id="date-picker2" pattern="^\d{2}\/\d{2}\/\d{4}$"/>
                                
                                 &nbsp;&nbsp;
                                <button class="btn btn-black">View</button>
                            </td>
                        </tr>
                    </table>
                    </form>
                </div>
                        <div id="error"></div>
                        <!-- Small Gallery Content: Start -->
                        <div class="filter-results">
                            <ul id="list" class="gallery small">
                                <!-- Small Gallery Image: Start -->
                            </ul>
                        </div>
                        <!-- Small Gallery Content: End -->
                        
                        <s:if test="%{getPromotionDetailList()!=null}">
                        <div class="filter-results">
                            <ul id="newList" class="gallery small">
                             <s:iterator value="promotionDetailList" var="value">
                             <li>
                             <img src="<s:property value='#value.url'/>" width="110px" height="100px" alt="image" />
                             <br>
                             <s:set var="pid" value="#value.id"/>
							 <jsp:useBean id="pid" type="java.lang.Integer"/>
                             <a href="deletePromotion?pi=<%=ChangeParam.encrypt(pid)%>" class="delete_promotion"><button>delete</button></a>
                             <a href="getPromotionInfo?pi=<%=ChangeParam.encrypt(pid)%>"><button>re-send</button></a> 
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
