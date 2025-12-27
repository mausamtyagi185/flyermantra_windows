<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
    
        <!--Jquery UI CSS-->
    <link href="${pageContext.request.contextPath}/css/themes/base/jquery.ui.all.css" rel="stylesheet" type="text/css" />
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/jcrop/css/jquery.Jcrop.css" type="text/css" />
    <script src="${pageContext.request.contextPath}/js/jquery-1.6.4.min.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/jcrop/js/jquery.Jcrop.js"></script>
    <script src="${pageContext.request.contextPath}/js/setup.js" type="text/javascript"></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.core.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/jquery-ui/jquery.ui.datepicker.min.js" type="text/javascript"></script>
    
    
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
			setDatePicker('date-picker'); });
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
    <div class="container_12">
      
       <%@include file="menu.jsp" %>
   
         <div class="grid_10">
            <div class="box round first">
                
                    <h2>Create Thumbnail</h2>
                    <div class="block" id="scroll-to">

                    <div id="imgWrapper" style="height:400px; width:75%;overflow: scroll; position:relative">
                    <img id="imgid" src="<s:property value='flyer.url'/>"/>
                    
                    </div>

                    <br/>
            <center>
            <table>
            <tr><td>
            <form  method="post" id="croppedImage" action="saveThumbnail" onsubmit="return checkCoords();">
            <input type="hidden" name="flyer.merchantId" value="<s:property value='flyer.merchantId'/>" />
            <input type="hidden" name="flyer.flyerId" value="<s:property value='flyer.flyerId'/>" />
            <input type="hidden" name="flyer.url" value="<s:property value='flyer.url'/>"/>
            <input type="hidden" name="flyer.path" value="<s:property value='flyer.path'/>"/>
            <input type="hidden" name="thumbnail.width"  id="w"/>
			<input type="hidden" name="thumbnail.height" id="h"/>
			<input type="hidden" name="thumbnail.xcoordinate"  id="x"/>
			<input type="hidden" name="thumbnail.ycoordinate" id="y"/>
			<input type="submit" value="Create Thumbnail" class="btn"/>
			</form>
			</td><td>&nbsp;</td><td>
			<form  method="post" id="createThumbnail" action="saveFullSizeThumbnail">
            <input type="hidden" name="flyer.merchantId" value="<s:property value='flyer.merchantId'/>" />
            <input type="hidden" name="flyer.flyerId" value="<s:property value='flyer.flyerId'/>" />
            <input type="hidden" name="flyer.url" value="<s:property value='flyer.url'/>"/>
            <input type="hidden" name="flyer.path" value="<s:property value='flyer.path'/>"/>
			<input type="submit" value="Keep Original" class="btn"/>
			</form>
			</td></tr>
			</table>
			</center>
               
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
