<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(s.getSysdate());
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民医疗基金到账</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedTownFund.js"></script>
<script type="text/javascript" src="getRuralMedTownFundStub.js"></script>
</head>
<body>
<odin:base>
	<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedtownfund/SaveAction.do?method=save" method="post">
		<br><table><tr><td height="8"></td></tr></table>
		<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar isLast="true" text="到账(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:groupBox title="基金到账">
			<table>
  				<tr>
					<odin:select property="eab009" label="镇街" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'"></odin:select>
					<odin:dateEdit property="aae079" label="到账日期" value="<%=date%>" readonly="true"></odin:dateEdit>
				</tr>
			</table>
		</odin:groupBox>
		<div id="div_grid1"></div>
		<odin:toolBar property="myToolBar">
  			<odin:separator />
  			<odin:buttonForToolBar text="全选" iconCls="remove"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  			<odin:separator />
  			<odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
		</odin:toolBar> 
		<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
		<odin:editgrid property="ac46" height="400" width="782" title="未到账" topBarId="myToolBar" applyTo="div_grid1">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="eab009"></odin:gridDataCol>
				<odin:gridDataCol name="aae022"></odin:gridDataCol>
				<odin:gridDataCol name="aae024"></odin:gridDataCol>
				<odin:gridDataCol name="aae026"></odin:gridDataCol>
				<odin:gridDataCol name="aae028" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn dataIndex="check" header="选择" editor="checkbox" width="40" edited="true"></odin:gridColumn>
				<odin:gridColumn dataIndex="eab009" header="镇街" editor="select" width="140" ></odin:gridColumn>
				<odin:gridColumn dataIndex="aae022" header="个人缴纳总额" width="140"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae024" header="市补助总额" width="140"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae026" header="镇补助总额" width="140"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae028" header="市补助个人总额" width="140" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{data:[]}
			</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>
</odin:base>
</body>
</html>

