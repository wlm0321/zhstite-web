<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退役军人补缴申请</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DeferredVeteranApply.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="getEab014Stub.js"></script>
<!--<script type="text/javascript" src="isTreatmentStub.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>-->

</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/deferredveteranapply/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="计算(<U>J</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table width="100%">
		<tr>
			<td><odin:groupBox title="查询条件">
			    <table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnits" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="aac003" label="姓名"  readonly="true"></odin:textEdit>
						
						<odin:select property="aaa1211" label="补缴年度类型"  editor="false"  data="['1','2006-至今'],['2','1998-2005'],['4','1997'],['5','1996'],['6','1988-1995']" value="1" required="true"/>
						<!--<odin:select property="aaa121" label="业务类型"  editor="false"  data="['A20030','历年中断补缴'],['A20133','本年中断补缴一档'],['A20094','本年中断补缴二档'],['A20095','本年中断补缴三档'],['A20096','本年中断补缴四档'],['A20097','本年中断补缴五档'],['A20106','单位补缴当年自行申报'],['A20032','仲裁补缴'],['A20134','已延5年未满15补缴一档'],['A21094','已延5年未满15补缴二档'],['A21095','已延5年未满15补缴三档'],['A21096','已延5年未满15补缴四档'],['A21097','已延5年未满15补缴五档'],['A20131','历年职工基本医疗补缴档次'],['A20132','本年年职工基本医疗补缴档次']"  required="true"/>-->
					   <odin:select property="eaz133" label="汇总方式" codeType="EAZ133"    required="true"></odin:select>
					</tr>
					<tr>
						<odin:select property="aab033" label="征收方式" editor="false" data="['2','税务征收'],['3','经办机构自收']" required="true" onchange="setAab033"/>
						<odin:select property="eaa035" label="缴费方式" codeType="EAA035" value="2" readonly="true" required="true"></odin:select>	
						<odin:numberEdit property="aic020" label="缴费基数" decimalPrecision="2" onchange="setAic020()" ></odin:numberEdit>
					</tr>
					<tr>
					
					<td colspan="6">						
						<table>
							<tr>
								<odin:dateEdit property="eaz036"
									label="&nbsp&nbsp缴费起止年月" format="Ym" size="20" onchange="setDate()"/>
								<td nowrap>--</td>
								<odin:dateEdit property="eaz037" format="Ym" size="20" onchange="setDate()"/>
							</tr>
						</table>
						</td>
					</tr>
					<odin:hidden property="aac001"/>
					<odin:hidden property="aaa115"/>
					<odin:hidden property="grid_aaz157"/>
					<odin:hidden property="grid_aaz159"/>
					<odin:hidden property="grid_aae140"/>
					<odin:hidden property="grid_ezd001"/>
					<odin:hidden property="grid_aic020"/>
					<odin:hidden property="grid_eaa048"/>
					<odin:hidden property="grid_aaz289"/>
					<odin:hidden property="grid_aab033"/>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>
	<div id="test1">
  	<table>
  		<tr>
			<odin:textEdit property="total" label="应缴总额" value="0"></odin:textEdit>
  		</tr>
  	</table> 
	</div>
	<odin:groupBoxNew contentEl="test1" property="mygroupBox1" title="" collapsible="true"></odin:groupBoxNew>
	<div id="div_grid1"></div>
	<odin:toolBar  property="gridToolBar">
  	 <odin:fill></odin:fill>
  	 <odin:separator/>
  	<odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove"    cls="x-btn-text-icon"  tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
	<odin:separator/>
	<odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true"   cls="x-btn-text-icon"  tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>
	</odin:toolBar>  
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
	<odin:editgrid property="grid1" filterFunc="doFilterCheck" autoFill="true" forceNoScroll="true" applyTo="div_grid1" topBarId="gridToolBar" title="选择缴费险种－－－－－－－－－缴费多段时间可双击增加" width="790" height="280"  rowDbClick="addrow">
		<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="eaa048" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="eaz036" />
			<odin:gridDataCol name="eaz037" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="选择" width="40" dataIndex="check"  editor="checkbox" edited="true"/>
			<odin:gridColumn header="委托关系ID" width="20" dataIndex="aaz157" hidden="true"/>
			<odin:gridColumn header="参保关系ID" width="20" dataIndex="aaz159" hidden="true"/>
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003" hidden="true"/>
			<odin:gridColumn header="单位ID" width="100" dataIndex="aaz001" hidden="true"/>
			<odin:gridColumn header="人员ID" width="100" dataIndex="aac001" hidden="true"/>
			<odin:gridColumn header="险种" width="60" dataIndex="aae140" editor="select" edited="false"/>
			<odin:gridColumn header="特殊标志" width="60" selectData="['20','统账二'],['24','统账一'],['29','单统'],['00','无'],['21','统账补充']" dataIndex="ezd001" editor="select" edited="true"/>
			<odin:gridColumn header="征收方式" width="140" dataIndex="aab033" hidden="true" editor="select" codeType="AAB033" edited="false" />
			<odin:gridColumn header="缴费基数" width="80" dataIndex="aic020" editor="text" edited="false" hidden="true" />
			<odin:gridColumn header="划账基数" width="80" dataIndex="eaa048" editor="text" edited="true" hidden="true" />
			<odin:gridColumn header="缴费比例" width="160" dataIndex="aaz289" editor="select" edited="false" hidden="true" />
			<odin:gridColumn header="起始年月" width="100" dataIndex="eaz036" editor="text" edited="true"/>
			<odin:gridColumn header="结束年月" width="100" dataIndex="eaz037" editor="text" edited="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
	<odin:editgrid property="grid2" width="790" height="140">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aic020_s" />
			<odin:gridDataCol name="eaa048" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="eaz036" />
			<odin:gridDataCol name="eaz037" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aae058_s" />
			<odin:gridDataCol name="aae058" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="险种" width="40" dataIndex="aae140" editor="select" />
			<odin:gridColumn header="特殊标志" width="40" dataIndex="ezd001" editor="select" />
			<odin:gridColumn header="缴费基数" width="50" dataIndex="aic020" />
			<odin:gridColumn header="缴费月基数" width="50" dataIndex="aic020_s" />
			<odin:gridColumn header="划账基数" width="40" dataIndex="eaa048" hidden="true"/>
			<odin:gridColumn header="月数" width="30" dataIndex="eac003" />
			<odin:gridColumn header="起始年月" width="40" dataIndex="eaz036" />
			<odin:gridColumn header="结束年月" width="40" dataIndex="eaz037" />
			<odin:gridColumn header="单位应缴" width="60" dataIndex="aae020" hidden="true"/>
			<odin:gridColumn header="单位划账" width="60" dataIndex="aae021" hidden="true"/>
			<odin:gridColumn header="个人应缴" width="60" dataIndex="aae022" hidden="true"/>
			<odin:gridColumn header="个人划账" width="60" dataIndex="aae023" hidden="true"/>
			<odin:gridColumn header="财政应缴" width="60" dataIndex="aae024" hidden="true"/>
			<odin:gridColumn header="财政划账" width="60" dataIndex="aae025" hidden="true" />
			<odin:gridColumn header="个人账户应缴统筹金额" width="60" dataIndex="aae026" hidden="true"/>
			<odin:gridColumn header="个人账户应缴筹划账金额" width="60" dataIndex="aae027"hidden="true" />
			<odin:gridColumn header="其他来源二应缴金额" width="60" dataIndex="aae028" hidden="true"/>
			<odin:gridColumn header="其他来源二应缴划账户金额" width="60" dataIndex="aae029"hidden="true" />
			<odin:gridColumn header="个账总金额" width="40" dataIndex="aae058_s" />
			<odin:gridColumn header="缴费总金额" width="40" dataIndex="aae058" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){


    var type = MDParam.param1;
	odin.ext.getCmp('mygroupBox1').hide();
	odin.setSelectValue('aab033', "3");
	odin.setSelectValue('eaz133', "2");
	odin.setSelectValue('aaa121', "A20030");
	setAab033();
	if(type=='bj')
	 document.all.aaa115.value='8';
	else{
	 document.all.aaa115.value='1';
	}
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


