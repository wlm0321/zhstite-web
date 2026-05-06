<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>特殊病目录维护</title>
<odin:head/>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="EspecialDiseaseMaintain.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialdiseasemaintain/SaveAction.do?method=save" method="post">
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke071" codeType="EKE071"></odin:gridSelectColJs>
<odin:grid property="grid1" autoFill="true" title="特殊病目录列表" width="768" height="280" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz149" />
  <odin:gridDataCol name="aka035" />
  <odin:gridDataCol name="eke070" />
  <odin:gridDataCol name="eke071" />
  <odin:gridDataCol name="aka020" />
  <odin:gridDataCol name="aka021" />
  <odin:gridDataCol name="gah001" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aae013" isLast="true"/>                                           
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="" hidden="true" dataIndex="aaz149" />
  <odin:gridColumn  header="特殊病种编码" dataIndex="aka035" />
  <odin:gridColumn  header="特殊病种名称" dataIndex="eke070" />
  <odin:gridColumn  header="特殊病种类别"  dataIndex="eke071" editor="select" edited="false" codeType="EKE071" />
  <odin:gridColumn  header="拼音助记码" dataIndex="aka020" />
  <odin:gridColumn  header="五笔助记码" dataIndex="aka021" />
  <odin:gridColumn  header="国家编码" dataIndex="gah001" />
  <odin:gridColumn  header="有效标志"   dataIndex="aae100" editor="select" edited="false" codeType="AAE100"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<table width="98%" >
<tr><td>
<odin:groupBox title="特殊病目录明细">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut />
   <tr>
     <odin:textEdit property="aka035" label="特殊病种编码" required="true"/>   
	 <odin:textEdit property="eke070" label="特殊病种名称" onblur="getIme1()"  required="true"/>
	 <odin:select property="eke071" label="特殊病种类别" required="true" codeType="EKE071"/>
   </tr>
   <tr>
     <odin:textEdit property="aka020" label="拼音助记码" required="true"/>   
	 <odin:textEdit property="aka021" label="五笔助记码"  required="true"/>
	 <odin:select property="aae100" label="有效标志" required="true" codeType="AAE100"/>
   </tr>
   <tr>
     <odin:textEdit property="aae013" label="备注"/>
     <odin:textEdit property="gah001" label="国家编码"/>
     <odin:hidden property="aaz149"/>
     <td></td>
     <td></td>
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

