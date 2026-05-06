<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getPersonRulesStub.js"></script>
<script type="text/javascript" src="personinsurerules.js"></script>
<script type="text/javascript" src="getPersoninsureRulesStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/common/insuredefinitionrules/SaveEa34Action.do?method=saveEa34" 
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
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="search" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="保存(<u>S</u>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>	
	<odin:groupBox title="个人险种定义维护">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="eac066" label="参保身份" codeType="EAC066" editor="false" onchange="eac066search" ></odin:select>
				<odin:select  property="aae140" label="险种类型" codeType="AAE140" editor="false" onchange="aae140search"></odin:select>
			</tr>
			<tr>
				<odin:select property="aae100" label="当前有效标志" codeType="AAE100" editor="false" ></odin:select>
				<odin:select property="ezd001" label="特殊标志" codeType="EZD001" editor="false" ></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:editgrid property="list" title="个人险种定义" width="796" height="400"
			autoFill="false" rowDbClick="doubleclick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz130" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="eac066" />
				<odin:gridDataCol name="ezd001" />
				<odin:gridDataCol name="aae100" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="险种规则ID" width="100" dataIndex="eaz130"
					edited="false" editor="text" hidden="true"/>
					<odin:gridColumn header="参保身份" width="150" dataIndex="eac066"
					codeType="EAC066" editor="select" edited="false"/>
				<odin:gridColumn id="yes" header="险种类型" width="150"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
				<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001"
					codeType="EZD001" editor="select" edited="false"/>
				<odin:gridColumn header="当前有效标志" width="100" dataIndex="aae100"
					codeType="AAE100" editor="select" edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
<odin:hidden property="eaz130" value="0" />
		</odin:form>
</odin:base>
<!-- <script>
	Ext.onReady(function(){	
	getRulesType();
	});
</script> -->

</body>
</html>



