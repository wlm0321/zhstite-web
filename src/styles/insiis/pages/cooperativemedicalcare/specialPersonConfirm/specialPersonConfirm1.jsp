<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title> 特殊人员(残疾人)确认</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="specialPersonConfirm1.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:BasicExcelReadAndExp/>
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
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/specialPersonConfirm/SaveAction.do?method=save" method="post">


<odin:groupBox title="查询条件">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="jfnd" label="缴费年度"  data="['2016', '2016']"></odin:select>
					<odin:select property="lx" label="人员类型"  data="['05', '残疾人']"></odin:select>
					<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" onchange="setEac131" ></odin:select>
			    </tr>
				<tr>
					<odin:select property="eac131" label="村/社区" codeType="EAC131" ></odin:select>
					<td>
					<odin:button handler="query" text="查询"></odin:button>
					</td>
			   </tr>
		    </table>
	    </odin:groupBox>
<odin:hidden property="aac001"/>


<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="缴费基数申报人员导出" id="simpleExpWin" height="160"></odin:window>


<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac133" codeType="EAC133" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac134" codeType="EAC134" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac135" codeType="EAC135" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac166" codeType="EAC166" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eac1343" codeType="EAC1343" ></odin:gridSelectColJs>

		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar>
		</odin:toolBar>
		
		<odin:editgrid property="grid"  title="查询结果"  pageSize="1" isFirstLoadData="false" autoFill="false" forceNoScroll="false"  topBarId="myToolBar"
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac130" />
				<odin:gridDataCol name="eac131" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aac004" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="eac133" />
				<odin:gridDataCol name="eac1332" />
				<odin:gridDataCol name="eac134" />
				<odin:gridDataCol name="eac1342" />
				<odin:gridDataCol name="eac1343" />
				<odin:gridDataCol name="eac135" />
				<odin:gridDataCol name="eac1352" />
				<odin:gridDataCol name="eac166" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="eac1662"  isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="25"/>
		 		<odin:gridColumn  header="selectall" gridName="grid" dataIndex="check" editor="checkbox"   width="25" edited="true"/>
		 		<odin:gridColumn header="人员编码" dataIndex="aac001" width="100"  editor="text" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="镇/街道" dataIndex="eac130" width="60"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="村/社区" dataIndex="eac131" width="60"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="社保编码" dataIndex="eac001" width="80"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="姓名" dataIndex="aac003" width="60"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="性别" dataIndex="aac004" width="40"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="身份证号码" dataIndex="aae135" width="140"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="居民医保系统中低保" dataIndex="eac133" width="100"  editor="select" edited="false" codeType="EAC133" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="民政系统中低保" dataIndex="eac1332" width="100"  editor="text" edited="false" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="居民医保系统中残疾人" dataIndex="eac134" width="90" editor="select" edited="false" codeType="EAC134"></odin:gridColumn>
		 		<odin:gridColumn header="残联提供的残疾人" dataIndex="eac1342" width="90"  editor="text" edited="false"></odin:gridColumn>
		 		<odin:gridColumn header="是否是残疾人" dataIndex="eac1343" width="80"  editor="select" edited="true"  selectData="['00', '是'],['01', '否']"></odin:gridColumn>
		 		<odin:gridColumn header="已参加的险种" dataIndex="aae140" width="160"  editor="text" edited="false"></odin:gridColumn>
		 		
		 		<odin:gridColumn header="居民医保系统中优抚" dataIndex="eac135" width="100"  editor="select" edited="false" codeType="EAC135" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="民政系统中优抚" dataIndex="eac1352" width="100"  editor="text" edited="false" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="居民医保系统中计生特殊家庭" dataIndex="eac166" width="100"  editor="select" edited="false" codeType="EAC166" hidden="true"></odin:gridColumn>
		 		<odin:gridColumn header="民政系统中计生特殊家庭" dataIndex="eac1662" width="100"  editor="text" isLast="true" edited="false" hidden="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
				}
			</odin:gridJsonData>
		</odin:editgrid>

</odin:form>
<script type="text/javascript">

Ext.onReady(function(){		
	odin.setSelectValue('jfnd',"2016");
	odin.setSelectValue('lx',"05");
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


