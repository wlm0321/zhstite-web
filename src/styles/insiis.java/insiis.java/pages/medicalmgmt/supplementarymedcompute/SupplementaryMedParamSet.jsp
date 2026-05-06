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
<title>补充医疗分割计算参数设置</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="SupplementaryMedParamSet.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询" handler="query2" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="修改" handler="doChange" iconCls="iconToolBarBtnSave"/>	
	<odin:buttonForToolBar text="删除" handler="doDelete" iconCls="iconToolBarBtnRemove"/>
	<odin:buttonForToolBar text="新增" handler="doSave" iconCls="iconToolBarBtnAdd" isLast="true" />	
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>

<odin:grid autoFill="false" property="grid1" title="查询结果" width="790" height="300" rowDbClick="doDbClick">
<odin:gridDataModel >
  <odin:gridDataCol name="aaz156" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="eke027" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="分割标准ID" dataIndex="aaz156" hidden="true" width="80"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="终止日期" dataIndex="aae031" width="80"/>
  <odin:gridColumn  header="统筹基金最高支付限额" dataIndex="eke027" width="130"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="100"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="100"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>
</odin:grid>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/supplementarymedcompute/SaveAction.do?method=save" method="post">
<odin:groupBox title="详细信息">
	<table border="0" id="tab" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:dateEdit property="aae030" label="开始日期" onkeydown="doTab(this)" onblur="doTime(this)" size="12"/>
	     <odin:dateEdit property="aae031" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="12"/>
	     <odin:textEdit property="eke027" label="统筹基金最高支付限额" size="20"/> 
	   </tr>
	   <tr>
		 <td colspan="3">
		 <table>
	     	<odin:textEdit property="aae013" label="备注" size="50"/>
	     </table>
	    </td>
	     <odin:hidden property="aaz156"/>
	     <odin:hidden property="flag"/>
	   </tr>
	 </table> 
</odin:groupBox>
</odin:form>
<script>
	Ext.onReady(function(){
		query2();
	});
</script>
</body>
</html>

