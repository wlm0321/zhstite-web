<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>国企职教幼教待遇调整</title>
<odin:head/>

<script type="text/javascript" src="EnterprisesTeacherAdjustWages.js"></script>
<script type="text/javascript" src="getEnterprisesTeacherStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="W" alt="true" fn="openOpLog" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  isLast="true" text="保存"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:SysParam/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterprisesteacheradjustwages/SaveAction.do?method=save" method="post">
<table width="98%">
	<tr>
		<td>
			<odin:groupBox title="调资时间" >
			   	<table width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>
			   			<odin:dateEdit property="aae002" label="开始时间" format="Ym" colspan="4" onchange="aae002Change()"/>
			   			
			   		</tr>
			   		
			   </table>
			</odin:groupBox>
		</td>
	</tr>

	<tr>
		<td>
			
		</td>
	</tr>
	<tr>
		<td>	
	
<odin:groupBox title="项目信息" >

  <odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="项目组成" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加项目" handler="doAdd" />
			<odin:buttonForToolBar text="删除项目" handler="doCancel" isLast="true" />
</odin:toolBar>
  
 <odin:editgrid property="grid2"  counting="true" grouping="true" groupCol="hz"  width="770" height="240"   topBarId="btnToolBar" sm="checkbox"   autoFill="true">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037" isLast="true"/>

  
</odin:gridDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn/>
   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
<odin:gridColumn  header="项目编码" width="150" editor="text" dataIndex="aaa036" edited="false"/>
<odin:gridColumn  header="养老金项目" width="150" editor="text" edited="false" dataIndex="aaa037"   isLast="true"/>

</odin:gridColumnModel>
<odin:gridJsonData>
	{
        'data':[]	
    }
</odin:gridJsonData>
</odin:editgrid>

</odin:groupBox>
	</td>
	</tr>
	
	
	
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs> 

		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
<!-- 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="统计(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
		</odin:toolBar>
		
		<odin:editgrid property="grid1"  bbarId="pageToolBar" title="查询结果"  pageSize="50" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aac003"></odin:gridDataCol>
				<odin:gridDataCol name="aac004"></odin:gridDataCol>
				<odin:gridDataCol name="aae135"></odin:gridDataCol>
				
				<odin:gridDataCol name="eac001"></odin:gridDataCol>
				<odin:gridDataCol name="eic029"></odin:gridDataCol>
				<odin:gridDataCol name="eic032"></odin:gridDataCol>
				<odin:gridDataCol name="aac014"></odin:gridDataCol>
				<odin:gridDataCol name="eic026"></odin:gridDataCol>
				<odin:gridDataCol name="eic009" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="30"/>
		 		<odin:gridColumn  header="人员内码" dataIndex="aac001" width="100"  hidden="true"/>
		 		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80" />
		 		<odin:gridColumn header="姓名" dataIndex="aac003" width="60"></odin:gridColumn>
		 		<odin:gridColumn header="性别" dataIndex="aac004" editor="select" width="60" codeType="AAC004" ></odin:gridColumn>
		 		<odin:gridColumn header="身份证号码" dataIndex="aae135" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="原始补贴标准" dataIndex="eic029" width="80"></odin:gridColumn>
		 		<odin:gridColumn header="现补贴金额" dataIndex="eic032" width="80"></odin:gridColumn>
		 		<odin:gridColumn header="专业技术职称" dataIndex="aac014" width="80"></odin:gridColumn>
		 		<odin:gridColumn header="技术职务" dataIndex="eic026" width="80"></odin:gridColumn>
		 		<odin:gridColumn header="退休工资" dataIndex="eic009" width="80" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:editgrid>
	
	
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		document.all.aae002.value = SysParam.pyym;
		query1();
<!--		getEnterprisesTeacher(null,getSuccess,getFail);-->
	});
</script>

</odin:base>
</body>
</html>

