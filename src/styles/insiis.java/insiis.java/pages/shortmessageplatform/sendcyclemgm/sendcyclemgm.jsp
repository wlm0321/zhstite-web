<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>短信定期执行维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="getSendCycleStub.js"></script>
<script type="text/javascript" src="updateCycleStub.js"></script>
<script type="text/javascript" src="sendcyclemgm.js"></script>


<body onload="init()">
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	
	<odin:buttonForToolBar text="刷新(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="维护保存(<u>S</u>)"  handler="savechange" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar isLast="true" text="发送(<u>T</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form
		action="/com/insigma/siis/local/module/shortmessageplatform/sendcyclemgm/SaveAction.do?method=save"
		method="post">


				
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>

<odin:editgrid  property="smcyc"  title="短信定期执行周期"   groupCol="flag"  width="800" height="440"    >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="check" />
	    <odin:gridDataCol name="sbtype"/>	
	  	<odin:gridDataCol name="sbname"/>
	  	<odin:gridDataCol name="sbid"/>
	  	<odin:gridDataCol name="sbcyc"/>
	  	<odin:gridDataCol name="exectime"/>
	  	<odin:gridDataCol name="nextexectime"/>
	  	<odin:gridDataCol name="procename"/>
	  	<odin:gridDataCol name="flag" isLast="true"/>
	  
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn header="selectall" gridName="smcyc" width="50"
					dataIndex="check" editor="checkbox" edited="true" />
    	<odin:gridColumn  header="业务类型" dataIndex="sbtype" width="60" hidden="true" />
		<odin:gridColumn  header="业务名称" dataIndex="sbname"  edited="false" width="120"/>
		<odin:gridColumn  header="主键ID" dataIndex="sbid" edited="false" width="80" hidden="true"/>
		<odin:gridColumn  header="业务周期(月)" dataIndex="sbcyc" editor="text" width="60"/>
        <odin:gridColumn  header="执行时间" dataIndex="exectime" editor="date" width="100"  />
        <odin:gridColumn  header="下次执行时间" dataIndex="nextexectime" editor="date" edited="false" width="100" />
        <odin:gridColumn  header="存储过程名称" dataIndex="procename" width="60" hidden="true"/>
        <odin:gridColumn  header="发送状态(0未发送1已发送)" dataIndex="flag"  isLast="true" width="100"/>
	  
	</odin:gridColumnModel>
	
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
  
</odin:form>
</odin:base>
<script>

	function windowClose(){
	    window.close();
	}
	
</script>
</body>
</html>

