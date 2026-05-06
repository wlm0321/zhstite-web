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
<script type="text/javascript" src="monthsendfinanaceStub.js"></script>
</head>
<body>

<odin:base>
  <table>
	<tr>
  		<odin:dateEdit property="begin_pay" label="经办开始时间"  format="Ymd" colspan="2"/>
  		<odin:dateEdit property="end_pay" label="经办结束时间"  format="Ymd" colspan="2"/>
  		<td><odin:button handler="pay" text="月结算直接支付生成"></odin:button></td>
  	</tr>
  	<tr>
  		<odin:textEdit property="count" label="条数"  />
  		<odin:textEdit property="money" label="金额"  />
  		<td><odin:button handler="query" text="查询"></odin:button></td>
  	</tr>
  </table>
 		<odin:editgrid  property="adf7list"  
		    title="月结算财政集中支付数据" width="700" height="320" >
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
		<odin:editgrid  property="gird2"  title="月结算财政集中支付数据查询结果" pageSize="700" bbarId="pageToolBar"  counting="true" grouping="true" groupCol="year"    width="900" height="320"  url="/common/pageQueryAction.do?method=query" >
		<odin:gridJsonDataModel id="id2" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="year"/>
				<odin:gridDataCol name="sbzg" type="float"/>
				<odin:gridDataCol name="zgyl" type="float"/>
				<odin:gridDataCol name="czlx" type="float"/>
				<odin:gridDataCol name="heji1" type="float"/>
				<odin:gridDataCol name="mzyf" type="float"/>
				<odin:gridDataCol name="cljj" type="float"/>
				<odin:gridDataCol name="mzjz" type="float"/>
				<odin:gridDataCol name="cxjm" type="float"/>
				<odin:gridDataCol name="zongji" type="float"/>
				<odin:gridDataCol name="yljg"/>
				<odin:gridDataCol name="heji2" type="float" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
		        <odin:gridColumn header="selectall" gridName="gird2"  width="10" dataIndex="check" edited="true" editor="checkbox"/>
		        <odin:gridColumn header=""  width="10" dataIndex="year" hidden="true" />
		        <odin:gridColumn header="总计"  width="65" countType="sum" summaryRenderer="odin.defaultSumRender"  dataIndex="zongji" />
				<odin:gridColumn header="社保直管支付"  width="65" countType="sum" summaryRenderer="odin.defaultSumRender"  dataIndex="sbzg" />
				<odin:gridColumn header="职工基金支付" width="65" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="zgyl"  />
				<odin:gridColumn header="离休基金支付" width="65" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="czlx"  />
				<odin:gridColumn header="职工医保小计" width="65" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="heji1"  />
				<odin:gridColumn header="居民医保" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="cxjm"  />
				<odin:gridColumn header="民政优抚" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="mzyf" />
				<odin:gridColumn header="残联人救助" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="cljj" />
				<odin:gridColumn header="民政救助" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="mzjz" />
				<odin:gridColumn header="民政支付小计" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="heji2"   />
				<odin:gridColumn header="医院名称" width="90"  dataIndex="yljg" isLast="true" />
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

