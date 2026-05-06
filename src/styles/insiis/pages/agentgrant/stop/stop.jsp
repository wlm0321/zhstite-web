<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>


<script type="text/javascript" src="stop.js"></script>
<script type="text/javascript" src="canChangeStub.js"></script>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代发人员暂停终止</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/stop/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>		
		<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			   <tr>
					   <odin:textEdit property="aac003" label="姓名" />
					   <odin:textEdit property="aae135" label="身份证" />
			   </tr>
			   <tr> 
			     <odin:textEdit property="aab001" label="单位编码" />
			  	 <odin:textEdit property="aab004" label="单位名称" colspan="6" width="500"/>
			   </tr>
			   <tr>
			     <odin:select property="aae160" label="变更类型"  codeType="AAE160" required="true" filter="aaa102 in ('7003','7004')"/>
			     <odin:dateEdit property="aae035" label="暂停年月" readonly="false" format="Ymd"/>   
			   </tr>
			   <tr> 
			  	 <odin:textEdit property="aae013" label="备注" colspan="6" width="542"/>
			   </tr>
			   <tr>			   	 
			   	 <odin:hidden property="aac001"/>
			   	 <odin:hidden property="aaz001"/>
			   </tr>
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
<tags:SysCalControl/>

