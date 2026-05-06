<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异地生存资格认证</title>
<odin:head/>
<script type="text/javascript" src="RemoteSurvivalAccreditation.js"></script>
<script type="text/javascript" src="findOldageInfoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>	
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/remotesurvivalaccreditation/SaveAction.do?method=save" method="post">	
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs> 
	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>	
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
 			<odin:fill/>
 			<odin:opLogButtonForToolBar />	
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" />			
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
 			<odin:buttonForToolBar text="保存" handler="save(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
		<odin:groupBox title="待遇信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
					<tr>
						<odin:textEdit property="aae001" label="年度" required="true"/> 
						<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" onchange="eab009Change"/> 
			   			<odin:select property="eab030" label="所属社区" codeType="EAB030" />
					</tr>
					<tr>
						<odin:select property="eae003"  codeType="eae003" label="待遇类别"  required="true"></odin:select>
						<odin:textEdit property="aae013"  label="备注" colspan="4" size="77"/>
					</tr>
			</table>
		</odin:groupBox>
		
<table width="100%" align="center" >
<tr>
	<td>					
	<odin:editgrid property="list" title="单位人员信息" forceNoScroll="true"
		width="775" height="370">
		<odin:gridDataModel >
				<odin:gridDataCol name="check"/>	
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aaz001"/>
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aac003"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>			  	
			  	<odin:gridDataCol name="aab001"/>			  	
			  	<odin:gridDataCol name="eae007"/>
			  	<odin:gridDataCol name="aic161"/>
			  	<odin:gridDataCol name="aic162"/>
			  	<odin:gridDataCol name="aab004"/>
			  	<odin:gridDataCol name="aaz159"/>			  
				<odin:gridDataCol name="eab009" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn width="30"/>
				<odin:gridColumn  header="selectall" gridName="list" width="10" dataIndex="check" editor="checkbox" edited="true" />
				<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="10" hidden="true"/>
				<odin:gridColumn  header="单位ID"  dataIndex="aaz001" width="10" hidden="true"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001"  width="50"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004"  width="110"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="60"/>
			    <odin:gridColumn  header="证件号码" dataIndex="aae135" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="性别" dataIndex="aac004"  width="50" dataIndex="aac004" editor="select" codeType="aac004" edited="false" />
				<odin:gridColumn  header="待遇享受开始年月" dataIndex="eae007"  width="50"  hidden="true"/>
				<odin:gridColumn  header="离退休类别" dataIndex="aic161"  width="50" codeType="aic161" edited="false" editor="select" hidden="true"/>
				<odin:gridColumn  header="离退休日期" dataIndex="aic162"  width="100" hidden="true"/>
				<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159"  width="100" hidden="true"/>								
				<odin:gridColumn  header="街道" dataIndex="eab009" editor="select" codeType="eab009" edited="false" width="50" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
     				   data:[]
   					 }
			</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>	
</table>
<script>
	Ext.onReady(function(){
	
		document.all.aae001.value=SysParam.pyym.toString().substring(0,4); //默认设置页面年度	
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='10'");
		}
		if(MDParam.param1 == "RTTRMT_CALC_SHJZ"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='90'");
		}
	
	});	
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam />

