<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基数申报日期控制参数维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="PaymentDeclareDateControl.js"></script>
<script type="text/javascript" src="getHistoryDateControlInfoStub.js"></script>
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
<tags:ShortcutKey />
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:toolBar property="btnToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/netdeclare/paymentdeclaredatecontrol/SaveAction.do?method=save" method="post">
<odin:editgrid property="date" title="申报日期维护" topBarId="btnToolBar" width="786" height="400"  autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aae001" />
	  <odin:gridDataCol name="eza003" />
	  <odin:gridDataCol name="eza004" /> 
	  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  id="yes" header="年度" width="80" editor="text" maxLength="4" maxValue="2020" dataIndex="aae001" />
	  <odin:gridColumn  header="开始日期" width="130" editor="date" dataIndex="eza003" />
	  <odin:gridColumn  header="结束日期"  width="130" editor="date"  dataIndex="eza004" />
	  <odin:gridColumn  header="备注" width="400"  editor="text" dataIndex="aae013" isLast="true"/>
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
	Ext.onReady(function(){
        getHistoryDateControlInfo(getHistoryDateControlInfoSuccess,getHistoryDateControlInfoFail,true,true);
	});
</script>
</body>
</html>

