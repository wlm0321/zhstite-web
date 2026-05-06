<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员参保险种增加</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="increinsurance.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="添加(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/increinsurance/SaveAction.do?method=save" method="post">
<odin:groupBox title="新增参保条件">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:textEdit property="eac001" label="社保编码"    required="true" />  
	 <odin:textEdit property="aae140" label="险种类型"    required="true" />  
		   <odin:textEdit property="aab001" label="单位编码"    required="true" />  
		 </tr>
	   <tr>
	   	<odin:numberEdit property="aae030" label="开始年月"    required="true" />
	   </tr>			     		   
	</table>
</odin:groupBox>	

</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 



