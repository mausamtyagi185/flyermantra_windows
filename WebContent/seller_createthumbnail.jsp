<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<%@ page import="com.admin.util.ChangeParam"%>
<%@ page import="com.admin.seller.bean.Seller"%>
<%@ taglib prefix="sx" uri="/struts-dojo-tags" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>FlyerMantra</title>
	<!-- BOOTSTRAP STYLES-->

    <link rel="stylesheet" type="text/css" href="assets/css/bootstrap.css" />
    <link rel="stylesheet" type="text/css" href="assets/css/gallary.css" />
    <!-- FONTAWESOME STYLES-->
    <link href="assets/css/font-awesome.css" rel="stylesheet" />
    <!-- CUSTOM STYLES-->

    <!-- GOOGLE FONTS-->
   
    <!-- JQUERY SCRIPTS -->
    <script type="text/javascript" src="assets/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/validation/jquery.form-validator.min.js" type="text/javascript"></script>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/jcrop/css/jquery.Jcrop.css" type="text/css" />
    <!-- CUSTOM SCRIPTS -->
    <script src="assets/js/custom.js"></script>
    <script type="text/javascript" src="assets/js/moment.min.js"></script>
 
<!-- Include Date Range Picker -->
<script type="text/javascript" src="assets/js/daterangepicker.js"></script>
<link rel="stylesheet" type="text/css" href="assets/css/daterangepicker.css" />
<link href="assets/css/custom.css" rel="stylesheet" />

 <script type="text/javascript">
       $(function(){
    	 
		$('#imgid').Jcrop({
			onChange: showCoords,
			onSelect: showCoords,
			minSize: [309,246]
		});
	});
	
	function showCoords(c)
	{
		$('#x').val(c.x);
		$('#y').val(c.y);
		$('#x2').val(c.x2);
		$('#y2').val(c.y2);
		$('#w').val(c.w);
		$('#h').val(c.h);
	};

  function checkCoords()
  {
    if (parseInt($('#w').val())) return true;
    alert('Please select a crop region then press submit.');
    return false;
  };
  
  function scrollToElement(ele) {
	    $(window).scrollTop(ele.offset().top).scrollLeft(ele.offset().left);
	}
</script>

    <script type="text/javascript">
       $(document).ready(function () {
			//setSidebarHeight();
			scrollToElement($('#scroll-to'))
			});
    </script>
 
<style>
 
#imgWrapper  {
margin-left: 150px;
}
#block { 
border: 2px solid red;background: rgba(0, 0, 0, 0.7); 
}
</style>

</head>
<body>

<%@include file="seller_menu.jsp" %>

<div id="page-wrapper" >
            <div id="page-inner">
                <div class="row">
                    <div class="col-md-12">
                    <h2>Create Thumbnail</h2>
                 </div>
             </div>
                 <!-- /. ROW  -->
                 <hr />
               <div class="row">
                <div class="col-md-12">
                    <!-- Form Elements -->
                    <div class="panel panel-default">
                   
                        <div class="panel-body">
                            <div class="row">
                                <div class="col-md-12">
               
                    
		                    <div class="block" id="scroll-to">
		
		                    <div id="imgWrapper" style="height:400px; width:75%;overflow: scroll; position:relative">
		                    <img id="imgid" src="<s:property value='flyer.url'/>"/>
		                    
		                    </div>
		
		                    <br/>
				            <center>
				            <table>
				            <tr><td>
				            <form  method="post" id="croppedImage" action="saveThumbnailSeller" onsubmit="return checkCoords();">
				            <input type="hidden" name="flyer.merchantId" value="<s:property value='flyer.merchantId'/>" />
				            <input type="hidden" name="flyer.flyerId" value="<s:property value='flyer.flyerId'/>" />
				            <input type="hidden" name="flyer.url" value="<s:property value='flyer.url'/>"/>
				            <input type="hidden" name="flyer.path" value="<s:property value='flyer.path'/>"/>
				            <input type="hidden" name="thumbnail.width"  id="w"/>
							<input type="hidden" name="thumbnail.height" id="h"/>
							<input type="hidden" name="thumbnail.xcoordinate"  id="x"/>
							<input type="hidden" name="thumbnail.ycoordinate" id="y"/>
							<button type="submit" class="btn btn-primary">Create Thumbnail</button>
							</form>
							</td><td>&nbsp;</td><td>
							<form  method="post" id="createThumbnail" action="saveFullSizeThumbnailSeller">
				            <input type="hidden" name="flyer.merchantId" value="<s:property value='flyer.merchantId'/>" />
				            <input type="hidden" name="flyer.flyerId" value="<s:property value='flyer.flyerId'/>" />
				            <input type="hidden" name="flyer.url" value="<s:property value='flyer.url'/>"/>
				            <input type="hidden" name="flyer.path" value="<s:property value='flyer.path'/>"/>
							<button type="submit" class="btn btn-primary">Keep Original</button>
							</form>
							</td></tr>
							</table>
							</center>
				               
				            </div>
            
                               
                            </div>
                        </div>
                    </div>
                     <!-- End Form Elements -->
                </div>
            </div>
          <!-- /. ROW  -->
          <div class="row">
              <div class="col-md-12">
                  <center><p>
            All rights reserved @ 2016 FlyerMantra Inc.
        </p></center>
              </div>
          </div>
          <!-- /. ROW  -->
     </div>
       <!-- /. PAGE INNER  -->
  </div>
            
  <!-- /. PAGE WRAPPER  -->
</div>
<!-- /. WRAPPER  -->
<!-- SCRIPTS -AT THE BOTOM TO REDUCE THE LOAD TIME-->

<!-- BOOTSTRAP SCRIPTS -->
<script src="assets/js/bootstrap.min.js"></script>
<!-- METISMENU SCRIPTS -->
<script src="assets/js/jquery.metisMenu.js"></script>
<script src="${pageContext.request.contextPath}/jcrop/js/jquery.Jcrop.js"></script>
    
</body>
</html>
