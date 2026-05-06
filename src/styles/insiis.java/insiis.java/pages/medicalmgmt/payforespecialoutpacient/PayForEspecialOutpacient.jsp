<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>特殊人员门诊报销</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="isEspPacientStub.js"></script>
<script type="text/javascript" src="PayForEspecialOutpacient.js"></script>
<script type="text/javascript" src="queryItemInfoStub.js"></script>
<script type="text/javascript" src="updateExpenseStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/ApplyEspeciallly.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<script type="text/javascript" src="queryQualificationStub.js"></script>
</head>
<body>
<odin:base>
<script>
		 	 function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
			 function query(){}
			 function clear(){}
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforespecialoutpacient/SavePayForEspAction.do?method=savePayForEsp" method="post">
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="akc021"/>
<odin:hidden property="ybnd"/>
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>			   
			     <td colspan="2">
			        <table>
			          <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="12" onkeydown="doTab(this)" required="true" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="12" onkeydown="doTab(this)" onblur="queryQualification1(this)" />
					  </tr>
			        </table>
			     </td>
			     <td  align="center"><odin:button text="查询" handler ="getInfo" /></td>
			     <td colspan="2" width="230"></td>
			   </tr>
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<odin:window id="window" width="750" height="365" title="费用明细" src="/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp"></odin:window>
<odin:editgrid property="grid2" title="门诊报销记录" counting="true" grouping="true" groupCol="费用统计" rowDbClick="doDbClick" width="768" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="akb081" type="float"/>
  <odin:gridDataCol name="akc264" type="float"/>
  <odin:gridDataCol name="ake034" type="float"/>
  <odin:gridDataCol name="akb067" type="float"/>
  <odin:gridDataCol name="ake043" type="float"/>
  <odin:gridDataCol name="kbje" type="float"/>
  <odin:gridDataCol name="费用统计" />
  <odin:gridDataCol name="DYZXJSDH" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="选择" dataIndex="check"editor="checkbox" edited="true" width="30" renderer="checkChange"/>
  <odin:gridColumn  header="" dataIndex="aaz308" hidden="true" width="100"/>
  <odin:gridColumn  header="结算流水号" dataIndex="aaz216" hidden="true" width="60"/>
  <odin:gridColumn  header="登记流水号" dataIndex="aaz217" hidden="true" width="60"/>
  <odin:gridColumn  header="医院名称" dataIndex="aae044" width="60"/>
  <odin:gridColumn  header="就诊号" dataIndex="akc190" hidden="true" width="60"/>
  <odin:gridColumn  header="就诊结算日期" dataIndex="ake010" width="60"/>
  <odin:gridColumn  header="费用总额" dataIndex="akb081" width="60"/>
  <odin:gridColumn  header="自负费用" dataIndex="akc264" countType="sum" width="60"/>
  <odin:gridColumn  header="卡付金额" dataIndex="ake034" countType="sum" width="60"/>
  <odin:gridColumn  header="现金支付" dataIndex="akb067" countType="sum" width="60"/>
  <odin:gridColumn  header="专项基金支出" dataIndex="ake043" countType="sum" width="60"/>
  <odin:gridColumn  header="可报金额" dataIndex="kbje" countType="sum" width="60"/>
  <odin:gridColumn  header="费用统计" dataIndex="费用统计" hidden="true" width="60"/>
  <odin:gridColumn  header="对应中心结算单号" dataIndex="DYZXJSDH" isLast="true" width="80"/>
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:hidden property="ekd007"/>

</odin:form>
</odin:base>
</body>
</html>

