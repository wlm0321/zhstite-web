<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>体检退费</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="examExpenseReturn.js"></script>
<script type="text/javascript" src="getExamInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="getInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="交易退费(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/examexpensereturn/ExamReturnAction.do?method=examReturn" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>

<table width="98%">
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="10" onkeydown="doTab(this)" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="10" onkeydown="doTab(this)" onblur="doAae031(this)"/>
			     <odin:textEdit property="aaz216" label="结算流水号" size="21" colspan="2"/>
			     <td align="left"><odin:button text="查询(<U>Q</U>)" handler ="getInfo" /></td>
			   </tr>
			</table>
		</odin:groupBox>
    </td>
</tr>
</table>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="AKA077"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" autoFill="false" collapsible="false" title="费用信息" width="767" height="300">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="aka077" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="选择" width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="结算流水号" dataIndex="aaz216" width="80" editor="text" edited="true" />
  <odin:gridColumn  header="门诊号" dataIndex="akc190" width="60" />
  <odin:gridColumn  header="医疗机构" dataIndex="aae044" width="140"/>
  <odin:gridColumn  header="社保编号" dataIndex="eac001" width="90" editor="text" edited="true" />
  <odin:gridColumn  header="个人编号" hidden="true" dataIndex="aac001" width="100" />
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60" />
  <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" width="80" />
  <odin:gridColumn  header="结算时间" dataIndex="ake010" width="80"/>
  <odin:gridColumn  header="退费标志" dataIndex="aka077" editor="select" edited="false" width="80"/>
  <odin:gridColumn  header="体检费用" dataIndex="aae019" width="80" />
  <odin:gridColumn  header="经办人"  dataIndex="aae011" width="80" />
  <odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true" />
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
</script>
</odin:base>
</body>
</html>

