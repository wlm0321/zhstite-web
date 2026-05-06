<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>财务应付明细</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="InstitupaymentCheck.js"></script>
<script type="text/javascript" src="monthsendfinanace2Stub.js"></script>
</head>
<body>

<odin:base>
  <table>
	<tr>
  		<odin:dateEdit property="begin_pay" label="经办开始日期"  format="Ymd" colspan="2"/>
  		<odin:dateEdit property="end_pay" label="经办结束日期"  format="Ymd" colspan="2"/>
  		<td><odin:button handler="pay2" text="年结算直接支付生成"></odin:button></td>
  		
  	</tr>
  	<tr>
  		<odin:textEdit property="count" label="条数"  />
  		<odin:textEdit property="money" label="金额"  />
  	</tr>
  </table>
 		<odin:editgrid  property="adf7list"  
		    title="年结算财政集中支付数据" width="700" height="320" >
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
</odin:base>

</body>
</html>

