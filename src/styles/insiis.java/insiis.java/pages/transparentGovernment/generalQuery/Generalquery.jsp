<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>全民参保信息查询</title>
<odin:head/> 
<script type="text/javascript" src="Generalquery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/accoutmgmt/YGZWpublic/huitui/huituiStub.js"></script>    
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head> 
<body>
<odin:base>
<tags:SysParam/>

    <tags:BasicEmpInfo onPersonSelected="getInfo" onPersonCleared=""/>	
    <odin:groupBox>
		<table>
			<tr>
				<TD><input type="button" VALUE="查询" onclick="setinfo()"/></TD>
				<odin:hidden property="aac001"/>
			</tr>
		</table>
	</odin:groupBox>
<odin:editgrid property="list1" title="查询结果" autoFill="false"  topBarId="myToolBar" 
			url="/common/pageQueryAction.do?method=query"
			width="790" height="470" pageSize="50" >
		<odin:gridJsonDataModel>
		<odin:gridDataCol name="flagf" />
	    <odin:gridDataCol name="projid" />
	    <odin:gridDataCol name="ayg001" />
	    <odin:gridDataCol name="ayg003" />
	    <odin:gridDataCol name="opseno" isLast="true"/>
	    </odin:gridJsonDataModel>
	    <odin:gridColumnModel>
	<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
	<odin:gridColumn  header="业务处理" dataIndex="opseno" width="100" renderer="ywcl"/>
	<odin:gridColumn  header="流程编号" dataIndex="projid" width="100" editor="text" edited="true"/>
	<odin:gridColumn  header="流程名称" dataIndex="ayg001" width="100" editor="text" edited="true"/>
	<odin:gridColumn  header="流程步骤" dataIndex="ayg001" width="100" editor="text" edited="true"/>
	<odin:gridColumn  header="业务流水号" dataIndex="opseno" width="100" editor="text" edited="true" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
	</odin:gridJsonData>
</odin:editgrid>
</odin:base>
</body>
</html>

