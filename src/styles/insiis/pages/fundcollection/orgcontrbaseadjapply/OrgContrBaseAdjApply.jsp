<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位缴费基数调整</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OrgContrBaseAdjApply.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/orgcontrbaseadjapply/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="计算(<U>J</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="单位信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
				<odin:select property="aab033" label="征收方式" codeType="AAB033" value="2" required="true" />
			</tr>
			<tr>
				<td colspan="2">						
					<table>
						<tr>
							<odin:dateEdit property="begin"
									label="起止年月" format="Ym" size="10" required="true"/>
							<td nowrap>--</td>
							<odin:dateEdit property="end" format="Ym" size="10" />
						</tr>
					</table>
				</td>
				<odin:textEdit property="eac084" label="缴费基数" onchange="setEac084()"></odin:textEdit>
				<td><odin:checkbox property="checked" label="是否调整当前基数" /></td>
				<odin:hidden property="eae013" />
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
	<odin:editgrid property="grid" autoFill="false" title="人员信息" width="782" height="360" topBarId="myToolBar" applyTo="div_grid1">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aae180"></odin:gridDataCol>
			<odin:gridDataCol name="eac084"></odin:gridDataCol>
			<odin:gridDataCol name="oldaaz157"></odin:gridDataCol>
			<odin:gridDataCol name="old"></odin:gridDataCol>
			<odin:gridDataCol name="old11aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="old11"></odin:gridDataCol>
			<odin:gridDataCol name="medaaz157"></odin:gridDataCol>
			<odin:gridDataCol name="med"></odin:gridDataCol>
			<odin:gridDataCol name="med22aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="med22"></odin:gridDataCol>
			<odin:gridDataCol name="med23aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="med23"></odin:gridDataCol>
			<odin:gridDataCol name="idleaaz157"></odin:gridDataCol>
			<odin:gridDataCol name="idle"></odin:gridDataCol>
			<odin:gridDataCol name="bearaaz157"></odin:gridDataCol>
			<odin:gridDataCol name="bear"></odin:gridDataCol>
			<odin:gridDataCol name="injureaaz157"></odin:gridDataCol>
			<odin:gridDataCol name="injure"></odin:gridDataCol>
			<odin:gridDataCol name="oldorg"></odin:gridDataCol>
			<odin:gridDataCol name="oldper"></odin:gridDataCol>
			<odin:gridDataCol name="medorg"></odin:gridDataCol>
			<odin:gridDataCol name="medper"></odin:gridDataCol>
			<odin:gridDataCol name="med22org"></odin:gridDataCol>
			<odin:gridDataCol name="med22per"></odin:gridDataCol>
			<odin:gridDataCol name="med23org"></odin:gridDataCol>
			<odin:gridDataCol name="med23per"></odin:gridDataCol>
			<odin:gridDataCol name="idleorg"></odin:gridDataCol>
			<odin:gridDataCol name="idleper"></odin:gridDataCol>
			<odin:gridDataCol name="bearorg"></odin:gridDataCol>
			<odin:gridDataCol name="injureorg" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn width="40" dataIndex="check" header="" edited="true" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac001" header="人员ID" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="80" dataIndex="eac001" header="社保编号"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="aac003" header="姓名"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="aae180" header="工资" hidden="true" edited="false" editor="text" ></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="eac084" header="基数" edited="true" editor="text" ></odin:gridColumn>
			<odin:gridColumn dataIndex="oldaaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="old" header="企业养老" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="old11aaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="old11" header="机关养老" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="medaaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="med" header="医疗" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="med22aaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="med22" header="公补" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="med23aaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="med23" header="城补" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="idleaaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="idle" header="失业" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="bearaaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="bear" header="生育" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="injureaaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="injure" header="工伤" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="oldorg" header="养老单位"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="oldper" header="养老个人"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="medorg" header="医疗单位"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="medper" header="医疗个人"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="med22org" header="公补单位"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="med22per" header="公补个人"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="med23org" header="城补单位"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="med23per" header="城补个人"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="idleorg" header="失业单位"></odin:gridColumn>
			<odin:gridColumn width="60" dataIndex="idleper" header="失业个人"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="bearorg" header="生育"></odin:gridColumn>
			<odin:gridColumn width="40" dataIndex="injureorg" header="工伤" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

