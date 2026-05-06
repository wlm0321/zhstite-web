<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>数据字典</title>
<odin:head/>
<script type="text/javascript" src="getVaa10Stub.js"></script>
</head>
<%
	String aaa100 = request.getParameter("aaa100");
	String a = request.getParameter("hidden");
%>
<script type="text/javascript">
<!--
	window.returnValue=null;
	
	function query(){
		getVaa10(document.all.aaa100.value,document.all.aaa102.value,document.all.aaa103.value,querySuccess,null);
	}
	
	function ischeck(arrary,a){
		var check = false;
		if(arrary!=null && arrary!='' && arrary.length>0){
			for(var i=0;i<arrary.length;i++){
				if(arrary[i]==a){
					check = true;
					break;
				}else{
					continue;
				}
			}
		}
		return check;
	}
	
	function querySuccess(response){
		var a = document.all.a.value;
		var arrary;
		if(a!=null && a!=''){
			arrary = a.split(',');
		}
		var queryListStore = Ext.getCmp("queryList").store;
		if (response.data != null && response.data !='') {
			var queryListData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				queryListData[i] = new Ext.data.Record({});
				queryListData[i].data.check = ischeck(arrary,response.data[i].aaa102);
				queryListData[i].data.aaa100 = response.data[i].aaa100;
				queryListData[i].data.aaa102 = response.data[i].aaa102;
				queryListData[i].data.aaa103 = response.data[i].aaa103;
				queryListData[i].data.aaa105 = response.data[i].aaa105;
			}
			queryListStore.removeAll();
			queryListStore.add(queryListData);
		}else{
			queryListStore.removeAll();	
			
		}
	}
	
	function doAddAll(){
	var grid = Ext.getCmp('queryList');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

function doRemoveAll(){
	var grid = Ext.getCmp('queryList');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
}
	
	function doDbClick(){
		var data = odin.ext.getCmp('queryList').store.data;
		var key ='';
		var value='';
		var record = new Ext.data.Record({});
		for(var i=0;i<data.length;i++){
			if(data.itemAt(i).get('check')){
				key += data.itemAt(i).get('aaa102')+',';
				value += data.itemAt(i).get('aaa103')+',';
			}
			
		}
		if((key!=null && key!='') && (value!=null && value!='')){
			key = key.substring(0,key.lastIndexOf(','));
			value = value.substring(0,value.lastIndexOf(','));
			record.data.key = key;
			record.data.value = value;
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
		
		
	}
	
	
	
	
	function cancel(){
		
		doDbClick();
	}
//-->
</script>

<body>
<odin:base>
<odin:hidden property="aaa100" value="<%=aaa100%>"/>
<odin:hidden property="a" value="<%=a%>"/>
<table width="100%">
	<tr><td align="left">
		<table>
   			<tr>
   				<td align="left" width="60"><odin:textEdit colspan="2" property="aaa102" label="代码值"/></td>
    			<td align="left" width="60"><odin:textEdit colspan="2" property="aaa103" label="代码名称"/></td>
    			<td width="100"></td>
    			<td width="60"><odin:button text="查询" handler="query"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table>   
 <div id="div_grid1"></div>
 <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="add"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>  
<odin:editgrid autoFill="true" forceNoScroll="false" sm="row"
			property="queryList"  title="查询结果" width="800"
			height="400" applyTo="div_grid1"  topBarId="myToolBar"  >
	<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaa100" />
	  	<odin:gridDataCol name="aaa102"/>
	  	<odin:gridDataCol name="aaa103" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn header="选择"  width="20" dataIndex="check" editor="checkbox" edited="true"/>
		<odin:gridColumn id="yes" header="代码类别" dataIndex="aaa100" width="50" align="center" hidden="true"/>
		<odin:gridColumn  header="代码值" dataIndex="aaa102" width="50" align="center"/>
	  	<odin:gridColumn  header="代码名称" dataIndex="aaa103" width="100" isLast="true" align="center"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
<br>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="确定" handler="doDbClick"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
</odin:base>
<script type="text/javascript">
	query();
</script>
</body>
</html>

