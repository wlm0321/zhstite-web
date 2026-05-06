<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员续保申报审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="saveFailStub.js"></script>
<script type="text/javascript" src="saveToNetStub.js"></script>
<script type="text/javascript" src="checkBarMSGStub.js"></script>
<script type="text/javascript" src="getOrganizationInfoStub.js"></script>
<script type="text/javascript" src="getOrganizationInfo2Stub.js"></script>
<script type="text/javascript" src="NetContinueAddVerify.js"></script>
<script type="text/javascript" src="getConAddRegInfoStub.js"></script>
<script type="text/javascript" src="getAaz001Stub.js"></script>
<script type="text/javascript" src="ybcbxyStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/netdeclare/netnewaddregverify/getAab301InfoStub.js"></script>

</head>
<body>
<odin:base>

	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />

		<odin:buttonForToolBar text="清空" handler="clear" />
		<odin:buttonForToolBar text="审查" handler="checkBar" />
		<odin:buttonForToolBar text="审核不通过(<u>V</S>)" handler="saveFail"
			iconCls="iconToolBarBtnSave" />
		<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)"
			handler="onSave" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<odin:form
		action="/com/insigma/siis/local/module/netdeclare/netcontinueaddverify/SaveAction.do?method=save"
		method="post">
		<table>
			<tr>
				<td height="2">&nbsp;</td>
			</tr>
		</table>
		<odin:groupBox title="网上申报查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple dispWidth="540" selectFailure="orgSearch"
						selectSuccess="getOrgInfo" />
				</tr>
				<tr>
					<odin:hidden property="falg" />
					<odin:dateEdit property="cae005" label="操作时间" />
					<td><odin:button text="查询" handler="getInfo" /></td>
				</tr>
				<odin:hidden property="aab001_" />
				<odin:hidden property="aab004_" />
				<odin:hidden property="aab301_"/>
			</table>
		</odin:groupBox>

		<odin:groupBoxNew contentEl="div_ab02" property="list2grid"
			collapsible="true"></odin:groupBoxNew>
			
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="南湖区" handler="nanhuInfo"  ></odin:buttonForToolBar>
 			<odin:buttonForToolBar text="秀洲区" handler="xiuzhouInfo"  isLast="true"></odin:buttonForToolBar>	
		</odin:toolBar>
		<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
		<div id="div_ab02"><odin:editgrid property="grid2" title="申报单位" rowDbClick="doDbClick_ab02"
			width="780" height="150" autoFill="false" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="eab009"/>
				<odin:gridDataCol name="aab301" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="单位编码" dataIndex="aab001" width="80" />
				<odin:gridColumn header="单位内码" hidden="true" width="80"
					dataIndex="aaz001" />
				<odin:gridColumn header="单位名称" width="250" dataIndex="aab004" />
				<odin:gridColumn header="所属镇街道" dataIndex="eab009" width="100"
					editor="select" edited="false" />
				<odin:gridColumn header="行政区划" dataIndex="aab301" width="100"
					editor="select" edited="false" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid></div>

		<odin:groupBoxNew contentEl="div_ab01" property="list1grid"
			collapsible="true"></odin:groupBoxNew>
		<odin:gridSelectColJs name="aac009" codeType="AAC009" />
		<odin:gridSelectColJs name="aac005" codeType="AAC005" />
		<odin:gridSelectColJs name="aac013" codeType="AAC013" />

		<div id="div_ab01"><odin:editgrid property="grid1"
			autoFill="false" title="待审核列表" rowDbClick="doDbClick" width="780"
			height="400" isFirstLoadData="true">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="msg" />
				<odin:gridDataCol name="flag" />
				<odin:gridDataCol name="cae001" />
				<odin:gridDataCol name="cae003" />
				<odin:gridDataCol name="cae0005" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="aab002" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aac002" />
				<odin:gridDataCol name="aac004" />
				<odin:gridDataCol name="aac006" />
				<odin:gridDataCol name="aac007" />
				<odin:gridDataCol name="aac009" />
				<odin:gridDataCol name="aac005" />
				<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="aae006" />
				<odin:gridDataCol name="aac039" />
				<odin:gridDataCol name="aac013" />
				<odin:gridDataCol name="aae035" />
				<odin:gridDataCol name="aae160" />
				<odin:gridDataCol name="aae147" />
				<odin:gridDataCol name="cae009" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="30" dataIndex="check"
					gridName="grid1" editor="checkbox" edited="true" />
				<odin:gridColumn dataIndex="cae001" hidden="true" />
				<odin:gridColumn header="提示信息" dataIndex="msg" width="100" />
				<odin:gridColumn dataIndex="flag" hidden="true" />
				<odin:gridColumn header="操作人" dataIndex="cae003" width="50" />
				<odin:gridColumn header="操作时间" dataIndex="cae0005" width="80" />
				<odin:gridColumn header="单位编码" dataIndex="aab001" width="60" />
				<odin:gridColumn header="单位名称" dataIndex="aab004" width="100" />
				<odin:gridColumn header="缴费基数" dataIndex="aac039" width="60" />
				<odin:gridColumn dataIndex="aaz001" hidden="true" />
				<odin:gridColumn dataIndex="aab002" hidden="true" />
				<odin:gridColumn header="人员内码" dataIndex="aac001" hidden="true" />
				<odin:gridColumn header="姓名" dataIndex="aac003" width="60" />
				<odin:gridColumn header="身份证" dataIndex="aac002" width="140" />
				<odin:gridColumn dataIndex="aac004" hidden="true" />
				<odin:gridColumn dataIndex="aac006" hidden="true" />
				<odin:gridColumn header="参加工作日期" dataIndex="aac007" width="80" />
				<odin:gridColumn header="户口性质" dataIndex="aac009" codeType="AAC009"
					editor="select" edited="false" width="60" />
				<odin:gridColumn header="民族" dataIndex="aac005" codeType="AAC005"
					editor="select" edited="false" width="50" />
				<odin:gridColumn header="联系电话" dataIndex="aae005" width="80" />
				<odin:gridColumn header="联系地址" dataIndex="aae006" width="60" />
				<odin:gridColumn header="用工形式" dataIndex="aac013" codeType="AAC013"
					editor="select" edited="false" width="80" />
				<odin:gridColumn header="变更日期" dataIndex="aae035" width="80" />
				<odin:gridColumn header="变更原因" dataIndex="aae160" width="80" />
				<odin:gridColumn header="补缴标志" dataIndex="aae147" width="80" />
				<odin:gridColumn header="备注" width="140" dataIndex="cae009"
					edited="true" editor="text" isLast="true" />

			</odin:gridColumnModel>
			<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
		</odin:editgrid></div>

	</odin:form>
	<script>
	Ext.onReady(function(){
	   var aaz001="";
	   var cae005="";
	   //getConAddRegInfo(aaz001,cae005,getConAddRegInfoSucc,null);
	   getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	});
</script>
</odin:base>
</body>
</html>


