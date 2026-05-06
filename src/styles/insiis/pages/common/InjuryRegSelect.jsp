<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>工伤登记选择</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="alc027" codeType="ALC027" />
<odin:gridSelectColJs name="ala040" codeType="ALA040" />
<odin:gridSelectColJs name="alc060" codeType="ALC060" />
<odin:grid property="injuryRegList" title="工伤登记信息" width="550" height="200" autoFill="false" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz127"/>
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="aaz001"/>
	<odin:gridDataCol name="alc027" />
	<odin:gridDataCol name="alc020s"/>
	<odin:gridDataCol name="ala040"/>
  	<odin:gridDataCol name="alc060"/>
  	<odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn header="认定流水号"  width="70" dataIndex="aaz127"/>
  	<odin:gridColumn header="工伤类别"  width="80" dataIndex="alc027" codeType="ALC027" editor="select"/>
  	<odin:gridColumn header="工伤时间"  width="80" dataIndex="alc020s"/>
  	<odin:gridColumn header="伤残等级"  width="80" dataIndex="ala040" codeType="ALA040" editor="select"/>
  	<odin:gridColumn header="护理等级"  width="100" dataIndex="alc060" codeType="ALC060" editor="select"/>
  	<odin:gridColumn header="工伤单位"  width="200" dataIndex="aae044" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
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
<script>
	window.returnValue=null;
	function doDbClick(){
		var grid=Ext.getCmp('injuryRegList');
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aaz001);
		if(record){
			var rowid=Ext.getCmp("injuryRegList").store.indexOfId(record.id);
			window.returnValue=rowid;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
	
	Ext.onReady(function(){
		var injuryRegData = window.dialogArguments;
		var injuryRegStore=Ext.getCmp("injuryRegList").store;
  		var rs=new Array(injuryRegData.length);
  		for(i=0;i<injuryRegData.length;i++){
            rs[i] = new Ext.data.Record(injuryRegData[i]);
        }
		injuryRegStore.removeAll();
  		injuryRegStore.add(rs);		
	});
</script>
</odin:base>
</body>
</html>

