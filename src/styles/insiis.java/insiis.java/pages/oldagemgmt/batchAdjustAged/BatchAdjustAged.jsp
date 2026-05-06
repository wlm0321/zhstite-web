<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇调整政策</title>
<odin:head/>

<script type="text/javascript" src="BatchAdjustAged.js"></script>
<script type="text/javascript" src="intelligentSearchOrgInfoStub.js"></script>
<script type="text/javascript" src="loadAllBenefitItemStub.js"></script>
<script type="text/javascript" src="loadPolicyStub.js"></script>
<script type="text/javascript" src="intelligentSearchPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/batchAdjustAged/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:SysParam/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="100%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="待遇调整政策" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   			<odin:select property="eae003" label="待遇类别" required="true" codeType="eae003"/>		
		   			<odin:select property="eae029" label="调整方式" required="true" codeType="eae029" />
		   			
		   		</tr>
		   		<tr>
		   			<odin:dateEdit property="aae041" label="开始年月" format="Ym" required="true" onchange="aae041Change()"/>
		   			<odin:dateEdit property="aae042" label="终止年月" format="Ym" onchange="aae042Change()"/>
		   			<td width="60" colspan="2">
		   				<table>
		   					<tr>
		   						<td>
		   							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		   						</td>
		   						<td align="center" >
		   							<odin:button text="查询" handler="doQuery"/>
		   						</td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>	   
</tr>

<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa029" codeType="aaa029" ></odin:gridSelectColJs> 
				
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo" isLast="true" iconCls="iconToolBarBtnQuery"></odin:buttonForToolBar> 	
		</odin:toolBar>
		<odin:gridWithPagingTool  topToolBar="myToolBar"  property="list" title="调整人员查询结果" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
			width="780" height="490" url="/com/insigma/siis/local/module/oldagemgmt/batchAdjustAged/IntelligentSearchPersonInfoAction.do?method=intelligentSearchPersonInfo" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="check" />	
		 		<odin:gridDataCol name="aac001" />
		 		<odin:gridDataCol name="aaz001" />
		 		<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="aae019" />
			  	<odin:gridDataCol name="eac046" />
			  	<odin:gridDataCol name="zfy100" />
			  	<odin:gridDataCol name="eae007" />
				<odin:gridDataCol name="eae034" type="float"/>
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			    <odin:gridRowNumColumn/>
		 		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>
		 		<odin:gridColumn  header="单位ID"  dataIndex="aaz001" width="40" hidden="true"/>
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" edited="false" width="35"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="80"/>
				<odin:gridColumn  header="待遇金额" dataIndex="aae019" width="60" hidden="true"/>
				<odin:gridColumn  header="离休1-3月工资基数" dataIndex="eac046" width="120"/>
				<odin:gridColumn  header="增发月数" dataIndex="zfy100" width="80"/>
				<odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="调整金额" dataIndex="eae034" width="80" editor="number" decimalPrecision="2" />
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="160" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</td>
</tr>
<odin:hidden property="itemsData"/>
</table>

</odin:form>

<script>
	Ext.onReady(function(){
		if(MDParam.param1 == ""){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa102 in ('10','11')");
			odin.setSelectValue("eae003",'10');
			odin.loadDataForSelectStore('eae029','EAE029',null,"aaa102 in ('7')");
			odin.setSelectValue("eae029",'7');
		}
		
	});
</script>
<tags:SysParam/>
</odin:base>
</body>
</html>

