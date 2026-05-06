<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>异常交易处理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getExpInfoStub.js"></script>
<script type="text/javascript" src="getMedOrgInfoStub.js"></script>
<script type="text/javascript" src="MedExpenseReturn.js"></script>
</head>
<body>
<odin:base>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="getInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="取消住院登记(<U>C</U>)" handler="applyCan" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="交易退费(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medexpensereturn/ExpReturnAction.do?method=expReturn" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aaz107"/>

<odin:gridSelectColJs name="ekz017" codeType="EKZ017"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka078" codeType="AKA078"></odin:gridSelectColJs>
 
<odin:editgrid property="grid2" sm="checkbox" autoFill="false" collapsible="false" title="住院登记信息" width="767" height="185">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="ekz017" />
    <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="akf003" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aka078" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="选择"  width="40" dataIndex="check" gridName="grid2" header="selectall" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="登记流水号" dataIndex="aaz217" width="120" />
  <odin:gridColumn  header="在院标志" dataIndex="ekz017" codeType="EKZ017" editor="select" edited="false" width="120" />
  <odin:gridColumn  header="住院号" dataIndex="akc190" hidden="true" width="120" />
  <odin:gridColumn  header="医疗机构" dataIndex="aae044"   width="120"/>
    <odin:gridColumn  header="医疗机构" dataIndex="aaz107" hidden="true"  width="120"/>
  <odin:gridColumn  header="开通IP" hidden="true"  dataIndex="akf003" width="120" />
  <odin:gridColumn  header="人员ID" hidden="true"  dataIndex="aac001" width="120" />
  <odin:gridColumn  header="险种类型" hidden="true" dataIndex="eae020" width="80" />
  <odin:gridColumn  header="开始日期" dataIndex="aae030"    width="120" />
  <odin:gridColumn  header="终止日期" dataIndex="aae031"    width="120" />
  <odin:gridColumn  header="就医类型" dataIndex="aka078" editor="select" edited="false" codeType="AKA078" isLast="true" width="120"/>
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
</odin:gridJsonData>		
</odin:editgrid>


<table width="98%">
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="10" onkeydown="doTab(this)" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="10" onkeydown="doTab(this)" onblur="doAae031(this)"/>
			     <td><odin:select property="aka078" label="就医类型" data="['1','门诊结算'],['2','出院结算']" size="11"/></td>		   		  
			     <odin:textEdit property="aaz216" label="结算流水号" size="21" colspan="2"/>
			     <td align="left"><odin:button text="查询(<U>Q</U>)" handler ="getInfo" /></td>
			   </tr>
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<odin:gridSelectColJs name="aka078" codeType="AKA078"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="AKA077"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" autoFill="false" collapsible="false" title="费用信息" width="767" height="185">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aae283" />
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="akf003" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="aka078" />   
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="aka077" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="akc264" />
  <odin:gridDataCol name="elc007" />
  <odin:gridDataCol name="akb081" />
  <odin:gridDataCol name="ake029" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="选择"  width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="结算流水号" dataIndex="aaz216" width="120" editor="text" edited="true" />
  <odin:gridColumn  header="登记流水号" dataIndex="aaz217" width="120" />
  <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="120" />
  <odin:gridColumn  header="住院号" dataIndex="akc190"  hidden="true" width="120" />
  <odin:gridColumn  header="开通IP" hidden="true"  dataIndex="akf003" width="120" />
  <odin:gridColumn  header="医疗机构" dataIndex="aae044"   width="100"/>
  <odin:gridColumn  header="社保编号" dataIndex="eac001" width="90" editor="text" edited="true" />
  <odin:gridColumn  header="个人编号" hidden="true"  dataIndex="aac001" width="100" />
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80" />
  <odin:gridColumn  header="险种类型" hidden="true" dataIndex="eae020" width="80" />
  <odin:gridColumn  header="就医类型" dataIndex="aka078" editor="select" edited="false" codeType="AKA078" width="80"/>
  <odin:gridColumn  header="结算时间" dataIndex="ake010" width="80"/>
  <odin:gridColumn  header="退费标志" dataIndex="aka077" editor="select" edited="false" codeType="AKA077" width="80"/>
  <odin:gridColumn  header="经办人"  dataIndex="aae011" hidden="true" width="120" />
  <odin:gridColumn  header="经办时间" dataIndex="aae036" hidden="true" width="120" />
  <odin:gridColumn  header="费用总额" dataIndex="akc264" width="80" />
  <odin:gridColumn  header="报销金额" dataIndex="elc007" width="80" />
  <odin:gridColumn  header="社保支付" dataIndex="akb081" width="80" />
  <odin:gridColumn  header="补充大病" dataIndex="ake029" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
</odin:gridJsonData>		
</odin:editgrid> 
</odin:form>
<script>
	Ext.onReady(function(){
		var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.ake010_end.value=abc;
	});
	function oncle(obj){
 
if(obj.value==""){
document.all.aaz107.value=""; 
odin.setSelectValue("aae044","");



  }
}	
</script>
</odin:base>
</body>
</html>

