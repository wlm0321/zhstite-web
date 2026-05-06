<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保正常人员补缴</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="JubaoSpecialFundCalc.js"></script>
<script type="text/javascript" src="getInsureInfoStub.js"></script>
<script type="text/javascript" src="checkPersonStatusStub.js"></script>
<script type="text/javascript" src="queryCollectInfoStub.js"></script>
<script type="text/javascript" src="queryCollectInfo2Stub.js"></script>
<script type="text/javascript" src="calcStub.js"></script>
<script type="text/javascript" src="checkPersonCollectStub.js"></script>
<script type="text/javascript" src="PaymentOver15YearsStub.js"></script>

</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar   text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar   text="计算" handler="compute" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/jubaospecialfundcalc/SaveAction.do?method=save" method="post">
	<odin:hidden property="aac001"/>
	<odin:hidden property="aaz159"/>
	<odin:toolBar property="myToolBar">
			  <odin:separator />
			  <odin:fill></odin:fill>
			  <odin:separator />
			  <odin:buttonForToolBar text="农保算入补缴" handler="nbsrbj"   ></odin:buttonForToolBar>
			  <odin:buttonForToolBar text="农保不算入补缴" handler="nbbsrbj"   isLast="true"></odin:buttonForToolBar>
			</odin:toolBar>
	<odin:gridSelectColJs name="aaa115" codeType="AAA115"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" title="应补缴缴费信息"  height="200" topBarId="myToolBar">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aaa115"></odin:gridDataCol>
			<odin:gridDataCol name="aae001"></odin:gridDataCol>
			<odin:gridDataCol name="eac003"></odin:gridDataCol>
			<odin:gridDataCol name="aic020"></odin:gridDataCol>
			<odin:gridDataCol name="aae022"></odin:gridDataCol>
			<odin:gridDataCol name="aae024"></odin:gridDataCol>
			<odin:gridDataCol name="aae026" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="check" header="选择" width="40" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa115" header="补缴类型" width="120" editor="select" edited="false" codeType="aaa115"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae001" header="年度" width="80" edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac003" header="缴费年数" width="80" editor="number"  edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aic020" header="基数" width="120" edited="true" edited="false" editor="number"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae022" header="个人缴纳金额" width="120" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae024" header="财政补助金额" width="120" edited="false"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae026" header="财政补助代缴" width="120" edited="false" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:editgrid>
	
	
		<odin:editgrid property="grid2" title="已缴费信息" height="200">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae001"></odin:gridDataCol>
			<odin:gridDataCol name="eac003"></odin:gridDataCol>
			<odin:gridDataCol name="aic020"></odin:gridDataCol>
			<odin:gridDataCol name="aae022"></odin:gridDataCol>
			<odin:gridDataCol name="aae078"></odin:gridDataCol>
			<odin:gridDataCol name="aae079" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aae001" header="年度" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac003" header="缴费年数" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aic020" header="基数" width="120"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae022" header="个人缴纳金额" width="120"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae078" header="到账标志" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae079" header="到账时间" width="100" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:editgrid>
	
</odin:form>
	


</odin:base>
</body>
</html>

