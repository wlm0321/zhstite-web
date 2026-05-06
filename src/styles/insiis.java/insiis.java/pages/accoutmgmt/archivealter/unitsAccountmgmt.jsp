<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位老数据到账</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="unitsAccountmgmt.js"></script><tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
    <odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" iconCls="iconToolBarBtnSave" handler="save" isLast="true"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">

</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/alertretire/UnitsAccountsaveAction.do?method=unitsAccountsave" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="checkUnitsInsuresState" selectFailure="orgSearch"/>
			  	   <odin:hidden property="aab001_" />
				   <odin:hidden property="aab004_" />
				    <odin:hidden property="aaz001_1" />
				    	    <odin:hidden property="aaz001" />
			   </tr>			    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
  <tr>
     <td>
		<odin:groupBox title="到账信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
				 <odin:dateEdit property="aae035" label="未到账年月"  required="true"  format="Ym" onchange="checkaae035()"/>
				 <odin:dateEdit property="aae036" label="到账年月"  required="true"  format="Ym" onchange="checkaae036()"/>
			   </tr>	
			  		    		   
			</table>
		</odin:groupBox>		
     </td>      
     
</table>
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

