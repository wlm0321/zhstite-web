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
<script type="text/javascript" src="InsAccountParaMaintain.js"></script>
<script type="text/javascript" src="getInsAccInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form
		action="/com/insigma/siis/local/module/insuredmgmt/insaccountparamaintain/SaveAction.do?method=save"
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
	<odin:groupBox title="险种建帐参数维护">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:select  property="aae140" label="险种类型" codeType="AAE140"></odin:select>
				<odin:select property="eac086" label="是否建帐" codeType="EAC086"></odin:select>
				<odin:dateEdit property="eac102" format="Ym" label="建帐年月"></odin:dateEdit>
		        <odin:hidden property="flag" name="insAccountParaMaintainForm" />
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac086" codeType="EAC086"></odin:gridSelectColJs>
		<odin:editgrid property="aa04" title="险种建帐参数" width="796" height="400"
			autoFill="false" rowDbClick="doubleclick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="eac086" />
				<odin:gridDataCol name="eac102" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="险种类型" width="100"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
				<odin:gridColumn header="是否建帐" width="100" dataIndex="eac086"
					codeType="EAC086" editor="select" edited="false"/>
				<odin:gridColumn header="建帐日期" width="100" 
					dataIndex="eac102" edited="false" isLast="true" />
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



