<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退回余额</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="findAc38MxStub.js"></script>
<script type="text/javascript" src="balancereturn.js"></script>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
	</odin:toolBar>


<odin:form action="/com/insigma/siis/local/module/fundcollection/fundback/BlsaveAction.do?method=blsave" method="post">

<tags:SysParam/>
<table width="98%" align="center">				
  <tr>
    <td>
     <odin:groupBox title="录入信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		   <tr> 
		   		<odin:numberEdit property="yjje" label="已补缴金额"  />
		   		<odin:numberEdit property="thje" label="退回金额"  />		 	
		   </tr>
		  
		  <tr>
		  	    <odin:hidden property="aac001"/>
		  	        <odin:hidden property="aac001_1"/>
			     <odin:hidden property="aac003"/>
			     			     <odin:hidden property="aae135"/>
			     <odin:hidden property="eac001"/>
				<odin:textarea property="aae013" label="备注" rows="4" colspan="8" maxlength="100"/>
		  </tr>
		</table>
     </odin:groupBox>     
   </td>
  </tr>
   
</table>
</odin:form>
</odin:base>
</body>
</html>


