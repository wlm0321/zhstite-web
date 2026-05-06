<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银行开户人员导出</title>
<odin:head/>
<script type="text/javascript" src="BankaccountExport.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table width="100%" align="center" >
<tr>
	<td>
 <odin:groupBox title="查询条件">
<table width="100%" align="center" >
<odin:tabLayOut/>
<tr>					
	<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
	<odin:select property="aaa111" label="专管员" data="['1', '张绮、丁莉'],['2', '浦金明、楼灵霞'],['3', '金维佳、黄云龙'],['4', '李斌、舒畅'],['5', '221土征']"/>  
</tr>
<tr>
	<odin:select property="aae008" label="开户银行"  codeType="aae008" />
	<td></td><td></td><td></td>
	<td >
		<odin:button text="查询" handler="doQuery"/>
	</td>
</tr>			
</table>
</odin:groupBox>
</td>	   
</tr>
</table>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<table width="100%" align="center" >
<tr>
	<td>		
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs>
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>		
	<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="420" pageSize="500" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
				<odin:gridDataCol name="zgy" />	
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>			  	
			  	<odin:gridDataCol name="aac007"/>
			  	<odin:gridDataCol name="aic162"/>
			  	<odin:gridDataCol name="eae007"/>
			  	<odin:gridDataCol name="aic161"/>
			  	<odin:gridDataCol name="aae008"/>			  				  
				<odin:gridDataCol name="txgz" />
				<odin:gridDataCol name="aae036" isLast="true"/>
			</odin:gridJsonDataModel>			
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header=""  dataIndex="aac001" width="100" hidden="true"/>
				<odin:gridColumn  header="专管员"  dataIndex="zgy" width="100"/>
				<odin:gridColumn  header="单位编码"  dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称"  dataIndex="aab004" width="150"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="100"/>
				<odin:gridColumn  header="性别" width="35" dataIndex="aac004" editor="select" codeType="aac004" edited="false" />
				<odin:gridColumn  header="参加工作时间" dataIndex="aac007"  width="85"/>
				<odin:gridColumn  header="退休时间" dataIndex="aic162"  width="65"/>
				<odin:gridColumn  header="待遇时间" dataIndex="eae007"  width="65"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161"  width="80" codeType="aic161" edited="false" editor="select"/>
				<odin:gridColumn  header="银行行号" dataIndex="aae008"  editor="select" width="80" codeType="aae008"/>
				<odin:gridColumn  header="退休工资" dataIndex="txgz" width="80" />
				<odin:gridColumn  header="经办时间" dataIndex="aae036" width="80" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>			
		</odin:gridWithPagingTool>
	</td>
</tr>	
</table>
<tags:SysParam/>
</odin:base>
</body>
</html>

