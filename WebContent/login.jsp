<!DOCTYPE html>
<%@taglib uri="/struts-tags"  prefix="s"%>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>FlyerMantra</title>
	<!-- BOOTSTRAP STYLES-->
    <link href="assets/css/bootstrap.css" rel="stylesheet" />
     <!-- FONTAWESOME STYLES-->
    <link href="assets/css/font-awesome.css" rel="stylesheet" />
        <!-- CUSTOM STYLES-->
    <link href="assets/css/custom.css" rel="stylesheet" />
     <!-- GOOGLE FONTS-->
   <link href='http://fonts.googleapis.com/css?family=Open+Sans' rel='stylesheet' type='text/css' />

</head>
<body>
    <div class="container">
        <div class="row text-center ">
            <div class="col-md-12">
                <br /><br />
                <h2> FlyerMantra User Login : Login</h2>
               
                <h5>( Login yourself to get access )</h5>
                
                 <br />
                                 
            </div>
        </div>
         <div class="row ">
               <s:if test="%{getResult()!=null}">
                          <span style="color:red;font-size:14px;margin-left:120px;"><s:property value="result"/></span><br><br>
                            </s:if> 
                  <div class="col-md-4 col-md-offset-4 col-sm-6 col-sm-offset-3 col-xs-10 col-xs-offset-1">
                        <div class="panel panel-default">
                            <div class="panel-heading">
                        <strong>   Enter Details To Login </strong>  
                            </div>
                            <div class="panel-body">
                                <form role="form" action="LoginUser" method="post">
                                       <br />
                                     <div class="form-group input-group">
                                            <span class="input-group-addon"><i class="fa fa-tag"  ></i></span>
                                            <input type="text" class="form-control" placeholder="Your Username " name="seller.userName" value="<s:if test="%{getUserId()!=null}"><s:property value="userId"/></s:if>"/>
                                        </div>
                                                                              <div class="form-group input-group">
                                            <span class="input-group-addon"><i class="fa fa-lock"  ></i></span>
                                            <input type="password" class="form-control"  placeholder="Your Password" name="seller.userPassword" value="<s:if test="%{getPassword()!=null}"><s:property value="password"/></s:if>"/>
                                        </div>
                                      <div class="form-group">
                                            <label class="checkbox-inline">
                                                <input type="checkbox" name="rememberMe" value="true" <s:if test="%{getUserId()!=null && getPassword()!=null}">checked</s:if> /> Remember me
                                            </label>
                                            <span class="pull-right">
                                                   <a href="#" >Forget password ? </a> 
                                            </span>
                                     </div>
                                    
                                   <input type="submit" value="signIn"/>
                                    <hr />
                                    Not register ? <a href="signup.jsp" >click here </a> 
                                  </form>
                            </div>
                               <center><h1 style="color:red; font-size:15px;"><s:property value="#session.errorMsg"/> </h1> </center>
                           
                        </div>
                    </div>
                
                
        </div>
    </div>


    <!-- SCRIPTS -AT THE BOTOM TO REDUCE THE LOAD TIME-->
    <!-- JQUERY SCRIPTS -->
    <script src="assets/js/jquery-1.10.2.js"></script>
      <!-- BOOTSTRAP SCRIPTS -->
    <script src="assets/js/bootstrap.min.js"></script>
    <!-- METISMENU SCRIPTS -->
    <script src="assets/js/jquery.metisMenu.js"></script>
      <!-- CUSTOM SCRIPTS -->
    <script src="assets/js/custom.js"></script>
   
</body>
</html>
