<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>DRGS查询</title>
<odin:head />
</head>

<body>
<odin:base>
 
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="allocateMonthlyDrgsQuery.js"></script>
<script type="text/javascript" src="divideIntoGroupsByAaz107Stub.js"></script>


 <odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/> 
	<odin:buttonForToolBar  text="查询(<U>Q</U>)"  handler="onQuery" iconCls="iconToolBarBtnQuery"/> 
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr><td>
   <tags:BasicEmpInfo  onPersonSelected="getPersonnelPropertys"  onPersonCleared="qingKong"/>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		       
       <odin:dateEdit property="aae030" label="开始日期" size="15"  onkeydown="doTab(this)" onblur="doTime(this)" />
       <odin:dateEdit property="aae031" label="结束日期" size="15"   onkeydown="doTab(this)" onblur="doAae031(this)" />		
	   <odin:textEdit  label="结算流水号"  property="aaz216" size="15"  ></odin:textEdit> 
	   <odin:hidden property="aac001" />
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<odin:gridSelectColJs name="aae140" codeType="AAE140"/>
<odin:gridSelectColJs name="aka030" codeType="AKA030"/>
<odin:gridSelectColJs name="aka130" codeType="AKA130"/> 
<odin:gridSelectColJs name="aka077" codeType="AKA077"/>


<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar1" bbarId="pagetoolbar"  title="已审核月结算信息" url="/common/pageQueryAction.do?method=query"  
                         pageSize="100" width="768" height="400" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>  
  	<odin:gridDataCol name="aac003" />
   	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aae140" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="aaz107" />
	<odin:gridDataCol name="aka030" />
	<odin:gridDataCol name="aka130" />
	<odin:gridDataCol name="ekc005" />
	<odin:gridDataCol name="ake010" />
	<odin:gridDataCol name="aae030" />
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="akc264" type="float"/>
	<odin:gridDataCol name="ake034" type="float"/>
	<odin:gridDataCol name="ake036" type="float"/>
	<odin:gridDataCol name="ake039" type="float"/>
	<odin:gridDataCol name="ake035" type="float"/>
	<odin:gridDataCol name="ake026" type="float"/>
	<odin:gridDataCol name="ake032" type="float"/>
	<odin:gridDataCol name="eke024" type="float"/>
	<odin:gridDataCol name="ake043" type="float"/>
	<odin:gridDataCol name="eke048" type="float"/>
	<odin:gridDataCol name="eke046" type="float"/>
	<odin:gridDataCol name="eke045" type="float"/>
	<odin:gridDataCol name="eke133" type="float"/>
	<odin:gridDataCol name="akb067" type="float"/>
	<odin:gridDataCol name="totalmoney" type="float"/>
	<odin:gridDataCol name="addmoney" type="float"/>
	<odin:gridDataCol name="clearmoney" type="float"/>
	<odin:gridDataCol name="aka077" />
	<odin:gridDataCol name="aaz216"  isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
	<odin:gridColumn header="姓名" dataIndex="aac003" width="50"  />  
	<odin:gridColumn header="社保编号"   dataIndex="eac001" width="80"  />
	<odin:gridColumn header="险种类型"   dataIndex="aae140" codeType="aae140" editor="select" edited="false"  width="80"  />
    <odin:gridColumn header="就诊医院"   dataIndex="aae044" width="120"  />
    <odin:gridColumn header="医院编码"   dataIndex="aaz107" width="80"  />
	<odin:gridColumn header="结算类型"   dataIndex="aka030" codeType="aka030" editor="select" edited="false" width="60"  />
	<odin:gridColumn header="报销类型"   dataIndex="aka130" codeType="aka130" editor="select" edited="false" width="60" />
	<odin:gridColumn header="疾病名称"   dataIndex="ekc005" width="100"  />
	<odin:gridColumn header="结算时间"   dataIndex="ake010" width="70"  />
	<odin:gridColumn header="开始时间"   dataIndex="aae030" width="70"  />
	<odin:gridColumn header="终止时间"   dataIndex="aae031" width="70"  />
	<odin:gridColumn header="总费用"     dataIndex="akc264" width="70"  />
	<odin:gridColumn header="当年账户"   dataIndex="ake034" width="70"  />
	<odin:gridColumn header="历年账户"   dataIndex="ake036" width="70"  />
	<odin:gridColumn header="统筹基金"   dataIndex="ake039" width="70"  />
	<odin:gridColumn header="公务员补助" dataIndex="ake035" width="70"  />
	<odin:gridColumn header="单位补助"   dataIndex="ake026" width="70"  />
	<odin:gridColumn header="二乙基金"   dataIndex="ake032" width="70"  />
	<odin:gridColumn header="劳模基金"   dataIndex="eke024" width="70"  />
	<odin:gridColumn header="离休基金"   dataIndex="ake043" width="70"  />
	<odin:gridColumn header="残保基金"   dataIndex="eke048" width="70"  />
	<odin:gridColumn header="优抚基金"   dataIndex="eke046" width="70"  />
	<odin:gridColumn header="民政救助"   dataIndex="eke045" width="70"  />
	<odin:gridColumn header="大病保险"   dataIndex="eke133" width="70"  />
	<odin:gridColumn header="现金支付"   dataIndex="akb067" width="70"  />
	<odin:gridColumn header="DRGS预拨付金额"    dataIndex="totalmoney"  width="100"  />
	<odin:gridColumn header="DRGS高倍率追加金额" dataIndex="addmoney"    width="100" />
	<odin:gridColumn header="DRGS年终清算支付金额" dataIndex="clearmoney"  width="100" />
	<odin:gridColumn header="退费结算标志" dataIndex="aka077" codeType="aka077" editor="select" edited="false"  width="70" />
	<odin:gridColumn header="结算流水号" dataIndex="aaz216"    width="70"   isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:editgrid>
 
<script type="text/javascript">
 
Ext.onReady(function(){
	var date=SysParam.sysdate;
	document.all.aae031.value=date.format('Y-m-d');
	document.all.aae030.value=date. format('Y-m')+"-01"; 
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>



