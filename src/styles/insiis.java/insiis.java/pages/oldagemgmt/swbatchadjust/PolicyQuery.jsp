<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇调整政策</title>
<odin:head/>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table width="98%" align="center" >      
<tr>
	<td>
		<odin:gridWithPagingTool property="queryList" title="调整政策查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
			width="500" height="290" url="/com/insigma/siis/local/module/oldagemgmt/batchadjust/IntelligentSearchOrgInfoAction.do?method=intelligentSearchOrgInfo" >
			<odin:gridJsonDataModel id="eae022" root="data" totalProperty="totalCount">
				<odin:gridDataCol name="eae022" />
			  	<odin:gridDataCol name="eae023"/>
			  	<odin:gridDataCol name="eae025s" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			    <odin:gridColumn  header="调整政策ID"  dataIndex="eae022" width="80"/>
				<odin:gridColumn  header="待遇调整主题" dataIndex="eae023" width="295"/>
				<odin:gridColumn  header="政策发布时间" dataIndex="eae025s" width="100" isLast="true"/>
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
	  
<tr>
	<td>		   
		   <table width="100%">
		   		<tr><td align="center">
					<table>
						<tr>
							<td colspan="2" >&nbsp;</td>
						</tr>
   						<tr>
    						<td width="60"><odin:button text="确 定" handler="doDbClick"/></td>
    						<td width="60"><odin:button text="取 消" handler="cancel"/></td>
  						</tr>
  					</table>
  				</td></tr>
		   </table> 
	</td>	   
</tr>

</table>

<script>
	
	Ext.onReady(function(){	
		odin.loadPageGridWithQueryParams("queryList",{searchText:""});	
	});
	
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
	
</script>

</odin:base>
</body>
</html>

