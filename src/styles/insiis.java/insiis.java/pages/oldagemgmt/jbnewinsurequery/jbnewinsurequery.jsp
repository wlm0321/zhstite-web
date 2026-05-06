<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>居保参保查询</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="jbnewinsurequery.js"></script>
<script type="text/javascript" src="getpeopleStub.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

</head>

<body>

<tags:SysParam/>
<table width="98%" align="center">

		<odin:groupBox title="查询条件">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
	   			<odin:select property="ywlx" editor="false" data="['1', '新参保'],['2', '二次审核']" label="类型" colspan="2"></odin:select>
	      		<odin:dateEdit property="aae041" label="操作时间" size="25" format="Ymd" onchange="checkAae041(this)"/>
				<td nowrap>---</td>
				<odin:dateEdit property="aae042" size="25" format="Ymd" onchange="checkAae042(this)"/>
   			</tr>
   			<tr>
	   			<odin:select property="aab301" label ="所属行政区" codeType ="AAB301" filter ="aaa102 in('330402','330403','330411')"></odin:select>
				<odin:textEdit property="aab004" label ="所属镇区" size ="25"></odin:textEdit>
				<odin:select property="aaz289" label ="缴费档次" codeType ="AAZ289" filter ="aaa102 in('1201','1202','1203','1204')"></odin:select>
			</tr>
			<tr>
				<odin:select property="aac013" label ="户口性质" codeType ="AAC013" filter ="aaa102 in ('2','3')"></odin:select>
				<odin:select property="eac068" label ="人员类别" codeType ="Eac068" ></odin:select>
				<odin:dateEdit property="aae002" label="业务期" size="25" format="Ym" onchange="checkAae002"/>
			</tr>
			<tr>
				<odin:textEdit property="operatorname" label ="经办人姓名" size ="25"></odin:textEdit>
				  <td><odin:button text="查询"  handler="query"/></td> 
			</tr>
			</table>
		</odin:groupBox> 

<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		 			<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac068" codeType="EAC068" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:grid property="grid1" autoFill="false" title="居保人员信息" title="待审核列表--双击查看详情"  topBarId="myToolBar1"  rowDbClick="getOpsenoInfo" width="778"  height="500">
<odin:gridJsonDataModel>
	<odin:gridDataCol name = "aac001" />
	<odin:gridDataCol name = "aac003"/>
	<odin:gridDataCol name = "aae135"/>	
	<odin:gridDataCol name = "aac006"/>
	<odin:gridDataCol name = "aac013"/>
	<odin:gridDataCol name = "aaz289"/>
	<odin:gridDataCol name = "eac068"/>	
	<odin:gridDataCol name = "eab009"/>
	<odin:gridDataCol name = "aab004"/>
	<odin:gridDataCol name = "opseno"/>
	<odin:gridDataCol name = "eab030" />	
	<odin:gridDataCol name="operatorname" isLast = "true"/>	
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	 <odin:gridColumn  header ="人员ID" dataIndex ="aac001" hidden="true" width = "80" />
	 <odin:gridColumn  header = "姓名" dataIndex = "aac003" width = "60"  />
	 <odin:gridColumn  header = "身份证号码" dataIndex = "aae135" width = "120" />
	 <odin:gridColumn  header = "出生日期" dataIndex = "aac006" width = "80"  />
	 <odin:gridColumn  header = "参保单位" dataIndex = "aab004" width = "150"  />
	 <odin:gridColumn  header = "户口性质" dataIndex = "aac013" codeType="AAC013" editor="select" edited="false" width = "50"  />
	 <odin:gridColumn  header = "缴费档次" dataIndex = "aaz289" codeType="AAZ289" editor="select"  edited="false" width = "150"  />
	 <odin:gridColumn  header = "人员类别" dataIndex = "eac068" codeType="EAC068" editor="select"  edited="false" width = "80"  />
	 <odin:gridColumn  header = "镇/街道" dataIndex = "eab009" codeType="EAB009" editor="select"  edited="false" width = "80"  />
	 <odin:gridColumn  header = "日志ID" dataIndex = "opseno" hidden="true" width = "80"  />
	 <odin:gridColumn  header = "社区/村" dataIndex = "eab030" codeType="EAB030" editor="select"  edited="false" width = "80"  />
 	 <odin:gridColumn  header = "经办人" dataIndex = "operatorname" width = "80" isLast = "true" /> 
 </odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
</table>	
<script>
	Ext.onReady(function(){		
	});
</script>
</body>
</html>

