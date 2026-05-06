<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<script type="text/javascript" src="retriveMonthPayInfoStub.js"></script>
<script type="text/javascript" src="HistoryMonthPayInfo.js"></script>
<script type="text/javascript" src="retriveMonthPayInfo1Stub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>历史发放月汇总明细</title>

<tags:BasicExcelReadAndExp/>
<odin:head/>
<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:hidden property="aac001"/>
<odin:hidden property="aa"/>
<table>
<tr>
	<odin:dateEdit property="bgAae002" label="业务期" format="Ym"/>
	<odin:dateEdit property="edAae002" label="-" format="Ym"/>
	<td width="40"></td><TD><odin:button handler="retrieveMonthInfo" text="查询"/></TD>
	<td width="40"></td><TD><odin:button handler="expPersonInfo" text="全部导出"/></TD>
</tr>
</table>

<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac115" codeType="EAC115"></odin:gridSelectColJs>

<odin:editgrid property="gridItem" title="查询结果" isFirstLoadData="false"  rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" width="768" height="450"  
 counting="true" grouping="true" groupCol="hz">
<odin:gridDataModel>
  <odin:gridDataCol name="eaz047" />
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eaz070" />
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="eac046" />
  <odin:gridDataCol name="eac063" />
  <odin:gridDataCol name="eic013" />
  <odin:gridDataCol name="aae145" />
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="aae010" />
  <odin:gridDataCol name="eaz049" />
  <odin:gridDataCol name="aae009" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" />	
  <odin:gridDataCol name="aic162" />
  <odin:gridDataCol name="eae007" />
  <odin:gridDataCol name="eic022" />
  <odin:gridDataCol name="eac115" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
  <odin:gridColumn  header="" dataIndex="eaz070" hidden="true"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
  <odin:gridColumn  header="支付总额" dataIndex="eac046" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
  <odin:gridColumn  header="其中补发金额" dataIndex="eac063" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
  <odin:gridColumn  header="个人帐户支付额" dataIndex="eic013" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
  <odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145" editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="发放银行" dataIndex="aae008" codeType="AAE008" editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="银行帐号" dataIndex="aae010" width="150"/>
  <odin:gridColumn  header="异地开户银行" dataIndex="eaz049" width="100"/>
  <odin:gridColumn  header="银行账户名称" dataIndex="aae009" width="100" />
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
  <odin:gridColumn  header="退休年月" dataIndex="aic162" width="100"/>
  <odin:gridColumn  header="待遇开始年月" dataIndex="eae007" width="100"/>
  <odin:gridColumn  header="累计缴费年限" dataIndex="eic022" width="80"/>
  <odin:gridColumn  header="征地人员类型" dataIndex="eac115" codeType="EAC115" editor="select" edited="false" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>	
</odin:editgrid>


<script>
	Ext.onReady(function(){
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
		document.all.aa.value= '<%=request.getParameter("aa")%>';
	
		retrieveMonthInfo(document.all.aac001.value,document.all.aa.value);
	});
</script>
</odin:base>
</body>
</html>

