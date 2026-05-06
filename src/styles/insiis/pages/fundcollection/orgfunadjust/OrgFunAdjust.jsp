<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getAb02InfoStub.js"></script>
<script type="text/javascript" src="OrgFunAdjust.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/orgfunadjust/SaveAction.do?method=save" method="post">
	   <table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:groupBox title="单位缴费调整信息">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="550" selectFailure="orgSearch" />
				</tr>
		    </table>	
		    <table width="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
				  <odin:textEdit property="aae013" label="备注" width="550"/>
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
		<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="aab033"></odin:gridSelectColJs>

		<odin:editgrid property="ab02" title="险种信息" width="784" height="360"
			autoFill="true" forceNoScroll="false" applyTo="div_grid1" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aab033"/>
				<odin:gridDataCol name="aab120"/>
				<odin:gridDataCol name="eab024"/>
				<odin:gridDataCol name="aae020"/>
				<odin:gridDataCol name="aae022" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="80" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="险种类型" width="100"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
				<odin:gridColumn header="征收方式" width="80" dataIndex="aab033"
					codeType="AAB033" editor="select" edited="false"/>
				<odin:gridColumn header="个人缴费基数" width="100" dataIndex="aab120"
					 editor="number" edited="true"/>
				<odin:gridColumn header="单位缴费基数" width="100" dataIndex="eab024"
					 editor="number" edited="true"/>
				<odin:gridColumn header="单位调整金额" width="100" dataIndex="aae020"
					 editor="number" edited="true"/>
				<odin:gridColumn header="个人调整金额" width="100" dataIndex="aae022"
					 editor="number" edited="true" isLast="true"/>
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
<tags:SysCalControl/>

