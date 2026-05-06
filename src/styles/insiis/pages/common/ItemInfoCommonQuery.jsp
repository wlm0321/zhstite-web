<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>药品诊疗基本信息通用查询</title>
<odin:head/>
</head>

<script type="text/javascript">
<!--
	window.returnValue=null;
	function query(){
		var querySQL="select a.aaz231,a.ake002,a.ake001,a.eke039,a.eke040 from ka02 a where 1=1";
		if(document.all.aaz231.value){
			querySQL=querySQL+" and a.aaz231='"+document.all.aaz231.value+"'";
		}
		if(document.all.ake002.value){
			querySQL=querySQL+" and a.ake002 like '%"+document.all.ake002.value+"%'";
		}
		if(document.all.ake001.value){
			querySQL=querySQL+" and a.ake001='"+document.all.ake001.value+"'";
		}
		if(document.all.eke039.value){
			querySQL=querySQL+" and a.eke039 like '%"+document.all.eke039.value.toUpperCase()+"%'";
		}
		if(document.all.eke040.value){
			querySQL=querySQL+" and a.eke040 like '%"+document.all.eke040.value.toUpperCase()+"%'";
		}
		if(document.all.ake003.value){
			querySQL=querySQL+" and a.ake003='"+document.all.ake003.value+"'";
		}
		if(document.all.teyaoflag.value=='1'){
		querySQL=querySQL+" and a.aka032='1' ";
		}
		querySQL = querySQL + " union select b.aaz231,b.ake002,b.ake001,b.eke039,b.eke040 from ka03 b where 1=1"
		
		if(document.all.aaz231.value){
			querySQL=querySQL+" and b.aaz231='"+document.all.aaz231.value+"'";
		}
		if(document.all.ake002.value){
			querySQL=querySQL+" and b.ake002 like '%"+document.all.ake002.value+"%'";
		}
		if(document.all.ake001.value){
			querySQL=querySQL+" and b.ake001='"+document.all.ake001.value+"'";
		}
		if(document.all.eke039.value){
			querySQL=querySQL+" and b.eke039 like '%"+document.all.eke039.value.toUpperCase()+"%'";
		}
		if(document.all.eke040.value){
			querySQL=querySQL+" and b.eke040 like '%"+document.all.eke040.value.toUpperCase()+"%'";
		}
		if(document.all.ake003.value){
			querySQL=querySQL+" and b.ake003='"+document.all.ake003.value+"'";
		}
		if(document.all.teyaoflag.value=='1'){
		querySQL=querySQL+" and b.aka032='1' ";
		}
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aka120);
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
		<odin:textEdit property="aaz231" label="社保目录ID"/>
		<odin:textEdit property="ake001" label="社保目录编码"/>
		<odin:textEdit property="ake002" label="社保目录名称" />
	</tr>
	<tr>
		<odin:textEdit property="eke039" label="拼音简码"/>
		<odin:textEdit property="eke040" label="五笔简码"/>
		<odin:select property="ake003" codeType="AKE003" label="项目类别"/>
		<odin:hidden property="teyaoflag" />
	</tr>
	</table>
</odin:groupBox>

<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="true" forceNoScroll="false" 
	width="780" height="300" counting="true" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aaz231" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz231" />
	  	<odin:gridDataCol name="ake001"/>
	  	<odin:gridDataCol name="ake002"/>
	  	<odin:gridDataCol name="eke039"/>
	  	<odin:gridDataCol name="eke040" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="社保目录ID" dataIndex="aaz231" />
		<odin:gridColumn  header="社保目录编码" dataIndex="ake001" />
		<odin:gridColumn  header="社保目录名称" dataIndex="ake002" />
	  	<odin:gridColumn  header="拼音简码" dataIndex="eke039" />
	  	<odin:gridColumn  header="五笔简码" dataIndex="eke040" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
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
<script>
	Ext.onReady(function(){			
	 
		 if('<%=request.getParameter("teyaoflag")%>'=="1"){
		 
		 document.all.teyaoflag.value='1';
		 }
	});
</script>
</odin:base>
</body>
</html>

