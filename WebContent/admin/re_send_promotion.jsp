<%@ page language="java" contentType="text/html; charset=UTF-8"%>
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
    <!--[if IE 6]><link rel="stylesheet" type="text/css" href="css/ie6.css" media="screen" /><![endif]-->
    <!--[if IE 7]><link rel="stylesheet" type="text/css" href="css/ie.css" media="screen" /><![endif]-->
    <link href="${pageContext.request.contextPath}/css/fancy-button/fancy-button.css" rel="stylesheet" type="text/css" />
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
    <script src="${pageContext.request.contextPath}/js/setup.js" type="text/javascript"></script>
    <!-- Load TinyMCE -->
    <script src="${pageContext.request.contextPath}/js/tiny-mce/jquery.tinymce.js" type="text/javascript"></script>
    <script type="text/javascript">

        $(document).ready(function () {
			setSidebarHeight();
			setDatePicker('#date-picker1, #date-picker2'); 
			
		});
    </script>
    

</head>
<body>
    <div class="container_12">
         <%@include file="menu.jsp" %>
        <div class="grid_8">
            <div class="box round first">
                 <h2>
                    Re-Send Promotion</h2>
                <div class="block ">
                    <form action="reSendPromotion" id="promotion" method="post">
                    <table class="form">
                    <tr>
                            <td>
                                <label>
                                    Title</label>
                            </td>
                            <td>
                            <input type="hidden" name="promotion.id" value="<s:property  value="promotionInfoList[0].id"/>"/>
                            <input type="hidden" name="promotion.flyerId" value="<s:property  value="promotionInfoList[0].flyerId"/>"/>
                            <input type="hidden" name="promotion.name" value="<s:property  value="promotionInfoList[0].name"/>"/>
                            <input type="text" name="promotion.title" placeholder="Enter Title" value="<s:property  value="promotionInfoList[0].title"/>" required/>

                            </td>
                        </tr>
                      
                        <tr>
                            <td>
                                <label>
                                    Messages</label>
                            </td>
                            <td>
                           <textarea rows="5" cols="17" name="promotion.msg" placeholder="Enter Message" required><s:property  value="promotionInfoList[0].msg"/></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    Promotion Image</label>
                            </td>
                            <td> 
                             <input type="hidden" name="promotion.url" value="<s:property  value="promotionInfoList[0].url"/>"/>
                             <input type="hidden" name="promotion.path" value="<s:property  value="promotionInfoList[0].path"/>"/>
                             <img id="logo" src="<s:property  value="promotionInfoList[0].url"/>" alt="image"  style="height:50px;width:50px;"/>
                            </td>
                        </tr>
                      
                        <tr>
                        <td></td>
                            <td> 
                            <button class="btn btn-black"/>Send Promotion</button>
                             </td>
                        </tr>
                        

                    </table>
                   </form>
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
