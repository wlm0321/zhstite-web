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
		var querySQL="select a.aac001,a.eac001,a.aaa029,a.aae135,a.aac003,a.eac149,a.aac004,a.aac005,a.aac006,a.aac007,a.aac009,a.aac010,a.aac011,a.aac012,a.aac014,a.aac015,a.aac020,a.aae005,a.aae006,a.aae007,a.aae013 from ac01 a where 1=1";
		if(document.all.eac001.value){
			querySQL=querySQL+" and a.eac001 like '%"+document.all.eac001.value+"%'";
		}
		if(document.all.aae135.value){
			querySQL=querySQL+" and a.aae135 like '%"+document.all.aae135.value+"%'";
			if(document.all.aaa029.value){
				querySQL=querySQL+" and a.aaa029='"+document.all.aaa029.value+"'";
			}
		}		
		if(document.all.aac003.value){
			querySQL=querySQL+" and a.aac003 like '%"+document.all.aac003.value+"%'";
		}
		if(document.all.eac149.value){
			querySQL=querySQL+" and a.eac149 like '%"+document.all.eac149.value+"%'";
		}
		if(document.all.aac004.value){
			querySQL=querySQL+" and a.aac004='"+document.all.aac004.value+"'";
		}
		if(document.all.aac009.value){
			querySQL=querySQL+" and a.aac009='"+document.all.aac009.value+"'";
		}
		//alert(querySQL);
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		var record=grid.getSelectionModel().getSelections()[0];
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
		<odin:textEdit property="eac001" label="社保编码"/>
		<odin:select property="aaa029" label="证件类型" codeType="AAA029"/>
		<odin:textEdit property="aae135" label="证件号码"/>
	</tr>
	<tr>
		<odin:textEdit property="aac003" label="姓名"/>
		<odin:select property="aac004" label="性别" codeType="AAC004"/>
		<odin:select property="aac009" label="户口性质" codeType="AAC009"/>
	</tr>
	<tr>
		<odin:textEdit property="eac149" label="社会保障卡号"/>	
	</tr>
	</table>
</odin:groupBox>

<odin:gridSelectColJs name="aaa029" codeType="AAA029"/>
<odin:gridSelectColJs name="aac004" codeType="AAC004"/>
<odin:gridSelectColJs name="aac009" codeType="AAC009"/>
<odin:gridSelectColJs name="aac012" codeType="AAC012"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="780" height="350" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aac001" />
	  	<odin:gridDataCol name="eac001"/>
	  	<odin:gridDataCol name="aaa029"/>
	  	<odin:gridDataCol name="aae135"/>
	  	<odin:gridDataCol name="aac003"/>
	  	<odin:gridDataCol name="eac149"/>
	  	<odin:gridDataCol name="aac004"/>
	  	<odin:gridDataCol name="aac005"/>
	  	<odin:gridDataCol name="aac006"/>
	  	<odin:gridDataCol name="aac007"/>
	  	<odin:gridDataCol name="aac009"/>
	  	<odin:gridDataCol name="aac010"/>
	  	<odin:gridDataCol name="aac011"/>
	  	<odin:gridDataCol name="aac012"/>
	  	<odin:gridDataCol name="aac014"/>
	  	<odin:gridDataCol name="aac015"/>
	  	<odin:gridDataCol name="aac020"/>
	  	<odin:gridDataCol name="aae005"/>
	  	<odin:gridDataCol name="aae006"/>
	  	<odin:gridDataCol name="aae007"/>
	  	<odin:gridDataCol name="aae013" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="70"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
		<odin:gridColumn  header="证件类型" dataIndex="aaa029" editor="select" codeType="AAA029" width="70"/>
	  	<odin:gridColumn  header="证件号码" dataIndex="aae135" width="120"/>
	  	<odin:gridColumn  header="社会保障卡号" dataIndex="eac149" width="100"/>
	  	<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" codeType="AAC004" width="40"/>
	  	<odin:gridColumn  header="出生日期" dataIndex="aac006" width="70"/>
	  	<odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="80"/>
	  	<odin:gridColumn  header="户口性质" dataIndex="aac009" editor="select" codeType="AAC009" width="80"/>
	  	<odin:gridColumn  header="个人身份" dataIndex="aac012" editor="select" codeType="AAC012" width="80"/>
	  	<odin:gridColumn  header="联系电话" dataIndex="aae005" width="100"/>
	  	<odin:gridColumn  header="联系地址" dataIndex="aae006" width="150" isLast="true"/>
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
<script>
 Ext.onReady(function(){
	odin.setSelectValue("aaa029","1");		
 });
</script>
</odin:base>
</body>
</html>

