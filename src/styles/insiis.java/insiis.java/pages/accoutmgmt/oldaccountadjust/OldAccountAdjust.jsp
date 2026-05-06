<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老/医保账户调整</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OldAccountAdjust.js"></script>
<script type="text/javascript" src="findpersonoldinfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldaccountadjust/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<div id="medical">
<table width="100%">
	<tr>
		<odin:hidden property="aac001"/>
		<odin:hidden property="eac001"/>
		<odin:hidden property="aac003"/>
		<!--<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
		<odin:textEdit property="aae044" label="单位名称"></odin:textEdit>-->
	</tr>
	<tr>
		<odin:dateEdit property="aae001" label="年度" format="Y" readonly="true" width="140"/>
		<odin:select property="aae140" label="险种" codeType="AAE140" editor="false" width="140"/>
		<odin:select property="ezd001" label="特殊标志" codeType="EZD001" editor="false" width="140"/>
	</tr>
	<tr>
		<odin:textEdit property="aic020" label="人员缴费基数" value="0" width="140"/>
		<odin:textEdit property="aae021" label="单位应缴划账金额" value="0" width="140"/>
		<odin:textEdit property="aae023" label="个人应缴划账金额" value="0" width="140"/>
	</tr>
	<tr>
		<odin:textEdit property="aae027" label="个帐应缴统筹划账金额" value="0" width="140"/>
		<odin:textEdit property="aae025" label="财政应拨划账金额" value="0" width="140"/>
		<odin:textEdit property="aae029" label="其他来源应缴划账金额" value="0" width="140"/>
	</tr>
	<tr>
		<odin:textEdit property="eac003" label="缴费月数" value="0" width="140"/>
		<odin:textEdit property="aae013" label="备注" colspan="4" size="79"/>
	</tr>
</table>
</div>
		<odin:groupBoxNew contentEl="medical" property="mygroupBox1" title="账户调整信息"  collapsible="true"></odin:groupBoxNew>

<div id="div_grid"></div>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa097" codeType="AAA097" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac074" codeType="EAC074" ></odin:gridSelectColJs>
<odin:editgrid  property="ic53" title="人员养老账户信息" counting="false" autoFill="true" applyTo="div_grid"
				grouping="true" groupCol="year"  width="787" height="410" afteredit="updateFlag">
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="check"/>
	    <odin:gridDataCol name="year"/>
	    <odin:gridDataCol name="flag"/>
	  	<odin:gridDataCol name="aaz118"/>
	  	<odin:gridDataCol name="aaa119"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaz117"/>
	  	<odin:gridDataCol name="aaz159"/>
	  	<odin:gridDataCol name="aac001"/>
	    <odin:gridDataCol name="aae228"/>
	  	<odin:gridDataCol name="aae003"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="eic004"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae029"/>
	    <odin:gridDataCol name="aaz223"/>
	  	<odin:gridDataCol name="eaz058"/>
	  	<odin:gridDataCol name="aaa097"/>
	  	<odin:gridDataCol name="aaz002"/>
	  	<odin:gridDataCol name="aaz116"/>
	  	<odin:gridDataCol name="eac074" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="选择" dataIndex="check" editor="checkbox" width="40" edited="true"/>
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
    	<odin:gridColumn  header="修改标志" dataIndex="flag" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员账户收入明细ID" dataIndex="aaz118" edited="false" hidden="true"/>
    	<odin:gridColumn  header="账户类型" dataIndex="aaa119" edited="false" hidden="true"/>
		<odin:gridColumn  header="特殊标志" dataIndex="ezd001" editor="select" codeType="EZD001" hidden="true" edited="true" width="50"/>
    	<odin:gridColumn  header="个人账户年度台帐ID" dataIndex="aaz117" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员ID" dataIndex="aac001" edited="false" hidden="true"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="80" editor="text" edited="true"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aic020"  width="100" editor="text" edited="true"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="80" editor="text" edited="false" hidden="true"/>
        <odin:gridColumn  header="缴费基数" dataIndex="eic004" width="80" editor="text" edited="true" hidden="true"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" width="60" decimalPrecision="2" editor="number" edited="false"/>
	  	<odin:gridColumn  header="单位应缴划账金额" dataIndex="aae021" width="110" decimalPrecision="2" editor="number" edited="true"/>
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" width="110" decimalPrecision="2" editor="number" edited="true"/>
	  	<odin:gridColumn  header="财政应拨款划账金额" dataIndex="aae025" width="110" hidden="true" decimalPrecision="2" editor="number" edited="true"/>
	  	<odin:gridColumn  header="个帐应缴统筹划账金额" dataIndex="aae027" width="110" hidden="true" decimalPrecision="2" editor="number" edited="true"/>
	  	<odin:gridColumn  header="其他来源二应缴划账金额" dataIndex="aae029" width="110" hidden="true" decimalPrecision="2" editor="number" edited="true"/>
    	<odin:gridColumn  header="人员征缴计划明细ID" dataIndex="aaz223" edited="false" hidden="true"/>
    	<odin:gridColumn  header="结算单ID" dataIndex="eaz058" edited="false" hidden="true"/>
    	<odin:gridColumn  header="账户收支类型" dataIndex="aaa097" edited="false" hidden="true"/>
    	<odin:gridColumn  header="业务日志ID" dataIndex="aaz002" edited="false" hidden="true"/>
    	<odin:gridColumn  header="个人账户ID" dataIndex="aaz116" edited="false" hidden="true"/>
		<odin:gridColumn  header="到账日期" dataIndex="aae228" width="80" edited="false" editor="text" edited="true"/>
	  	<odin:gridColumn  header="到账状态" dataIndex="eac074" width="80" editor="select" codeType="EAC074" edited="true" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
          <odin:groupBoxNew contentEl="div_grid" property="mygrid" collapsible="false"></odin:groupBoxNew>

</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	
	var filter = "aaa105 like '1%'";
	if(MDParam.param2=='2'){  //模块参数2的值为2时，进行以下操作
		Ext.getCmp('mygrid').hide();
		var date=SysParam.sysdate;
		document.all.aae001.value=date.format("Y");//年度
		filter ="aaa105 like '2%'";
	}
	else
		Ext.getCmp('mygroupBox1').hide();
	odin.loadDataForSelectStore("aae140","AAE140",null,filter,null);
});

</script>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

