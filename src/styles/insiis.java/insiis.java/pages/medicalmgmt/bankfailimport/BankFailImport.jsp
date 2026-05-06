<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>农商行支付成功能数据导入</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<script type="text/javascript" src="BankFailImport.js"></script>
<script type="text/javascript" src="queryFailInfoStub.js"></script>
</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(com.insigma.siis.local.util.DateUtil.addDays(s.getSysdate(),0));
%>
<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询"  handler="query"/>
	<odin:buttonForToolBar  text="数据导入" isLast="true"  handler="save"/>
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/medicalmgmt/bankfailimport/SaveAction.do?method=save" method="post">
                     
<div id="test1">
 <odin:groupBox title="查询条件">
<table>
    <tr>
       <odin:dateEdit property="beginfs" label="转账开始时间" value="<%=date%>" format="Ymd" colspan="2"/>
  	   <odin:dateEdit property="endfs" label="转账结束时间" value="<%=date%>" format="Ymd" colspan="2"/>
    </tr>
  	<tr>
  		<odin:dateEdit property="begin" label="记账开始时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:dateEdit property="end" label="记账结束时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:hidden property="ezd001s"/>
  	</tr>
  	<tr>
  		<odin:textEdit property="recaccountname" label="收款户名"  />
  		<odin:textEdit property="recaccount" label="收款账号"  />
  	</tr>
  	<tr>
  	   <odin:numberEdit property="count" label="总记录数" readonly="true"></odin:numberEdit>
  	   <odin:numberEdit property="sum" label="汇总金额" readonly="true"></odin:numberEdit>
  	</tr>
  </table>
   </odin:groupBox> 
  
</div>

        <odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
        <odin:gridSelectColJs name="balanceproject" codeType="BALANCEPROJECT"></odin:gridSelectColJs>
		<odin:editgrid  property="adf7list" title="银行支付成功数据"  width="784" height="480" >
			<odin:gridJsonDataModel id="id" root="data"  totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="id"/>
				<odin:gridDataCol name="accountno"/>
				<odin:gridDataCol name="transferdate"/>
				<odin:gridDataCol name="transfersum"/>
				<odin:gridDataCol name="recaccountname"/>
				<odin:gridDataCol name="otheraccno"/>
				<odin:gridDataCol name="transfertime"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="adf7list"  width="10" dataIndex="check" edited="true" checkBoxClick="checkBoxClick" checkBoxSelectAllClick="checkBoxClick"  editor="checkbox"/>
				<odin:gridColumn header="财务ID"  width="30" hidden="true" dataIndex="ead001" />
				<odin:gridColumn header="财务ID"  width="30" hidden="true" dataIndex="id" />
				<odin:gridColumn header="付款账号"  width="50" dataIndex="accountno" />
				<odin:gridColumn header="收款账号" width="60" dataIndex="otheraccno"  />
				<odin:gridColumn header="收款户名" width="50" dataIndex="recaccountname"  />
				<odin:gridColumn header="转账金额" width="50" dataIndex="transfersum"  />
				<odin:gridColumn header="网银记账时间" width="80" dataIndex="transferdate"  isLast="true"  />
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
<tags:SysCalControl/>

