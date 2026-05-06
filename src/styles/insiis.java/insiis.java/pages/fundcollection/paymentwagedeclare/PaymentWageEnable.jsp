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
<script type="text/javascript" src="PaymentWageEnable.js"></script>
<script type="text/javascript" src="getOrgFundPayBaseStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/fundcollection/paymentwagedeclare/Save2Action.do?method=save2" method="post">

<odin:groupBox title="查询信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr>
           <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="getOrgInf" selectFailure="orgSearch"/>
	   </tr>
    </table>	
</odin:groupBox>

<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:editgrid property="ac04" title="单位缴费基数申报列表" width="786" height="420" isFirstLoadData="false" bbarId="pagetoolbar"
				sm="row" autoFill="false" forceNoScroll="false" pageSize="50" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="aaz308" /> 
	    <odin:gridDataCol name="aaz157" /> 
	    <odin:gridDataCol name="aaz001" /> 
		<odin:gridDataCol name="aac001" /> 
		<odin:gridDataCol name="eac001" /> 
		<odin:gridDataCol name="aac003" /> 
		<odin:gridDataCol name="aae135" /> 
		<odin:gridDataCol name="aac004" /> 
	  	<odin:gridDataCol name="aac040" />
		<odin:gridDataCol name="aae012" />
		<odin:gridDataCol name="aae140" />
		<odin:gridDataCol name="aic020" />
		<odin:gridDataCol name="numid" />
	  	<odin:gridDataCol name="eac108" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
        <odin:gridRowNumColumn />
	  	<odin:gridColumn dataIndex="aaz308" hidden="true" />
	  	<odin:gridColumn dataIndex="aaz157" hidden="true" />
	  	<odin:gridColumn dataIndex="aaz001" hidden="true" />
	  	<odin:gridColumn dataIndex="aac001" hidden="true"/>
	  	<odin:gridColumn dataIndex="numid" hidden="true"/>
	  	<odin:gridColumn header="社保编码" width="80" dataIndex="eac001" editor="text" edited="false"/>
	  	<odin:gridColumn header="姓名" width="80" dataIndex="aac003" editor="text" edited="false"/>
	  	<odin:gridColumn header="身份证码" width="140" dataIndex="aae135" editor="text" edited="false"/>
	  	<odin:gridColumn header="性别" width="40" dataIndex="aac004" editor="select" edited="false"/>
	  	<odin:gridColumn header="工资" width="80" dataIndex="aac040" editor="text" edited="false" hidden="true"/>
	  	<odin:gridColumn header="申报时间" width="60" dataIndex="aae012"  editor="text" edited="false" />
	  	<odin:gridColumn header="险种类型" width="84" dataIndex="aae140" edited="false" editor="select"/>
	  	<odin:gridColumn header="缴费基数" width="90" dataIndex="aic020" edited="false" editor="text"  />
	  	<odin:gridColumn header="状态" width="80" dataIndex="eac108" hidden="true" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>	
	</odin:editgrid>
	
<odin:hidden property="time"/>
</odin:form>
<script>
	Ext.onReady(function(){
	 document.all.time.value=SysParam.sysdate.format("Ym");
	 //getOrgInf(); 
	 getOrgInf();
	 getTotalInfo();	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

