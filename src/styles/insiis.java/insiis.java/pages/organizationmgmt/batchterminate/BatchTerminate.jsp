<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BatchTerminate.js"></script>
<script type="text/javascript" src="checkBatchTerminateStub.js"></script>
<script type="text/javascript" src="getCanNotTerminateOrgInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
</head>
<body>

<tags:ShortcutKey/>
<tags:BasicExcelReadAndExp/>
<table>
	<tr>
		<td height="26">&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"  iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/batchterminate/SaveAction.do?method=save" method="post">
<odin:groupBox title="盘片导入" title="盘片导入(盘片格式<税号>)">
	<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
	   </tr>			    		   
	</table>
</odin:groupBox>	
<odin:groupBox title="单位终止信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:tabLayOut />
	   <tr>
	     <odin:dateEdit property="aae035"  label="终止时间" required="true"/>  
		 <odin:textEdit property="eab016" label="备注" colspan="4" maxlength="100"  size="90" />
	   </tr>			   		   
	</table>
</odin:groupBox> 
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:buttonForToolBar text="过滤选中单位" handler="filterOrgInGrid"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="导出错误信息"  handler="expExcelInGrid"  isLast="true"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid property="ab01" topBarId="myToolBar" title="单位信息"  width="784" height="316"  autoFill="false">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="aaz001" />
		<odin:gridDataCol name="eab001" />
		<odin:gridDataCol name="aab030" />
		<odin:gridDataCol name="aae044" />
		<odin:gridDataCol name="error" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn header="selectall" gridName="ab01" width="50" dataIndex="check" editor="checkbox" edited="false" />
		<odin:gridColumn header="组织ID" width="80" dataIndex="aaz001" hidden="true" />
		<odin:gridColumn header="单位编码" width="80" dataIndex="eab001"  />
		<odin:gridColumn header="税号" width="120" dataIndex="aab030"  />
		<odin:gridColumn id="yes" header="企业名称" width="200" dataIndex="aae044" />
		<odin:gridColumn header="错误信息" width="250" dataIndex="error" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>
</odin:editgrid>
<odin:hidden property="jfjzrq"/>
<odin:hidden property="count"/>
</odin:form>
<script>
    Ext.onReady(function(){
       insertTime();
       var aae035=SysParam.sysdate;
       document.all.aae035.value=aae035.format('Y-m-d');
	});
</script>
</body>
<tags:SysParam/>
</html>

