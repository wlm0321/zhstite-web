<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>预留款比例维护</title>
<odin:head/>
<script type="text/javascript" src="EspecialCategory.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="新增(<U>N</U>)" handler="add" iconCls="iconToolBarBtnAdd"/>
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="N" alt="true" fn="add" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialcategory/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="ekz037"/>

<odin:gridSelectColJs name="ekz039" codeType="EKZ039"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:grid autoFill="false"  property="grid5" title="查询结果" width="768" height="230" rowDbClick="checkItem" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="ekz037" />
	  <odin:gridDataCol name="ekz038" />
	  <odin:gridDataCol name="ekz039" />
	  <odin:gridDataCol name="aka020" />
	  <odin:gridDataCol name="aka021" />
	  <odin:gridDataCol name="aae100" />
	  <odin:gridDataCol name="aae013" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="ekz037" width="80" />
	  <odin:gridColumn  header="名称"  dataIndex="ekz038" width="80" />
	  <odin:gridColumn  header="非常规大类" dataIndex="ekz039" codeType="EKZ039" editor="select" edited="false" width="80"/>
	  <odin:gridColumn  header="拼音码" dataIndex="aka020" width="80"/>
	  <odin:gridColumn  header="五笔码"  dataIndex="aka021" width="80"/>
	  <odin:gridColumn  header="有效标志" codeType="AAE100" editor="select" edited="false" dataIndex="aae100" width="80"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true" width="120"/>
	</odin:gridColumnModel>	
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>
<odin:groupBox width="98%" title="非常规明细">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:textEdit property="ekz038" label="名称" onblur="getIme1()" size="27"/>
     <odin:select property="ekz039" codeType="EKZ039" label="非常规大类" size="27"/>
     <odin:textEdit property="aka020" label="拼音码" required="true" size="27"/>
   </tr>
   <tr>
   	 <odin:textEdit property="aka021" label="五笔码" required="true" size="27"/>
   	 <odin:select property="aae100" label="有效标志" required="true" codeType="AAE100" size="27"/> 
   	 <td></td>
   </tr>   	 
   <tr>
	   <table>
	   <tr>
	     <td width="26"></td>
	   	 <odin:textEdit property="aae013" label="备注"  colspan="2" size="50"/>
	   </tr>
	   </table>
  </tr>
</table>
</odin:groupBox> 

<script>
	Ext.onReady(function(){
		getInfo1();
	});
</script>
</odin:form>
</odin:base>
</body>
</html>

