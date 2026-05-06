<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员列表</title>
<odin:head/>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table width="98%" align="center" >      
<tr>
	<td align="center">
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae005" codeType="eab009n" ></odin:gridSelectColJs> 
		<odin:grid property="queryList" title="人员列表" rowDbClick="doDbClick" autoFill="false" sm="row" width="590" height="250">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aac004" />
				<odin:gridDataCol name="aac006" />
				<odin:gridDataCol name="aac006s" />
				<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="aae135" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>	
				<odin:gridColumn  header="人员ID" dataIndex="aac001" edited="false" width="70" hidden="true"/>
				<odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" edited="false" width="50"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" codeType="aac004" width="70" hidden="true"/>
	  			<odin:gridColumn  header="出生日期" dataIndex="aac006" width="120" hidden="true"/>
	  			<odin:gridColumn  header="出生日期" dataIndex="aac006s" width="80"/>
				<odin:gridColumn  header="所属乡镇" dataIndex="aae005" editor="select" codeType="aaz313" width="60"/>
				<odin:gridColumn  header="单位名称" dataIndex="aae135" width="250" isLast="true"/>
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

</table>

<script>
	
	Ext.onReady(function(){	
		var oweData = window.dialogArguments;
		var oweStore=Ext.getCmp("queryList").store;
  		var rs=new Array(oweData.length);
  		for(i=0;i<oweData.length;i++){
            rs[i] = new Ext.data.Record(oweData[i]);
        }
		oweStore.removeAll();
  		oweStore.add(rs);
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

