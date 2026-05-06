<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
 
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InformationTableDown.js"></script>
<script type="text/javascript" src="seleStub.js"></script>
<script type="text/javascript" src="downStub.js"></script>
<script type="text/javascript" src="refuseStub.js"></script>
<script type="text/javascript" src="revokeStub.js"></script>
<script type="text/javascript" src="receiptStub.js"></script>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="查询(<u>S</u>)"  handler="tj" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/transfer/Information/Save2Action.do?method=save2" method="post">
<odin:groupBox title="查询条件">
	<table>
		<tr>
			<odin:textEdit property="aaz341" label="系统联系函流水号"></odin:textEdit>
			<odin:textEdit property="aae270" label="联系号编号"></odin:textEdit>
			<odin:textEdit property="aac001" label="原个人编号"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aac002" label="社会保障号"></odin:textEdit>
			<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
			<odin:textEdit property="aae030" label="开始日期" value="20170601"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae031" label="截至日期"></odin:textEdit>
			<odin:select property="aae158" label="处理状态" codeType="AAE158" value="0"></odin:select>
			<odin:select property="aab301" label="转出地行政区划" codeType="AAA027"></odin:select>		
		</tr>
		<tr>
			<odin:select property="aab299" label="转入地行政区划" codeType="AAA027" value="330499"></odin:select>
			<odin:select property="flag" label="查询范围" codeType="BPTFLAG" value="1"></odin:select>
			<odin:select property="lxhlx" label="联系函类型" data="['T0102','转移接续信息'],['T0403','临时缴费转移信息'],['T0502','转入地转移信息']" value="T0102"></odin:select>
			<odin:hidden property="str"/>
			<odin:hidden property="str1"/>
		</tr>
	</table>
</odin:groupBox>
</odin:form>
<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="全选" handler="seleAll"  ></odin:buttonForToolBar>
				<odin:buttonForToolBar text="下载" handler="download" isLast="true" ></odin:buttonForToolBar> 				
</odin:toolBar>
<odin:gridSelectColJs name="aab301f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab299f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004f" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140f" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aic113f" codeType="AIC113" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae173f" codeType="AAE173" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae473f" codeType="AAE473" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac028f" codeType="AAC028" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" topToolBar="myToolBar"
			width="800" height="470" pageSize="50" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="flagf" />
		<odin:gridDataCol name="aaz341f" />
		<odin:gridDataCol name="aab301f" />
		<odin:gridDataCol name="aab299f" />
		<odin:gridDataCol name="aae270f" />
		<odin:gridDataCol name="aae405f" />
		<odin:gridDataCol name="aae140f" />
		<odin:gridDataCol name="aic113f" />
		<odin:gridDataCol name="aae173f" />
		<odin:gridDataCol name="aae473f" />
		<odin:gridDataCol name="aac028f" />
		<odin:gridDataCol name="aac001f" />
		<odin:gridDataCol name="aac003f" />
		<odin:gridDataCol name="aac004f" />
		<odin:gridDataCol name="aac006f" />
		<odin:gridDataCol name="aac002f" />
		<odin:gridDataCol name="aac010f" />
		<odin:gridDataCol name="aab004f" />
		<odin:gridDataCol name="aac007f" />
		<odin:gridDataCol name="aab305f" />
		<odin:gridDataCol name="aac049f" />
		<odin:gridDataCol name="aac032f" />
		<odin:gridDataCol name="aae030f" />
		<odin:gridDataCol name="aae031f" />
		<odin:gridDataCol name="aae201f" />
		<odin:gridDataCol name="aae035f" />
		<odin:gridDataCol name="aae011f" />
		<odin:gridDataCol name="aae036f" />
		<odin:gridDataCol name="aic093f" />
		<odin:gridDataCol name="aic089f" />
		<odin:gridDataCol name="aic082f" />
		<odin:gridDataCol name="aic083f" />
		<odin:gridDataCol name="aic084f" />
		<odin:gridDataCol name="aic102f" />
		<odin:gridDataCol name="aad019f" />
		<odin:gridDataCol name="ic91"/>
		<odin:gridDataCol name="ic90baowen"/>
		<odin:gridDataCol name="ic91baowen"/>
		<odin:gridDataCol name="flagf" />
		<odin:gridDataCol name="aae013f" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
		<odin:gridColumn  header="业务处理" dataIndex="flagf" width="130" renderer="ywcl"/>
		<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="100"/>
		<odin:gridColumn  header="转出地行政区划代码" dataIndex="aab301f" editor="select" codeType="AAA027" width="100"/>
		<odin:gridColumn  header="转入地行转去化代码" dataIndex="aab299f" editor="select" codeType="AAA027" width="100"/>
		<odin:gridColumn  header="联系函编号" dataIndex="aae270f" width="80"/>
		<odin:gridColumn  header="信息表编号" dataIndex="aae405f" width="80"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140f" editor="select" codeType="AAE140" width="80"/>
		<odin:gridColumn  header="养老保险转移制度方向" dataIndex="aic113f" editor="select" codeType="AIC113" width="80"/>	
		<odin:gridColumn  header="转移类型" dataIndex="aae173f" editor="select" codeType="AAE173" width="80"/>
		<odin:gridColumn  header="转移账户类别" dataIndex="aae473f" editor="select" codeType="AAE473" width="80"/>
		<odin:gridColumn  header="农民工编号" dataIndex="aac028f" editor="select" codeType="AAC028" width="80"/>
		<odin:gridColumn  header="原个人编码" dataIndex="aac001f" width="80"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003f" width="80"/>
		<odin:gridColumn  header="性别" dataIndex="aac004f" editor="select" codeType="AAC004" width="80"/>
		<odin:gridColumn  header="出生日期" dataIndex="aac006f" width="80"/>
		<odin:gridColumn  header="户籍所在地" dataIndex="aac010f" width="80"/>
		<odin:gridColumn  header="转出单位名称" dataIndex="aab004f" width="80"/>
		<odin:gridColumn  header="参加工作时间" dataIndex="aac007f" width="80"/>
		<odin:gridColumn  header="首次参保地实行个人缴费时间" dataIndex="aab305f" width="80"/>
		<odin:gridColumn  header="本人首次缴费时间" dataIndex="aac049f" width="80"/>
		<odin:gridColumn  header="本人建立个人账户时间" dataIndex="aac032f" width="80"/>
		<odin:gridColumn  header="在本地缴费起始时间" dataIndex="aae030f" width="80"/>
		<odin:gridColumn  header="在本地缴费终止时间" dataIndex="aae031f" width="80"/>
		<odin:gridColumn  header="在本地实际缴费月数" dataIndex="aae201f" width="80"/>
		<odin:gridColumn  header="转移日期" dataIndex="aae035f" width="80"/>
		<odin:gridColumn  header="经办人" dataIndex="aae011f" width="80"/>
		<odin:gridColumn  header="经办时间" dataIndex="aae036f" width="80"/>
		<odin:gridColumn  header="98年前个人缴费累计储存额" dataIndex="aic093f" width="80"/>
		<odin:gridColumn  header="98年后至今个人账户累计储存额" dataIndex="aic089f" width="80"/>
		<odin:gridColumn  header="调转当年记入个人账户本金" dataIndex="aic082f" width="80"/>
		<odin:gridColumn  header="个人账户基金转移额" dataIndex="aic083f" width="80"/>
		<odin:gridColumn  header="统筹基金转移额" dataIndex="aic084f" width="80"/>
		<odin:gridColumn  header="转移基金额" dataIndex="aic102f" width="80"/>
		<odin:gridColumn  header="基金划转银行票据" dataIndex="aad019f" width="80"/>
		<odin:gridColumn  header="历年详细账单" dataIndex="ic91" width="80" hidden="true"/>
		<odin:gridColumn  header="历ic90报文" dataIndex="ic90baowen" width="80" hidden="true"/>
		<odin:gridColumn  header="历ic91报文" dataIndex="ic91baowen" width="80" hidden="true"/>
		<odin:gridColumn  header="业务状态" dataIndex="flagf" width="80" hidden="true"/>
		<odin:gridColumn  header="备注" dataIndex="aae013f" width="80" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:base>
</body>
</html>

