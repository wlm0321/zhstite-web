<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>  
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
	 <meta http-equiv="pragma" content="no-cache"> 
     <meta http-equiv="cache-control" content="no-cache"> 
     <meta http-equiv="expires" content="0">  
<title>Insert title here</title>
<%
response.setHeader("Pragma","No-cache");    
response.setHeader("Cache-Control","no-cache");    
response.setDateHeader("Expires", 0);   
%>  
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="reviewQuery.js"></script>
<script type="text/javascript" src="selectIC88Stub.js"></script>
</head>
<body> 
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="查询(<u>Q</u>)"  handler="tj" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>

<odin:groupBox title="查询条件">
	<table>
		<tr>
			<odin:textEdit property="aaz341" label="系统跟踪流水号"></odin:textEdit>
			<odin:textEdit property="aae408" label="申请表编号"></odin:textEdit>
			<odin:textEdit property="aac001" label="原个人编号"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aac002" label="社会保障号码"></odin:textEdit>
			<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
			<odin:textEdit property="aae030" label="开始日期" value="20170601"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae031" label="截至日期"></odin:textEdit>
			<odin:select property="aae158" label="处理状态" codeType="AAE158" value="0"></odin:select>
			<odin:select property="aab299" label="转出地行政区划" codeType="AAA027"></odin:select>
		</tr>
		<tr>
			<odin:select property="aab301" label="转入地行政区划" codeType="AAA027" value="330499"></odin:select>
			<odin:hidden property="str"/>
			<odin:hidden property="str2"/>
			<odin:hidden property="lxhlx" value="T0002"/>
		</tr>
	</table>
</odin:groupBox>  
<odin:gridSelectColJs name="aab301f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab299f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004f" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140f" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae241f" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae158f" codeType="AAE158" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae540f" selectData="['0','不受理'],['1','受理']" ></odin:gridSelectColJs>


<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" topToolBar="myToolBar"
			width="800" height="470" pageSize="50" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	<odin:gridDataCol name="aaz341f" />
	<odin:gridDataCol name="aab301f" />
			<odin:gridDataCol name="aab299f" />
			<odin:gridDataCol name="aae408f" />
			<odin:gridDataCol name="aae140f" />
			<odin:gridDataCol name="aae241f" />
		    <odin:gridDataCol name="aae540f" />
		    <odin:gridDataCol name="aae270f" />
		    <odin:gridDataCol name="aae360f" />
			<odin:gridDataCol name="aac003f" />
			<odin:gridDataCol name="aac004f" />
			<odin:gridDataCol name="aac002f" />
			<odin:gridDataCol name="aae036f" />
			<odin:gridDataCol name="aae158f" />
	        <odin:gridDataCol name="aae013f" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="150"/>
	<odin:gridColumn  header="转入行政区划代码" dataIndex="aab301f" editor="select" codeType="AAA027" width="150"/>
			<odin:gridColumn  header="转出行政区划代码" dataIndex="aab299f" editor="select" codeType="AAA027" width="150"/>
			<odin:gridColumn  header="申请表编号" dataIndex="aae408f" width="80"/>
			<odin:gridColumn  header="转出险种类型" dataIndex="aae140f" editor="select" codeType="AAE140" width="80"/>
			<odin:gridColumn  header="转入险种类型" dataIndex="aae241f" editor="select" codeType="AAE140" width="80"/>
			<odin:gridColumn  header="审核结果标识" dataIndex="aae540f" editor="select" selectData="['0','不受理'],['1','受理']" width="80"/>
		    <odin:gridColumn  header="联系函编号" dataIndex="aae270f" width="80"/>
			<odin:gridColumn  header="不受理原因" dataIndex="aae360f" width="80"/>
			<odin:gridColumn  header="姓名" dataIndex="aac003f" width="80"/>
			<odin:gridColumn  header="性别" dataIndex="aac004f" editor="select" codeType="AAC004" width="80"/>
			<odin:gridColumn  header="社会保障号" dataIndex="aac002f" width="80"/>
			<odin:gridColumn  header="经办时间" dataIndex="aae036f" width="80"/>
			<odin:gridColumn  header="业务状态" dataIndex="aae158f" width="80" hidden="true"/>
	        <odin:gridColumn  header="备注" dataIndex="aae013f" width="80" isLast="true"/>	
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

