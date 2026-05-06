<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>所属行业行业风险对应参数维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="IndRiskParaMaintain.js"></script>
<script type="text/javascript" src="getIndRiskInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/indriskparamaintain/SaveAction?method=save"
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
			<odin:buttonForToolBar text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
			<odin:buttonForToolBar text="保存(<u>S</u>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:groupBox title="所属行业行业风险对应参数维护">
			<table border="0" id="myform1" align="center" width="100%"
				cellpadding="0" cellspacing="0">
				<tr>
					<odin:textEdit property="eaz092" label="参数ID" readonly="true"
						value="0"></odin:textEdit>
					<odin:select property="aab022" label="所属行业" codeType="AAB022"></odin:select>
					<odin:select property="aaa149" label="行业风险类别" codeType="AAA149"></odin:select>
				</tr>
				</table>
		</odin:groupBox>
		
        <odin:gridSelectColJs name="aab022" codeType="AAB022"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa149" codeType="AAA149"></odin:gridSelectColJs>
		<odin:editgrid property="ea05" title="所属行业行业风险对应参数" width="780"
			height="385" autoFill="false" rowDbClick="doubleclick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz092" />
				<odin:gridDataCol name="eab022" />
				<odin:gridDataCol name="aaa149" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="参数ID" width="100"
					dataIndex="eaz092" edited="false" />
				<odin:gridColumn header="所属行业" width="100" dataIndex="aab022" codeType="AAB022"
					editor="select" edited="false" />
				<odin:gridColumn header="行业风险类别" width="100" dataIndex="aaa149" codeType="AAA149"
				   editor="select"	 edited="false" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>
</odin:base>
</body>
</html>



