<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
 
<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>征缴结算确认</title>
<odin:head/>

<script type="text/javascript" src="Confirm.js"></script>



<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save1" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:SysParam/>
<odin:form action="/com/insigma/siis/local/module/confirm/SaveAction.do?method=save" method="post">
	 <odin:groupBox title="用户确认" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:select property="aab301" label="行政区划" codeType="aab301" required="true" filter="aaa102 in('330400','330402','330411')"/>
					<odin:select property="ggg100"  label="业务类型" codeType="GGG100" required="true"  />
					<odin:select property="ggg101" label="是否通过" codeType="GGG101" required="true"/>		
				</tr>
				<tr>
		   			<odin:dateEdit property="aae002" label="业务期" required="true" format="Ym" />
					<odin:select property="aae011" label="确认人" value="<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>" codeType="AAE011" readonly='true' required="true"/>
				</tr>
				<tr>	
		   		</tr>
		   		<tr>
		   			<odin:textarea property="ggg102" label="业务内容" colspan="12" cols="120" rows="4" />	
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="12" width="620"/>
		   		</tr>
		   		</table>
		</odin:groupBox>

 </odin:form>              
<tags:SysParam/>
</odin:base>
</body>
</html>

