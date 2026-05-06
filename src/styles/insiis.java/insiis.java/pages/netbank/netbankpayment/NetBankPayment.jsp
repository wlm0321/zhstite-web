<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>网银支付</title>
<odin:head/>

<script type="text/javascript" src="NetBankPayment.js"></script>
<script type="text/javascript" src="doQueryStub.js"></script>
<script type="text/javascript" src="doPayByNetBankStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="支付(<U>S</U>)"  handler="doPay" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<tags:SysParam/>

<table width="100%">
	<tr>
		<td colspan="2">
			<table cellpadding="0" cellspacing="0" width="98%">
		   	<odin:tabLayOut/>
		   		<tr>
		   			<td colspan="2" align="right" >
   			 			<table>
   			 				<tr>
   			 					<td>
   			 						<odin:dateEdit property="aae036_b" label="经办时间" width="100"/>
									<odin:dateEdit property="aae036_a" label="   ——" width="100"/>
	   							</td>
	   						</tr>
	   					</table>
	   				</td>
		   			<odin:select property="eae054" editor="false" label="网银支付标志" codeType="eae054" required="true" onchange="eae054Change" />
		   			<odin:textEdit property="aac003" label="姓名" />
		   		</tr>
		   	</table>	
		</td>
	</tr>

	<tr>
		<td width="780" height="420" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
		
</table>

<odin:gridSelectColJs name="aaa121" codeType="aaa121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae055" codeType="eae055" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="eae056" codeType="eae056" ></odin:gridSelectColJs>  
<odin:gridSelectColJs name="eae054" codeType="eae054" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz122" codeType="eaz122" ></odin:gridSelectColJs>

<odin:editgrid property="list" title="支付列表" applyTo="grid1" width="780" height="420" autoFill="false" beforeedit="doReady" rowDbClick="doDbClick" sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="ead001"/>
  		<odin:gridDataCol name="aaa121"/>
  		<odin:gridDataCol name="aac003"/>
  		<odin:gridDataCol name="ead031"/>
  		<odin:gridDataCol name="aae010" /> 
		<odin:gridDataCol name="aae009" /> 
  		<odin:gridDataCol name="aae008" />
  		<odin:gridDataCol name="eaz122" />
  		<odin:gridDataCol name="eae055" />   
		<odin:gridDataCol name="eae056" />
		<odin:gridDataCol name="ead014"/>
		<odin:gridDataCol name="aae009s"/>
		<odin:gridDataCol name="aae010s"/>
		<odin:gridDataCol name="eae054" />
		<odin:gridDataCol name="aae011" />
		<odin:gridDataCol name="aae036s" />
		<odin:gridDataCol name="ead201" />
		<odin:gridDataCol name="ead185s" />
		<odin:gridDataCol name="eaz110" />
		<odin:gridDataCol name="eaz111" />
		<odin:gridDataCol name="eaz112" />
		<odin:gridDataCol name="eaz113" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		<odin:gridColumn  header="财务应征应付ID" dataIndex="ead001" width="100" edited="false" hidden="true"/>
		<odin:gridColumn  header="业务类型"  dataIndex="aaa121" width="90" editor="select" codeType="aaa121" edited="false"/>
  		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" edited="false"/>
  		<odin:gridColumn  header="应付金额"  dataIndex="ead031" width="70" edited="false"/>
  		<odin:gridColumn  header="支付帐号" dataIndex="aae010" width="140" edited="false"/>
  		<odin:gridColumn  header="支付帐户名称" dataIndex="aae009" width="180" edited="false"/>
  		<odin:gridColumn  header="支付开户银行" dataIndex="aae008" width="130" edited="false"/>
  		<odin:gridColumn  header="对公对私标志" dataIndex="eaz122" width="80" editor="select" codeType="eaz122" edited="false"/>
  		<odin:gridColumn  header="所在省" dataIndex="eae055" width="60" editor="select" codeType="eae055" edited="false"/>
  		<odin:gridColumn  header="所在市" dataIndex="eae056" width="60" editor="select" codeType="eae056" edited="false"/>
  		<odin:gridColumn  header="社保帐户ID"  dataIndex="ead014" width="80" edited="false" hidden="true"/>
  		<odin:gridColumn  header="社保帐户名称"  dataIndex="aae009s" width="240" edited="false" />
  		<odin:gridColumn  header="社保帐号"  dataIndex="aae010s" width="140" edited="false" />
  		<odin:gridColumn  header="网银支付标志" dataIndex="eae054" width="80" editor="select" codeType="eae054" edited="false"/>
  		<odin:gridColumn  header="经办人" dataIndex="aae011" width="55" edited="false"/>
	  	<odin:gridColumn  header="经办日期" dataIndex="aae036s" width="120" edited="false"/>
		<odin:gridColumn  header="支付人" dataIndex="ead201" width="55" edited="false"/>
	  	<odin:gridColumn  header="支付时间" dataIndex="ead185s" width="120" edited="false"/>
		<odin:gridColumn  header="错误信息" dataIndex="eaz110" width="140" edited="false"/>
		<odin:gridColumn  header="银行交易packageid" dataIndex="eaz111" width="140" edited="false"/>
  		<odin:gridColumn  header="银行交易流水号" dataIndex="eaz112" width="140" edited="false"/>
  		<odin:gridColumn  header="银行交易序号" dataIndex="eaz113" width="140" edited="false" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]       
    	}
	</odin:gridJsonData>		
</odin:editgrid>

<%
	com.insigma.siis.local.util.SysCal syscal=new com.insigma.siis.local.util.SysCal();	
%>
		
<script>
	Ext.onReady(function(){   
		odin.setSelectValue("eae054","0");
		document.all.aae036_a.value= "<%=com.insigma.odin.framework.util.DateUtil.formatDate(syscal.getSysdate())%>";
		var temp = document.all.aae036_a.value;
		document.all.aae036_b.value= temp.substr(0, 8)+"01";
	});
</script>	
		
</odin:base>
</body>
</html>

