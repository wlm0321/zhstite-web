<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
  
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RevokeDown.js"></script>
<script type="text/javascript" src="downAe86Stub.js"></script>
<script type="text/javascript" src="seleAe86Stub.js"></script>
</head>
<body> 
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="查询(<u>S</u>)"  handler="tj" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/transfer/revoke/Save2Action.do?method=save2" method="post">
<odin:groupBox title="查询条件">
	<table>
		<tr>
			<odin:textEdit property="aaz341" label="业务流水号"></odin:textEdit>
			<odin:textEdit property="aaz345" label="原业务流水号"></odin:textEdit>
			<odin:textEdit property="aac002" label="社会保障号"></odin:textEdit>
		</tr>
		<tr>	
			<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
			<odin:select property="aac004" label="性别" codeType="AAC004"></odin:select>
			<odin:select property="aae140" label="险种类型" codeType="AAE140"></odin:select>
		</tr>
		<tr>
			<odin:select property="lxhlx" label="业务类型" codeType="BPTCXLX" required="true"></odin:select>
			<odin:select property="aae158" label="处理状态" codeType="AAE158"></odin:select>
			<odin:select property="aab301" label="转出地行政区划" codeType="AAA027"></odin:select>		
		</tr>
		<tr>
			<odin:select property="aab299" label="转入地行政区划" codeType="AAA027"></odin:select>
			<odin:select property="flag" label="查询范围" codeType="BPTFLAG"></odin:select>
			<odin:hidden property="str"/>
			<odin:hidden property="str2"/>
		</tr>
	</table>
</odin:groupBox>
</odin:form>
<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="全选" handler="seleAll"  ></odin:buttonForToolBar>
				<odin:buttonForToolBar text="下载" handler="download" isLast="true" ></odin:buttonForToolBar>				
</odin:toolBar>
<odin:gridSelectColJs name="aab301f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab299f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae803f" codeType="AAE803" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" topToolBar="myToolBar"
			width="780" height="470" pageSize="50" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz341f" />
		<odin:gridDataCol name="aab301f" />
		<odin:gridDataCol name="aab299f" />
		<odin:gridDataCol name="aae803f" />
		<odin:gridDataCol name="aaz345f" />
		<odin:gridDataCol name="aae186f" />
		<odin:gridDataCol name="aae011f" />
		<odin:gridDataCol name="aae036f" />
		<odin:gridDataCol name="ae86baowen" />
		<odin:gridDataCol name="aae013f" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
		<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="100"/>
		<odin:gridColumn  header="上传方行政区划代码" dataIndex="aab301f" editor="select" codeType="AAA027" width="100"/>
		<odin:gridColumn  header="接收方行转去划代码" dataIndex="aab299f" editor="select" codeType="AAA027" width="100"/>
		<odin:gridColumn  header="业务环节" dataIndex="aae803f" editor="select" codeType="AAE803" width="80"/>
		<odin:gridColumn  header="原业务的系统跟踪流水号" dataIndex="aaz345f"  width="80"/>
		<odin:gridColumn  header="原因" dataIndex="aae186f" width="80"/>
		<odin:gridColumn  header="经办人" dataIndex="aae011f" width="80"/>
		<odin:gridColumn  header="经办时间" dataIndex="aae036f" width="80"/>
		<odin:gridColumn  header="历ae85报文" dataIndex="ae86baowen" width="80" hidden="true"/>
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

