<%@ page import="com.insigma.siis.local.module.task.taskzw20.TaskZw20VS,oracle.sql.CLOB,java.util.*"%>

<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>附件材料信息</title>
<odin:head />   
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/task/taskzw20/taskzw20.js"></script>
</head>
<body>
<table border="0" id="table1" align="center"   cellpadding="0" cellspacing="0" >
	<tr> 
 		<td > <odin:button text="打印(<U>P</U>)" handler ="doPrint"  /> 
	</tr>
</table>
<odin:hidden property="aaz308" />

<div id="maxdiv" class="maxdiv"></div>
 
<%
    String aaz308 = request.getParameter("aaz308");
    TaskZw20VS aa= new TaskZw20VS();
	List<HashMap> list = aa.querycailiao(aaz308);
	for (int i = 0; i < list.size(); i++) {
		String str = list.get(i).get("attachpath").toString();
		if (str.toLowerCase().endsWith(".pdf")){
			%> 	
			<embed src="<%=str %>" type="application/pdf"  width="100%" height="100%" >
		<%}else{ %>  
         <img src="<%=str %>"  width="100%" height="100%" />
 
<%}
	}
%> 
</body>

<script>

Ext.onReady(function(){
	document.all.aaz308.value='<%=request.getParameter("aaz308")%>';
	var aaz308 = document.all.aaz308.value;
	//query();
	});

function query(){
       var aaz308 = document.all.aaz308.value;
       var sql=" Select b.Attachpath From Zw_8043 a, Suffinfolist b Where a.Projid = b.Projid And a.Aaz308 = '"+aaz308+"'";
       var params = {};
       params.querySQL = sql;
       params.sqlType = "SQL";
       var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
       var data = odin.ext.decode(req.responseText).data.data; 
       var div5 = document.getElementById("maxdiv");
		if(data!=null&&data.length>0){
			div5.style.height = "100%";
			div5.style.width ="100%";	
			for (var i=0;i<data.length;i++){
				var br=document.createElement("br");
				div5.appendChild(br);
				var aImg=document.createElement("img");
				//生成a标签，可以添加图片点击查看原图的效果,也可以不添加，个人随意
	            var a=document.createElement("a");
	            aImg.src =data[i].attachpath;
	           //将生成的标签插入到它们的父元素中
	            a.appendChild(aImg);
 //	            frag.appendChild(a);
	            a.href = aImg.src;
	            div5.appendChild(a);
			}
        }else{
        	div5.style.display="none";
        }
}
</script>
</html>


