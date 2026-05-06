<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保征缴一次性支付</title>
<odin:head/>
<script type="text/javascript" src="quxiStub.js"></script>
<script type="text/javascript">
function aaa(){
quxi();
}
</script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<input type="button" value="1111111" onclick="aaa()">

</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

<!--
<html>
<head>
<title>Insert title here</title>
<style>
*{margin:0px; padding: 0px;}
#div_1_1{ width: 102%;
	   height:100%;
	   border-color: red;
	   border-style: solid;
	   border-width: 1px;
	  
}
#div_2_1{ width: 25%;
	   height:100%;
	   border-color: red;
	   border-style: solid;
	   border-width: 0px;
	   left:0px;
	   top:0px;
	   position: absolute;
}
#div_2_2{ width: 55%;
	   height:100%;
	   border-color: red;
	   border-style: solid;
	   border-width: 0px;
	   border-top:0px;
	   border-right:0px;
	   top:0px;
	   left:25%;
	   position: absolute;
}#div_2_3{ width: 20%px;
	   height:100%;
	   border-color: red;
	   border-style: solid;
	   border-width: 0px;
	   left:80%;
	   top:0px;
	   position: absolute;
}
#div_3_1{ width: 100%;
	   height:8%;
	   border-color: red;
	   border-style: solid;
	   border-width: 1px;
	   border-bottom:0;
	   border-top:0;
	   top:0px;
	   left:0px;
	   position: absolute;
}
#div_3_2{ width: 100%;
	   height:55%;
	   border-color: red;
	   border-style: solid;
	   border-width: 1px;
	   top:8%;
	   left:0px;
	   position: absolute;
}
#div_3_3{ width: 100%;
	   height:7%;
	   border-color: red;
	   border-style: solid;
	   border-width: 1px;
	   border-bottom:0;
	   border-top:0;
	   top:63%;
	   left:0px;
	   position: absolute;
}
#div_3_4{ width: 100%;
	   height:30%;
	   border-color: red;
	   border-style: solid;
	   border-width: 1px;
	   border-bottom:0;
	   top:70%;
	   left:0px;
	   position: absolute;
}
#ta1{
	width: 100%;
	height:99%;
	border-width: 0px;
}
#div_3_5{ width: 100%;  	
	  	  top:0px;
	  	  left:0px;
	  	 
	      	  
}
#div_3_6{ width: 100%;		  	 
}
#div_4_1{
		  width: 100%;
		  height:auto;	   
	  	  top:0px;
	  	  left:0px;
	  	  position: relative;
}
#div_4_3{
		  width: 100%;
		  height:auto;	   
	  	  top:0px;
	  	  left:0px;
	  	  position: relative;
}
#div_4_2{
	width: 100%;
	height:35%;
	display: none;
}
#div_4_4{
	width: 100%;
	height:35%;
	display: none;
}
#div_4_4{
	width: 20%;
	height:20%;
	display: none;
}
#img1{
	width:25px;
	height: 25px;
}
#img2{
	width:25px;
	height: 25px;
}
</style>
<script type="text/javascript" src="test.js"></script>
<script type="text/javascript" src="allfrendlistStub.js"></script>
<script type="text/javascript" src="allqunzuStub.js"></script>
<script type="text/javascript">
	window.onload= function (){
		var oDiv2_1=document.getElementById("div_2_1");
		var oDiv2_2=document.getElementById("div_2_2");
		var oDiv3_3=document.getElementById("div_3_3");
		oDiv3_3.style.height=oDiv3_3.offsetHeight+2+"px";
//		alert(oDiv2.offsetHeight);//521
		var oDiv3_5=document.getElementById("div_3_5");
		var oDiv3_6=document.getElementById("div_3_6");
		oDiv2_1.onclick=function (){
			
		}
		oDiv2_2.onclick=function (){
			
		}
		oDiv3_6.onclick=function (){			
			onClickDiv3_6();
		}
		oDiv3_5.onclick=function (){
			onClickDiv3_5();
		}
	}
	
</script>
</head>
<body>
	<div id="div_1_1">
		<div id="div_2_1">
			<div id="div_3_5">
				<div id="div_4_1">
					<img src="../../../img/more.png" id="img1" align="absmiddle"/><label id="lab1">我的好友</label>			
				</div>
				
				<div id="div_4_2">
					<ul id="ul1">
					</ul>
				</div>
			</div>
			<div id="div_3_6">
				<div id="div_4_3">
					<img src="../../../img/more.png" id="img2" align="absmiddle"/><label id="lab2">群组讨论</label>
				</div>
				<div id="div_4_4">
					<ul id="ul2">
					</ul>
				</div>
			</div>
		</div>
		<div id="div_2_2">
			<div id="div_3_1">
			</div>
			<div id="div_3_2">
			</div>
			<div id="div_3_3">
			</div>
			<div id="div_3_4">
				<textarea id="ta1"></textarea>
			</div>
		</div>
		<div id="div_2_3">
		</div>		
	</div>
	<div id="Div_1_2">
		
	</div>
<table height="100%" width="100%" border="1" bordercolor="blue" cellspacing="0px" style="border-collapse:collapse">
	<tr>
		<td colspan="2" width="100%" height="5%">
			<iframe id="ifr1" width="100%" height="100%" src="top.jsp">
			</iframe>
		</td>
	</tr>
	<tr  bordercolor="blue">
		<td rowspan="3" width="30%">
			<iframe id="ifr1" width="100%" height="100%" src="left.jsp" >
			</iframe>
		</td>
		<td width="69%">
			<iframe id="ifr2" width="100%" height="100%" src="main.jsp">
			</iframe>
		</td>
	</tr>
	<tr height="5%" bordercolor="blue">
		
		<td width="70%">
			<iframe id="ifr3" width="100%" height="100%" src="fuzhu.jsp">
			</iframe>
		</td>
	</tr>
	<tr height="26%" bordercolor="blue">
		
		<td width="70%">
			<iframe id="ifr3" width="100%" height="100%" src="inp.jsp"> 
			</iframe>
		</td>
	</tr>
</table>

</body>
</html>-->

