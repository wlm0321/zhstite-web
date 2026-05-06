<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>修改养老人员参保信息</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
</head>
<body>
<odin:base>
<script type="text/javascript" src="insureAlertTime.js"></script>
<script type="text/javascript" src="findAc02InfoStub.js"></script>

<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/stopsixmonths/SaveAction.do?method=save" method="post">
<odin:hidden property="aac003_1" />
<odin:hidden property="aac001_1"/>
<odin:hidden property="eac001_1"/>
<odin:hidden property="aae135_1"/>
<odin:hidden property="aaz159"/>
<odin:hidden property="aaz157"/>

<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false" value="28"  required="true"/>  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false" value="G9" required="true" />
		  	<odin:dateEdit property="systimes" label="操作日期" format="Y-m-d"  disabled="true"/>
		 </tr>		     		   
	</table>
</odin:groupBox>	


<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox1" title="业务信息修改" collapsible="true">
<div id="specificinfo">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:tabLayOut />
		 <tr>
		   <odin:textEdit property="aac033"  label="养老首次参保日期"  required="true" onchange="alerttime()" />
	       <odin:textEdit property="aae206" label="养老账户建立年月"  required="true" onchange="alerttime()" />
	   </tr>		
	   <tr>
	   		<odin:textEdit property="aae030c" label="养老参保年月"  required="true"  onchange="alerttime()"/>
		   <odin:textEdit property="aae030j" label="养老缴费年月"  required="true"  onchange="alerttime()"/>
	   </tr>   
	</table>
</div>
</odin:groupBoxNew>

</odin:form>	
<script>
	Ext.onReady(function(){
				time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


