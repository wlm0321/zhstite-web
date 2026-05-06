<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="shuihaochaxun.js"></script>
<script type="text/javascript" src="getAab069Stub.js"></script>
<script defer="defer" language="javascript"> 


</script>

</head>
<body>

<odin:base>  

	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>
	
	<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/shuihaochaxun/SaveAction.do?method=save" method="post">
	            	
	 
	 
	<odin:groupBox title="单位信息">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:textEdit property="aab030" label="税号" ></odin:textEdit>
	              	<odin:textEdit property="AAB069" label="单位" readonly="true"></odin:textEdit>
	              	<td><odin:button handler="doQuery" text="查询"></odin:button> </td>
	             </tr>
		    </table>
	 </odin:groupBox>
     
	</odin:form>
	
	

</odin:base>
</body>
</html>



