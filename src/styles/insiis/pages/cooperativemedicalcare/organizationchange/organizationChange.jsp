<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>参保人员变更镇（村）</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="organizationChange.js"></script>
<script type="text/javascript" src="getAcn2ByAcc001Stub.js"></script>
<script type="text/javascript" src="opinionOrganizationStub.js"></script>
<script type="text/javascript" src="getAcn2sByAaz001Stub.js"></script>
<script type="text/javascript" src="getAab001ByAaz001Stub.js"></script>
<script type="text/javascript" src="getAaz001ByAac001Stub.js"></script>
<script type="text/javascript" src="getAab004Stub.js"></script>
<script type="text/javascript" src="getAcn2sStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/SaveAction.do?method=save" method="post">


<odin:groupBox title="单位查询">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
	    </odin:groupBox>

<odin:groupBox title="变更信息">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" width="250" required="true" onchange="getEac131();"></odin:select>
			  		<odin:select property="eac131" label="村/社区" codeType="EAC131" width="250" required="true" onchange="setAab001();"></odin:select>
			  	</tr>
			  	<tr>
			  		<odin:textEdit property="aab001_3" label="单位编码" width="250" readonly="true"></odin:textEdit>
			  		<odin:textEdit property="aab004_1" label="单位名称" width="250" readonly="true"></odin:textEdit>
			   </tr>
		    </table>
	    </odin:groupBox>

<!--<odin:groupBox title="变动信息">-->
<!--	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   -->
<!--	   <tr>-->
<!--	     <odin:select property="eac136" label="不参合保原因" codeType="EAC136" editor="false"   onchange="filterAae160" />  -->
<!--		 -->
<!--		 </tr>-->
<!--	   			     		   -->
<!--	</table>-->
<!--</odin:groupBox>	-->


<odin:hidden property="aac001"/>
<odin:hidden property="aab001_2"/>


<!--		<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="eac130" codeType="eac130" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> -->
 
<!--		<odin:toolBar property="myToolBar">-->
<!-- 			<odin:fill></odin:fill>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="统计(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
<!--		</odin:toolBar>-->
		<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac130" codeType="eac130" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac131" codeType="EAC131"></odin:gridSelectColJs>
		<odin:editgrid property="list"  title="查询结果"  width="775" height="450" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
			    <odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />	
				<odin:gridDataCol name="aac003"></odin:gridDataCol>
				<odin:gridDataCol name="aac004"></odin:gridDataCol>
				<odin:gridDataCol name="aae135"></odin:gridDataCol>
				<odin:gridDataCol name="eac130"></odin:gridDataCol>
				<odin:gridDataCol name="eac131"></odin:gridDataCol>
				<odin:gridDataCol name="eac132" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="30"/>
		 		<odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check" editor="checkbox"  edited="true"/>
		 		<odin:gridColumn  header="人员内码" dataIndex="aac001" width="55"  hidden="true"/>
		 		<odin:gridColumn  header="单位内码" dataIndex="aaz001" width="55"  hidden="true"/>
		 		
		 		<odin:gridColumn header="姓名" dataIndex="aac003" width="90"></odin:gridColumn>
		 		<odin:gridColumn header="性别" dataIndex="aac004" editor="select" width="90" codeType="AAC004" ></odin:gridColumn>
		 		<odin:gridColumn header="身份证号码" dataIndex="aae135" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="镇/街道" dataIndex="eac130" editor="select" width="90" codeType="EAC130" ></odin:gridColumn>
		 		<odin:gridColumn header="村/社区" dataIndex="eac131" editor="select" width="90" codeType="EAC131" ></odin:gridColumn>
		 		<odin:gridColumn header="组" dataIndex="eac132" width="90" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:editgrid>

</odin:form>
<script>

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


