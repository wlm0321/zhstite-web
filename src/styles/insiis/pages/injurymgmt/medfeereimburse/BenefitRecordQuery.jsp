<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>已报销医药费列表</title>
<odin:head/>

<script type="text/javascript" src="loadAllRecordStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table width="98%" align="center" >      
<tr>
	<td>
		<odin:grid property="queryList" title="查询结果" rowDbClick="doDbClick" autoFill="false" sm="row" width="500" height="290">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aaz002" />
				<odin:gridDataCol name="aaz127" />
				<odin:gridDataCol name="elc002s" />
				<odin:gridDataCol name="elc003s" />
				<odin:gridDataCol name="elc007" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>	
				<odin:gridColumn  header="事件ID" dataIndex="aaz308" editor="text" width="80"/>
				<odin:gridColumn  header="业务日志ID" dataIndex="aaz002" editor="text" width="70"/>
				<odin:gridColumn  header="工伤认定ID" dataIndex="aaz127" editor="text" width="70"/>
				<odin:gridColumn  header="入院日期" dataIndex="elc002s" editor="text" width="70"/>
				<odin:gridColumn  header="出院日期" dataIndex="elc003s" editor="text" width="70"/>
				<odin:gridColumn  header="实际报销费用" dataIndex="elc007"  width="90" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			 		data:[]	
				}
			</odin:gridJsonData>
		</odin:grid>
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

<odin:hidden property="aac001"/><!-- 人员ID -->

</table>

<script>
	
	Ext.onReady(function(){	
		document.all.aac001.value=<%=request.getParameter("aac001")%>;
		var aac001 = document.all.aac001.value;
		loadAllRecord(aac001,loadAllRecordSucc,null);
		
	});
	
	function loadAllRecordSucc(response){
		var benefitListStore=Ext.getCmp("queryList").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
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
	
	
</script>

</odin:base>
</body>
</html>

