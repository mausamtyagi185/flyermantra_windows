<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="/struts-tags"  prefix="s"%>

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
 
<link href="assets/css/custom.css" rel="stylesheet" />

<script type="text/javascript">
       $(function(){
    	 
		$('#imgid').Jcrop({
			onChange: showCoords,
			onSelect: showCoords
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
    	   
			scrollToElement($('#scroll-to'));
			
			$('#cropImage').click(function(){
				if(checkCoords()){	
					$('#croppedImage').attr('action', 'saveMerchantCroppedItem');
					$('#cropImage').submit(function(){
					});	
				 }
	          });
			
			$('#fullSize').click(function(){
				   removeElements();
				   $('#croppedImage').attr('action', 'saveMerchantFullSizeCroppedItem').submit();
				  
			});
			
			$('#delete').click(function(){
				   removeElement();
				   $('#croppedImage').attr('action', 'deleteMerchantCroppedItem').submit();
				  
			});
			
			$('#back').click(function(){
				   removeAllElements();
				   $('#croppedImage').attr('action', 'backToMerchantFlyers').submit();
				  
			});
			
       });
    </script>
 
<script>
function removeElement(){
	$("#itemName").remove();
	$("#brand").remove();
	$("#price").remove();
	$("#discount").remove();	
}
function removeElements(){
	$('#x').remove();
	$('#y').remove();
	$('#x2').remove();
	$('#y2').remove();
	$('#w').remove();
	$('#h').remove();   
	$("#itemName").remove();
	$("#brand").remove();
	$("#price").remove();
	$("#discount").remove();	
}

function removeAllElements(){
	$('#merchantId').remove();
	$('#flyerId').remove();
	$('#categoryName').remove();
	$('#validFrom').remove();
	$('#validTo').remove();
	$('#url').remove();   
	$("#path").remove();
	$('#x').remove();
	$('#y').remove();
	$('#x2').remove();
	$('#y2').remove();
	$('#w').remove();
	$('#h').remove();   
	$("#itemName").remove();
	$("#brand").remove();
	$("#price").remove();
	$("#discount").remove();	
}

function validate()
{
	var price=document.getElementById("price").value;
	var discount=document.getElementById("discount").value;
	if(parseInt(discount)>=parseInt(price))
		{
		alert("Discount should not be greater than price");
		return false;
		}
	return true;
}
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
                    <h2>Crop Item</h2>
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
				                    <img id="imgid" src="${pageContext.request.contextPath}/<s:property value='item.url'/>"/>
				                    
				                    <s:iterator value="itemDetailsList" var="list">
				                    <div id="block" style="display:block; width:<s:property value="#list.width"/>px; height:<s:property value="#list.height"/>px; left: <s:property value="#list.xcoordinate"/>px; top: <s:property value="#list.ycoordinate"/>px; position: absolute; "></div>
				                    </s:iterator>
				                    
				                    </div>
				
				                    <br/>
						            <center>
						            <form  method="post" id="croppedImage">
									<input type="hidden" name="item.merchantId" id="merchantId" value="<s:property value='item.merchantId'/>"/>
						            <input type="hidden" name="item.flyerId" id="flyerId" value="<s:property value='item.flyerId'/>" />
						            <input type="hidden" name="item.categoryName" id="categoryName" value="<s:property value='item.categoryName'/>" />
						            <input type="hidden" name="item.validFrom" id="validFrom" value="<s:property value='item.validFrom'/>"/>
						            <input type="hidden" name="item.validTo" id="validTo" value="<s:property value='item.validTo'/>"/>
						            <input type="hidden" name="item.url" id="url" value="<s:property value='item.url'/>"/>
						            <input type="hidden" name="item.path" id="path" value="<s:property value='item.path'/>"/>
									<input type="hidden" name="item.width"  id="w"/>
									<input type="hidden" name="item.height" id="h"/>
									<input type="hidden" name="item.xcoordinate"  id="x"/>
									<input type="hidden" name="item.ycoordinate" id="y"/>
									<input type="hidden" name="item.x1coordinate"  id="x2"/>
									<input type="hidden" name="item.y1coordinate" id="y2"/>
									<table>
									<tr><td><label>Name&nbsp;&nbsp;</label></td><td><input type="text" id="itemName" name="item.itemName" placeholder="Enter Product Name" required/></td>
									<td><label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Brand</label></td><td><input type="text" id="brand" name="item.brand" placeholder="Enter Brand Name" required/></td></tr>
									<tr><td>&nbsp;</td><td></td><td></td><td></td></tr>
									<tr><td><label>&nbsp;&nbsp;Price</label></td><td><input type="number" maxlength="10" id="price" name="item.price" placeholder="Enter Numbers Only" required/></td>
									<td><label>&nbsp;&nbsp;Discount&nbsp;&nbsp;</label></td><td><input type="number" maxlength="10" id="discount" name="item.discount" placeholder="Enter Numbers Only" required/></td></tr>
									<tr><td>&nbsp;</td><td></td><td></td><td></td></tr>
									<tr><td><label>Tag Names &nbsp;</label></td><td colspan="3"><input type="text" style="width:400px;" placeholder="Enter All Tag Names Seperated by Comma ( , )" pattern="^[a-zA-Z_][ ,a-zA-Z0-9]*[a-zA-Z0-9_]$" name="item.tagNames"/></td></tr>
									</table><br>
									<input type="submit" id="cropImage" value="Crop Image" class="btn btn-primary" onclick="return validate();" />&nbsp;&nbsp;&nbsp;<input type="submit" id="delete" value="delete" class="btn btn-primary"/>&nbsp;&nbsp;&nbsp;<input type="submit" id="fullSize" value="Full Size" class="btn btn-primary"/>&nbsp;&nbsp;&nbsp;<input type="submit" id="back" value="Back" class="btn btn-primary"/>
									</form><br>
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
