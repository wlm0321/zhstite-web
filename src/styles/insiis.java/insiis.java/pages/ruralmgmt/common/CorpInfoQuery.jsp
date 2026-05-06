<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>农保单位信息查询</title>
<odin:head/>
</head>

<script type="text/javascript" src="CorpInfoQuery.js"></script>

<body>
<odin:base>
<odin:groupBox title="查询条件">
	<table align="center" width="100%" >
	<odin:tabLayOut/>
		<tr>
			<odin:textEdit property="aae044" label="单位名称" />
			<odin:select property="aab019" label="单位类型" codeType="AAB019" filter="aaa105='14'"/>
			<odin:select property="eab009" label="所属乡镇" codeType="eab009n"/>
		</tr>
	</table>
</odin:groupBox>

<odin:gridSelectColJs name="aab019" codeType="AAB019"/>
<odin:gridSelectColJs name="aab020" codeType="AAB020"/>
<odin:gridSelectColJs name="aaz313" codeType="eab009n"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="780" height="350" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz001" />
	  	<odin:gridDataCol name="eab001"/>
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="aab019"/>
	  	<odin:gridDataCol name="aab020"/>
	  	<odin:gridDataCol name="aaz313"/>
	  	<odin:gridDataCol name="aab030"/>
	  	<odin:gridDataCol name="aae004"/>
	  	<odin:gridDataCol name="aae005"/>
	  	<odin:gridDataCol name="aae006" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="单位编码" dataIndex="eab001" width="70"/>
		<odin:gridColumn  header="单位名称" dataIndex="aae044" width="150"/>
		<odin:gridColumn  header="单位类型" dataIndex="aab019" editor="select" codeType="AAB019" width="100"/>
	  	<odin:gridColumn  header="经济类型" dataIndex="aab020" editor="select" codeType="AAB020" width="60"/>
	  	<odin:gridColumn  header="所属乡镇" dataIndex="aaz313" editor="select" codeType="aaz313" width="60"/>
	  	<odin:gridColumn  header="税号" dataIndex="aab030" width="100"/>
	  	<odin:gridColumn  header="联系人" dataIndex="aae004" width="60"/>
	  	<odin:gridColumn  header="联系电话" dataIndex="aae005" width="80"/>
	  	<odin:gridColumn  header="地址" dataIndex="aae006" width="150" isLast="true"/>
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

