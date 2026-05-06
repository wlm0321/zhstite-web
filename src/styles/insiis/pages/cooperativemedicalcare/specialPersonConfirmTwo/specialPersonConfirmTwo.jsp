<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊人员（低保及低保边缘户）二次确认</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="specialPersonConfirmTwo.js"></script>
<script type="text/javascript" src="getReturnInfoStub.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="审核不通过(<u>S</u>)"  handler="save1" iconCls="iconToolBarBtnSave"/>			
	<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</u>)"  handler="save2" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/specialPersonConfirmTwo/SaveAction.do?method=save" method="post">


<odin:groupBox title="查询条件">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="eac177" label="缴费年度"  data="['2015', '2015']" required="true"></odin:select>
					<odin:select property="eac181" label="人员类型"  data="['01', '低保'],['02', '低保边缘户(60岁以上和未成年人)'],['03', '（重病患者）低保边缘户']" required="true"></odin:select>
					<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" onchange="getEac131" ></odin:select>
			    </tr>
				<tr>
					<odin:select property="eac131" label="村/社区" codeType="EAC131" ></odin:select>
					<td>
					<odin:button handler="queryInfo" text="查询"></odin:button>
					</td>
			   </tr>
		    </table>
	    </odin:groupBox>
<odin:hidden property="aac001"/>
<odin:hidden property="flag"/>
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
		 		<odin:gridColumn header="原有的低保" dataIndex="eac1332" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="初审后的低保" dataIndex="eac133" width="180" codeType="EAC133" edited="false" editor="select"></odin:gridColumn>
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
<script type="text/javascript">

Ext.onReady(function(){		
	odin.setSelectValue('eac177',"2015");
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


