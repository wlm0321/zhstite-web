<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银行账户信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="bankaccountinformationModify.js"></script>

	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<table>
		<tr>
		  <odin:textEdit property="aaz216" label="流水号" size="16" required="true" />
	      <td align="right" colspan="1"><odin:button
			text="查询(<U>Q</U>)" handler="query" /></td>
		</tr>
	</table>
	<odin:form action="/com/insigma/siis/local/module/maternitymgmt/bankaccountinformationmodify/SaveAction.do?method=save"
					method="post">
	<table width="98%" align="center">
		<tr>
			<td><odin:groupBox title="银行账号信息">
				
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
						    <odin:hidden property="aaz002"  />
							<odin:select property="aae008" label="银行类型" size="18" codeType="AAE008" />
							<odin:textEdit property="aae009" label="开户名" size="30" />
							<odin:textEdit property="aae010" label="银行账号" size="22" />
						</tr>
					</table>			
			</odin:groupBox></td>
		</tr>
	</table>
	</odin:form>

	<odin:gridWithPagingTool property="list" width="790" height="400"
		autoFill="false" rowDbClick="doDbClick" sm="row" title=""
		url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
		    <odin:gridDataCol name="aaz002" />
			<odin:gridDataCol name="aae008" />
			<odin:gridDataCol name="aae009" />
			<odin:gridDataCol name="aae010" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		    <odin:gridColumn header="主键" width="50" dataIndex="aaz002"  hidden="true"
               edited="false"/>
			<odin:gridColumn header="银行类型" width="80" dataIndex="aae008"
				editor="text" edited="false" />
			<odin:gridColumn header="开户名" width="200" dataIndex="aae009"
				editor="text" edited="false" />
			<odin:gridColumn header="银行账号" width="160" dataIndex="aae010"
				editor="text" edited="false" isLast="ture" />
		</odin:gridColumnModel>
	<odin:gridJsonData>
	{
        data:[]
    }
     </odin:gridJsonData>
	</odin:gridWithPagingTool>

</odin:base>
</body>
</html>
<tags:SysParam />

