<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String aae002 = new SysCal().getOpym().toString();
%>
<%@page import="com.insigma.siis.local.util.SysCal"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>221文件参保补缴申请</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkAc38InfoStub.js"></script>
<script type="text/javascript" src="specialpersonback.js"></script>
<script type="text/javascript" src="checkEaz133Stub.js"></script>
<script type="text/javascript" src="getPersonnelEndowmentInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="lowEndowmentcalculateStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/specialpersonback/SaveAction.do?method=save" method="post">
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
	
	<table width="100%" title="人员属性">	
		<tr>
			<odin:select property="aab034" label="补缴类型" editor="false" data="['1','单位部分补缴'],['2','正常补缴']" required="true" onchange="setAic020"/>
		     <odin:select property="eac303"  label="本省部分离开单位" codeType="EAC303" editor="false"  value="0"/>
			 <odin:select property="eac302"  label="本省下乡知青" codeType="EAC302" editor="false"  value="0"/>		
		</tr>
		<tr>
			 <odin:select property="eac300"  label="未参加企业养老保险人员" codeType="EAC300" editor="false"  value="0"/>
			 <odin:select property="eac301"  label="本省退伍军人" codeType="EAC301" editor="false"  value="0"/>
		     <odin:select property="aic020" label="补缴年度基数"  editor="false" data="['1','第一档'],['2','第二档'],['3','第三档'],['4','第四档']" value='1' required="true"></odin:select>
		</tr> 
		<tr>
			<odin:hidden property="aae002" value="<%=aae002 %>"/>
		</tr>
		
	</table>
	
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
					   <odin:select property="eaz133" label="汇总方式" codeType="EAZ133"    required="true"></odin:select>
					</tr>
					<tr>
						<odin:select property="aab033" label="征收方式" editor="false" data="['2','税务征收'],['3','经办机构自收']" required="true" onchange="setAab033"/>
						<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true"></odin:select>	
					</tr>
					<tr>
					
					<td colspan="6">						
						<table>
							<tr>
								<odin:dateEdit property="eaz036"
									label="&nbsp&nbsp&nbsp&nbsp起止年月" format="Ym" size="20" onchange="setDate()"/>
								<td nowrap>--</td>
								<odin:dateEdit property="eaz037" format="Ym" size="20" onchange="setDate()"/>
							</tr>
						</table>
						</td>
					</tr>
							<odin:hidden property="aaa121"/>
								<odin:hidden property="aic008"/>
					<odin:hidden property="aac001"/>
					<odin:hidden property="aaa115"/>
					<odin:hidden property="aaa116"/>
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
	<odin:editgrid property="ac20" filterFunc="doFilterCheck" autoFill="true" forceNoScroll="true" applyTo="div_grid1" topBarId="gridToolBar" title="选择缴费险种－－－－－－－－－缴费多段时间可双击增加" width="790" height="280"  rowDbClick="addrow">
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
			<odin:gridColumn header="特殊标志" width="60"  dataIndex="ezd001" editor="select" codeType="EZD001"  edited="true"/>
			<odin:gridColumn header="征收方式" width="140" dataIndex="aab033" hidden="true" editor="select" codeType="AAB033" edited="false" />
			<odin:gridColumn header="缴费基数" width="80" dataIndex="aic020" editor="text" edited="true" hidden="true" />
			<odin:gridColumn header="划账基数" width="80" dataIndex="eaa048" editor="text" edited="true" hidden="true" />
			<odin:gridColumn header="缴费比例" width="160" dataIndex="aaz289" hidden="true" editor="select" edited="false" />
			<odin:gridColumn header="起始年月" width="100" dataIndex="eaz036" editor="text" edited="true"/>
			<odin:gridColumn header="结束年月" width="100" dataIndex="eaz037" editor="text" edited="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
	<odin:editgrid property="ac45" width="790" height="140">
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
			<odin:gridColumn header="个人划账" width="60" dataIndex="aae023" />
			<odin:gridColumn header="财政应缴" width="60" dataIndex="aae024" hidden="true"/>
			<odin:gridColumn header="财政划账" width="60" dataIndex="aae025" hidden="true" />
			<odin:gridColumn header="个人账户应缴统筹金额" width="60" dataIndex="aae026" hidden="true"/>
			<odin:gridColumn header="个人账户应缴筹划账金额" width="60" dataIndex="aae027"hidden="true" />
			<odin:gridColumn header="其他来源二应缴金额" width="60" dataIndex="aae028" hidden="true"/>
			<odin:gridColumn header="其他来源二应缴划账户金额" width="60" dataIndex="aae029"hidden="true" />
			<odin:gridColumn header="个账总金额" width="40" dataIndex="aae058_s" hidden="true"/>
			<odin:gridColumn header="缴费总金额" width="40" dataIndex="aae058" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){

	odin.ext.getCmp('mygroupBox1').hide();
	odin.setSelectValue('aab033', "3");
	odin.setSelectValue('eaz133', "2");
	setAab033();
	 document.all.aaa115.value='8';
	 document.all.aaa121.value='A21009';
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

