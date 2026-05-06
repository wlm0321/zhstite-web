<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>险种规则包</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InsureRelations.js"></script>
<script type="text/javascript" src="getInsureRelationsStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>

<odin:form action="/com/insigma/siis/local/module/common/insuredefinitionrules/SaveInsureRelationsAction.do?method=saveInsureRelations" 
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
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="新增(<U>N</U>)" handler="add"  iconCls="iconToolBarBtnAdd"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"
				isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table>
			<tr>
				<td height="16" >&nbsp;</td>
			</tr>
       </table>
       <table width="100%" border="0" bgcolor="#99CCFF" 
              cellpadding="0" cellspacing="1">
			<tr bgcolor="#ffffff">
				<odin:select property="eac066" label="&nbsp;&nbsp;参保身份" codeType="EAC066"
									editor="false" onchange="getRelations()" maxlength="15" />
				<odin:select property="eaz128" label="险种关系类型" codeType="EAZ128"
									editor="false" maxlength="15" />
			</tr>
           <tr bgcolor="#ffffff">
				<odin:select property="eaz126" label="&nbsp;&nbsp;险种类型一" codeType="AAE140"
				                    editor="false" maxlength="15" />
				<odin:select property="eaz127" label="险种类型二" codeType="AAE140"  
						            editor="false" maxlength="15" />
			</tr>
		</table>
		
		<table>
			<tr>
				<td height="10" >&nbsp;</td>
			</tr>
       </table>
		<odin:gridSelectColJs name="eaz126" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz127" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz128" codeType="EAZ128"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
		<odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="险种规则信息列表------请双击编辑信息" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="删除" handler="doCancel" isLast="true" />
		</odin:toolBar>
		<odin:grid property="ea32" width="790" height="320" rowDbClick="doubleclick" topBarId="btnToolBar">
		<odin:gridJsonDataModel>
		        <odin:gridDataCol name="eaz125" />
			    <odin:gridDataCol name="eaz126" />
			    <odin:gridDataCol name="eaz127" />
				<odin:gridDataCol name="eaz128" />
				<odin:gridDataCol name="eac066" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="险种关系ID" width="100" dataIndex="eaz125"
					edited="false" editor="text" hidden="true"/>
				<odin:gridColumn header="险种类型一" width="100" dataIndex="eaz126"
					edited="false" editor="select" codeType="AAE140"/>
				<odin:gridColumn header="险种类型二" width="110" dataIndex="eaz127"
					edited="false" editor="select" codeType="AAE140"/>
				<odin:gridColumn header="险种关系类型" width="100" dataIndex="eaz128"
					edited="false" editor="select" codeType="EAZ128"/>
				<odin:gridColumn header="参保身份" width="100" dataIndex="eac066"  
				    edited="false" editor="select" codeType="EAC066" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	        {
              data:[]
            }
            </odin:gridJsonData>
		</odin:grid>
<odin:hidden property="eaz125" value="0"/>
<odin:hidden property="delData"/>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){	
	//getRelations();
	});
</script>
</body>
</html>
<tags:SysCalControl/>

