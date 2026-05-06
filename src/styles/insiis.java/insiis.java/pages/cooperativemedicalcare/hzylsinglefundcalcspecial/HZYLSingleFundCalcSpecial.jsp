<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保正常人员单个缴费核定</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="HZYLSingleFundCalcSpecial.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
<script type="text/javascript" src="checkPersonCollectStub.js"></script>
<script type="text/javascript" src="checkBankStub.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/hzylsinglefundcalcspecial/SaveAction.do?method=save" method="post">
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar   text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="属性修改">
		<table border="0" id="aa" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		<odin:select property="nd" label="缴费年度" data="['2014','2014'],['2015','2015'],['2016','2016'],['2017','2017'],['2018','2018'],['2019','2019'],['2020','2020'],['2021','2021'],['2022','2022']" required="true" onchange="changejflx" ></odin:select>
<!--			  		<odin:select property="jflx" label="缴费类型" data="['0', '现金缴费']" required="true" onchange="bank"></odin:select>-->
<!--			  		<odin:select property="jflx" label="缴费类型" data="['2014','2014'],['2015','2015']" required="true" onchange="bank"></odin:select>-->
			  </tr>
		</table>
</odin:groupBox>

	<odin:hidden property="aac001"/>

	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="grid" title="参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false"
		width="782" height="400" url="/com/insigma/siis/local/module/cooperativemedicalcare/hzylsinglefundcalcspecial/SearchPersonInfoAction.do?method=searchPersonInfo">
		<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="aac033"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="160"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="50" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" header="出生日期" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac033" header="参保时间" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="160" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
</odin:form>
<script>
Ext.onReady(function(){
		odin.setSelectValue("nd",2021);
<!--		odin.setSelectValue("jflx",0);-->
	});
</script>
</odin:base>
</body>
</html>

