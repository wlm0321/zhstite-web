<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保用工性质变更</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>

<script type="text/javascript" src="ygxzchange.js"></script>
<script type="text/javascript" src="getPersonhkStub.js"></script>



<tags:ShortcutKey />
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
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/ygxzchange/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001" />	
 <odin:hidden property="aac003" />
<odin:hidden property="aae135" />
<odin:hidden property="eac001" />
<table width="98%" align="center">
<tr> 
<td>
				<odin:groupBox title="变动信息">
				<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
					<tr>
      			<odin:select property="aac013" label="居保户籍性质" required="true" codeType="aac013"   ></odin:select>
      				</tr>
      			</table>
	  			</odin:groupBox>
   			<td>
   			</tr>
</table>

<script>
	Ext.onReady(function(){
	
	
		
		
		
	});
</script>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>

