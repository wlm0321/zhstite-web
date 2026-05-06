<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业人员基本档案信息查询</title>
<odin:head/>

<script type="text/javascript" src="UnemployBasicInfoQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<table width="100%" align="center" >
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac005" codeType="aac005" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac009" codeType="aac009" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac011" codeType="aac011" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ajc093" codeType="ajc093" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab036" codeType="eab036" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs>       
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="ejc001" />
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aac005"/>
			  	<odin:gridDataCol name="aac006" />
			  	<odin:gridDataCol name="aac009" />
			  	<odin:gridDataCol name="aac011" />
			  	<odin:gridDataCol name="ajc093" />
			  	<odin:gridDataCol name="aab001" />
			  	<odin:gridDataCol name="aab004" />
			  	<odin:gridDataCol name="eab036" />
			  	<odin:gridDataCol name="aae036" />
			  	<odin:gridDataCol name="ajc097" />
			  	<odin:gridDataCol name="eae007" />
			  	<odin:gridDataCol name="eae008" />
			  	<odin:gridDataCol name="aae008" />
			  	<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="aae007" />
				<odin:gridDataCol name="aae006" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="aac001" width="100" hidden="true"/>
			    <odin:gridColumn  header="手册编号"  dataIndex="ejc001" width="100"/>
			    <odin:gridColumn  header="身份证号" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="50"/>
				<odin:gridColumn  header="民族" dataIndex="aac005" editor="select" width="50"/>
				<odin:gridColumn  header="出生日期" dataIndex="aac006" width="80"/>
				<odin:gridColumn  header="户口性质" dataIndex="aac009" editor="select" width="60"/>
				<odin:gridColumn  header="文化程度" dataIndex="aac011" editor="select" width="80"/>
				<odin:gridColumn  header="失业原因" dataIndex="ajc093" editor="select" width="60"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="用工单位" dataIndex="aab004" width="200"/>
				<odin:gridColumn  header="所属街道" dataIndex="eab036" editor="select" width="120"/>
				<odin:gridColumn  header="登记日期" dataIndex="aae036" width="80"/>
				<odin:gridColumn  header="合计领取月数" dataIndex="ajc097" width="100"/>
				<odin:gridColumn  header="领取起始年月" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="领取终止年月" dataIndex="eae008" width="80"/>
				<odin:gridColumn  header="发放银行" dataIndex="aae008" editor="select" width="80"/>			
				<odin:gridColumn  header="银行账号" dataIndex="aae010" width="200"/>
				<odin:gridColumn  header="联系电话" dataIndex="aae005" width="100" />
				<odin:gridColumn  header="邮编" dataIndex="aae007" width="60" />
				<odin:gridColumn  header="家庭地址" dataIndex="aae006" width="200" isLast="true"/>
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

</odin:base>
</body>
</html>

