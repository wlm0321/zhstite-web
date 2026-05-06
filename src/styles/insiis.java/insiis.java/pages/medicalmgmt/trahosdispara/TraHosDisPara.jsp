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
<title>转院折扣参数</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="traHosDisPara.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="新增"  handler="doNew"/>
	<odin:buttonForToolBar  text="保存" handler="doSave" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" isClose="true"></odin:floatDiv>
<br>
<br>

<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" title="查询结果" width="790" height="300" rowDbClick="doDbClick">
<odin:gridDataModel >
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="eke028" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="eke065" />
  <odin:gridDataCol name="eka013" />		
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="待遇配置算法ID" dataIndex="eke028" hidden="true" width="80"/>
  <odin:gridColumn  header="医疗人员类别" dataIndex="akc021" codeType="akc021" hidden="true" editor="select" width="100"/>
  <odin:gridColumn  header="大险种类别" dataIndex="eae020" codeType="eae020" hidden="true" editor="select" width="100"/>
  <odin:gridColumn  header="转院未登记次数" dataIndex="eke065" width="100"/>
  <odin:gridColumn  header="转院自负比例" dataIndex="eka013" width="100"/>
  <odin:gridColumn  header="当前有效标志" dataIndex="aae100" codeType="aae100" editor="select" width="100" />
  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="终止日期" dataIndex="aae031" width="80"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true"/>
</odin:gridColumnModel>	
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>		
</odin:grid>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/trahosdispara/SaveAction.do?method=save" method="post">
<odin:groupBox title="详细信息">
	<table border="0" id="tab" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="eke065" label="转院未登记次数" size="12"/>
	     <odin:textEdit property="eka013" label="转院自负比例" size="12"/> 
	     <odin:select property="aae100" codeType="aae100" label="当前有效标志"  size="12"/>
	   </tr>
	   <tr>
	     <odin:dateEdit property="aae030" label="开始日期" size="12"/> 
	     <odin:dateEdit property="aae031" label="终止日期" size="12"/> 
	     <odin:textEdit property="aae013" label="备注"  size="12"/> 
	   </tr>	     
	     <odin:hidden property="akc021"  /> 
	     <odin:hidden property="eae020" />
	     <odin:hidden property="eke028"/>
	     <odin:hidden property="flag"/>
	 </table> 
</odin:groupBox>
</odin:form>

</body>
</html>

