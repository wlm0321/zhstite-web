<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
   
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="feishuidanwei.js"></script>  
<script type="text/javascript" src="gettest1Stub.js"></script>  
<script type="text/javascript" src="getFeiShuiDanweiStub.js"></script>  
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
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
		<odin:buttonForToolBar text="测试"  handler="test" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar text="查询"  handler="setValue" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall" isLast="true"/>	
	</odin:toolBar>
	<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
	</table>
<odin:groupBox title="返回信息">
<table>
	<tr>
		<odin:textEdit property="CHANNELNO" label="渠道编码" readonly="true" />
		<odin:textEdit property="CHANNELNAME" label="渠道名称" readonly="true" />
		<odin:textEdit property="REGICODE" label="行政区划编码" readonly="true" />
	</tr>
	<tr>
		<odin:textEdit property="REGINAME" label="行政区划名称" readonly="true" />
		<odin:textEdit property="ENTECODE" label="执收单位编码" readonly="true" />
		<odin:textEdit property="ENTENAME" label="执收单位名称" readonly="true" />
	</tr>
</table>

<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false"  
			width="780" height="270" pageSize="5" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			    <odin:gridDataCol name="CHITCODE"/>
			    <odin:gridDataCol name="CHITNAME"/>
				<odin:gridDataCol name="INITCODE"/>
				<odin:gridDataCol name="INITNAME"/>
				<odin:gridDataCol name="SECTIONCODE"/>
				<odin:gridDataCol name="SECTIONNAME"/>
				<odin:gridDataCol name="STANDARDTYPE"/>
				<odin:gridDataCol name="FIXSTANDARD"/>
				<odin:gridDataCol name="MAXSTANDARD"/>
	  			<odin:gridDataCol name="MINSTANDARD" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
				<odin:gridColumn  header="执收项目编码" width="80" dataIndex="CHITCODE" edited="false" />
				<odin:gridColumn  header="执收项目名称" width="80" dataIndex="CHITNAME" />
	  			<odin:gridColumn  header="对应收入项目编码" width="80" dataIndex="INITCODE"  edited="false"/>
	  			<odin:gridColumn  header="对应收入项目名称" width="80" dataIndex="INITNAME"  edited="false"/>
	  			<odin:gridColumn  header="对应科目编码" width="80" dataIndex="SECTIONCODE"  edited="false"/>	
	 			<odin:gridColumn  header="对应科目名称" width="80" dataIndex="SECTIONNAME" edited="false"/>
	 			<odin:gridColumn  header="标准类型（1固定，2浮动）" width="80" dataIndex="STANDARDTYPE" edited="false"/>
	 			<odin:gridColumn  header="固定标准金额" width="80" dataIndex="FIXSTANDARD" edited="false"/>
	 			<odin:gridColumn  header="浮动标准金额上限" width="80" dataIndex="MAXSTANDARD" edited="false"/>
	 			<odin:gridColumn  header="浮动标准金额下限" width="80" dataIndex="MINSTANDARD"  edited="false"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>	
</odin:groupBox>
</odin:base>
</body>
</html>

