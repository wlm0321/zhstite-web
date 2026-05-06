<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本档案信息查询</title>
<odin:head/>

<script type="text/javascript" src="OrgRetireInfoQuery.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<table width="100%" align="center" >
<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>					
					<tags:BasicCorpInfoSimple required="true"  selectSuccess="doChange"/>				 		 
				</tr>
				<tr>	
					<odin:select property="eae003" label="待遇类别" required="true" codeType="eae003"/>			
					<odin:textEdit property="aaaaaa" label="人数 统计"  readonly="true"></odin:textEdit>
					<odin:textEdit property="bbbbb"  label="金额 统计"   readonly="true"></odin:textEdit>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs>    
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator/>
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:editgrid property="list" topBarId="myToolBar" title="查询结果"  counting="true" grouping="true" groupCol="hz"  autoFill="false" width="780" height="440" sm="row">
			<odin:gridDataModel>
			  <odin:gridDataCol name="hz" />	
		 		<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac006" />
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="aic161" />
			  	<odin:gridDataCol name="aic162" />
			  	<odin:gridDataCol name="eae007" />
			  	<odin:gridDataCol name="aae116" />
			  	<odin:gridDataCol name="txgz" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="30"/>
		 		 <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" edited="false" width="35"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="出生日期" dataIndex="aac006" width="80"/>
				<odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="80"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161" editor="select" edited="false" width="80"/>
				<odin:gridColumn  header="退休日期" dataIndex="aic162" width="70"/>
				<odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="发放状态" dataIndex="aae116" editor="select" edited="false" width="80"/>
				<odin:gridColumn  header="退休工资" dataIndex="txgz" width="60" isLast="true"    renderer="defaultSumRender" countType="sum"  editor="number" />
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
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa102 in ('10','13','16')");
			odin.setSelectValue("eae003","10");
		}
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa102='11'");
			odin.setSelectValue("eae003","11");
		}
	});
</script>

</odin:base>
</body>
</html>

