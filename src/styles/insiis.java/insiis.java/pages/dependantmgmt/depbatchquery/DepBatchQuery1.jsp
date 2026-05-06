<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位批量查询</title>
<odin:head/>

<script type="text/javascript" src="DepBatchQuery1.js"></script>
<script type="text/javascript" src="depBatchQuery1Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<tags:SysParam/>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:groupBox title="查询条件">
<table width="100%" align="center" >
<tr>
        <odin:textEdit property="eab001" label=" 单位编码" ></odin:textEdit>
    	<odin:textEdit property="aae044" label=" 单位名称" ></odin:textEdit>
    	<odin:textEdit property="aab030" label=" 税号" ></odin:textEdit>
		
</tr>
<tr>
    <odin:select property="aab019" label="单位类型"  codeType="aab019" filter="aaa102 in('10','60')" />
    <odin:select property="aab020" label="经济类型"  codeType="aab020" />
    <odin:select property="eab009" label="所属乡镇"  codeType="eab009" />
       
</tr>
<tr>
    <odin:select property="aae140" label="险种"  codeType="aae140" readonly="true" filter="aaa102='30'"/>
    <odin:textEdit property="hdrs" label="核定人数" value=">=0"  />
    <odin:textEdit property="sjrs" label="实际人数" value=">=0" />
       
</tr>



</table>
</odin:groupBox>
<table width="100%" align="center" >
<tr>
	<td>
	
		<odin:gridSelectColJs name="aab019" codeType="aab019" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aab020" codeType="aab020" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aab022" codeType="aab022" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aab021" codeType="aab021" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aab023" codeType="aab023" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae140" codeType="aae140" ></odin:gridSelectColJs>  
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo1"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="320"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="eab001" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="aae006" />
			  	<odin:gridDataCol name="aab030"/>
			  	<odin:gridDataCol name="aab019"/>
			  	<odin:gridDataCol name="aab020" />
			  	<odin:gridDataCol name="aab021" />
			  	<odin:gridDataCol name="eab009" />
			  	<odin:gridDataCol name="aab022" />
			  	<odin:gridDataCol name="aab023" />
			  	<odin:gridDataCol name="aae004" />
			  	<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="hdrs" />
				<odin:gridDataCol name="sjrs" isLast="true" />
				
				
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				
			    <odin:gridColumn  header="单位编码"  dataIndex="eab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aae044" width="150"/>
				<odin:gridColumn  header="单位地址" dataIndex="aae006" width="140"/>
				<odin:gridColumn  header="单位税号" dataIndex="aab030" width="100"/>
				<odin:gridColumn  header="单位类型" dataIndex="aab019" editor="select" width="80"/>
				<odin:gridColumn  header="经济类型" dataIndex="aab020" editor="select" width="80"/>
				<odin:gridColumn  header="隶属关系" dataIndex="aab021" editor="select" width="70"/>
				<odin:gridColumn  header="所属乡镇" dataIndex="eab009" editor="select" width="80"/>
				<odin:gridColumn  header="所属行业" dataIndex="aab022" editor="select" width="80"/>
				<odin:gridColumn  header="主管部门" dataIndex="aab023" editor="select" width="60"/>
				<odin:gridColumn  header="联系人" dataIndex="aae004" width="50"/>
				<odin:gridColumn  header="联系电话" dataIndex="aae005" width="100"/>
				<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" width="60"/>
				<odin:gridColumn  header="核定人数" dataIndex="hdrs" width="50" />
				<odin:gridColumn  header="实际人数" dataIndex="sjrs" width="50" isLast="true" />
				
				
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

<table width="100%" align="center">
<tr>
	<odin:textEdit property="dwzs" label=" 单位总数 "   />
	<odin:textEdit property="s_hdrs" label=" 核定总人数 "   />
    <odin:textEdit property="s_sjrs" label=" 实际总人数 "  />
 </tr>
</table>
	
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){			
	odin.setSelectValue("aae140",MDParam.param2);
	
	
	
});

</script>
</body>
</html>

