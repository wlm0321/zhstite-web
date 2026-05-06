<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>补缴规则参数维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DeferredParaMaintain.js"></script>
<script type="text/javascript" src="getPayRulesInfoStub.js"></script>
<script type="text/javascript" src="getTransferRulesInfoStub.js"></script>
</head>
<body>
<odin:form action="/com/insigma/siis/local/module/fundcollection/deferredparamaintain/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	    <odin:buttonForToolBar  text="划账" handler="huazhang" />
	    <odin:buttonForToolBar  text="新增" handler="add" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<div id="test1">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aaa121" label="业务类型" codeType="AAA121" editor="false"/>
				<odin:select property="aae140" label="险种类型" codeType="AAE140" editor="false" required="true"/>
				<td colspan="2">						
					<table>
						<tr>
							<odin:dateEdit property="aae041" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;起始年月" 
							               size="9" format="Ym" onchange="checkAae041(this)"/>
							<td nowrap>-</td>
							<odin:dateEdit property="aae042" size="9" format="Ym" onchange="checkAae042(this)"/>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<odin:textEdit property="eaa006" label="缴费基数" />
				<odin:select property="ezd001" label="特殊标志" codeType="EZD001" editor="false" value="00"/>
			    <odin:select property="aae100" label="当前有效标志" codeType="AAE100" value="1" editor="false"/>
			</tr>
			<tr>
				<odin:textEdit property="aaa041" label="个人缴费比例" value="0.08" />
				<odin:textEdit property="aaa042" label="单位缴费比例" value="0.12" />
				<odin:select property="eaa005" label="缴费基数取值类型" codeType="EAA005" editor="false" value="1"/>
			</tr>
			<tr>
				<odin:textEdit property="eaa007" label="个人缴费金额" value="0" />
				<odin:textEdit property="eaa010" label="单位缴费金额" value="0" />
				<odin:select property="eaa004" label="征缴比例取值类型" codeType="EAA004" editor="false" value="1"/>
			</tr>
			<tr>
				<odin:textEdit property="aaa046" label="财政划拨比例" value="0"/>
				<odin:textEdit property="aaa050" label="其他二缴费比例" value="0"/>
				<odin:textEdit property="aaa048" label="个人账户缴纳统筹比例" value="0"/>
			</tr>
			<tr>
				<odin:textEdit property="eaa013" label="财政划拨金额" value="0"/>
				<odin:textEdit property="eaa040" label="其他二缴费金额" value="0"/>
				<odin:textEdit property="eaa014" label="个人账户缴纳统筹金额" value="0"/>
			</tr>
		</table>
    </div>
    <odin:groupBoxNew contentEl="test1" property="mygroupBox1" title="补缴缴费规则" collapsible="true"></odin:groupBoxNew>
    
	<div id="test2">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		    <tr>
				<odin:textEdit property="eaa048" label="划账基数"/>
				<odin:dateEdit property="aae041_" label="开始年月" format="Ym" onchange="checkAae041(this)"/>
				<odin:dateEdit property="aae042_" label="结束年月" format="Ym" onchange="checkAae042_(this)"/>
			</tr>
			<tr>
				<odin:textEdit property="aaa045" label="个人划账比例" value="0"/>
				<odin:textEdit property="aaa043" label="单位划账比例" value="0"/>
				<odin:textEdit property="aaa047" label="财政划账比例" value="0"/>
			</tr>
			<tr>
				<odin:textEdit property="eaa042" label="个人划账金额" value="0"/>
				<odin:textEdit property="eaa043" label="单位划账金额" value="0"/>
				<odin:textEdit property="eaa044" label="财政划账金额" value="0"/>
			</tr>
			<tr>
				<odin:textEdit property="aaa049" label="个人账户缴纳统筹划账户比例" value="0"/>
				<odin:textEdit property="aaa051" label="其他二划账比例" value="0"/>
				<odin:select property="eaa047" label="划账基数取值类型" codeType="EAA047" editor="false" value="1"/>
			</tr>
			<tr>
				<odin:textEdit property="eaa045" label="个人账户缴纳统筹划账金额" value="0"/>
				<odin:textEdit property="eaa046" label="其他二划账金额" value="0"/>
				<odin:select property="eaa041" label="划账比例取值类型" codeType="EAA041" editor="false" value="1"/>
			</tr>
			<tr>
			    <odin:select property="aae100_" label="当前有效标志" codeType="AAE100" editor="false" value="1"/>
		    </tr>
		</table>
    </div>
    <odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="补缴划账规则" collapsible="false"></odin:groupBoxNew>

    <div id="div_grid1"></div>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaa005" codeType="EAA005"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaa004" codeType="EAA004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:editgrid property="aa51" width="782" height="210" applyTo="div_grid1" sm="row" 
	               rowDbClick="doubleclick1" title="补缴缴费规则信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="aaz314"></odin:gridDataCol>
			<odin:gridDataCol name="aaa121"></odin:gridDataCol>
			<odin:gridDataCol name="aae140"></odin:gridDataCol>
			<odin:gridDataCol name="aae041"></odin:gridDataCol>
			<odin:gridDataCol name="aae042"></odin:gridDataCol>
			<odin:gridDataCol name="eaa005"></odin:gridDataCol>
			<odin:gridDataCol name="eaa006"></odin:gridDataCol>
			<odin:gridDataCol name="eaa004"></odin:gridDataCol>
			<odin:gridDataCol name="aaa041"></odin:gridDataCol>
			<odin:gridDataCol name="eaa007"></odin:gridDataCol>
			<odin:gridDataCol name="aaa042"></odin:gridDataCol>
			<odin:gridDataCol name="eaa010"></odin:gridDataCol>
			<odin:gridDataCol name="aaa046"></odin:gridDataCol>
			<odin:gridDataCol name="eaa013"></odin:gridDataCol>
			<odin:gridDataCol name="aaa048"></odin:gridDataCol>
			<odin:gridDataCol name="eaa014"></odin:gridDataCol>
			<odin:gridDataCol name="aaa050"></odin:gridDataCol>
			<odin:gridDataCol name="eaa040"></odin:gridDataCol>
			<odin:gridDataCol name="ezd001"></odin:gridDataCol>
			<odin:gridDataCol name="aae100" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aaz314" width="80" header="补缴缴费规则参数ID" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa121" width="100" header="业务类型" editor="select" codeType="AAA121" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="aae140" width="100" header="险种类型" editor="select" codeType="AAE140" edited="false"/>
			<odin:gridColumn dataIndex="aae041" width="80" header="开始年月" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aae042" width="80" header="结束年月" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa005" width="80" header="缴费基数取值类型" editor="select" codeType="EAA005" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="eaa006" width="80" header="补缴缴费基数" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa004" width="80" header="征缴比例取值类型" editor="select" codeType="EAA004" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="aaa041" width="80" header="个人缴费比例" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa007" width="80" header="个人缴费金额" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aaa042" width="80" header="单位缴费比例" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa010" width="80" header="单位缴费金额" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aaa046" width="80" header="财政划拨比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa013" width="80" header="财政划拨金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa048" width="80" header="其他一缴费比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa014" width="80" header="其他一缴费金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa050" width="80" header="其他二缴费比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa040" width="80" header="其他二缴费金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="ezd001" width="80" header="特殊标志" editor="select" codeType="EZD001" edited="false" />
			<odin:gridColumn dataIndex="aae100" width="80" header="当前有效标志" editor="select" codeType="AAE100" edited="false" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:editgrid>
    <odin:groupBoxNew contentEl="div_grid1" property="mygrid1" collapsible="true"></odin:groupBoxNew>
	
    <div id="div_grid2"  ></div>
	<odin:gridSelectColJs name="eaa047" codeType="EAA047"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaa041" codeType="EAA041"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100_" codeType="AAE100"></odin:gridSelectColJs>
	<odin:editgrid property="aa49" width="782" height="160" applyTo="div_grid2" sm="checkbox" 
	               rowDbClick="doubleclick2" title="补缴划账规则信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="aaz316"></odin:gridDataCol>
			<odin:gridDataCol name="aae041_"></odin:gridDataCol>
			<odin:gridDataCol name="aae042_"></odin:gridDataCol>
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
			<odin:gridDataCol name="aae100_" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aaz316" width="80" header="划账规则参数ID" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aae041_" width="80" header="开始年月" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aae042_" width="80" header="结束年月" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa047" width="80" header="划账缴费基数取值类型" editor="select" codeType="EAA047" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="eaa048" width="80" header="划账基数" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa041" width="80" header="划账比例取值类型" editor="select" codeType="EAA041" edited="false" hidden="true"/>
			<odin:gridColumn dataIndex="aaa045" width="80" header="个人划账比例" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa042" width="80" header="个人划账金额" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aaa043" width="80" header="单位划账比例" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="eaa043" width="80" header="单位划账金额" edited="false" editor="text"/>
			<odin:gridColumn dataIndex="aaa047" width="80" header="财政划账比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa044" width="80" header="财政划账金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa049" width="80" header="其他一划账比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa045" width="80" header="其他一划账金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aaa051" width="80" header="其他二划账比例" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="eaa046" width="80" header="其他二划账金额" edited="false" editor="text" hidden="true"/>
			<odin:gridColumn dataIndex="aae100_" width="80" header="当前有效标志" editor="select" codeType="AAE100" edited="false" editor="text" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:editgrid>
    <odin:groupBoxNew contentEl="div_grid2" property="mygrid2" collapsible="false"></odin:groupBoxNew>
<odin:hidden property="aaz314" />
<odin:hidden property="aaz316" />
<odin:hidden property="flag" value="0"/>
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
    getPayRules();
	Ext.getCmp('mygroupBox2').hide();
	Ext.getCmp('mygrid2').hide();
});
</script>
</body>
</html>

