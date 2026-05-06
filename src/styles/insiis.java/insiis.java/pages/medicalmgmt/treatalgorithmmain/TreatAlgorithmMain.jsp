<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇算法主表维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="treatAlgorithmMain.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</head>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="新增"  handler="doNew"/>	
	<odin:buttonForToolBar  text="保存" handler="doSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>

<odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:grid property="grid1" title="待遇算法"  rowDbClick="doDbClick" autoFill="true" width="780" height="200" >
	<odin:gridJsonDataModel >
	  <odin:gridDataCol name="eke029" />
	  <odin:gridDataCol name="eke030" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="aae100" />
	  <odin:gridDataCol name="aae013" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  header="算法ID" dataIndex="eke029" width="60"/>
	  <odin:gridColumn  header="算法名称" dataIndex="eke030" editor="text" width="150"/>
	  <odin:gridColumn  header="开始日期" dataIndex="aae030"  width="80"/>
	  <odin:gridColumn  header="终止日期" dataIndex="aae031"  width="80"/>
	  <odin:gridColumn  header="有效标志" dataIndex="aae100" width="80" codeType="aae100" editor="select"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013"  width="80"  isLast="true"/>
	  
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
	        	data:[]
	    	}
	</odin:gridJsonData>		
</odin:grid> 

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/treatalgorithmmain/SaveAction.do?method=save" method="post">
<odin:groupBox title="待遇算法明细">
	<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="eke030" label="算法名称" required="true" size="20"/>
	     <odin:dateEdit property="aae030" label="开始日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="20"/>	
	     <odin:dateEdit property="aae031" label="终止日期" required="true" onkeydown="doTab(this)" onblur="doAae031(this)" size="20"/>	 
	   </tr>
	   <tr>			
	     <odin:select property="aae100" label="当前有效标志" required="true" codeType="aae100" size="20"/>
	     <odin:textEdit property="aae013" label="备注" size="20"/>		
	     <odin:hidden property="eke029"/>							 
	   </tr>	   	    
	</table>
</odin:groupBox>  
</odin:form>    		 
</html>

