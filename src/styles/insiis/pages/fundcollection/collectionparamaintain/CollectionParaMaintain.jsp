<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>征缴规则参数</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CollectionParaMaintain.js"></script>
<script type="text/javascript" src="getCollectionParaStub.js"></script>
<script type="text/javascript" src="getAaz136ByAae140.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/collectionparamaintain/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar  text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
    <odin:groupBox title="征缴规则参数">
		<table width="100%" border="0" cellpadding="0" cellspacing="1">
			<tr >
				<odin:select property="aae140" label="险种类型" codeType="AAE140" editor="false" width="150" required="true" onchange="getAaz136()"/>
				<td colspan="2">
				<table>
					<tr>
						<odin:dateEdit property="aae041" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;起止年月" 
						format="Ym" width="95" onchange="checkAae041(this)"/>
							<td nowrap>-</td>
						<odin:dateEdit property="aae042"format="Ym" width="95" onchange="checkAae042(this)"/>
					</tr>
				</table>
				</td>
				<odin:select property="ezd001" label="特殊标志" codeType="EZD001" editor="false" width="120" value="00" />
			</tr>
			<tr>
				<odin:textEdit property="aaa044" label="征缴规则名称" width="150" required="true"/>
				<odin:select property="aaz289" label="征缴参数类别" codeType="AAZ289" required="true" width="200"/>
				<odin:textEdit property="aaa027" label="统筹区编码" width="120"/>
			</tr>
			<tr >
				<odin:select property="aaa053" label="动态分账标志" onchange="showfenzhang()"
								codeType="AAA053" editor="false" width="150" value="1"/>
				<odin:select property="aaz136" label="基数核定规则" codeType="AAZ136" editor="false" width="200"/>
				<odin:select property="aae100" label="当前有效标志" codeType="AAE100" editor="false" width="120" value="1"/>
			</tr>
			<tr bgcolor="#ffffff">
				<odin:textEdit property="aaa041" label="个人缴纳比例" width="150" value="0"/>
				<odin:textEdit property="aaa042" label="单位缴纳比例" width="200" value="0"/>
				<odin:textEdit property="aaa046" label="财政拨款比例" width="120" value="0"/>
			</tr>
			<tr >
				<odin:textEdit property="eaa007" label="个人缴纳金额" width="150" value="0"/>
				<odin:textEdit property="eaa010" label="单位缴纳金额" width="200" value="0"/>
				<odin:textEdit property="eaa013" label="财政拨款金额" width="120" value="0"/>
			</tr>
			<tr>
				<odin:textEdit property="aaa050" label="其他来源缴纳比例" width="150" value="0"/>
				<odin:textEdit property="aaa048" label="个账缴纳统筹比例" width="200" value="0"/>
				<odin:select property="aae300" label="一次性缴费标志" codeType="AAE300" width="120" value="9"/>
			</tr>
			<tr>
				<odin:textEdit property="eaa040" label="其他来源缴纳金额" width="150" value="0"/>
				<odin:textEdit property="eaa014" label="个账缴纳统筹金额" width="200" value="0"/>
			</tr>
		</table>
    </odin:groupBox>
    <div id="div_table">
		<table width="100%" border="0" cellpadding="0" cellspacing="1">
			<tr >
				<odin:textEdit property="aaa045" label="个人缴纳划帐比例" width="150" value="0"/>
				<odin:textEdit property="aaa043" label="单位缴纳划账比例" width="180" value="0"/>
				<odin:textEdit property="aaa047" label="财政拨入账户比例" width="150" value="0"/>
			</tr>
			<tr >
				<odin:textEdit property="eaa042" label="个人缴纳划帐金额" width="150" value="0"/>
				<odin:textEdit property="eaa043" label="单位缴纳划账金额" width="180" value="0"/>
				<odin:textEdit property="eaa044" label="财政拨入账户金额" width="150" value="0"/>
			</tr>
			<tr >
				<odin:textEdit property="aaa051" label="其他来源划账比例" width="150" value="0"/>
				<odin:textEdit property="aaa049" label="个账缴纳统筹划账比例" width="180" value="0"/>
			</tr>
			<tr >
				<odin:textEdit property="eaa046" label="其他来源划账金额" width="150" value="0"/>
				<odin:textEdit property="eaa045" label="个账缴纳统筹划账金额" width="180" value="0"/>
			</tr>
		</table>
    </div>
    <odin:groupBoxNew contentEl="div_table" property="mygroupbox1" collapsible="true"/>
    	
	<div id="div_groupbox">
	<odin:groupBox title="起止年月有交集的已有规则">
	<table border="0" id="myform2"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:select property="aae140_" label="险种类型" codeType="AAE140" readonly="true" />
			<td colspan="2">
				<table>
					<tr>
						<odin:dateEdit property="aae041_" size="9" format="Ym" readonly="true" 
						label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;起止年月" />
						<td nowrap>-</td>
						<odin:dateEdit property="aae042_" size="9" format="Ym" readonly="true" />
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<odin:select property="ezd001_" label="特殊标志" codeType="EZD001" readonly="true" />
			<odin:textEdit property="aaa044_" label="征缴规则名称" />
		</tr>
	</table>
	</odin:groupBox>
	</div>		
    <odin:groupBoxNew contentEl="div_groupbox" property="mygroupbox" collapsible="true"></odin:groupBoxNew>
    
    
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa053" codeType="AAA053"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz136" codeType="AAZ136"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae300" codeType="AAE300"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:grid property="aa05" width="786" height="280" rowDbClick="doubleclick" title="征缴规则参数信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="eaz098"/>
			<odin:gridDataCol name="aaz289"/>
			<odin:gridDataCol name="aaa044"/>
			<odin:gridDataCol name="aaa027"/>
			<odin:gridDataCol name="aae140"/>
			<odin:gridDataCol name="aae041"/>
			<odin:gridDataCol name="aae042"/>
			<odin:gridDataCol name="aaa041"/>
			<odin:gridDataCol name="eaa007"/>
			<odin:gridDataCol name="aaa042"/>
			<odin:gridDataCol name="eaa010"/>
			<odin:gridDataCol name="aaa046"/>
			<odin:gridDataCol name="eaa013"/>
			<odin:gridDataCol name="aaa048"/>
			<odin:gridDataCol name="eaa014"/>
			<odin:gridDataCol name="aaa050"/>
			<odin:gridDataCol name="eaa040"/>
			<odin:gridDataCol name="aaa045"/>
			<odin:gridDataCol name="eaa042"/>
			<odin:gridDataCol name="aaa043"/>
			<odin:gridDataCol name="eaa043"/>
			<odin:gridDataCol name="aaa047"/>
			<odin:gridDataCol name="eaa044"/>
			<odin:gridDataCol name="aaa049"/>
			<odin:gridDataCol name="eaa045"/>
			<odin:gridDataCol name="aaa051"/>
			<odin:gridDataCol name="eaa046"/>
			<odin:gridDataCol name="aaa053"/>
			<odin:gridDataCol name="aaz136"/>
			<odin:gridDataCol name="ezd001"/>
			<odin:gridDataCol name="aae300"/>
			<odin:gridDataCol name="aae100" isLast="true"/>
		</odin:gridDataModel>
		
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="eaz098" hidden="true"/>
			<odin:gridColumn dataIndex="aaz289" width="80" header="征缴参数类别" hidden="true"/>
			<odin:gridColumn dataIndex="aaa044" width="180" header="征缴规则名称"/>
			<odin:gridColumn dataIndex="aaa027" width="80" header="统筹区编码" hidden="true"/>
			<odin:gridColumn dataIndex="aae140" width="100" header="险种类型" codeType="AAE140" editor="select" />
			<odin:gridColumn dataIndex="aae041" width="80" header="开始年月"/>
			<odin:gridColumn dataIndex="aae042" width="80" header="终止年月"/>
			<odin:gridColumn dataIndex="aaa041" width="80" header="个人缴纳比例"/>
			<odin:gridColumn dataIndex="eaa007" width="80" header="个人缴纳金额"/>
			<odin:gridColumn dataIndex="aaa042" width="80" header="单位缴纳比例"/>
			<odin:gridColumn dataIndex="eaa010" width="80" header="单位缴纳金额"/>
			<odin:gridColumn dataIndex="aaa046" width="80" header="财政拨款比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa013" width="80" header="财政拨款金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa048" width="80" header="个帐缴纳统筹比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa014" width="80" header="个帐缴纳统筹金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa050" width="80" header="其他来源缴纳比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa040" width="80" header="其他来源缴纳金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa045" width="80" header="个人缴纳划帐比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa042" width="80" header="个人缴纳划帐金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa043" width="80" header="单位缴纳划帐比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa043" width="80" header="单位缴纳划帐金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa047" width="80" header="财政拨入账户比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa044" width="80" header="财政拨入账户金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa049" width="80" header="个帐缴纳统筹划帐比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa045" width="80" header="个帐缴纳统筹划帐金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa051" width="80" header="其他来源划帐比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa046" width="80" header="其他来源划帐金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa053" width="80" header="动态分账标志" codeType="AAA053" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="aaz136" width="80" header="基数核定规则参数" codeType="AAZ136" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="ezd001" width="80" header="特殊标志" codeType="EZD001" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="aae300" width="80" header="一次性缴费标志" codeType="AAE300" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="aae100" width="80" header="当前有效标志" codeType="AAE100" editor="select" hidden="true" isLast="true"/>			
		</odin:gridColumnModel>
		
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
<odin:hidden property="eaz098"/>
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
	    Ext.getCmp('mygroupbox1').hide();
	    Ext.getCmp('mygroupbox').hide();
    	//getCollPara();
});
</script>
</odin:base>
</body>
</html>

