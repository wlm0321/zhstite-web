<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费基数启用</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PaymentWageDeclare.js"></script>
<script type="text/javascript" src="getPersonPaymentInfoStub.js"></script>
<script type="text/javascript" src="getOrgPaymentWageDeclareInfoStub.js"></script>
<script type="text/javascript" src="savePaymentWageDeclareStub.js"></script>
</head>
<body >
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="启用(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/fundcollection/paymentwagedeclare/SavePaymentWageDeclareAction.do?method=savePaymentWageDeclare" method="post">
<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:editgrid property="pamentWage" pageSize="100" title="单位缴费基数申报列表" bbarId="pagetoolbar" url="/com/insigma/siis/local/module/fundcollection/paymentwagedeclare/GetOrgPaymentWageDeclareInfoAction.do?method=getOrgPaymentWageDeclareInfo"
 isFirstLoadData="false" width="786" height="420" autoFill="false">
<odin:gridJsonDataModel id="aaz001" root="data">
    <odin:gridDataCol name="aaz001" /> 
	<odin:gridDataCol name="eac001" /> 
	<odin:gridDataCol name="aac001" /> 
	<odin:gridDataCol name="aac003" /> 
	<odin:gridDataCol name="aae135" /> 
	<odin:gridDataCol name="aac004" />
	<odin:gridDataCol name="aae180" />
	<odin:gridDataCol name="eac003" /> 
  	<odin:gridDataCol name="aac040" />
  	<odin:gridDataCol name="lastyear"/>
  	<odin:gridDataCol name="eac108" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn dataIndex="aaz001" hidden="true" />
  	<odin:gridColumn header="社保编码"  width="80" dataIndex="eac001" align="center" editor="text" edited="false"/>
  	<odin:gridColumn header="人员ID"  width="80" dataIndex="aac001" hidden="true"/>
  	<odin:gridColumn header="姓名"  width="80" dataIndex="aac003" align="center" editor="text" edited="false"/>
  	<odin:gridColumn header="公民身份号码"  width="140" dataIndex="aae135"  align="center" editor="text" edited="false"/>
  	<odin:gridEditColumn header="性别"  width="40" dataIndex="aac004" editor="select" edited="false"/>
  	<odin:gridEditColumn header="年度总工资"  width="80" align="center" dataIndex="aae180" editor="text"  edited="false"   />
  	<odin:gridEditColumn header="月数"  width="60" align="center" dataIndex="eac003"  editor="text"  edited="false"    />
  	<odin:gridEditColumn header="平均工资" width="84" align="center" selectOnFocus="true" edited="false"  editor="text" dataIndex="aac040"/>
  	<odin:gridColumn width="90" dataIndex="lastyear" header="上年缴费工资" align="center" renderer="changeToUrl" />
  	<odin:gridColumn width="80" dataIndex="eac108" header="状态" align="center" renderer="changeEac108" isLast="true"/>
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
	    var aaz001 = null;	    
		odin.loadPageGridWithQueryParams("pamentWage",{aaz001:aaz001});	 
	});
</script>
</odin:base>
</body>
</html>

