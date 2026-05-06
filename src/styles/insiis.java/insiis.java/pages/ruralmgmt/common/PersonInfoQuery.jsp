<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>农保人员基本信息查询</title>
<odin:head/>
</head>

<script type="text/javascript" src="PersonInfoQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/corpInfoSearchStub.js"></script>

<body>
<odin:base>
<odin:groupBox title="查询条件">
	<table align="center" width="100%" >
	<odin:tabLayOut/>
		<tr>
			<odin:textEdit property="eac001" label="社保编码"/>
			<odin:textEdit property="aac003" label="姓名"/>
			<odin:select property="aac004" label="性别" codeType="aac004"/>
		</tr>
		<tr>
			<odin:dateEdit property="aac006" label="出生日期" onchange="aac006Change(this)" />
			<odin:textIconEdit property="eab001" label="单位编码" iconClick="openCopInfoQuery" onchange="eab001Change()"/>
			<odin:textEdit property="aae044" label="单位名称" />
		</tr>
	</table>
</odin:groupBox>

<odin:gridSelectColJs name="aac004" codeType="aac004"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="780" height="350" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aac001" />
	  	<odin:gridDataCol name="eac001"/>
	  	<odin:gridDataCol name="aac003"/>
	  	<odin:gridDataCol name="aac004"/>
	  	<odin:gridDataCol name="aac006"/> 
	  	<odin:gridDataCol name="aae044" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="70" hidden="true"/>
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="150"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
		<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" codeType="aac004" width="70"/>
	  	<odin:gridColumn  header="出生日期" dataIndex="aac006" width="120"/>
		<odin:gridColumn  header="单位名称" dataIndex="aae044" width="250" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<br>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="查询" handler="query"/></td>
    			<td width="60"><odin:button text="确定" handler="doDbClick"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
</odin:base>
</body>
</html>

