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
<tags:SysParam />
</head>
<body>
<odin:base>
<script type="text/javascript" src="sixmonthsstop.js"></script>
<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="停保6个月(<u>C</u>)" handler="stopSave" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" isLast="true"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/stopsixmonths/SixstopsaveAction.do?method=sixstopsave" method="post">
<odin:hidden property="aac003" />
<odin:hidden property="aac001"/>
 


<odin:groupBox title="">
			<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			   <tr>
			   <odin:numberEdit  property="aae030"  label="业务时间"   required="true" value='0'/>
			   </tr>
			   	   <tr>提示：</tr>
			   <tr>&nbsp;&nbsp;&nbsp;&nbsp;如业务时间没填写就按当前业务期开始6个月的延迟</tr>
			   <tr>&nbsp;</tr>	
		 </table>
</odin:groupBox>


</odin:form>	
<script>
	Ext.onReady(function(){
	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


