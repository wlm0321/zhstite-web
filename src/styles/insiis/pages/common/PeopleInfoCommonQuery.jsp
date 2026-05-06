<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>人员基本信息通用查询</title>
<odin:head/>
</head>

<script type="text/javascript">
<!--
	window.returnValue=null;
	function query(){
		var querySQL="select a.eac001,a.aac003,a.aae135,a.aac001,a.eac149,a.aac004 from ac01 a where 1=1 ";
		if(document.all.eac001.value){
			querySQL=querySQL+" and a.eac001 like '%"+document.all.eac001.value+"%'";
		}
		if(document.all.aac003.value){
			querySQL=querySQL+" and a.aac003 like '%"+document.all.aac003.value+"%'";
		}
		if(document.all.aae135.value){
			querySQL=querySQL+" and a.aae135 like '%"+document.all.aae135.value+"%'";
		}
		if(document.all.eac149.value){
			querySQL=querySQL+" and a.eac149 like '%"+document.all.eac149.value+"%'";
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
		<odin:textEdit property="aac003" label="姓名"/>
		<odin:textEdit property="eac001" label="社保编码"/>	
		<odin:textEdit property="aae135" label="证件号码"/>
	</tr>
	<tr>
	 
		<odin:textEdit property="eac149" label="社会保障卡号"/>	

	</tr>
	</table>
</odin:groupBox>


<odin:gridSelectColJs name="aac004" codeType="AAC004"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="780" height="300" counting="true" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aac001" />
	  	<odin:gridDataCol name="eac001"/>
	  	<odin:gridDataCol name="aae135"/>
	  	<odin:gridDataCol name="aac003"/>
	  	<odin:gridDataCol name="eac149"/>
	  	<odin:gridDataCol name="aac004" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" width="100"/>
		  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="100"/>
		<odin:gridColumn  header="证件号码" dataIndex="aae135" width="160"/>
		<odin:gridColumn  header="社会保障卡号" dataIndex="eac149" width="100"/>
	  	<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" codeType="AAC004" width="60" isLast="true"/>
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
</odin:base>
</body>
</html>

