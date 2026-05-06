<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位应收核销</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getOrgAd10InfoStub.js"></script>
<script type="text/javascript" src="OrgFundCancle.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/orgfundcancle/SaveAction.do?method=save" method="post">
	   <table>
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
       </table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="getOrgFundInfo"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:hidden property="flag"/>
		<odin:groupBox title="单位缴费信息查询">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple  dispWidth="550" selectFailure="orgSearch" />
				</tr>
		    </table>	
		    <table width="100%" border="0" cellpadding="0" cellspacing="0">
		        <tr>
		           <odin:textEdit property="start" label="开始时间"/>
		           <odin:textEdit property="end" label="结束时间"/>
		           <odin:select property="aae140" codeType="AAE140" label="险种"/>
		        </tr>
				<tr>
				  <odin:textEdit property="aae013" label="备注"/>	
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
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
        <odin:gridSelectColJs name="ead136" codeType="EAD136"></odin:gridSelectColJs>
		<odin:editgrid property="ad10" title="险种信息" width="784" height="360"
			autoFill="true" forceNoScroll="false" applyTo="div_grid1" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="aae002"/>
				<odin:gridDataCol name="eab001"/>
				<odin:gridDataCol name="aae044"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aaa121"/>
				<odin:gridDataCol name="aab033"/>
				<odin:gridDataCol name="aae020"/>
				<odin:gridDataCol name="aae022"/>
				<odin:gridDataCol name="ead136" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="50" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="财务应征应付ID" width="80"
					dataIndex="ead001" hidden="true" edited="false" editor="text"/>
				<odin:gridColumn header="费款所属期" width="80"
					dataIndex="aae002"  edited="false" editor="text"/>
				<odin:gridColumn header="单位编码" width="80"
					dataIndex="eab001"  edited="false" editor="text"/>
				<odin:gridColumn header="单位名称" width="100"
					dataIndex="aae044"  edited="false" editor="text"/>
				<odin:gridColumn  header="险种类型" width="80"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>
					<odin:gridColumn  header="业务类型" width="100"
					dataIndex="aaa121" codeType="AAA121" editor="select" edited="false"/>
				<odin:gridColumn header="征收方式" width="100" dataIndex="aab033"
					codeType="AAB033" editor="select" edited="false"/>
				<odin:gridColumn header="单位应缴总额" width="80"
					dataIndex="aae020"  edited="false" editor="text"/>
				<odin:gridColumn header="个人应缴总额" width="80"
					dataIndex="aae022"  edited="false" editor="text"/>	
				<odin:gridColumn  header="到帐标志" width="80"
					dataIndex="ead136" codeType="EAD136" editor="select" edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
		</odin:form>
<script>
Ext.onReady(function(){	
	document.all.flag.value = MDParam.param1;
});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

