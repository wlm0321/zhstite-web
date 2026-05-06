<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
          
<%@page import="com.insigma.siis.local.business.transfer.util.DateFactory"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<% 
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
         
<odin:head/>
<odin:MDParam></odin:MDParam> 

<script type="text/javascript" src="cxlh.js"></script>
<script type="text/javascript">
	window.onload=function(){	
		var date = new Date();
	    var year = date.getFullYear();
	    var month = date.getMonth() + 1;
	    var month2=0;
	    var year2=0
	    var strDate2=0;
	    if(month==1){
	        month2=12;
	        year2=year-1;
	    }else{
	    	month2=month-1;
	    	year2=year;
	    }	    
	    var strDate = date.getDate();
	    if((month2==4||month2==6||month2==9||month2==11)&&strDate>30){
	    	strDate2=30;
	    }else if(month2==2&&(year2%400==0||(year2%100!=0&&year2%4==0))){
	    	strDate2=29;
	    }else if(month2==2&&(year2%4!=0&&year2%400!=0)){
	    	strDate2=28;
	    }else{
	    	strDate2=strDate;
	    }	    	
	    if (month >= 1 && month <= 9) {
	            month = "0" + month;
	    }
	    if (strDate >= 0 && strDate <= 9) {
	            strDate = "0" + strDate;
	    }
	    if (month2 >= 1 && month2 <= 9) {
	            month2 = "0" + month2;
	    }
	    if (strDate2 >= 0 && strDate2 <= 9) {
	            strDate2 = "0" + strDate2;
	    }
	    document.all.end.value=year+month+strDate;
	    document.all.begin.value=year2+month2+strDate2;
	    sele();
	}
</script>
</head>  
<body>    
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
	<tags:BasicEmpInfo onPersonSelected="doSelect"/>
   <odin:groupBox title="查询数据">
   <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
		<tr>
			<odin:dateEdit property="begin" label="业务时间起始"  format="Ymd"></odin:dateEdit>
			<odin:dateEdit property="end" label="业务时间结束" format="Ymd"></odin:dateEdit>
			<td><input type="button" value="查询" onclick="sele()"/></td>
			<odin:hidden property="aac001"/>
			<odin:hidden property="aaz001"/>
		</tr>
		<tr>
			<odin:textEdit property="aae011" label="操作员账号"></odin:textEdit>
			<odin:textEdit property="username" label="操作员姓名"></odin:textEdit>
			<odin:textEdit property="modname" label="操作模块名"></odin:textEdit>
		</tr>
		<tr>
			<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="240"/>
			<odin:textEdit property="describe" label="操作描述"></odin:textEdit>
		</tr>
	</table> 
	</odin:groupBox>
		<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	  			<odin:gridDataCol name="aae135"/> 
	 			<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aab001"/>
	  			<odin:gridDataCol name="aab004"/>
	  			<odin:gridDataCol name="aae011"/>
	  			<odin:gridDataCol name="username"/>
	  			<odin:gridDataCol name="modname"/>
	  			<odin:gridDataCol name="describe"/>
	  			<odin:gridDataCol name="functionid"/> 
			  	 <odin:gridDataCol name="aae036" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
	  			<odin:gridColumn  header="身份证" width="120"  dataIndex="aae135" edited="false"/>
	  			<odin:gridColumn  header="姓名" width="80" dataIndex="aac003"/>
				<odin:gridColumn  header="单位编码" width="60" dataIndex="aab001" />
	 			<odin:gridColumn  header="单位名称" width="120" dataIndex="aab004" />
	 			<odin:gridColumn  header="操作人员账号" width="80" dataIndex="aae011" />
	 			<odin:gridColumn  header="操作人员姓名" width="80" dataIndex="username" />
	 			<odin:gridColumn  header="操作模块名" width="100" dataIndex="modname" />
	 			<odin:gridColumn  header="业务描述" width="100" dataIndex="describe" />
	 			<odin:gridColumn  header="模块id" width="100" hidden="true" dataIndex="functionid" />	
				<odin:gridColumn  header="操作时间" width="130"  dataIndex="aae036"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
 
</odin:base>
</body>
</html>

