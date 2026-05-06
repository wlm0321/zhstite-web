<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本信息修改</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="InfoAlter.js"></script>
<script type="text/javascript" src="getIf01Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/infoalter/SaveAction.do?method=save" method="post">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <odin:hidden property="aac001"/>
        <odin:hidden property="aac003"/>
        <odin:hidden property="aae135"/>
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
				    <odin:select property="ifa001" label="政治面貌" codeType="IFA001" />
					<odin:select property="ifa002" label="文化程度" codeType="IFA002" />
					<odin:select property="ifa003" label="健康状况" codeType="IFA003" />
				</tr>
				<tr>
					<odin:textEdit property="aae007" label="邮编" />
					<odin:textEdit property="aae006" label="常年居住地" maxlength="100" size=""  colspan="4" />
				</tr>	
				<tr>
				    <odin:textEdit property="aae005" label="联系电话" />
					<odin:select property="eab009" label="所在镇街道" codeType="EAB009" readonly="true" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/>
					<odin:select property="eab030" label="所在村社区" codeType="EAB030" readonly="true"/>
				</tr>   
				<tr>
				    <odin:select property="ifa004" label="人事档案存放" codeType="IFA004" />
					<odin:textEdit property="ifa006" label="档案存放部门" maxlength="100" size=""  colspan="4" />
				</tr> 	
				<tr>
				    <odin:textEdit property="ifa005" label="特长或兴趣爱好"  />
					<odin:select property="ifa007" label="退休后目前发挥作用" codeType="IFA007" />
					<odin:select property="ifa008" label="特殊人员情况" codeType="IFA008" />
				</tr>		   		      		   
			</table>
		</div>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="镇、街道信息" collapsible="true"></odin:groupBoxNew>
 

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	});
</script>
</body>
</html>
<tags:SysCalControl/>

