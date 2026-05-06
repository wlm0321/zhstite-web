<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊人员确认回退</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="specialPersonConfirmReturn.js"></script>
<script type="text/javascript" src="getReturnInfoStub.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="查询(<U>q</U>)" handler="queryInfo" iconCls="iconToolBarBtnQuery" />			
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/specialPersonConfirmReturn/SaveAction.do?method=save" method="post">


<odin:groupBox title="查询信息">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" width="250"  onchange="getEac131();"></odin:select>
			  		<odin:select property="eac131" label="村/社区" codeType="EAC131" width="250" ></odin:select>
			  	</tr>
			  	<tr>
					<odin:select property="eac177" label="年度" width="250" data="['2015','2015']"></odin:select>
			  		<odin:select property="eac181" label="特殊人员类型" codeType="EAC181" width="250"  required="true"></odin:select>
			  	</tr>
		    </table>
	    </odin:groupBox>

<odin:hidden property="aac001"/>

		<odin:gridSelectColJs name="eac130" codeType="EAC130"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac131" codeType="EAC131"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac133" codeType="EAC133"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac134" codeType="EAC134"></odin:gridSelectColJs>
		<odin:editgrid property="list"  title="查询结果"  width="775" height="450" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
			    <odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac130" />
				<odin:gridDataCol name="eac131" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="eac133" />
				<odin:gridDataCol name="eac1332" />
				<odin:gridDataCol name="eac134" />
				<odin:gridDataCol name="eac1342" />
				<odin:gridDataCol name="eac135" />
				<odin:gridDataCol name="eac1352" />
				<odin:gridDataCol name="eac166" />
				<odin:gridDataCol name="eac1662" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="20"/>
		 		<odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check" editor="checkbox"  edited="true"/>
		 		<odin:gridColumn  header="人员内码" dataIndex="aac001" width="55"  hidden="true"/>
		 		<odin:gridColumn header="镇/街道" dataIndex="eac130" editor="select" width="90" codeType="EAC130" ></odin:gridColumn>
		 		<odin:gridColumn header="村/社区" dataIndex="eac131" editor="select" width="90" codeType="EAC131" ></odin:gridColumn>
		 		<odin:gridColumn header="姓名" dataIndex="aac003" width="80"></odin:gridColumn>
		 		<odin:gridColumn header="身份证号码" dataIndex="aae135" width="180"></odin:gridColumn>
		 		<odin:gridColumn header="原有的低保" dataIndex="eac133" width="140" codeType="EAC133" edited="false" editor="select"></odin:gridColumn>
		 		<odin:gridColumn header="初审后的低保" dataIndex="eac1332" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="原有的残疾人" dataIndex="eac134" width="140" codeType="EAC134" edited="false" editor="select"></odin:gridColumn>
		 		<odin:gridColumn header="初审后的残疾人" dataIndex="eac1342" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="原有的优抚" dataIndex="aae135" width="140" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="初审后的优抚" dataIndex="eac1352" width="140" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="原有的计生特殊家庭" dataIndex="eac166" width="140" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="初审后的计生特殊家庭" dataIndex="eac1662" width="140" isLast="true" hidden="true"></odin:gridColumn>
		 		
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


