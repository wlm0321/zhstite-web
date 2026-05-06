<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>月平均工资调整</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="avgSalaryAlter.js"></script>
<script type="text/javascript" src="loadAvgSalaryStub.js"></script>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:separator/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:separator/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>

<tags:SysParam/>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/avgsalaryalter/SaveAction.do?method=save" method="post">
<odin:groupBox title="月平均工资信息">
	<table border="0" align="center" width="100%" cellpadding="0" cellspacing="0">
	 	<tr>
    		 <tags:BasicCorpInfoSimple selectSuccess="doChange"/> 
			 <odin:dateEdit property="eaa021" label="启用年月" format="Ym" onchange="eaa021Change()"/>
  		</tr>
  		<tr>
    		 <odin:numberEdit property="eaa023" label="上年度月平均工资" required="true"/>
			 <td></td><td></td>
			 <td></td><td></td>
  		</tr>               
	</table>
</odin:groupBox> 
<odin:hidden property="eaa023s"/>	
</odin:form>
<script>
	Ext.onReady(function(){	
		document.all.eaa021.value = Math.round(SysParam.opym/100)*100+1;	
	});
</script>     	   	
</odin:base>
</body>
</html>


