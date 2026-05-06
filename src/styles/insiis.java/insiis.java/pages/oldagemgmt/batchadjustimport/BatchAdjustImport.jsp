<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇调资(输入)</title>
<odin:head/>

<script type="text/javascript" src="BatchAdjustImport.js"></script>
<script type="text/javascript" src="loadPersonsStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/batchadjust/intelligentSearchOrgInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/batchadjust/loadAllBenefitItemStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/batchadjust/loadPolicyStub.js"></script>


<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/batchadjustimport/SaveAction.do?method=save" method="post">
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
					<odin:textIconEdit property="eae022" label="调整政策ID" required="true" iconClick="openPolicyQuery" onchange="eae022Change()"/>
					<odin:textEdit property="eae023" label="待遇调整主题" colspan="4" size="78"/>
				</tr>
				<tr>	
		   			<odin:select property="eae060" label="调整原因" required="true" codeType="eae060" onchange="eae060Change"/>	
		   			<odin:textIconEdit property="aaa036" label="待遇项目代码" required="true" iconClick="openBenefitQuery" onchange="aaa036Change()" />
		   			<odin:textEdit property="aaa037" label="待遇项目名称" />
		   		</tr>
		   		<tr>
		   			<odin:select property="eae003" label="待遇类别" required="true" codeType="eae003" onchange="eae003Change"/>		
		   			<odin:select property="eae029" label="调整方式" required="true" codeType="eae029" filter="aaa102 in ('0','7')" value="0" onchange="eae029Change"/>
		   			<odin:textEdit property="eae030" label="调整值" required="true" />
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
		   							<odin:button text="设定调整人员" handler="doQuery"/>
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
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo" iconCls="iconToolBarBtnQuery"></odin:buttonForToolBar> 	
 			<odin:separator />	
 			<odin:buttonForToolBar text="取消过滤" handler="doUnFilter" />
 			<odin:separator />
 			<odin:buttonForToolBar text="过滤" handler="doFilter" isLast="true"/>
	 	</odin:toolBar>	
		
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:editgrid property="list" topBarId="myToolBar"  title="调整人员查询结果" filterFunc="doFilterCheck" autoFill="false" width="773" height="380" beforeedit="doReady" sm="row">
			<odin:gridDataModel>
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
			</odin:gridDataModel>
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
				<odin:gridColumn  header="待遇金额" dataIndex="aae019" width="60"/>
				<odin:gridColumn  header="离休1-3月工资基数" dataIndex="eac046" width="120"/>
				<odin:gridColumn  header="增发月数" dataIndex="zfy100" width="80"/>
				<odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="调整金额" dataIndex="eae034" width="80" editor="number" decimalPrecision="2" />
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="160" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
		       		data:[]
		   		}
			</odin:gridJsonData>		
		</odin:editgrid>
		
		
	</td>
</tr>

<tr>
	<td width="750">
		<odin:gridSelectColJs name="lbrackrt" codeType="LBRACKET" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="rbracket" codeType="RBRACKET" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="operator" codeType="OPERATOR" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="logic" codeType="LOGIC" ></odin:gridSelectColJs>   
		<odin:gridSelectColJs name="field" codeType="FIELD" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="ALA040" codeType="ALA040" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="ALC060" codeType="ALC060" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="AAC004" codeType="AAC004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="AAA152" codeType="AAA152" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="AAA154" codeType="AAA154" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="AIC161" codeType="AIC161" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="EAE028" codeType="EAE028" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="EAC049" codeType="EAC049" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="EAE035" codeType="EAE035" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="AAE140" codeType="AAE140" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="AAE116" codeType="AAE116" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="EAE003" codeType="EAE003" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="AAE145" codeType="AAE145" ></odin:gridSelectColJs>
		
		<odin:editgrid property="list1" title="查询条件" sm="row" width="780" height="250">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="lbrackrt" />
				<odin:gridDataCol name="field" />
				<odin:gridDataCol name="operator" />
			  	<odin:gridDataCol name="value"/>
			  	<odin:gridDataCol name="values"/>
			  	<odin:gridDataCol name="rbracket"/>
			  	<odin:gridDataCol name="logic" />
			  	<odin:gridDataCol name="aaa100" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>	
				<odin:gridColumn  header="左括号" dataIndex="lbrackrt" editor="select" edited="false" codeType="LBRACKET" width="80"/>
				<odin:gridColumn  header="条件" dataIndex="field" editor="select" edited="false" codeType="FIELD" width="300" editorId="field_filter"/>
				<odin:gridColumn  header="运算符" dataIndex="operator" editor="select" edited="false" codeType="OPERATOR" width="100"/>
				<odin:gridColumn  header="值(代码)" dataIndex="value" editor="text" edited="false" width="130" hidden="true"/>
				<odin:gridColumn  header="值" dataIndex="values" editor="text" edited="false" width="130"/>
				<odin:gridColumn  header="右括号" dataIndex="rbracket" editor="select" edited="false" codeType="RBRACKET" width="80" />
				<odin:gridColumn  header="逻辑符" dataIndex="logic" editor="select" edited="false" codeType="LOGIC" width="100"/>
				<odin:gridColumn  header="" dataIndex="aaa100" width="100" editor="text" hidden="true" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			 		data:[]	
				}
			</odin:gridJsonData>
		</odin:editgrid>
	</td>
</tr>
	
<odin:hidden property="eae031"/><!-- SQL条件 -->	
<odin:hidden property="eac163"/>
<odin:hidden property="itemsData"/>

</table>

</odin:form>

<script>
	Ext.onReady(function(){
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='10'");
			odin.setSelectValue("eae003",'10');
		}
		if(MDParam.param1 == "RTTRMT_CALC_GOV_ZC" || MDParam.param1 == "RTTRMT_CALC_GOV_LS"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='11'");
			odin.setSelectValue("eae003",'11');
		}
		if(MDParam.param1 == "RTTRMT_CALC_SHJZ"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='90'");
			odin.setSelectValue("eae003",'90');
		}
		if(MDParam.param1 == "RTTRMT_CALC_INJURY"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='30'");
			odin.setSelectValue("eae003",'30');
		}
		if(MDParam.param1 == "RTTRMT_CALC_JB_ZC" || MDParam.param1 == "RTTRMT_CALC_JB_LS" ){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='12'");
			odin.setSelectValue("eae003",'12');
		}
		
		odin.setSelectValue("eae060",'1');
	});
</script>

</odin:base>
</body>
</html>

