<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>  
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
	 <meta http-equiv="pragma" content="no-cache"> 
     <meta http-equiv="cache-control" content="no-cache"> 
     <meta http-equiv="expires" content="0">  
<title>Insert title here</title>
<%
response.setHeader("Pragma","No-cache");    
response.setHeader("Cache-Control","no-cache");    
response.setDateHeader("Expires", 0);   
%>  
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ContactletterDown.js"></script>
<script type="text/javascript" src="selectIC89Stub.js"></script>
<script type="text/javascript" src="downStub.js"></script>
<script type="text/javascript" src="refuseStub.js"></script>
<script type="text/javascript" src="revokeStub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/transfer/contactletter/SaveAction.do?method=save" method="post">

<odin:groupBox title="查询条件">
	<table>
		<tr>
			<odin:textEdit property="aaz341" label="系统跟踪流水号"></odin:textEdit>
			<odin:textEdit property="aae270" label="联系函编号"></odin:textEdit>
			<odin:textEdit property="aac001" label="原个人编号"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aac002" label="社会保障号码"></odin:textEdit>
			<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
			<odin:textEdit property="aae030" label="开始日期" value="20170601"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae031" label="截至日期"></odin:textEdit>
			<odin:select property="aae158" label="处理状态" codeType="AAE158" value="0"></odin:select>
			<odin:select property="aab301" label="转入地行政区划" codeType="AAA027"></odin:select>
		</tr>
		<tr>
			<odin:select property="aab299" label="转出地行政区划" codeType="AAA027" value="330499"></odin:select>
			<odin:select property="flag" label="查询范围标志" codeType="BPTFLAG" value="1"></odin:select>
			<odin:select property="lxhlx" label="联系函类型" data="['T0101','转移联系函'],['T0501','转入地发起临时联系函']" value="T0101"></odin:select>
			<odin:hidden property="str"/>
			<odin:hidden property="str2"/>
		</tr>
	</table>
</odin:groupBox>  
</odin:form>
<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="全选" handler="seleAll"  ></odin:buttonForToolBar>
				<odin:buttonForToolBar text="下载" handler="download"  ></odin:buttonForToolBar>
		 		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
</odin:toolBar>
<odin:gridSelectColJs name="aab301f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab299f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004f" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140f" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" topToolBar="myToolBar"
			width="800" height="470" pageSize="50" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	<odin:gridDataCol name="flagf" />
	<odin:gridDataCol name="aaz341f" />
	<odin:gridDataCol name="aab301f" />
			<odin:gridDataCol name="aab299f" />
			<odin:gridDataCol name="aae270f" />
			<odin:gridDataCol name="aae140f" />
			<odin:gridDataCol name="aac001f" />
			<odin:gridDataCol name="aac003f" />
			<odin:gridDataCol name="aac004f" />
			<odin:gridDataCol name="aac002f" />
			<odin:gridDataCol name="aae009f" />
			<odin:gridDataCol name="aac080f" />
			<odin:gridDataCol name="aac155f" />
			<odin:gridDataCol name="aac078f" />
			<odin:gridDataCol name="aae006f" />
			<odin:gridDataCol name="aae007f" />
			<odin:gridDataCol name="aae005f" />
			<odin:gridDataCol name="aae011f" />
			<odin:gridDataCol name="aae036f" />
			<odin:gridDataCol name="flagf" />
	<odin:gridDataCol name="aae013f" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
	<odin:gridColumn  header="业务处理" dataIndex="flagf" width="130" renderer="ywcl"/>
	<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="100"/>
	<odin:gridColumn  header="转入地行政区划代码" dataIndex="aab301f" editor="select" codeType="AAA027" width="100"/>
			<odin:gridColumn  header="转出地行转去化代码" dataIndex="aab299f" editor="select" codeType="AAA027" width="100"/>
			<odin:gridColumn  header="联系函编号" dataIndex="aae270f" width="80"/>
			<odin:gridColumn  header="险种类型" dataIndex="aae140f" editor="select" codeType="AAE140" width="80"/>
			<odin:gridColumn  header="原个人编码" dataIndex="aac001f" width="80"/>
			<odin:gridColumn  header="姓名" dataIndex="aac003f" width="80"/>
			<odin:gridColumn  header="性别" dataIndex="aac004f" editor="select" codeType="AAC004" width="80"/>
			<odin:gridColumn  header="社会保障号" dataIndex="aac002f" width="80"/>
			<odin:gridColumn  header="转入地社保机构开户全称" dataIndex="aae009f" width="120"/>
			<odin:gridColumn  header="转入地社保机构开户银行行号" dataIndex="aac080f" width="120"/>
			<odin:gridColumn  header="转入地社保机构开户银行名称" dataIndex="aac155f" width="120"/>
			<odin:gridColumn  header="转入地社保机构银行账号" dataIndex="aac078f" width="120"/>
			<odin:gridColumn  header="转入地社保机构地址" dataIndex="aae006f" width="120"/>
			<odin:gridColumn  header="转入地社保机构邮政编码" dataIndex="aae007f" width="80"/>
			<odin:gridColumn  header="转入地社保机构联系电话" dataIndex="aae005f" width="80"/>
			<odin:gridColumn  header="经办人" dataIndex="aae011f" width="80"/>
			<odin:gridColumn  header="经办时间" dataIndex="aae036f" width="80"/>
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

