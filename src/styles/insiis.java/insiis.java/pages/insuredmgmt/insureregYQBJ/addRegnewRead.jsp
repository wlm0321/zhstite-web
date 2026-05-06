<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>地税税号重新发送</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="addRegnewRead.js"></script>
<script type="text/javascript" src="checkDslwStub.js"></script>
<script type="text/javascript" src="saveDslwStub.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="重新发送地税(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />


<odin:editgrid property="list2"  width="784" height="250"  autoFill="false"  >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="eac001"/>
	  <odin:gridDataCol name="aac001" />
	  <odin:gridDataCol name="aae135" />	     	  	  
	  <odin:gridDataCol name="aac003" /> 
	  <odin:gridDataCol name="aaz002" /> 
	  <odin:gridDataCol name="eac151" isLast="true"/> 
	  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn  header="人员编码" dataIndex="eac001" width="80" edited="false" hidden="false"/>
  	  <odin:gridColumn  header="人员内码" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  	    	  <odin:gridColumn  header="业务号" dataIndex="aaz002" width="80" edited="false" hidden="true"/>
  	  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="120" edited="false" />
      <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
      <odin:gridColumn  header="税号" dataIndex="eac151" width="180" edited="false" isLast="true" />
	</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>





<script>
	Ext.onReady(function(){
	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


