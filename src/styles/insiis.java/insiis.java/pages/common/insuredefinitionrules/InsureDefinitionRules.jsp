<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位险种定义规则包</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InsureDefinitionRules.js"></script>
<script type="text/javascript" src="getRulesStub.js"></script>
<script type="text/javascript" src="getSpecialLogoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>

<odin:form action="/com/insigma/siis/local/module/common/insuredefinitionrules/SaveOrgInsureAction.do?method=saveOrgInsure" 
           method="post">
		<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
	    <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clears" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="查询(<U>F</U>)" handler="search" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar text="新增(<U>N</U>)" handler="add"  iconCls="iconToolBarBtnAdd"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
       <table width="100%" border="0" bgcolor="#99CCFF" 
              cellpadding="0" cellspacing="1">
			<tr bgcolor="#ffffff">
				<odin:select property="aab019" label="单位类型" onchange="clears()"
						codeType="AAB019" editor="false"  required="true"/>
				<odin:select property="eab014" label="单位属性" onchange="clears()"
						codeType="EAB014" editor="false" value="0" required="true"/>
				<odin:select property="ezd001" label="特殊标志"
						codeType="EZD001" editor="false" required="true"/>
			</tr>
			<tr bgcolor="#ffffff">
				<odin:select property="aae140" label="险种类型" onchange="getRulesType()"
				        codeType="AAE140" editor="false" required="true"/>
				<odin:select property="aaz289" label="征缴规则参数" codeType="AAZ289" required="true"
						editor="false" colspan="4" width="435" onchange="getEzd001()" />
			</tr>
			<tr bgcolor="#ffffff">
				<odin:select property="aab033" label="&nbsp;征收方式" value="2"
						codeType="AAB033" editor="false" required="true"/>
				<odin:select property="eaa018" label="默认选中" value="1" 
						codeType="EAA018" editor="false" required="true"/>
				<odin:select property="eac086" label="是否建账" value="0" 
				        codeType="EAC086" editor="false" required="true"/>
			</tr>
			<tr  bgcolor="#ffffff">
				<odin:textEdit property="eaz131" label="险种规则名" onchange="checkEaz131()" 
						required="true" maxlength="50" />
				<odin:textEdit property="aaa027" label="统筹区编码" value="330400" required="true"/>
				<odin:select property="aae100" label="当前有效标志" value="1"
				        codeType="AAE100" editor="false" required="true"/>
			</tr>
			<tr  bgcolor="#ffffff">
				<odin:textIconEdit property="eaz138_s" label="绑定费率" readonly="true" width="690" required="false" colspan="6" iconClick="openeaz138"/>
				<odin:hidden property="eaz138"/>
			</tr>
		</table>
		
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab014" codeType="EAB014"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaa018" codeType="EAA018"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac086" codeType="EAC086"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
		<odin:grid property="ea33" title="险种规则信息列表------请双击编辑信息" width="790" height="320" rowDbClick="doubleclick">
		<odin:gridJsonDataModel>
		        <odin:gridDataCol name="eaz130" />
			    <odin:gridDataCol name="eaz131" />
			    <odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="eab014" />
				<odin:gridDataCol name="aab019" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aab033" />
				<odin:gridDataCol name="eaa018" />
				<odin:gridDataCol name="eac086" />
				<odin:gridDataCol name="aae100" />
				<odin:gridDataCol name="ezd001" />
				<odin:gridDataCol name="eaz138_s" />
				<odin:gridDataCol name="eaz138" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="险种规则ID" width="100" dataIndex="eaz130"
					edited="false" editor="text" hidden="true"/>
				<odin:gridColumn header="险种规则名" width="150" dataIndex="eaz131"
					edited="false" editor="text"/>
				<odin:gridColumn header="征缴规则参数" width="200" dataIndex="aaz289"
					edited="false" editor="select" />
				<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027"
					edited="false" editor="text" hidden="true"/>
				<odin:gridColumn header="单位属性" width="80" dataIndex="eab014"  
				    edited="false" editor="select" hidden="true"/>
				<odin:gridColumn header="单位类型" width="80" dataIndex="aab019"
					edited="false" editor="select" hidden="true"/>
				<odin:gridColumn header="险种类型" width="120" dataIndex="aae140"
					edited="false" editor="select" />
				<odin:gridColumn header="特殊标志" width="80" dataIndex="ezd001"
					edited="false" editor="select"/>
				<odin:gridColumn header="征收方式" width="80" dataIndex="aab033"
					edited="false" editor="select" />
				<odin:gridColumn header="默认选中" width="80" dataIndex="eaa018"
					edited="false" editor="select"/>
				<odin:gridColumn header="是否建账" width="80" dataIndex="eac086"
					edited="false" editor="select" hidden="true"/>
				<odin:gridColumn header="当前有效标志" width="100" dataIndex="aae100"
				    edited="false" editor="select"/>
				<odin:gridColumn header="绑定费率名称" dataIndex="eaz138_s" hidden="true" width="200" />
				<odin:gridColumn header="绑定费率" dataIndex="eaz138" hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	        {
              data:[]
            }
            </odin:gridJsonData>
		</odin:grid>
<odin:hidden property="eaz130"/>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){	
	chearAaz289();
	chearEzd001();
	//getInsureRules();
	});
</script>
</body>
</html>
<tags:SysCalControl/>

