<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>重点监控对象筛查</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src="keymonitor.js"></script>
<script type="text/javascript" src="createDataStub.js"></script>
	<odin:groupBox title="基础条件">
		<tr>
			<td colspan="3">
				<table>
					<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
					dispWidth="515" selectFailure="orgSearch" label="单位查询" />
					</tr>
				</table>
			</td>
		</tr>
		<tr> 
			<td>
				<table>
					<tr>
			   		<odin:select property="eae020" label="险种类型" size="16" data="['1','全部'],['20','统帐二'],['24','统帐一'],['27','老办法'],['29','单统'],['31','离休'],['22','统账'],['33','统账(离休)'],['42','基保'],['43','基保(离休)']" value="1" editor="false"/>
			        <odin:dateEdit property="aae030" label="开始时间" size="16" format="Ymd" onkeydown="doChangeDate(this)" onblur="doChangeDate(this)" />
			        <odin:dateEdit property="aae031" label="结束时间" size="16" format="Ymd" onkeydown="doTab(this)" onblur="doAae031(this)" />
			   		<odin:select property="aka130" label="业务类型" size="16" data="['1','门诊']" value="1"/>
					</tr>
				</table>
			</td>
		</tr>   
	</odin:groupBox>
	<odin:groupBox title="一般条件(并且)">
		<table width="100%" border="0" cellpadding="0" cellspacing="1">
			<tr>
				<odin:textEdit property="akc264" label="总费用大于" size="20" />
				<odin:textEdit property="ake039" label="统筹基金大于" size="20" />
				<odin:textEdit property="ylbz" label="医疗补助大于" size="20" />
			</tr>
			<tr>
				<odin:textEdit property="akb067" label="现金支付大于" size="20" />
				<odin:textEdit property="elc007" label="社保支付大于" size="20" />
				<odin:textEdit property="ake029" label="补充支付大于" size="20" />
				<td><odin:button text="查询(<U>Q</U>)" handler ="beforequery" /></td> 
			</tr>
		</table>
	</odin:groupBox>
	<odin:groupBox title="特殊条件(或者)">
		<table width="100%" border="0" cellpadding="0" cellspacing="1">
			<tr>
				<odin:textEdit property="monthtimes" label="月门诊就诊次数累计大于" />
				<odin:textEdit property="threemonth" label="连续3个月内门诊就诊次数累计超过" />
			</tr>
			<tr>
				<odin:textEdit property="monthfee" label="月门诊医疗费用累计超过" />
				<odin:textEdit property="yearfee" label="同一医保年度内门诊医疗费用累计超过" />
			</tr>
		</table>
	</odin:groupBox>		
	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo" isLast="true"  ></odin:buttonForToolBar>
	</odin:toolBar>
	<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar1" title="筛查结果" rowDbClick="doDbClick" bbarId="pagetoolbar"
		url="/common/pageQueryAction.do?method=query" isFirstLoadData="false" pageSize="200" width="780" height="400" >
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aac003" />
	  	<odin:gridDataCol name="eac001" />
	  	<odin:gridDataCol name="aae135" />
	  	<odin:gridDataCol name="akc264" />
	  	<odin:gridDataCol name="akb081" />
		<odin:gridDataCol name="ake038" />
		<odin:gridDataCol name="ake039" /> 
		<odin:gridDataCol name="ylbz" /> 
		<odin:gridDataCol name="ake032" /> 
		<odin:gridDataCol name="eke024" /> 
		<odin:gridDataCol name="ake043" /> 
		<odin:gridDataCol name="eke066" /> 
		<odin:gridDataCol name="eke065" /> 
		<odin:gridDataCol name="akb067" /> 
		<odin:gridDataCol name="elc007" /> 
		<odin:gridDataCol name="ake029" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />	
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="80" />
	  	<odin:gridColumn  header="社保编码" dataIndex="eac001" edited="true" editor="text" width="80" />
	  	<odin:gridColumn  header="身份证号" dataIndex="aae135" width="120" />
	  	<odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select" codeType="EAE020" width="120" />
	  	<odin:gridColumn  header="待遇类别" dataIndex="akc021" editor="select" codeType="AKC021" width="120" />
	 	<odin:gridColumn  header="总费用"	 dataIndex="akc264" width="80" />
	 	<odin:gridColumn  header="医保费用" dataIndex="akb081" width="80" />
	  	<odin:gridColumn  header="个人账户" dataIndex="ake038" width="80" />
	   	<odin:gridColumn  header="统筹基金" dataIndex="ake039" width="80" />
	  	<odin:gridColumn  header="医疗补助" dataIndex="ylbz" width="80" />
	   	<odin:gridColumn  header="二乙基金" dataIndex="ake032" width="80" />
	    <odin:gridColumn  header="劳模基金" dataIndex="eke024" width="80" />
	   	<odin:gridColumn  header="离休基金" dataIndex="ake043" width="80" />
	    <odin:gridColumn  header="自费现金" dataIndex="eke066" width="80" />
	    <odin:gridColumn  header="自负现金" dataIndex="eke065" width="80" />
	    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="80" />
	    <odin:gridColumn  header="社保支付" dataIndex="elc007" width="80" />
	    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="80" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {data:[]}
	</odin:gridJsonData>		
</odin:editgrid>
<script>
	Ext.onReady(function(){	
		var date=SysParam.sysdate;
		document.all.aae030.value=date.format('Y')+'0101';
		document.all.aae031.value=date.format('Ymd');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

