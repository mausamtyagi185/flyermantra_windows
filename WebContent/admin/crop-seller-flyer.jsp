<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="/struts-tags"  prefix="s"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta http-equiv="content-type" content="text/html; charset=utf-8" />
    <title>Dashboard | Seller Portal</title>
    
    <script src="${pageContext.request.contextPath}/js/jquery-1.6.4.min.js" type="text/javascript"></script>
    
    <script type="text/javascript">
       $(document).ready(function () {
    	   $('#croppedImage').submit();
       });
    </script>
 
 </head>
<body>

            <form  method="post" id="croppedImage" action="saveCroppedImage">
			<input type="hidden" name="item.flyerId" value="<%=request.getParameter("flyerId")%>"/>
			<input type="hidden" name="item.merchantId" value="<%=request.getParameter("merchantId")%>"/>
            <input type="hidden" name="item.categoryName" value="<%=request.getParameter("categoryName")%>"/>
            <input type="hidden" name="item.validFrom" value="<%=request.getParameter("validFrom")%>"/>
            <input type="hidden" name="item.validTo" value="<%=request.getParameter("validTo")%>"/>
            <input type="hidden" name="item.url" value="<%=request.getParameter("url")%>"/>
            <input type="hidden" name="item.path" value="<%=request.getParameter("path")%>"/>
			</form>
			
</body>
</html>
