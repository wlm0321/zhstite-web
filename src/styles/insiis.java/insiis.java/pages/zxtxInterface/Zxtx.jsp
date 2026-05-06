<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<meta charset="utf-8">
<title>联合奖惩</title>
<link rel="stylesheet" href="index.css">
<script src="js/jquery.min.js"></script>
<script src="js/slide.js"></script>
<script src="ZxtxPljkcxStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script>
	
	var oweData = window.dialogArguments;
	function aaa(){
	   var aab004=oweData[0];//document.getElementById("aab004").innerHTML;//innerHTML outerText innerText
	   ZxtxPljkcx(aab004,getAb02InfoSuccess,null);
	}
	function getAb02InfoSuccess(response){
	   document.getElementById("name").innerHTML = response.data.name;  
	   document.getElementById("uscc").innerHTML = response.data.uscc;  
	   document.getElementById("score").innerHTML = response.data.score; 
	   document.getElementById("rank").innerHTML = response.data.rank; 
	   document.getElementById("info").innerHTML = response.data.info;
	   document.getElementById("policyname").innerHTML = response.data.policyname;
	   document.getElementById("urlaaa").href = response.data.url;
	   
	}
	
	function xianshi(){
	   document.getElementById("popup").style.visibility="visible";
	}
	function yingcang(){
	   document.getElementById("popup").style.visibility="hidden";
	}
	
	function dijiaoclose(){
		alert("接口反馈成功！");
		window.close();
	}
	
	function guanbiclose(){
	   alert("系统已自动反馈！");
		window.close();
	}
	 
</script>
</head>
<body class="lhjc_bj" onload="aaa()">
<odin:base>
<div class="lhjc_main">
<table class="lhjc_table">
<tbody><tr>
<td>

<div class="lhjc_logo">
<img src="img/logo.png">
</div>
<div class="lhjc_message">

<div class="lhjc_mes">
<table style="width:100%;border:0px;">
<tbody><tr>
<td>
<p class="major"><span class="img"><img src="img/zj1.png" class="zj_gs"></span>
<span class="subhead"  ><label id="name"></label></span><span class="file"><a id="urlaaa" href="#" >查看企业信用档案</a></span></p>
<p class="minor"><label id=uscc></label></p>
<td></tr>
</tbody></table>
</div>

<div class="lhjc_mes">
<table style="width:100%;border:0px;">
<tbody><tr>
<td>



<p class="major"><span class="img"><img src="img/zj2.png" class="zj_ts"></span>
<span class="subhead">重要提示</p>
<p class="minor"><img src="img/zj4.png"><label id=score></label><img src="img/zj5.png" id="zj_cue" onmouseover="xianshi()" onmouseout="yingcang()"><label id=rank></label></p>
<p class="minor"><img src="img/zj4.png"><label id=info></label></p>
<td></tr>
</tbody></table>
</div>
<div id="popup">
<P>900分以上，优秀</P>
<P>800至899分，良好</P>
<P>700至799分，中等</P>
<P>699分以下，较差</P>
</div>

<div class="lhjc_prompt">
<table style="width:100%;border:0px;">
<tbody><tr>
<td>
<p class="major"><span class="img"><img src="img/zj3.png" class="zj_cs"></span>
<span class="subhead">信用措施</span><span class="file"><a href="">查看本部门激励措施</a></span> </p>
<p class="tip">根据<label id=policyname>等，建议采取以下措施</label></p>
<p class="tip"><input class="" name="cs" type="radio" value="" checked>
<span class="status">正常办理</span></p>
</div>
<center>
<button style="width:130px;" onclick="dijiaoclose()" type="button" id="tt" class="lhjc_btn">提交</button>
<button style="width:130px;" onclick="guanbiclose()" type="button" id="dd" class="lhjc_btn">关闭</button>
</center>
<td></tr>
</tbody></table>
</div>

</div>
</td>
</tr>
</tbody></table>
</div>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 

