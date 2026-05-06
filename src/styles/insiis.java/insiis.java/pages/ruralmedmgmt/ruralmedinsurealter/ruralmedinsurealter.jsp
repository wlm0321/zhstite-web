<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>修改人员参保信息</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ruralmedinsurealter.js"></script>
<script type="text/javascript" src="getInsInfoByAae135Stub.js"></script>
<script type="text/javascript" src="getRuralMedInsureInfoStub.js"></script>
</head>
<body>
<odin:base>
<% 
	String eab009 = com.lbs.leaf.cp.util.SysUtil.getCacheCurrentUser().getUser().getDept();
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
	<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedinsurealter/SaveAction.do?method=save" method="post">
		<br><table><tr><td height="8"></td></tr></table>
		<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text=""/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:groupBox title="参保情况变动">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
				<tr>
					<odin:hidden property="eab009" value="<%=eab009 %>"/>
					<odin:hidden property="eac114" value="1"/>
					<odin:hidden property="town_flag" value="1"/>
					<td>
						<table>
							<tr>
								<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year%>" readonly="true" disabled="true" required="true" width="80"></odin:dateEdit>
								<odin:textEdit property="eaz088" label="户号" onchange="Search()" width="120" ></odin:textEdit>
								<odin:textEdit property="aae135" label="身份证号" onchange="Search()"></odin:textEdit>
							</tr>
						</table>
					</td>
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
		<odin:gridSelectColJs name="eaz090_old" codeType="EAZ090"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac099" codeType="EAC099"></odin:gridSelectColJs>
		<odin:editgrid property="ruralmedlist" width="782" height="300" autoFill="false">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz089"></odin:gridDataCol>
				<odin:gridDataCol name="aae001"></odin:gridDataCol>
				<odin:gridDataCol name="eaz088"></odin:gridDataCol>
				<odin:gridDataCol name="aaa156"></odin:gridDataCol>
				<odin:gridDataCol name="eaz079"></odin:gridDataCol>
				<odin:gridDataCol name="aac003"></odin:gridDataCol>
				<odin:gridDataCol name="aac004"></odin:gridDataCol>
				<odin:gridDataCol name="aae135"></odin:gridDataCol>
				<odin:gridDataCol name="eac093"></odin:gridDataCol>
				<odin:gridDataCol name="tsry"></odin:gridDataCol>
				<odin:gridDataCol name="eaz090_old"></odin:gridDataCol>
				<odin:gridDataCol name="eaz090"></odin:gridDataCol>
				<odin:gridDataCol name="eac099"></odin:gridDataCol>
				<odin:gridDataCol name="remark" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>				
				<odin:gridColumn dataIndex="eaz089" hidden="true"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae001" width="40"  header="年度" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz088" width="80"  header="户号" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aaa156" width="40"  header="关系" editor="select" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz079" width="40"  header="户别" hidden="true" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aac003" width="50" header="姓名" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aac004" width="40"  header="性别" editor="select" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae135" width="140" header="身份证号" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="eac093" hidden="true" header="城保标志"></odin:gridColumn>
				<odin:gridColumn dataIndex="tsry" hidden="true" header="特殊人员标志"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz090_old" width="100"  header="原参保类型" codeType="EAZ090" editor="select" edited="false"></odin:gridColumn>
				<odin:gridColumn dataIndex="eaz090" width="100"  header="现参保类型" codeType="EAZ090" editor="select" edited="true"></odin:gridColumn>
				<odin:gridColumn dataIndex="eac099" width="80" header="不参保原因" codeType="EAC099" editor="select" edited="true" ></odin:gridColumn>
				<odin:gridColumn dataIndex="remark" width="80" header="备注" edited="false" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			
			<odin:gridJsonData>
				{data:[]}
			</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>	
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	var eab009 = document.all.eab009.value;
	if(eab009 != "330782001" && eab009 != "330782003" && eab009 != "330782004" && eab009 != "330782005"
	 && eab009 != "330782006" && eab009 != "330782007" && eab009 != "330782008" && eab009 != "330782009"
	 && eab009 != "330782010" && eab009 != "330782011" && eab009 != "330782013" && eab009 != "330782014"
	 && eab009 != "330782015"){
		document.all.town_flag.value = "0";
	}
	if(MDParam.param1 == "Center"){
		document.all.eac114.value = "0";	//业务分类为窗口变动
	}
	if(MDParam.param1 == "Town"){
		document.all.eac114.value = "1";	//业务分类为镇街办理
	}

});
</script>
</body>
</html>

