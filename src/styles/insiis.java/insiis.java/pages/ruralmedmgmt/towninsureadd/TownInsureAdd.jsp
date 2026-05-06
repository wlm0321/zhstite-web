<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	String eab009 = com.lbs.leaf.cp.util.SysUtil.getCacheCurrentUser().getUser().getDept();
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新增人员城乡居民医疗参保</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="TownInsureAdd.js"></script>
<script type="text/javascript" src="getPoliceDataStub.js"></script>
<script type="text/javascript" src="getRuralMedInsureInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/towninsureadd/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="人员新参保">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="eaz089"/>
				<odin:hidden property="eac114"/>
				<odin:hidden property="aaa121" value="A20071"/>
				<odin:hidden property="town_flag" value="1"/>
				<odin:hidden property="eab009_hidden" value="<%=eab009%>"/>
			</tr>
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
			</tr>
			<tr>
				<odin:textEdit property="aae135" label="身份证" onchange="query()" required="true"></odin:textEdit>
				<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
				<odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:dateEdit property="aac006" label="出生日期" format="Ymd" readonly="true"></odin:dateEdit>
				<odin:select property="aac005" label="民族" codeType="AAC005" value="1" readonly="true"></odin:select>
				<odin:select property="aac017" label="婚姻状况" codeType="AAC017" readonly="true"></odin:select>
			</tr>
			<tr>
				
				<odin:textEdit property="eaz088" label="户号" readonly="true"></odin:textEdit>
				<odin:select property="eaz079" label="户别" codeType="EAZ079" readonly="true"></odin:select>
				<odin:select property="aaa156" label="与户主关系" codeType="AAA156" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eab009" label="镇(街道)" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'" readonly="true"></odin:select>
				<odin:select property="eaz076" label="街村委会" codeType="EAZ076" readonly="true"></odin:select>
				<odin:select property="eaz077" label="街路巷" codeType="EAZ077" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eac093" label="参加城医" codeType="eac093" readonly="true"></odin:select>
				<odin:select property="eac094" label="参加征地" codeType="eac094" readonly="true"></odin:select>
				<odin:select property="eac048" label="特困类型" codeType="eac048" readonly="true"></odin:select>	
				
			</tr>
			<tr>
				<odin:select property="eac095" label="独生子女" codeType="eac095" readonly="true"></odin:select>
				<odin:select property="eac096" label="在乡复原军人" codeType="eac096" readonly="true"></odin:select>
				<odin:select property="eac097" label="民办退休教师" codeType="eac097" readonly="true"></odin:select>
				
			</tr>
			<tr>
				<odin:select property="eac098" label="农村劳动模范" codeType="eac098" readonly="true"></odin:select>
				<odin:select property="eaz090" label="参保类型" required="true" codeType="EAZ090"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz090" codeType="EAZ090"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac099" codeType="EAC099"></odin:gridSelectColJs>
	<odin:grid property="ruralmedlist" width="782" height="220" autoFill="false">
		<odin:gridDataModel>
			<odin:gridDataCol name="eaz089"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aaa156"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="eaz090"></odin:gridDataCol>
			<odin:gridDataCol name="eac099" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>				
			<odin:gridColumn dataIndex="eaz089" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" width="100"  header="户号" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa156" width="80"  header="与户主关系" editor="select" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" width="60" header="姓名" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" width="40"  header="性别" editor="select" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" width="160" header="身份证号" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz090" width="160"  header="参保类型" codeType="EAZ090" editor="select" edited="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="eac099" width="120" header="不参保原因" codeType="EAC099" editor="select" edited="true" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
	<script>
		Ext.onReady(function(){	
			//alert(MDParam.param1);
			if(MDParam.param1 == "Town"){
				document.all.eac114.value = "1";	//业务分类为街道办理
				var eab009 = document.all.eab009_hidden.value;
				if(eab009 != "330782001" && eab009 != "330782003" && eab009 != "330782004" && eab009 != "330782005"
	 				&& eab009 != "330782006" && eab009 != "330782007" && eab009 != "330782008" && eab009 != "330782009"
	 				&& eab009 != "330782010" && eab009 != "330782011" && eab009 != "330782013" && eab009 != "330782014"
	 				&& eab009 != "330782015"){
					document.all.town_flag.value = "0";
				}
			}
			if(MDParam.param1 == "Center"){
				document.all.eac114.value = "2";	//业务分类为窗口办理新增
			}
		});
	</script>
</odin:form>
</odin:base>
</body>
</html>

