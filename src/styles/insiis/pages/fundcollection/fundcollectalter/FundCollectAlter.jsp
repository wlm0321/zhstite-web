<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员缴费记录调整</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="getAab004Stub.js"></script>
<script type="text/javascript" src="FundCollectAlter.js"></script>
<script type="text/javascript" src="getPersonFundCollectInfoStub.js"></script>
<script type="text/javascript" src="getPersonFundCollectInfoByManualUpdateStub.js"></script>
<script type="text/javascript" src="getPersonFundCollectInfoByManualInsertStub.js"></script>
<script type="text/javascript" src="checkeFundCollectIsAuditStub.js"></script>

<body>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"  iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>

<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
<odin:hidden property="aac001_p"/> 
<odin:hidden property="deleteflag_p"/> 

<odin:toolBar property="myToolBar">	
  <odin:separator />
  <odin:buttonForToolBar text="缴费明细调整" handler="openAlterWindow" split="true"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="缴费明细增加" handler="openInsertWindow" split="true"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="缴费明细核销" handler="openDeleteWindow" split="true"></odin:buttonForToolBar>
  <odin:separator/>
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove" cls="x-btn-text-icon" tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
  <odin:separator/>
  <odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true" cls="x-btn-text-icon" tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/fundcollectalter/SaveAction.do?method=save" method="post">
<table width="100%" border="0" cellpadding="0" cellspacing="0">
	   <tr>
	   		<odin:textEdit property="aae013" label="备注" colspan="6" size="120"/>
	   </tr>
</table>	   
<div id="div1">
	<table width="100%" border="0" cellpadding="0" cellspacing="0">
	   <tr>
	     	<odin:select property="aae078" label="到帐标志" editor="true" codeType="AAE078" editor="false" onchange="changeAae079()"/>
		 	<td>
		 		<odin:checkbox property="choose" label="到账日期取应缴年月"  onclick="chooseAae079()"/>
		 	</td>
		 	<odin:dateEdit property="aae079" label="到账日期" maxlength="8" format="Y-m-d" onchange="checkAae079(this)" width="140"/>
	   </tr>
	   <tr>
	   		<odin:select property="aaz289" label="征缴费率" codeType="AAZ289" onchange="changeAaz289()"></odin:select>
	   		<odin:textEdit property="aaa027" label="统筹区编码"  onchange="changeAaa027()"></odin:textEdit>
	   </tr>
	</table>
</div>
<odin:groupBoxNew contentEl="div1" property="mygroupBox1" title="输入到账变更信息" collapsible="true"></odin:groupBoxNew>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>

<odin:editgrid  property="grid3" topBarId="myToolBar" filterFunc="doFilterCheck" title="人员应征明细" counting="true" autoFill="false"
				grouping="true" groupCol="year" width="780" sm="row" height="420" forceNoScroll="false" afteredit="updateFlag">
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="check"/>
	    <odin:gridDataCol name="year"/>
	    <odin:gridDataCol name="flag"/>   
	     <odin:gridDataCol name="aaa027"/>
	    <odin:gridDataCol name="aaz157"/>
	    <odin:gridDataCol name="aaz159"/>
	    <odin:gridDataCol name="eac066"/>	
	    <odin:gridDataCol name="aac013"/>	
	    <odin:gridDataCol name="aaz223"/>
	    <odin:gridDataCol name="eaz058"/>
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aab001"/>
	    <odin:gridDataCol name="aab004"/>
	    <odin:gridDataCol name="aaz001"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>
	  	<odin:gridDataCol name="aab033"/>
	  	<odin:gridDataCol name="aaz289"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="selectall" gridName="grid3" dataIndex="check" editor="checkbox" checkBoxClick="checkac002" checkBoxSelectAllClick="checkAllac002" width="40" edited="true"/>
    	<odin:gridColumn  header="年度" dataIndex="year" width="30" hidden="true"/>
    	<odin:gridColumn  header="修改标志" dataIndex="flag" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员保险明细ID" dataIndex="aaz157" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员应征明细ID" dataIndex="aaz223" edited="false" hidden="true"/>
    	<odin:gridColumn  header="缴费结算单ID" dataIndex="eaz058" edited="false" hidden="true"/>
    	<odin:gridColumn  header="统筹区编码" dataIndex="aaa027" edited="true" width="60"/>
    	<odin:gridColumn  header="参保身份" dataIndex="eac066" editor="select" codeType="EAC066" edited="false" hidden="true"/>
    	<odin:gridColumn  header="用工形式" dataIndex="aac013" editor="select" codeType="AAC013" edited="false" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="60"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60" editor="text" edited="true"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" width="60" edited="false" editor="text" edited="true"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="80" edited="true" editor="text"/>
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100" edited="false"/>
		<odin:gridColumn  header="组织ID" dataIndex="aaz001" edited="false" hidden="true"/>
        <odin:gridColumn  header="缴费基数" dataIndex="aic020" width="80" editor="number" edited="true"
        			 countType="sum" renderer="odin.defaultSumRender"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="80" editor="number" edited="true"
        			 countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" width="60" decimalPrecision="2" editor="number" edited="false"
        			 countType="sum" renderer="odin.defaultSumRender"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" width="100" decimalPrecision="2" editor="number" edited="true"
	  				 countType="sum" renderer="odin.defaultSumRender"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022"width="100" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender"/>
	  	<odin:gridColumn  header="单位应缴划账金额" dataIndex="aae021" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender"/>
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender"/>
	  	<odin:gridColumn  header="个帐应缴统筹金额" dataIndex="aae026" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
	  	<odin:gridColumn  header="个帐应缴统筹划账金额" dataIndex="aae027" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true" />
	  	<odin:gridColumn  header="财政应拨款划账金额" dataIndex="aae025" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
	  	<odin:gridColumn  header="其他来源二应缴金额" dataIndex="aae028" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
	  	<odin:gridColumn  header="其他来源二应缴划账金额" dataIndex="aae029" width="130" decimalPrecision="2" editor="number" edited="true"
	  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="AAA115" editor="select" hidden="true" edited="true"/>
	  	<odin:gridColumn  header="应征类型" dataIndex="eac002" width="120" codeType="EAC002" editor="select" hidden="true" edited="true"/>
	  	<odin:gridColumn  header="征缴费率" dataIndex="aaz289" width="120" codeType="AAZ289" editor="select" edited="true"/>
	  	<odin:gridColumn  header="征收方式" dataIndex="aab033" width="60" codeType="AAB033" editor="select" edited="true"/>
		<odin:gridColumn  header="特殊标志" dataIndex="ezd001" editor="select" codeType="EZD001" hidden="true" edited="true" width="50"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" editor="text" edited="true"/>
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="AAE078" edited="true" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
<odin:window src="/pages/fundcollection/fundcollectalter/OpenQueryWindow.jsp" title="缴费明细查询" id="query" width="500" height="180" ></odin:window>
<odin:window src="/pages/fundcollection/fundcollectalter/OpenDeleteWindow.jsp" title="缴费明细删除" id="delete" width="500" height="180" ></odin:window>
<odin:window src="/pages/fundcollection/fundcollectalter/OpenInsertWindow.jsp" title="缴费明细增加" id="insert" width="750" height="500"></odin:window>
<odin:hidden property="aac001"/> 
<odin:hidden property="eac001"/> 
<odin:hidden property="aae135"/> 
<odin:hidden property="deleteflag"/> 
<odin:hidden property="row"/>
<odin:hidden property="auflag" />
</odin:form>
</body>
<script>
	Ext.onReady(function(){
	    Ext.getCmp('mygroupBox1').hide();
	});
</script>
</html>
<tags:SysCalControl/>
<tags:SysParam />

