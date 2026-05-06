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
<script type="text/javascript" src="jiaofeichaxun.js"></script>
 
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
	
	<odin:buttonForToolBar   text="查询" handler="getInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="导出" handler="exceldaochu" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="查询条件">
		<table border="0" id="aa" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		<odin:select property="nd" label="缴费年度" data="['2014','2014'],['2015','2015'],['2016','2016'],['2017','2017'],['2018','2018'],['2019','2019'],['2020','2020'],['2021','2021']" ></odin:select>
			  		<odin:dateEdit property="kssj" label="到账时间段从" format="Ymd"></odin:dateEdit>
			  		<odin:dateEdit property="jssj" label="到结束" format="Ymd"></odin:dateEdit>
			  			<odin:hidden property="aac001"/>
			  			
			  </tr>
			  <!--<tr>
			  		<odin:select property="aaz289" label="缴费类别" codeType="AAZ289" filter=" aaa102 in('2501','2502','2503','2504','2505')"></odin:select>
			  		<odin:select property="eac133" label="低保类型" codeType="EAC133"></odin:select>
			  		<odin:select property="eac134" label="残疾人" codeType="EAC134"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac166" label="计生特殊家庭" codeType="EAC166"></odin:select>
			  		<odin:select property="eac401" label="特困类型" codeType="EAC401"></odin:select>
			  		<odin:select property="aae078" label="到账标记" codeType="AAE078"></odin:select>
			  </tr>
		--></table>
</odin:groupBox>



	<odin:gridWithPagingTool property="grid" title="缴费信息" isFirstLoadData="false" autoFill="false" forceNoScroll="false"
		width="782" height="400" pageSize="700" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="eac130"></odin:gridDataCol>
			<odin:gridDataCol name="aab001"></odin:gridDataCol>
			<odin:gridDataCol name="aab004"></odin:gridDataCol>
			<odin:gridDataCol name="zfzrs"></odin:gridDataCol>
			<odin:gridDataCol name="zcrs"></odin:gridDataCol>
			<odin:gridDataCol name="dxsrs"></odin:gridDataCol>
			<odin:gridDataCol name="xjmrs"></odin:gridDataCol>
			<odin:gridDataCol name="mzrs"></odin:gridDataCol>
			<odin:gridDataCol name="flyrs"></odin:gridDataCol>
			<odin:gridDataCol name="zcjfrs"></odin:gridDataCol>
			<odin:gridDataCol name="qejfrs"></odin:gridDataCol>
			<odin:gridDataCol name="jfzrs"></odin:gridDataCol>
			<odin:gridDataCol name="mjfry"></odin:gridDataCol>
			<odin:gridDataCol name="tfrs"></odin:gridDataCol>
			<odin:gridDataCol name="grjfze"></odin:gridDataCol>
			<odin:gridDataCol name="zfbzze"></odin:gridDataCol>
			<odin:gridDataCol name="tfje"></odin:gridDataCol>
			<odin:gridDataCol name="hjje" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="eac130" header="镇街道" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab001" header="单位编码"width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab004" header="单位名称"width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="zfzrs" header="总人数" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="zcrs" header="正常类别人数" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="dxsrs" header="大学生类别人数" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="xjmrs" header="新居民类别人数" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="mzrs" header="免缴类别人数" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="flyrs" header="福利院类别人数" width="60"></odin:gridColumn>			
			<odin:gridColumn dataIndex="zcjfrs" header="正常支付人数(按集中金额)" width="60"/>
			<odin:gridColumn dataIndex="qejfrs" header="全额支付人数(按集中金额)" width="60"/>
			<odin:gridColumn dataIndex="jfzrs" header="总计支付人数(按集中金额)" width="60"/>
			<odin:gridColumn dataIndex="mjfry" header="免征支付人数(零缴费)" width="60"/>
			<odin:gridColumn dataIndex="tfrs" header="退费人数" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="grjfze" header="个人支付金额" width="80" ></odin:gridColumn>
			<odin:gridColumn dataIndex="zfbzze" header="政府补助金额" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="tfje" header="退费金额" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="hjje" header="合计金额" width="80" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
</odin:form>
</odin:base>
</body>
</html>

