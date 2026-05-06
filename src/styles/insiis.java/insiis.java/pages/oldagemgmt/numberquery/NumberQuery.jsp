<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>参保人数查询</title>
<odin:head/>

<script type="text/javascript" src="NumberQuery.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<table width="100%" align="center" >
<tr>
	<td>
	
		<odin:gridSelectColJs name="aae140" codeType="aae140" ></odin:gridSelectColJs>  

		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:editgrid property="list" topBarId="myToolBar" title="查询结果" width="475" height="300" counting="true" grouping="true" groupCol="aaaa" autoFill="false" sm="row">
			<odin:gridDataModel>
 				<odin:gridDataCol name="aae140" />
 				<odin:gridDataCol name="zznum" />
 				<odin:gridDataCol name="sjnum" />
	 			<odin:gridDataCol name="txnum" />
	 			<odin:gridDataCol name="aaaa" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>
	 			<odin:gridColumn  header="险种" width="100" dataIndex="aae140" editor="select" edited="false"/>
	 			<odin:gridColumn  header="在职人数" dataIndex="zznum" countType="sum" width="100" />  
	 			<odin:gridColumn  header="实际人数" dataIndex="sjnum" countType="sum" width="100" />
	 			<odin:gridColumn  header="退休人数" dataIndex="txnum" countType="sum" width="100" />
				<odin:gridColumn  hidden="true" header="参保人数" dataIndex="aaaa" width="10" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
	       			data:[]
	   			}
			</odin:gridJsonData>		
		</odin:editgrid>
		
	</td>
</tr>
	
</table>

</odin:base>
</body>
</html>

