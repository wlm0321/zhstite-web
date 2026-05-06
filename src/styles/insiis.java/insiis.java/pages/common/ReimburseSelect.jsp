<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>审核未通过记录选择</title>
<odin:head/>
</head>
<body>
<script type="text/javascript" src="ReimburseDelStub.js"></script>
<odin:base>
<odin:hidden property="injuryRegListData"/>
<odin:gridSelectColJs name="aka130" codeType="AKA130" />
<odin:grid property="injuryRegList" title="审核未通过记录" width="580" height="200" autoFill="false" rowDbClick="doDbClick">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	     <odin:gridDataCol name="check"/>
	<odin:gridDataCol name="aaz218"/>
	<odin:gridDataCol name="eae020" />
	<odin:gridDataCol name="aka130" />
	<odin:gridDataCol name="aae030"/>
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="aae044"/>
    <odin:gridDataCol name="aaz217"/>
	<odin:gridDataCol name="akc264" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="injuryRegList" editor="checkbox"  edited="true"/>
  	<odin:gridColumn header="就诊ID"  width="70" dataIndex="aaz218"/>
  	<odin:gridColumn header="医保小险种"   dataIndex="eae020"   hidden="true"/>
  	<odin:gridColumn header="报销类型"  width="80" dataIndex="aka130" codeType="AKA130" editor="select"/>
  	<odin:gridColumn header="开始时间"  width="80" dataIndex="aae030"/>
  	<odin:gridColumn header="结束时间"  width="80" dataIndex="aae031" />
  	<odin:gridColumn header="就诊医院"  width="120" dataIndex="aae044"      />
 	<odin:gridColumn  header="人员医疗就诊所在医疗机构ID"  hidden="true" width="70" editor="number"   dataIndex="aaz217"/>
  	<odin:gridColumn header="总费用"  width="70" dataIndex="akc264" isLast="true"/>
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
    			<td width="60"><odin:button text="删除" handler="cle"/></td>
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
	
			//var rowid=Ext.getCmp("injuryRegList").store.indexOfId(record.id);
			//window.returnValue=rowid;
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	
	function cle(){
		var grid=Ext.getCmp('injuryRegList');
		var store = grid.store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	 
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){ 	 
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	   return;
	  	}
	
 	 odin.getGridJsonData("injuryRegList",'injuryRegListData');
 	 
 	 var dto={};
 	 dto.injuryRegListData=document.all.injuryRegListData.value;
     ReimburseDel(dto,suss,null );
		 
		}
		function  suss(response){
		alert("删除成功");
	 	window.returnValue=null;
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
            rs[i]=new Ext.data.Record({});
  			rs[i].data.aaz218=(injuryRegData[i])[0];
  			rs[i].data.aka130=(injuryRegData[i])[1];				
  			rs[i].data.aae030=(injuryRegData[i])[2];
  			rs[i].data.aae031=(injuryRegData[i])[3];
  			rs[i].data.aae044=(injuryRegData[i])[4];
  			rs[i].data.aaz217=(injuryRegData[i])[5];
  			rs[i].data.akc264=(injuryRegData[i])[6];
  			rs[i].data.eae020=(injuryRegData[i])[7];
        }
		injuryRegStore.removeAll();
  		injuryRegStore.add(rs);		
	});
</script>
</odin:base>
</body>
</html>

