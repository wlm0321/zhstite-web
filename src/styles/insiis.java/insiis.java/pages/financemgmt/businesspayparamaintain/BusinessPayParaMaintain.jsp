<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBk">
<title>业务类型支付方式参数维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BusinessPayParaMaintain.js"></script>
<script type="text/javascript" src="searchStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/financemgmt/businesspayparamaintain/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height:0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询" handler="get"/>
		<odin:buttonForToolBar  text="新增" handler="add"/>
		<odin:buttonForToolBar isLast="true" text="保存"  handler="save"/>
	</odin:toolBar>
	<odin:groupBox title="业务类型支付方式参数维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
  			<odin:textIconEdit property="dis_aaa121" size="80" readonly="true" label="业务类型" required="true" colspan="4" iconClick="openaaa121" invalidText="业务类型不能空"></odin:textIconEdit>
  			<odin:hidden property="aaa121" />
  			<odin:hidden property="ead186" value="0"/>
		</tr>
		<tr>
			<odin:select property="ead040" label="收支方式" codeType="EAD040" editor="false" invalidText="收支方式不能为空" required="true"></odin:select>
			<odin:textEdit property="ead017" label="显示序号" required="true" invalidText="显示序号不能为空"></odin:textEdit>	
		</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="ead040" codeType="EAD040"></odin:gridSelectColJs>
	<odin:grid property="ad27" width="780" height="320" rowDbClick="doubleclick" title="业务类型支付方式参数信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="ead186"></odin:gridDataCol>
			<odin:gridDataCol name="aaa121"></odin:gridDataCol>
			<odin:gridDataCol name="aaa121_s"></odin:gridDataCol>
			<odin:gridDataCol name="ead040"></odin:gridDataCol>
			<odin:gridDataCol name="ead017" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="ead186" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa121" header="业务类型" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa121_s" header="业务类型" width="400"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead040" header="收支方式" width="150" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead017" header="显示序号" width="100" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

