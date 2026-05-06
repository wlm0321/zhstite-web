<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银企直连/转账结果查询</title>
<odin:head/>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<script type="text/javascript" src="QueryTransferAccountsResults.js"></script>
<script type="text/javascript" src="queryTransferAccounts2Stub.js"></script>
<script type="text/javascript" src="sendBackStub.js"></script>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="查询"  handler="query"/>
	<odin:buttonForToolBar  text="查询转账结果"  handler="queryTransferAccountsResults"/>
	<odin:buttonForToolBar  text="支付失败退回"  handler="sendBackRequest"/>
	<odin:buttonForToolBar  text="导出数据"  handler="expPersonInfo" />
	<odin:separator />
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryTransferAccountsResultsAction.do?method=queryTransferAccountsResults" method="post">
<odin:hidden property="orderNo1" />
<table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:dateEdit property="beginDate" label="开始时间" required="true"/>
	 <odin:dateEdit property="endDate" label="结束时间" required="true"/>	
   </tr>
   <tr>
     <odin:select property="stateOfPayment" label="交易状态" data="['0','转账成功'],['1','待转账'],['2','转账中'],['3','转账失败']" value="2" 
	  		size="21"/>
   </tr>
   <tr>
  	   <odin:numberEdit property="count" label="总记录数" readonly="true"></odin:numberEdit>
  	   <odin:numberEdit property="sum" label="汇总金额" readonly="true"></odin:numberEdit>
  	</tr>
</table>

 <odin:gridSelectColJs name="aae117" codeType="AAE117"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false" title="账户交易明细" width="778" height="400">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/> 
	<odin:gridDataCol name="orderNo" />
	<odin:gridDataCol name="EAD001"/>
	<odin:gridDataCol name="payAccount" />
	<odin:gridDataCol name="payAccountName" />
	<odin:gridDataCol name="recAccount" />
	<odin:gridDataCol name="recAccountName" />
	<odin:gridDataCol name="aae117" />
	<odin:gridDataCol name="recAccountOpenBank" />
	<odin:gridDataCol name="recBankType" />
	<odin:gridDataCol name="payAmount"/>
    <odin:gridDataCol name="payUse" />
    <odin:gridDataCol name="payRem" />
    <odin:gridDataCol name="generatedTime" />
	<odin:gridDataCol name="unionBankNo" />
    <odin:gridDataCol name="tranMate"/>
    <odin:gridDataCol name="stateOfPayment" />
    <odin:gridDataCol name="transferTime" />
	<odin:gridDataCol name="batchNo" isLast="true"/>

</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" checkBoxClick="checkBoxClick"  checkBoxSelectAllClick="checkBoxClick"  editor="checkbox" edited="true"/>
  	<odin:gridColumn  header="企业指令序号" dataIndex="orderNo" width="80" hidden="true"/>
  	<odin:gridColumn  header="财务应征应付ID" dataIndex="EAD001" width="60" hidden="true"/>
  	<odin:gridColumn  header="付款账号" dataIndex="payAccount" width="150"/>
  	<odin:gridColumn  header="付款户名" dataIndex="payAccountName" width="150"/>
  	<odin:gridColumn  header="收款账号" dataIndex="recAccount" width="150"/>
	<odin:gridColumn  header="收款户名" dataIndex="recAccountName" width="80"/>
	<odin:gridColumn  header="支付标记" dataIndex="aae117" width="80"  editor="select" codeType="aae117"/>
	<odin:gridColumn  header="收款银行名称" dataIndex="recAccountOpenBank" width="80"/>
	<odin:gridColumn  header="收款银行类别" dataIndex="recBankType" width="80"/>
	<odin:gridColumn  header="转账金额" dataIndex="payAmount" width="80"/>
 	<odin:gridColumn  header="付款用途" dataIndex="payUse" width="80"/>
 	<odin:gridColumn  header="备注" dataIndex="payRem" width="60" hidden="true"/>
 	<odin:gridColumn  header="申请时间" dataIndex="generatedTime" width="60" hidden="true"/>
	<odin:gridColumn  header="收款方联行号" dataIndex="unionBankNo" width="100"/>
 	<odin:gridColumn  header="转账对象" dataIndex="tranMate" width="60"/>
 	<odin:gridColumn  header="转账状态" dataIndex="stateOfPayment" width="60"/>
 	<odin:gridColumn  header="修改时间" dataIndex="transferTime" width="60" hidden="true"/>
	<odin:gridColumn  header="批次号" dataIndex="batchNo" width="60" hidden="true" isLast="true"/>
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

