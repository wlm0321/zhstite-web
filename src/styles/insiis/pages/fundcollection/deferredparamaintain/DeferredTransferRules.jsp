<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>补缴划账规则参数维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DeferredTransferRules.js"></script>
<script type="text/javascript" src="getTransferRulesInfoStub.js"></script>
<script type="text/javascript" src="getPayRulesStub.js"></script>
<script type="text/javascript" src="getPayRuleStub.js"></script>
</head>
<body>
<odin:form action="/com/insigma/siis/local/module/fundcollection/deferredparamaintain/SaveTransferRulesAction.do?method=saveTransferRules" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	    <odin:buttonForToolBar  text="新增" handler="add" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="补缴划账规则参数信息">
	<table border="0" id="myform1"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	    <tr>
			<odin:select property="eaa081" label="补缴规则名" required="true" width="150" 
							onchange="getAaz314()" editor="false"/>
			<odin:textEdit property="eaa048" label="补缴划账基数" width="150" value="0"/>
			<td colspan="2">
				<table>
					<tr>
						<odin:dateEdit property="aae041" label="起止年月"
						format="Ym" size="12" required="true" maxlength="6" onchange="checkAae041(this)"/>
						<td nowrap>--</td>
						<odin:dateEdit property="aae042" required="true" format="Ym" size="12" 
						maxlength="6" required="true" onchange="checkAae042()"/>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<odin:textEdit property="aaa045" label="个人划账比例" width="150" value="0"/>
			<odin:textEdit property="aaa043" label="单位划账比例" width="150" value="0"/>
			<odin:select property="eaa047" label="划账基数取值类型" codeType="EAA047" width="150" editor="false" value="1"/>
		</tr>
		<tr>
			<odin:textEdit property="eaa042" label="个人划账金额" width="150" value="0"/>
			<odin:textEdit property="eaa043" label="单位划账金额" width="150" value="0"/>
			<odin:select property="eaa041" label="划账比例取值类型" codeType="EAA041" width="150" editor="false" value="1"/>
		</tr>
		<tr>
			<odin:textEdit property="aaa047" label="财政划账比例" width="150" value="0"/>
			<odin:textEdit property="aaa051" label="其他划账比例" width="150" value="0"/>
			<odin:textEdit property="aaa049" label="个账缴纳统筹划账比例" width="150" value="0"/>
		</tr>
		<tr>
			<odin:textEdit property="eaa044" label="财政划账金额" width="150" value="0"/>
			<odin:textEdit property="eaa046" label="其他划账金额" width="150" value="0"/>
			<odin:textEdit property="eaa045" label="个账缴纳统筹划账金额" width="150" value="0"/>
		</tr>
		    <odin:select property="aae100" label="当前有效标志" codeType="AAE100" width="150" editor="false" value="1"/>
	</table>
	</odin:groupBox>
	
	
	<div id="div_groupbox">
	<odin:groupBox title="相关补缴缴费规则信息">
	<table border="0" id="myform2"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:select property="aaa121" label="业务类型" codeType="AAA121" readonly="true" />
			<odin:select property="aae140" label="险种类型" codeType="AAE140" readonly="true" />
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
			<odin:textEdit property="eaa081_" label="补缴规则名称" readonly="true"/>
			<odin:select property="ezd001_" label="特殊标志" codeType="EZD001" readonly="true" />
		</tr>
	</table>
	</odin:groupBox>
	</div>		
    <odin:groupBoxNew contentEl="div_groupbox" property="mygroupbox" collapsible="true"></odin:groupBoxNew>
	
	<odin:gridSelectColJs name="eaa047" codeType="EAA047"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaa041" codeType="EAA041"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:editgrid property="aa49" width="782" height="230" sm="checkbox" 
	               rowDbClick="doubleclick" title="补缴划账规则信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="aaz316"></odin:gridDataCol>
			<odin:gridDataCol name="aae041"></odin:gridDataCol>
			<odin:gridDataCol name="aae042"></odin:gridDataCol>
			<odin:gridDataCol name="eaa047"></odin:gridDataCol>
			<odin:gridDataCol name="eaa048"></odin:gridDataCol>
			<odin:gridDataCol name="eaa041"></odin:gridDataCol>
			<odin:gridDataCol name="aaa045"></odin:gridDataCol>
			<odin:gridDataCol name="eaa042"></odin:gridDataCol>
			<odin:gridDataCol name="aaa043"></odin:gridDataCol>
			<odin:gridDataCol name="eaa043"></odin:gridDataCol>
			<odin:gridDataCol name="aaa047"></odin:gridDataCol>
			<odin:gridDataCol name="eaa044"></odin:gridDataCol>
			<odin:gridDataCol name="aaa049"></odin:gridDataCol>
			<odin:gridDataCol name="eaa045"></odin:gridDataCol>
			<odin:gridDataCol name="aaa051"></odin:gridDataCol>
			<odin:gridDataCol name="eaa046"></odin:gridDataCol>
			<odin:gridDataCol name="aae100" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aaz316" width="80" header="划账规则参数ID" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aae041" width="80" header="开始年月" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aae042" width="80" header="结束年月" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa047" width="80" header="补缴划账基数取值类型" editor="select" codeType="EAA047" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="eaa048" width="80" header="补缴划账基数" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa041" width="80" header="补缴划账比例取值类型" editor="select" codeType="EAA041" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="aaa045" width="80" header="个人划账比例" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa042" width="80" header="个人划账金额" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aaa043" width="80" header="单位划账比例" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa043" width="80" header="单位划账金额" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aaa047" width="80" header="财政划账比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa044" width="80" header="财政划账金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa049" width="80" header="个账缴纳统筹划账比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa045" width="80" header="个账缴纳统筹划账金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa051" width="80" header="其他二划账比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa046" width="80" header="其他二划账金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aae100" width="80" header="当前有效标志" edited="false" editor="select" codeType="AAE100" editor="text" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:editgrid>
	
<odin:hidden property="aaz314" value="0"/>
<odin:hidden property="aaz316" />
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
	    Ext.getCmp('mygroupbox').hide();
        var aaz314 = '<%=request.getParameter("orgid")%>';
		if(aaz314!="null"&&aaz314!=""){
		    document.all.aaz314.value = aaz314;
		    /**
		    var ODA_TRANSMIT_OBJECT = {};
            ODA_TRANSMIT_OBJECT.aaz314 = aaz314;
		    odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredparamaintain/GetTransferRulesInfoAction.do?method=getTransferRulesInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},getTransferRulesSucc,null);
	  			*/
		}
		getPayRulesName();
});
</script>
</body>
</html>

