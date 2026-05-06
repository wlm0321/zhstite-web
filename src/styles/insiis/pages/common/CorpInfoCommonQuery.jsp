<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>单位基本信息通用查询</title>
<odin:head/>
</head>

<script type="text/javascript">
<!--
	window.returnValue=null;
	function query(){
		var querySQL="select a.aaz001,a.aab001,b.aab004,a.aab019,a.aab020,a.aab021,a.aab022,a.aab023,a.aab030,b.aae004,b.aae005,b.aae006 from ab01 a,ae10 b where a.aaz001=b.aaz001";
		if(document.all.aab001.value){
			querySQL=querySQL+" and a.aab001='"+document.all.aab001.value+"'";
		}
		if(document.all.aab004.value){
			querySQL=querySQL+" and b.aab004 like '%"+document.all.aab004.value+"%'";
		}
		if(document.all.aab030.value){
			querySQL=querySQL+" and a.aab030='"+document.all.aab030.value+"'";
		}
		if(document.all.aab019.value){
			querySQL=querySQL+" and a.aab019='"+document.all.aab019.value+"'";
		}
		if(document.all.aab020.value){
			querySQL=querySQL+" and a.aab020='"+document.all.aab020.value+"'";
		}
		if(document.all.aab022.value){
			querySQL=querySQL+" and a.aab022='"+document.all.aab022.value+"'";
		}
		//alert(querySQL);
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aaz001);
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
//-->
</script>

<body>
<odin:base>
<odin:groupBox title="查询条件">
	<table align="center" width="100%" >
	<odin:tabLayOut/>
	<tr>
		<odin:textEdit property="aab001" label="单位编码"/>
		<odin:textEdit property="aab004" label="单位名称"/>
		<odin:textEdit property="aab030" label="税号"/>
	</tr>
	<tr>
		<odin:select property="aab019" label="单位类型" codeType="AAB019"/>
		<odin:select property="aab020" label="经济类型" codeType="AAB020"/>
		<odin:select property="aab022" label="所属行业" codeType="AAB022"/>
	</tr>
	</table>
</odin:groupBox>

<odin:gridSelectColJs name="aab019" codeType="AAB019"/>
<odin:gridSelectColJs name="aab020" codeType="AAB020"/>
<odin:gridSelectColJs name="aab021" codeType="AAB021"/>
<odin:gridSelectColJs name="aab022" codeType="AAB022"/>
<odin:gridSelectColJs name="aab023" codeType="AAB023"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="780" height="350" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz001" />
	  	<odin:gridDataCol name="aab001"/>
	  	<odin:gridDataCol name="aab004"/>
	  	<odin:gridDataCol name="aab019"/>
	  	<odin:gridDataCol name="aab020"/>
	  	<odin:gridDataCol name="aab021"/>
	  	<odin:gridDataCol name="aab022"/>
	  	<odin:gridDataCol name="aab023"/>
	  	<odin:gridDataCol name="aab030"/>
	  	<odin:gridDataCol name="aae004"/>
	  	<odin:gridDataCol name="aae005"/>
	  	<odin:gridDataCol name="aae006" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="70"/>
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="150"/>
		<odin:gridColumn  header="单位类型" dataIndex="aab019" editor="select" codeType="AAB019" width="100"/>
	  	<odin:gridColumn  header="经济类型" dataIndex="aab020" editor="select" codeType="AAB020" width="60"/>
	  	<odin:gridColumn  header="隶属关系" dataIndex="aab021" editor="select" codeType="AAB021" width="60"/>
	  	<odin:gridColumn  header="所属行业" dataIndex="aab022" editor="select" codeType="AAB022" width="60"/>
	  	<odin:gridColumn  header="主管部门" dataIndex="aab023" editor="select" codeType="AAB023" width="60"/>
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

