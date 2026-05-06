<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民医疗年度参保登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedInsureReg.js"></script>
<script type="text/javascript" src="getBasicInfoStub.js"></script>
<script type="text/javascript" src="getEaz077Stub.js"></script>
</head>
<body>
<odin:base>
<% 
	String eab009 = com.lbs.leaf.cp.util.SysUtil.getCacheCurrentUser().getUser().getDept();
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
	<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedinsurereg/SaveAction.do?method=save" method="post">
		<br><table><tr><td height="8"></td></tr></table>
		<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar text="校验(<U>Q</U>)" handler="Check" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:groupBox title="新农医年度参保登记">
			<table border="0" id="myform1" align="center" width="100%"
				cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="eab009" label="镇(街道)" codeType="EAB009" value="<%=eab009 %>" filter=" aaa102 between '330782001' and '330782015'" onchange="filterEaz076" />
					<odin:select property="eaz076" label="街村委会" required="true" onchange="filterEaz077"/>
					<odin:select property="eaz077" label="街路巷" required="true" />					
				</tr>
				<tr>
					<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year%>" readonly="true" disabled="true" required="true"></odin:dateEdit>
					<odin:hidden property="eac114"  value="1" ></odin:hidden>
					<td colspan="1"></td>
					<td>
						<table>
							<tr>
								<td>
									<odin:radio property="eaz090" value="26" label="大额" onclick="setEaz090()"></odin:radio>				
								</td>
								<td>
									<odin:radio property="eaz090" value="25" label="小额" onclick="setEaz090()"></odin:radio>				
								</td>
								<td>
									<odin:radio property="eaz090" value="0" label="不参保" onclick="setEaz090()"></odin:radio>
								</td>
							</tr>
						</table>
					</td>
				</tr>	
			</table>
		</odin:groupBox>
		
		<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz090" codeType="EAZ090"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac099" codeType="EAC099"></odin:gridSelectColJs>
		<odin:editgrid property="ruralmedlist" width="782" height="360" autoFill="false"  afteredit="change">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz089"></odin:gridDataCol>
				<odin:gridDataCol name="eaz088"></odin:gridDataCol>
				<odin:gridDataCol name="eaz079"></odin:gridDataCol>
				<odin:gridDataCol name="aaa156"></odin:gridDataCol>
				<odin:gridDataCol name="aac003"></odin:gridDataCol>
				<odin:gridDataCol name="aac004"></odin:gridDataCol>
				<odin:gridDataCol name="aae135"></odin:gridDataCol>
				<odin:gridDataCol name="eac093"></odin:gridDataCol>
				<odin:gridDataCol name="tsry"></odin:gridDataCol>
				<odin:gridDataCol name="eaz090"></odin:gridDataCol>
				<odin:gridDataCol name="eac099"></odin:gridDataCol>
				<odin:gridDataCol name="remark" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			
			<odin:gridColumnModel>
				<odin:gridRowNumColumn></odin:gridRowNumColumn>
				<odin:gridColumn dataIndex="eaz089" hidden="true"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz088" width="80"  header="户号" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aaa156" width="80"  header="与户主关系" editor="select" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz079" hidden="true" header="户别"></odin:gridColumn>
				<odin:gridColumn dataIndex="aac003" width="60" header="姓名" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aac004" width="40"  header="性别" editor="select" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae135" width="150" header="身份证号" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="eac093" hidden="true" header="参加城保标志"></odin:gridColumn>
				<odin:gridColumn dataIndex="tsry" hidden="true" header="特殊人员标志"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz090" width="70"  header="参保类型" codeType="EAZ090" editor="select" ></odin:gridColumn>
				<odin:gridColumn dataIndex="eac099" width="100" header="不参保原因" codeType="EAC099" editor="select" edited="true" ></odin:gridColumn>
				<odin:gridColumn dataIndex="remark" width="100" header="备注" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			
			<odin:gridJsonData>
				{data:[]}
			</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	//filterEaz076();
	var eab009 = document.all.eab009.value;
	if(eab009 != "330782001" && eab009 != "330782003" && eab009 != "330782004" && eab009 != "330782005"
	 && eab009 != "330782006" && eab009 != "330782007" && eab009 != "330782008" && eab009 != "330782009"
	 && eab009 != "330782010" && eab009 != "330782011" && eab009 != "330782013" && eab009 != "330782014"
	 && eab009 != "330782015"){
	 	document.all.eab009.readonly = false;
	}
	else{
		document.all.eab009.readonly = true;
		odin.setComboReadOnly('eab009',true);
		filterEaz076();
	}
});
</script>
</body>
</html>

