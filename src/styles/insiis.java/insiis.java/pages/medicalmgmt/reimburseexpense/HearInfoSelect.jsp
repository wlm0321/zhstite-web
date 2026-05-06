<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>受理记录</title>
<odin:head/>
</head>
<body>
<script type="text/javascript" src="ReimburseDelStub.js"></script>
<odin:base>
<odin:hidden property="injuryRegListData"/>
<odin:gridSelectColJs name="ake013" codeType="AKE013" />
<odin:gridSelectColJs name="aae145" codeType="AAE145" />
<odin:gridSelectColJs name="aae014" />
<odin:grid property="grid1" title="受理记录" width="580" height="300" autoFill="false" rowDbClick="doDbClick">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aae610"/>
		<odin:gridDataCol name="aae014" />
		<odin:gridDataCol name="aae030" />
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="aac003"/>
    	<odin:gridDataCol name="eac001"/>
    	<odin:gridDataCol name="aae135"/>
    	<odin:gridDataCol name="ake013"/>
    	<odin:gridDataCol name="aae044"/>
    	<odin:gridDataCol name="aae145"/>
    	<odin:gridDataCol name="xgxx"/>
    	<odin:gridDataCol name="aae600"/>
    	<odin:gridDataCol name="aae602"/>
    	<odin:gridDataCol name="aae604"/>
    	<odin:gridDataCol name="aae607"/>
    	<odin:gridDataCol name="aae603"/>  	
    	<odin:gridDataCol name="aaz107"/>
    	<odin:gridDataCol name="aae608" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn header="受理单号"  width="120" dataIndex="aae610"/>
  	<odin:gridColumn header="经办时间"  width="120" dataIndex="aae014" editor="date" edited="false"/>
  	<odin:gridColumn header="生效时间"  width="80" dataIndex="aae030"/>
  	<odin:gridColumn header="失效时间"  width="80" dataIndex="aae031" />
  	<odin:gridColumn header="姓名"  width="80" dataIndex="aac003"/>
  	<odin:gridColumn header="社保编号"  width="80" dataIndex="eac001" />
  	<odin:gridColumn header="身份证号码"  width="120" dataIndex="aae135"/>
  	<odin:gridColumn header="报销原因"  width="80" dataIndex="ake013" codeType="AKE013" editor="select" edited="false"/>
  	<odin:gridColumn header="医院"  width="120" dataIndex="aae044"/>
  	<odin:gridColumn header="支付方式"  width="80" dataIndex="aae145" codeType="AKE013" editor="select" edited="false"/>
  	<odin:gridColumn header="相关信息"  width="200" dataIndex="xgxx" />
  	<odin:gridColumn header="门诊发票原件"  width="80" dataIndex="aae600" />
  	<odin:gridColumn header="门诊发票金额"  width="80" dataIndex="aae602" />
  	<odin:gridColumn header="住院发票原件"  width="80" dataIndex="aae604" />
  	<odin:gridColumn header="住院发票金额"  width="80" dataIndex="aae607" />
  	<odin:gridColumn header="医院ID"  width="80" dataIndex="aaz107"  hidden="true"/>
  	<odin:gridColumn header="备注"  width="140" dataIndex="bz" isLast="true"/>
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
    			<td width="60"><odin:button text="删除" handler="cle"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
<script>
	window.returnValue=null;
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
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
 
	function cancel(){
		window.returnValue=null;
		window.close();
	}
	
	Ext.onReady(function(){
		var gridData = window.dialogArguments;
		var grid1Store=Ext.getCmp("grid1").store;
  		var rs=new Array(gridData.length);
  		for(i=0;i<gridData.length;i++){
            rs[i]=new Ext.data.Record({});
  			rs[i].data.aae610=(gridData[i]).aae610;
  			rs[i].data.aae014=(gridData[i]).aae014;
  			rs[i].data.aae030=(gridData[i]).aae030;
  			rs[i].data.aae031=(gridData[i]).aae031;
  			rs[i].data.aac003=(gridData[i]).aac003;
  			rs[i].data.eac001=(gridData[i]).eac001;
  			rs[i].data.aae135=(gridData[i]).aae135;
  			rs[i].data.ake013=(gridData[i]).ake013;
  			rs[i].data.aae145=(gridData[i]).aae145;
  			rs[i].data.xgxx=(gridData[i]).xgxx;
  			rs[i].data.aae600=(gridData[i]).aae600;
  			rs[i].data.aae602=(gridData[i]).aae602;
  			rs[i].data.aae604=(gridData[i]).aae604;
  			rs[i].data.aae607=(gridData[i]).aae607;
  			rs[i].data.aaz107=(gridData[i]).aaz107;
  			rs[i].data.bz=(gridData[i]).aae603+(gridData[i]).aae608;
  			rs[i].data.aae044=(gridData[i]).aae044;	
        }
		grid1Store.removeAll();
  		grid1Store.add(rs);		
	});
</script>
</odin:base>
</body>
</html>

