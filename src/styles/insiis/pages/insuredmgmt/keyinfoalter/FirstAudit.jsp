<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员关键信息修改一审</title>
<script type="text/javascript" src="FirstAudit.js"></script>
<script type="text/javascript" src="getPersonChangedInfoByAac001Stub.js"></script>
<script type="text/javascript" src="firstauditsaveStub.js"></script>
</head>
<odin:MDParam></odin:MDParam>
<body>

<odin:base>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="一审(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/keyinfoalter/FirstauditsaveAction.do?method=firstauditsave" method="post">
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:hidden property="aac001"/>
<odin:editgrid property="grid4"  title="人员变更信息" width="784" height="388" autoFill="false">
		<odin:gridJsonDataModel>
		    <odin:gridDataCol name="aae121"/>
		    <odin:gridDataCol name="aae123"/>
			<odin:gridDataCol name="aae124" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="变更项目" width="100"
				dataIndex="aae121" edited="false"/>	
			<odin:gridColumn  header="变更前信息" width="100"
				dataIndex="aae123" edited="false"/>	
			<odin:gridColumn header="变更后信息" width="150" dataIndex="aae124" 
				edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	</odin:form>
</odin:base>

</body>
</html>

