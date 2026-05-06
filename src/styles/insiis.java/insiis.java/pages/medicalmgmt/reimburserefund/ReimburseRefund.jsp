<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="reimburseRefund.js"></script>
<script type="text/javascript" src="queryExpMasterStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="refundStub.js"></script>
<script type="text/javascript">
	function onsave(){
	}
</script>
</head>
<body>
<odin:base>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="退费(<U>T</U>)"  handler="doRefund" iconCls="iconToolBarBtnRemove"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
				
						<odin:hidden property="akc021" />
						<odin:hidden property="biaoji" />
						<odin:hidden property="aaz2161" />
								<odin:hidden property="aaz216" />
								<odin:hidden property="aac001" />
					</tr>
					<tr>
						<odin:select property="aka130" codeType="aka130" label="报销类型"
							filter="aaa102 in('12','13','15','21' ,'23','26','31','32','17','27','28' )"
							width="145" />
						<td colspan="3">
						<table>
							<tr>
	 
								 <odin:dateEdit property="ake010_str"  label="结算开始时间" onkeydown="doTab(this)" onblur="doTime(this)"   size="12" />
								<td nowrap>—</td>
								 <odin:dateEdit property="ake010_end"  label="结算结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="12"/>
	

							</tr>
						</table>
						</td>
						<td width="150" align="right" colspan="3"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>
	<odin:window id="window" width="750" height="350" title="费用明细" src="/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp"></odin:window>		
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburserefund/RefundAction.do?method=refund" method="post">		
	<odin:gridSelectColJs name="aka130" codeType="aka130"/>
	<odin:gridSelectColJs name="eae020" codeType="eae020"/>
	
	<odin:gridSelectColJs name="aka077" codeType="aka077"/>
	<odin:editgrid property="kc24List" width="768" height="260" autoFill="false" rowDbClick="doDbClick"  title="退费信息">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="eae020" />
		<odin:gridDataCol name="aka077" />
		<odin:gridDataCol name="eac001" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="aka030" />		
		<odin:gridDataCol name="aaz216" />
		<odin:gridDataCol name="aae044" />
		<odin:gridDataCol name="ekc005" />
		
		<odin:gridDataCol name="aae030" />
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="akb081" />
		<odin:gridDataCol name="eke060" />
		<odin:gridDataCol name="ake051" />
		<odin:gridDataCol name="kbfy"  />
		<odin:gridDataCol name="aaz107" />
		<odin:gridDataCol name="akc193" />
		       <odin:gridDataCol name="sbzj" />
		        <odin:gridDataCol name="ake029" />
		        <odin:gridDataCol name="akb067" />
		<odin:gridDataCol name="elc007" isLast="true" type="float" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn header="选择" width="40" dataIndex="check" gridName="kc24List" header="selectall" editor="checkbox" edited="true"/>
		<odin:gridColumn hidden="true" dataIndex="eae020"/>
		<odin:gridColumn header="退费状态" dataIndex="aka077" codeType="aka077" editor="select" edited="false" width="60" />
			<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
		<odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
	<odin:gridColumn header="险种类型" dataIndex="eae020" codeType="eae020" editor="select" edited="false" width="60" />
		<odin:gridColumn header="报销类型" dataIndex="aka130" codeType="aka130" editor="select" edited="false" width="60" />
		
		
		 <odin:gridColumn  header="就诊医院" dataIndex="aae044" width="80"/>
		  <odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="80"/>
		  
		  <odin:gridColumn  header="就诊开始时间"  dataIndex="aae030" width="80"/>
		  <odin:gridColumn  header="就诊结束时间"  dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="总费用"  dataIndex="akc264" width="80"/>
		  <odin:gridColumn  header="乙类自负"  dataIndex="eke060" width="80"/>
		  <odin:gridColumn  header="自费费用"  dataIndex="akc253" width="80"/>
		  <odin:gridColumn  header="可报费用"  dataIndex="akb081" width="80"/>
		<odin:gridColumn hidden="true" dataIndex="aaz107"/>
		<odin:gridColumn hidden="true" dataIndex="akc193" />
		  <odin:gridColumn  header="结算流水号" dataIndex="aaz216" width="80"/>
		  
		     <odin:gridColumn  header="现金支付" dataIndex="akb067"    width="80" />
		   <odin:gridColumn  header="社保支付" dataIndex="sbzj"    width="80" />
		   <odin:gridColumn  header="补充支付" dataIndex="ake029"   width="80" />
		<odin:gridColumn header="报销金额" dataIndex="elc007" width="60" hidden="true" isLast="true" />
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

