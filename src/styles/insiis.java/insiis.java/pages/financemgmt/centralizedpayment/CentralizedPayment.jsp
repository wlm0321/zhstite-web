<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>财政发送</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="CentralizedPayment.js"></script>
<script type="text/javascript" src="querySendInfoStub.js"></script>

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
	<odin:buttonForToolBar  text="查询"  handler="query" />
	<odin:buttonForToolBar  text="发送财政" isLast="true"  handler="save"/>
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/centralizedpayment/SaveAction.do?method=save" method="post">
<div id="test1">
<table>
  	<tr>
  		<odin:select property="balanceproject"  label="指标项目代码" codeType="BALANCEPROJECT"/>
  		<odin:dateEdit property="begin" label="经办开始时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:dateEdit property="end" label="经办结束时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:hidden property="ezd001s"/>
  	</tr>
  	<tr>
  		<odin:textEdit property="count" label="条数"  />
  		<odin:textEdit property="money" label="金额"  />
  		<odin:select   property="checked" codeType="ISSUM" required="true" label="是否汇总"  />
  	</tr>
  </table>
</div>
		<odin:editgrid  property="adf7list"  
		    title="财政集中支付数据" width="784" height="480" >
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ezd001"/>
				<odin:gridDataCol name="balanceproject"/>
				<odin:gridDataCol name="receaccname"/>
				<odin:gridDataCol name="recebankacc"/>
				<odin:gridDataCol name="recebanknodename"/>
				<odin:gridDataCol name="money"  isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="adf7list"  width="10" dataIndex="check" edited="true" editor="checkbox"/>
				<odin:gridColumn header="财政应付ID"  width="30" hidden="true" dataIndex="ezd001" />
				<odin:gridColumn header="指标项目代码" width="50" dataIndex="balanceproject"  />
				<odin:gridColumn header="收款人户名" width="50" dataIndex="receaccname"  />
				<odin:gridColumn header="收款人账户" width="40" dataIndex="recebankacc"  />
				<odin:gridColumn header="收款人开户行" width="40" dataIndex="recebanknodename" />
				<odin:gridColumn header="金额" width="30" dataIndex="money"  isLast="true"  />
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

