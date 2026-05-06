<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员单位变动</title>
<odin:head />
 
<script type="text/javascript" src="EnterpriseaAlter.js"></script>
<script type="text/javascript" src="findOldageInfoStub.js"></script>
<script type="text/javascript" src="getEnterpriseaInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<odin:MDParam></odin:MDParam>
<tags:BasicExcelReadAndExp/>
</head>

<body>
<odin:base>
	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	
	<tags:BasicEmpInfo  onPersonSelected="retrieveOldAgeArchiveInfo"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterprisealter/SaveAction.do?method=save" method="post">
	
	
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	
	<odin:hidden property="aac001" />
	<odin:hidden property="aaz001n" />
	<!-- 新单位ID -->
	
	<odin:groupBox title="搜索原单位信息">

		<odin:tabLayOut />
		<tr>
			<td>
			<table cellpadding="0" cellspacing="0" width="">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="doSelect" required="true" />
					<td></td>
					<td></td>
				</tr>
			</table>
			</td>
		</tr>
	</odin:groupBox>
	
	<odin:groupBox title="更改信息">
		<odin:tabLayOut />
		<tr>
			<td>
			<table cellpadding="0" cellspacing="0" width="">

				<tr>
					<odin:textIconEdit property="aab001n" label="新单位编码"
						iconClick="openPersonInfoQuery" onchange="aab001nChange()"
						size="23" />
					<odin:textEdit property="aab004n" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp"
						readonly="true" size="43" />
					<td></td>
				</tr>
			</table>
			</td>
		</tr>
	</odin:groupBox>
	<odin:toolBar property="myToolBar2">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
	</odin:toolBar>
	<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>
	<odin:editgrid property="list" title="单位人员信息" forceNoScroll="true" topBarId="myToolBar2"
		width="775" height="340">
		<odin:gridDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aac001" /> 		
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aac004" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aic162" />
			<odin:gridDataCol name="eae007" />
			<odin:gridDataCol name="txgz" isLast="true" />
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn width="30"/>
			<odin:gridColumn header="selectall" gridName="list" width="30"
				dataIndex="check" editor="checkbox"   edited="true"/>				
			<odin:gridColumn header="人员ID" width="1" dataIndex="aac001"
				edited="false" hidden="true"/> 						
			<odin:gridColumn header="社保编号" width="150" dataIndex="eac001"
				edited="false" />
			<odin:gridColumn header="人员参保关系" width="50" dataIndex="aaz159"
				edited="false" hidden="true"/>					
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="性别" width="50" dataIndex="aac004" editor="select" codeType="aac004"
				edited="false" />
			<odin:gridColumn header="身份证" width="150" dataIndex="aae135"
				edited="false" />
			<odin:gridColumn header="退休时间" width="100" dataIndex="aic162"
				edited="false" />
			<odin:gridColumn header="待遇开始时间" width="100" dataIndex="eae007"
				edited="false" />
			<odin:gridColumn header="退休工资" dataIndex="txgz" width="100"
				edited="false" isLast="true" />
		</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<script>
	Ext.onReady(function(){
	
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			
		}
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			

		}
	
	});	
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl />

