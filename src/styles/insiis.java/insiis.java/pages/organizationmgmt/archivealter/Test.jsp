<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Test.js"></script>
<script type="text/javascript" src="getAab030Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/archivealter/SaveAction.do?method=save"
		method="post">
		<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
	    <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" 
				iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="提交(<U>S</U>)" handler="submit"
				iconCls="iconToolBarBtnSave" isLast="true" />
		</odin:toolBar>
		<odin:groupBox title="查询条件">
		<tr>
			<td >
				<table>
					<tr>
					<td>&nbsp;&nbsp;</td>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
					dispWidth="515" selectFailure="orgSearch" label="单位查询" />
					</tr>
				</table>
				</td>
		</tr>
		</odin:groupBox>
        	<table width="100%" border="0" cellpadding="0" cellspacing="1">
				<tr>
					<odin:textEdit property="aaz001_" label="单位内码" />
					<odin:textEdit property="aab030"  label="税号"  />
				</tr>
			</table>	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	
});

</script>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

