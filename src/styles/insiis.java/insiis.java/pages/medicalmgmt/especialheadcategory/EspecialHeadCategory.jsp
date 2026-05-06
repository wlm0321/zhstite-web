<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>非常规大类维护</title>
<odin:head/>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="EspecialHeadCategory.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:separator />
	<odin:buttonForToolBar text="新增项目(<U>N</U>)" handler="add" iconCls="iconToolBarBtnAdd"/>
	<odin:separator />
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="N" alt="true" fn="add" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialheadcategory/SaveAction.do?method=save" method="post">
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:grid property="grid1" autoFill="true" title="非常规大类列表" width="768" height="280" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa102" />
  <odin:gridDataCol name="aaa103" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aaz093" isLast="true"/>                                           
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="项目代码" dataIndex="aaa102" />
  <odin:gridColumn  header="项目名称" dataIndex="aaa103" />
  <odin:gridColumn  header="有效标志"  dataIndex="aae100" editor="select" edited="false" codeType="AAE100" />
  <odin:gridColumn hidden="true" header="代码ID" dataIndex="aaz093" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<table width="98%" >
<tr><td>
<odin:groupBox title="非常规大类基本信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut />
   <tr>
     <odin:textEdit property="aaa102" label="项目代码" required="true"/>   
	 <odin:textEdit property="aaa103" label="项目名称"  required="true"/>
	 <odin:select property="aae100" label="有效标志" required="true" codeType="AAE100"/>
	 <odin:hidden property="aaz093"/>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		query2();		
	});
</script>
</odin:base>
</body>
</html>

