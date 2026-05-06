<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>参数维护查询模块</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InjuryQuerys.js"></script>
<script type="text/javascript" src="getqueryStub.js"></script>
<script type="text/javascript" src="selectLc02Stub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/injuryquery/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height:0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询" handler="get"/>
		<odin:buttonForToolBar  text="清屏" handler="clear"/>	
		<odin:buttonForToolBar isLast="true" text="保存"  handler="save"/>
	</odin:toolBar>
	
<odin:groupBox title="参数维护查询信息" >
		<table border="0" id="myform1"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr >
				<odin:select property="elc303" label="类别" codeType="ELC303" required="false"></odin:select>
				<odin:select property="elc306" label="补助类别" codeType="ELC306" required="false"></odin:select>
				<odin:textEdit property="elc307" label="金额" required="false"></odin:textEdit>
			</tr>
			<tr>
				<odin:dateEdit property="elc304" label="起始年月" format="Ym" required="false"></odin:dateEdit>
				<odin:dateEdit property="elc305" label="截止年月" format="Ym" required="false"></odin:dateEdit>
			</tr>		
		</table>

</odin:groupBox>
	<odin:gridSelectColJs name="elc303" codeType="ELC303"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="elc306" codeType="ELC306"></odin:gridSelectColJs>
	<odin:grid property="lc02" width="780" height="300" rowDbClick="doubleclick" title="参数维护查询信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="elc303"></odin:gridDataCol>
			<odin:gridDataCol name="elc304"></odin:gridDataCol>
			<odin:gridDataCol name="elc305"></odin:gridDataCol>
			<odin:gridDataCol name="elc306"></odin:gridDataCol>
			<odin:gridDataCol name="elc307"></odin:gridDataCol>
			<odin:gridDataCol name="elc308" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="elc303"  width="120" header="类型" editor="select" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="elc304" width="100" header="起始时间" ></odin:gridColumn>
			<odin:gridColumn dataIndex="elc305" width="100" header="结束时间" ></odin:gridColumn>
			<odin:gridColumn dataIndex="elc306" width="100" header="内容" editor="select" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="elc307" width="100" header="金额"></odin:gridColumn>
			<odin:gridColumn dataIndex="elc308" hidden="true" width="100" header="序列号"isLast="true"></odin:gridColumn>	
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
	</odin:form>
</odin:base>
</body>
</html>

