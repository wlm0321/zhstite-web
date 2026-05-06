<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>地税征收月查询</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="queryAd42Stub.js"></script>
<script type="text/javascript" src="RentCollection.js"></script>
<script type="text/javascript" src="selectAd42Stub.js"></script>
<script type="text/javascript" src="doCountStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/financemgmt/rentcollection/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height:0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询" handler="get"/>
		<odin:buttonForToolBar  text="新增" handler="add"/>
		<odin:buttonForToolBar  text="清屏" handler="clear"/>
		<odin:buttonForToolBar  text="计算" handler="sum"/>
		<odin:buttonForToolBar isLast="true" text="保存"  handler="save"/>
	</odin:toolBar>
	
<odin:groupBox >
		<table border="0" id="myform1"  bgcolor="#99CCFF"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr bgcolor="#ffffff">
				<odin:select property="ead005" label="账套编码" codeType="EAD005" value="001" required="true"></odin:select>
				<odin:dateEdit property="eac064" label="业务年月" format="Ym" required="true"></odin:dateEdit>
			</tr>
		<!--<tr bgcolor="#ffffff">
			<odin:select property="ead014" editor="false" label="社保帐户"  codeType="ead014" size="37" colspan="4" required="true" invalidText="社保帐户不能为空" size="80" />
		</tr>
		-->
		
		</table>
		<odin:hidden property="ead014" value="1"/><!--社保帐户-->
		<odin:hidden property="ead212"/><!--社会保险基金地税征收ID  -->
		<odin:hidden property="ead028"/><!-- 财务实收实付ID -->
		<odin:hidden property="aaz308"/><!--事件ID  -->
		<odin:hidden property="eac121"/><!--序号  -->
		<odin:hidden property="ead142"/><!--摘要  -->
		<odin:hidden property="ead004"/><!-- 记账科目编码 -->
		<odin:hidden property="ead143"/><!-- 借方金额 -->
		<odin:hidden property="ead144"/><!-- 贷方金额 -->
		<odin:hidden property="ead145"/><!-- 项目核算编码 -->
		<odin:hidden property="ead146"/><!-- 部门核算编码 -->
		<odin:hidden property="ead147"/><!--供应商编码  -->
		<odin:hidden property="ead148"/><!-- 客户编码 -->
		<odin:hidden property="ead149"/><!--导出汇总标记  -->
		<!--<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0" bgcolor="#99CCFF">
		-->
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0" cellspacing="1" >
		
		<tr >
				<td rowspan="1" width="10%">
				<div align="center"><font style="font-size: 12px"></font></div>
				</td>
				
				<td rowspan="1" width="10%">
				<div align="center"><font style="font-size: 14px">本月收入</font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="center"><font style="font-size: 14px">累计收入</font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="center"><font style="font-size: 14px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="center"><font style="font-size: 14px">本月收入</font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="center"><font style="font-size: 14px">累计收入</font></div>
				</td>
		</tr>
		<tr >
			<odin:select property="ead2131" hideTrigger="true" codeType="ead213" value="10000102" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2141"  colspan="1" size="20" readonly="true" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2151"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
		</tr>	
		<tr >
			<odin:select property="ead213"   hideTrigger="true"  codeType="ead213" value="10000101" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead214" required="true"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead215"  colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
			<odin:select property="ead2132" hideTrigger="true" codeType="ead213" value="10000201" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2142"   required="true" colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2152"  colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
		</tr>
		<tr >
			<odin:select property="ead2133" hideTrigger="true"  codeType="ead213" value="10000106" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2143" required="true"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2153"  colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
			<odin:select property="ead2134"  hideTrigger="true" codeType="ead213" value="10000206" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2144"  required="true" colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2154"   colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
		</tr>
		
		<tr >
			<odin:select property="ead2135"  hideTrigger="true" codeType="ead213" value="100033" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2145"   colspan="1" size="20" readonly="true" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2155"   colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
			<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
		</tr>
		<tr >
			<odin:select property="ead2135s"   hideTrigger="true"  codeType="ead213" value="1000331" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2145s" required="true"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2155s"  colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
			<odin:select property="ead2135a" hideTrigger="true" codeType="ead213" value="1000332" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2145a"   required="true" colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2155a"   colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
		</tr>
		<tr >
			<odin:select property="ead2131s"  hideTrigger="true" codeType="ead213" value="100034" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2141s"   colspan="1" size="20" readonly="true" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2151s"   colspan="1" size="20"   decimalPrecision="2"></odin:numberEdit>
			<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
				<td rowspan="1" width="10%">
				<div align="left"><font style="font-size: 12px"></font></div>
				</td>
		</tr>	
		<tr >
			<odin:select property="ead2136"  hideTrigger="true" codeType="ead213" value="110001" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2146" required="true"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2156"   colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
			<odin:select property="ead2137"  hideTrigger="true" codeType="ead213" value="110002" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2147" required="true"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2157"    colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
		</tr>
		<tr>
			<odin:select property="ead2138"  hideTrigger="true" codeType="ead213" value="300001" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2148" required="true"  colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2158" colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
			<odin:select property="ead2139"  hideTrigger="true" codeType="ead213" value="400001" colspan="1" size="18" readonly="true"></odin:select>
			<odin:numberEdit property="ead2149"  required="true" colspan="1" size="20" decimalPrecision="2"></odin:numberEdit>
			<odin:numberEdit property="ead2159"  colspan="1" size="20"  decimalPrecision="2"></odin:numberEdit>
		</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="ead005" codeType="EAD005"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead213" codeType="EAD213"></odin:gridSelectColJs>
	<odin:grid property="ad42" width="780" height="300" rowDbClick="doubleclick" title="地税征收月查询信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="ead005"></odin:gridDataCol>
			<odin:gridDataCol name="eac064"></odin:gridDataCol>
			<odin:gridDataCol name="ead014"></odin:gridDataCol>
			<odin:gridDataCol name="ead213"></odin:gridDataCol>
			<odin:gridDataCol name="ead214"></odin:gridDataCol>
			<odin:gridDataCol name="ead212"></odin:gridDataCol>
			<odin:gridDataCol name="aaz308"></odin:gridDataCol>
			<odin:gridDataCol name="ead028"></odin:gridDataCol>
			<odin:gridDataCol name="eac064"></odin:gridDataCol>
			<odin:gridDataCol name="eac121"></odin:gridDataCol>
			<odin:gridDataCol name="ead004"></odin:gridDataCol>
			<odin:gridDataCol name="ead142"></odin:gridDataCol>
			<odin:gridDataCol name="ead143"></odin:gridDataCol>
			<odin:gridDataCol name="ead144"></odin:gridDataCol>
			<odin:gridDataCol name="ead145"></odin:gridDataCol>
			<odin:gridDataCol name="ead146"></odin:gridDataCol>
			<odin:gridDataCol name="ead147"></odin:gridDataCol>
			<odin:gridDataCol name="ead148"></odin:gridDataCol>
			<odin:gridDataCol name="ead149"></odin:gridDataCol>
			<odin:gridDataCol name="ead215" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="ead005"  width="120" header="账套编码" editor="select" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac064" hidden="true" width="100" header="业务年月" ></odin:gridColumn>
			<odin:gridColumn dataIndex="ead014" hidden="true" width="100" header="社保帐户" ></odin:gridColumn>
			<odin:gridColumn dataIndex="ead213" width="100" header="项目名称" editor="select" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead214" width="100" header="本月收入"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead212" hidden="true" width="100" header="社会保险基金地税征收ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz308" hidden="true" width="100" header="事件ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead028" hidden="true" width="100" header="财务实收实付ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac064" hidden="true" width="100" header="业务年月"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac121" hidden="true" width="100" header="序号"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead004" hidden="true" width="100" header="记账科目编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead142" hidden="true" width="100" header="摘要"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead143" hidden="true" width="100" header="借方金额"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead144" hidden="true" width="100" header="贷方金额"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead145" hidden="true" width="100" header="项目核算编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead146" hidden="true" width="100" header="部门核算编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead147" hidden="true" width="100" header="供应商编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead148" hidden="true" width="100" header="客户编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead149" hidden="true" width="100" header="导出汇总标记"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead215" width="100" header="累计收入"isLast="true"></odin:gridColumn>	
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

