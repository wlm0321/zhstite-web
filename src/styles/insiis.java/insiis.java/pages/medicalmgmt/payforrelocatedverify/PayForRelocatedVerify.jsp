<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异地安置提现复核</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="payForRelocatedVerify.js"></script>
<script type="text/javascript" src="queryKc94Stub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核通过(<U>S</U>)"  handler="doAudit" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)"  handler="unAudit" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforrelocatedverify/DoAuditAction.do?method=doAudit" method="post">
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:hidden property="grid1Data" ></odin:hidden>
<odin:hidden property="flag" ></odin:hidden>
<odin:hidden property="aac001" ></odin:hidden>
<odin:grid property="grid1" autoFill="false"  title="医保一次性提现信息" counting="true" grouping="true" groupCol="费用分组" width="778"  height="320">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="aaz002" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eae020" />   
  <odin:gridDataCol name="aae019" type="float"/>
  <odin:gridDataCol name="aae011" />
  
  <odin:gridDataCol name="费用分组" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox" edited="true"/>
  <odin:gridColumn  hidden="true" dataIndex="aaz308" />
  <odin:gridColumn  hidden="true" dataIndex="aaz002" />
  <odin:gridColumn  hidden="true" dataIndex="aac001" width="80"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="医保大险种" codeType="eae020" editor="select" edited="false" dataIndex="eae020" width="100"/>
  <odin:gridColumn  header="提现金额" dataIndex="aae019" countType="sum" width="80"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="80"/>
  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
</odin:form>

</odin:base>
</body>
</html>

