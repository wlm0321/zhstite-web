<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>自付比例维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="conceitedMaintain.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</head>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="新增(<U>N</U>)"  handler="doNew" iconCls="iconToolBarBtnAdd"/>	
	<odin:buttonForToolBar  text="新增保存(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="比例生效(<U>C</U>)" handler="doEffective" iconCls="iconToolBarBtnCompute"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>

<odin:grid property="grid1" title="自付比例" rowDbClick="doDbClick" autoFill="true" width="780" height="200" >
	<odin:gridJsonDataModel >
	  <odin:gridDataCol name="aaz093" />
	  <odin:gridDataCol name="aaa102" />
	  <odin:gridDataCol name="aaa103" />
	  <odin:gridDataCol name="aaa105" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  header="ID" dataIndex="aaz093" hidden="true" />
	  <odin:gridColumn  header="自付比例ID" dataIndex="aaa102" editor="text" width="60"/>
	  <odin:gridColumn  header="自付比例类别" dataIndex="aaa103" editor="text" width="150"/>
	  <odin:gridColumn  header="自付比例" dataIndex="aaa105"  width="60"  isLast="true"/>	  
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
	        	data:[]
	    	}
	</odin:gridJsonData>		
</odin:grid> 

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/conceitedmaintain/SaveAction.do?method=save" method="post">
<odin:groupBox title="自付比例维护">
	<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="aaa102" label="自付比例ID" required="true" size="20"/>
	     <odin:textEdit property="aaa103" label="自付比例类别" required="true" size="20"/>	
	     <odin:textEdit property="aaa105" label="自付比例" required="true" size="20"/>
	     <odin:textEdit property="sxsj" label="生效时间" disabled="true" onkeydown="doTab(this)" required="true" onblur="doTime(this)" size="20"/>	 
	   </tr>
	     <odin:hidden property="aaz093"/>							    	    
	</table>
</odin:groupBox>  
</odin:form>    		 
</html>

