<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>起付标准参数</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="payStandard.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="新增"  handler="doNew"/>	
	<odin:buttonForToolBar isLast="true"  text="保存" handler="doSave" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>

<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka044" codeType="aka044"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" title="查询结果" width="790" height="300" rowDbClick="doDbClick">
<odin:gridDataModel >
  <odin:gridDataCol name="aaz156" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="aka043" />	
  <odin:gridDataCol name="aka151" />	
  <odin:gridDataCol name="eka013" />	
  <odin:gridDataCol name="aka044" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />		
  <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="起付标准ID" dataIndex="aaz156" hidden="true" width="80"/>
  <odin:gridColumn  header="医疗人员类别" dataIndex="akc021" codeType="akc021" editor="select" width="100"/>
  <odin:gridColumn  header="大险种类别" dataIndex="eae020" codeType="eae020" editor="select" width="100"/>
  <odin:gridColumn  header="起付次数" dataIndex="aka043" width="100"/>
  <odin:gridColumn  header="起付标准额" dataIndex="aka151" width="100"/>
  <odin:gridColumn  header="起付自负比例" dataIndex="eka013" width="100"/>
  <odin:gridColumn  header="是否累计" dataIndex="aka044" codeType="aka044" editor="select" width="100" />
  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="终止日期" dataIndex="aae031" width="80"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true"/>
</odin:gridColumnModel>	
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>		
</odin:grid>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/paystandard/SaveAction.do?method=save" method="post">
<odin:groupBox title="详细信息">
	<table border="0" id="tab" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:select property="akc021"  label="医疗人员类别" data="['10','在职普通人员'],['20','退休普通人员']" size="12"/>
	     <odin:select property="eae020"  label="大险种类别" codeType="eae020"  size="12"/>
	     <odin:textEdit property="aka043" label="起付次数"  size="12"/>
	     <odin:textEdit property="aka151" label="起付标准额"  size="12"/> 
	   </tr>
	   <tr>
	     <odin:textEdit property="eka013" label="起付自负比例"  size="12"/> 
	     <odin:select property="aka044" codeType="aka044" label="是否累计"  size="12"/>
	     <odin:dateEdit property="aae030" label="开始日期" onkeydown="doTab(this)" onblur="doTime(this)" size="12"/>
	     <odin:dateEdit property="aae031" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="12"/>
	   </tr>
	   <tr>
	     <odin:textEdit property="aae013" label="备注"  size="12"/>
	     <odin:hidden property="aaz156"/>
	     <odin:hidden property="flag"/>
	   </tr>
	 </table> 
</odin:groupBox>
</odin:form>

</body>
</html>

