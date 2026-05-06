<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银企直连/查询账户交易明细</title>
<odin:head/>
<script type="text/javascript" src="QueryTheDetail.js"></script>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="查询"  handler="query"/>
	<odin:separator />
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryTheDetailAction.do?method=queryTheDetail" method="post">

<table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:dateEdit property="beginDate" label="开始时间" required="true"/>
	 <odin:dateEdit property="endDate" label="结束时间" required="true"/>	
   </tr>
</table>

<odin:editgrid property="grid1" autoFill="false" title="账户交易明细" width="778" height="400">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="accountNo" />
	<odin:gridDataCol name="transferDate" />
	<odin:gridDataCol name="transferFlowNo" />
	<odin:gridDataCol name="subTranFlow" />
	<odin:gridDataCol name="currencyType" />
	<odin:gridDataCol name="cashFlag" />
	<odin:gridDataCol name="loanFlag" />
	<odin:gridDataCol name="transferSum" />
    <odin:gridDataCol name="balance" />
    <odin:gridDataCol name="vouchersNo" />
	<odin:gridDataCol name="otherAccNo" />
    <odin:gridDataCol name="recAccountName" />
    <odin:gridDataCol name="transferTime" />
	<odin:gridDataCol name="tranChannel" />
    <odin:gridDataCol name="remark" />
    <odin:gridDataCol name="remarkCode" type="float" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="账号" align="center" dataIndex="accountNo" width="120"/>
  	<odin:gridColumn  header="交易记账日期" dataIndex="transferDate" width="80"/>
  	<odin:gridColumn  header="原交易流水号" dataIndex="transferFlowNo" width="80"/>
  	<odin:gridColumn  header="子交易流水号" dataIndex="subTranFlow" width="80" hidden="true"/>
	<odin:gridColumn  header="币种" align="center" dataIndex="currencyType" width="60" hidden="true"/>
	<odin:gridColumn  header="钞汇属性" dataIndex="cashFlag" width="60" hidden="true"/>
	<odin:gridColumn  header="借贷标志" dataIndex="loanFlag" hidden="true" width="70" hidden="true"/>
	<odin:gridColumn  header="交易金额" dataIndex="transferSum" editor="number" width="80"/>
 	<odin:gridColumn  header="交易余额" dataIndex="balance" editor="number" width="60" hidden="true"/>
 	<odin:gridColumn  header="凭证号码" align="center" dataIndex="vouchersNo" hidden="true" width="80"/>
	<odin:gridColumn  header="对方账号" dataIndex="otherAccNo" width="150"/>
 	<odin:gridColumn  header="对方户名" dataIndex="recAccountName" width="80"/>
 	<odin:gridColumn  header="交易时间" dataIndex="transferTime" width="80"/>
	<odin:gridColumn  header="交易渠道" dataIndex="tranChannel"edited="false" width="60" hidden="true"/>
 	<odin:gridColumn  header="用途" align="center" dataIndex="remark" hidden="true"/>
	<odin:gridColumn  header="摘要" dataIndex="remarkCode" width="120" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

