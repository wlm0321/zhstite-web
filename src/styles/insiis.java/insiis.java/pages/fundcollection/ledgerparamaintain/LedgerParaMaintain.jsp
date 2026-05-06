<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>分帐参数管理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="LedgerParaMaintain.js"></script>
<script type="text/javascript" src="getLedgerParaStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/ledgerparamaintain/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar  text="新增(<U>A</U>)" handler="add" iconCls="iconToolBarBtnAdd"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
		<odin:groupBox title="分帐规则参数维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aae140" label="险种类型" editor="false" required="true"
							codeType="AAE140" width="140" onchange="filterAaz289()"/>
				<odin:select property="aaz289" label="征缴规则参数类别" editor="false" colspan="4" required="true"
							codeType="AAZ289" width="390" onchange="changeAaz289()" />
			</tr>
			<tr>
				<odin:textEdit property="aaa035" label="分帐规则名称" width="140" required="true"/>
				<td colspan="2">
				<table>
					<tr>
						<odin:textEdit property="aaa054"  size="8"
						label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;起止年龄"/>
						<td nowrap>-</td>
						<odin:textEdit property="aaa055" size="8"/>
					</tr>
				</table>
				</td>
				<td colspan="2">						
				<table>
					<tr>
						<odin:dateEdit property="aae041" label="&nbsp;&nbsp;&nbsp;&nbsp;起止年月"
						               size="7" format="Ym" onchange="checkAae041(this)"/>
						<td nowrap>-</td>
						<odin:dateEdit property="aae042" size="7" format="Ym" onchange="checkAae042(this)"/>
					</tr>
				</table>
				</td>
			</tr>
			<tr>
				<odin:select property="eac077" label="二乙标识" codeType="EAC077" width="140" editor="false" />
				<odin:select property="eac070" label="待遇享受状态" codeType="EAC070" width="140" />		
				<odin:select property="aaa152" label="军转级别" codeType="AAA152" width="140" editor="false" />
			</tr>
			<tr>
				<odin:select property="eac078" label="建国前老工人" codeType="EAC078" width="140" editor="false" />
				<odin:select property="eac076" label="特殊人员类别" codeType="EAC076" width="140" editor="false" />
				<odin:select property="aab019" label="单位性质" codeType="AAB019" width="140" editor="false" />
			</tr>
			<tr>	
				<odin:select property="akc021" label="医疗人员类别" codeType="AKC021" width="140" />
				<odin:textEdit property="eaa001" label="医保缴费年限下限" width="140" />
				<odin:textEdit property="eaa002" label="医保缴费年限上限" width="140" />
			</tr>
			<tr>
				<odin:textEdit property="aaa045" label="个人缴纳划帐比例" width="140" value="0" />
				<odin:textEdit property="aaa043" label="单位缴纳划帐比例" width="140" value="0" />
				<odin:textEdit property="aaa047" label="财政拨入账户比例" width="140" value="0" />
			</tr>
			<tr>
				<odin:textEdit property="eaa042" label="个人缴纳划帐金额" width="140" value="0" />
				<odin:textEdit property="eaa043" label="单位缴纳划帐金额" width="140" value="0" />
				<odin:textEdit property="eaa044" label="财政拨入账户金额" width="140" value="0" />
			</tr>
			<tr>
				<odin:textEdit property="aaa051" label="其他来源二比例" width="140" value="0" />
				<odin:textEdit property="aaa049" label="个帐缴纳统筹划账比例" width="140" value="0" />
				<odin:select property="aac004" label="性别" codeType="AAC004" width="140" editor="false" />
			</tr>
			<tr>
				<odin:textEdit property="eaa046" label="其他来源二金额" width="140" value="0" />
				<odin:textEdit property="eaa045" label="个帐缴纳统筹划账金额" width="140" value="0" />
				<odin:select property="aae100" label="当前有效标志" codeType="AAE100" width="140" value="1" editor="false" />
			</tr>
		</table>
	</odin:groupBox>
	
	<div id="div_groupbox">
	<odin:groupBox title="起止年月有交集的已有规则">
	<table border="0" id="myform2"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:select property="aae140_" label="险种类型" codeType="AAE140" readonly="true" />
			<td colspan="2">
				<table>
					<tr>
						<odin:dateEdit property="aae041_" label="&nbsp;&nbsp;&nbsp;&nbsp;起止年月" size="9" format="Ym" readonly="true" />
						<td nowrap>-</td>
						<odin:dateEdit property="aae042_" size="9" format="Ym" readonly="true" />
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<odin:textEdit property="aaa035_" label="分账规则名称" readonly="true" />
		</tr>
	</table>
	</odin:groupBox>
	</div>		
    <odin:groupBoxNew contentEl="div_groupbox" property="mygroupbox" collapsible="true"></odin:groupBoxNew>
	
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac076" codeType="EAC076"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac077" codeType="EAC077"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac078" codeType="EAC078"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa152" codeType="AAA152"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:grid property="aa07" width="782" height="240" sm="row" rowDbClick="doubleclick" title="划帐规则参数信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="aae140"/>
			<odin:gridDataCol name="aaz112"/>
			<odin:gridDataCol name="aaa035"/>
			<odin:gridDataCol name="aaz289"/>
			<odin:gridDataCol name="aaa043"/>
			<odin:gridDataCol name="eaa043"/>
			<odin:gridDataCol name="aaa045"/>
			<odin:gridDataCol name="eaa042"/>
			<odin:gridDataCol name="aaa047"/>
			<odin:gridDataCol name="eaa044"/>
			<odin:gridDataCol name="aaa049"/>
			<odin:gridDataCol name="eaa045"/>
			<odin:gridDataCol name="aaa051"/>
			<odin:gridDataCol name="eaa046"/>
			<odin:gridDataCol name="aaa054"/>
			<odin:gridDataCol name="aaa055"/>
			<odin:gridDataCol name="aac004"/>
			<odin:gridDataCol name="aae041"/>
			<odin:gridDataCol name="aae042"/>
			<odin:gridDataCol name="akc021"/>
			<odin:gridDataCol name="eaa001"/>
			<odin:gridDataCol name="eaa002"/>
			<odin:gridDataCol name="eac076"/>
			<odin:gridDataCol name="eac077"/>
			<odin:gridDataCol name="eac078"/>
			<odin:gridDataCol name="aab019"/>
			<odin:gridDataCol name="eac070"/>
			<odin:gridDataCol name="aaa152"/>
			<odin:gridDataCol name="aae100" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="aae140" header="险种类型" editor="select"  hidden="true"/>
			<odin:gridColumn dataIndex="aaz112" header="分账规则ID" hidden="true"/>
			<odin:gridColumn dataIndex="aaa035" width="120" header="分帐规则名称"/>
			<odin:gridColumn dataIndex="aaz289" width="80" header="征缴规则参数" editor="select"/>
			<odin:gridColumn dataIndex="aaa045" width="100" header="个人缴纳划帐比例"/>
			<odin:gridColumn dataIndex="eaa042" width="100" header="个人缴纳划帐金额"/>
			<odin:gridColumn dataIndex="aaa043" width="100" header="单位缴纳划帐比例"/>
			<odin:gridColumn dataIndex="eaa043" width="100" header="单位缴纳划帐金额"/>
			<odin:gridColumn dataIndex="aaa047" width="100" header="财政拨入账户比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa044" width="100" header="财政拨入账户金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa049" header="个帐缴纳统筹比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa045" header="个帐缴纳统筹金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa051" header="其他来源二划帐比例" hidden="true"/>
			<odin:gridColumn dataIndex="eaa046" header="其他来源二划账金额" hidden="true"/>
			<odin:gridColumn dataIndex="aaa054" hidden="true" header="开始年龄" />
			<odin:gridColumn dataIndex="aaa055" hidden="true" header="结束年龄" />
			<odin:gridColumn dataIndex="aac004" hidden="true" header="性别" editor="select" />
			<odin:gridColumn dataIndex="aae041" width="60" header="开始年月"/>
			<odin:gridColumn dataIndex="aae042" width="60" header="结束年月"/>
			<odin:gridColumn dataIndex="akc021" width="80" header="医疗人员类别" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="eaa001" header="医保缴费年限下限" hidden="true"/>
			<odin:gridColumn dataIndex="eaa002" header="医保缴费年限上限" hidden="true"/>
			<odin:gridColumn dataIndex="eac076" header="特殊人员类别" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="eac077" header="二乙标记"  editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="eac078" header="建国前老工人标记" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="aab019" header="单位性质"  editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="eac070" header="待遇享受状态" editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="aaa152" header="军转级别"  editor="select" hidden="true"/>
			<odin:gridColumn dataIndex="aae100" header="当前有效标志"  editor="select" hidden="true" isLast="true"/>			
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
	
<odin:hidden  property="aaz112" value="0"/>
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
		clearAaz289();
	    Ext.getCmp('mygroupbox').hide();
    	//getLedgPara();
});
</script>
</odin:base>
</body>
</html>

