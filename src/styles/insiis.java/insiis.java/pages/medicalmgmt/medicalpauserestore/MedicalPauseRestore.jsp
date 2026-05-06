<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位欠费医疗待遇暂停或恢复</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MedicalPauseRestore.js"></script>
<script type="text/javascript" src="getAllPersonStub.js"></script>
<script type="text/javascript" src="checkOrgArrearsOrNotStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"/></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medicalpauserestore/SaveAction.do?method=save" method="post">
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
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
		</odin:toolBar>
		<odin:groupBox title="查询条件">
		<tr>
			<td >
				<table>
					<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="515" selectFailure="orgSearch" label="单位查询" />
					</tr>
				</table>
				</td>
		</tr>
		</odin:groupBox>
		<table width="100%" border="0" cellpadding="0" cellspacing="1">
			<tr>
				<td align="left">
					<table>
					<tr>
					<odin:dateEdit property="eaz027" label="&nbsp;执行年月" onchange="checkEaz027()" format="Y-m" required="true"></odin:dateEdit>
					</tr>
					</table>
				</td>
			</tr>
		</table>
	
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
	<odin:editgrid property="grid" title="单位相关人员医疗待遇信息" width="784" height="335"  autoFill="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaz157"/>
			<odin:gridDataCol name="aaz159"/>
			<odin:gridDataCol name="aac001"/>
			<odin:gridDataCol name="eac001"/>
			<odin:gridDataCol name="aac003"/>
			<odin:gridDataCol name="aae140"/>
			<odin:gridDataCol name="aae041"/>
			<odin:gridDataCol name="eac066"/>
			<odin:gridDataCol name="aac031" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="aaz157" header="人员保险明细ID" hidden="true" edited="false"/>
			<odin:gridColumn dataIndex="aaz159" header="人员参保关系ID" hidden="true" edited="false"/>
			<odin:gridColumn dataIndex="aac001" header="人员ID" hidden="true" edited="false"/>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="100" edited="false"/>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80" edited="false"/>
			<odin:gridColumn dataIndex="aae140" header="险种" width="80" editor="select" edited="false"/>
			<odin:gridColumn dataIndex="aae030" header="开始年月" width="80" edited="false"/>
			<odin:gridColumn dataIndex="eac066" header="参保身份" width="80" edited="select" edited="false"/>
			<odin:gridColumn dataIndex="aac031" header="个人缴费状态" width="80" editor="select" edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>

<odin:hidden property="flag"/>
</odin:form>	
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	var date=SysParam.opym.toString();
	document.all.eaz027.value = date.substr(0,4)+"-"+date.substr(4,2);
	var flag = MDParam.param1;
	document.all.flag.value = flag;
});
</script>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

