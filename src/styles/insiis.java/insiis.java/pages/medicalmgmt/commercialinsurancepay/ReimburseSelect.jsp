<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>未结算记录记录选择</title>
<odin:head/>
</head>
<body>
<script type="text/javascript" src="ReimburseDelStub.js"></script>
<odin:base>
<odin:hidden property="injuryRegListData"/>
<odin:gridSelectColJs name="aaa170" codeType="AAA170" />
<odin:gridSelectColJs name="aae128" codeType="AAE128" />
<odin:gridSelectColJs name="aae129" codeType="AAE129" />
<odin:grid property="injuryRegList" title="未结算记录" width="580" height="200" autoFill="false" rowDbClick="doDbClick">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	<odin:gridDataCol name="check"/>
	<odin:gridDataCol name="aaz227"/>
	<odin:gridDataCol name="aaz226"/>
	<odin:gridDataCol name="aae140" />
	<odin:gridDataCol name="eae020" />
	<odin:gridDataCol name="aac003" />
	<odin:gridDataCol name="aae135"/>
	<odin:gridDataCol name="aaa170" />
	<odin:gridDataCol name="aae128"/>
    <odin:gridDataCol name="aae129"/>
    <odin:gridDataCol name="ake007"/>
	<odin:gridDataCol name="aae019" />
	<odin:gridDataCol name="ake024" />
	<odin:gridDataCol name="eke054" />
	<odin:gridDataCol name="eke100"/>
	<odin:gridDataCol name="aae145" />
	<odin:gridDataCol name="aka151"/>
    <odin:gridDataCol name="akb081"/>
    <odin:gridDataCol name="ake036" />
    <odin:gridDataCol name="elc007" />
	<odin:gridDataCol name="akb067" />
	<odin:gridDataCol name="xgxx" />
	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="injuryRegList" editor="checkbox"  edited="true"/>
  	<odin:gridColumn header="基础信息ID"  dataIndex="aaz227" hidden="true"/>
  	<odin:gridColumn header="结算ID"  dataIndex="aaz226" hidden="true"/>
  	<odin:gridColumn header="险种类型"   dataIndex="aae140" hidden="true"/>
  	<odin:gridColumn header="医保小险种" dataIndex="eae020" hidden="true"/>
  	<odin:gridColumn header="购买人"  width="60" dataIndex="aac003"/>
  	<odin:gridColumn header="购买人身份证号" width="120" dataIndex="aae135"/>
  	<odin:gridColumn header="购买人与支出人关系"  width="80" dataIndex="aaa170" codeType="AAA170" editor="select"/>
  	<odin:gridColumn header="保险公司"  width="120" dataIndex="aae128" codeType="AAE128" editor="select"/>
  	<odin:gridColumn header="保险产品"  width="120" dataIndex="aae129" codeType="AAE129" editor="select"/>
  	<odin:gridColumn header="购买日期"  width="80" dataIndex="ake007" />
  	<odin:gridColumn header="购买金额"  width="60" dataIndex="aae019" />
 	<odin:gridColumn header="保险单号"  width="60" dataIndex="ake024"/>
 	<odin:gridColumn header="购买年度"   dataIndex="eke054" hidden="true"/>
 	<odin:gridColumn header="银行账户ID" dataIndex="eke100" hidden="true"/>
 	<odin:gridColumn header="支付方式" dataIndex="aae145" hidden="true"/>
 	<odin:gridColumn header="起付标准" dataIndex="aka151" hidden="true"/>
 	<odin:gridColumn header="可报费用" dataIndex="akb081" hidden="true"/>
 	<odin:gridColumn header="历年账户支出" dataIndex="ake036" hidden="true"/>
 	<odin:gridColumn header="合计报销金额" dataIndex="elc007" hidden="true"/>
 	<odin:gridColumn header="个人现金支付" dataIndex="akb067" hidden="true"/>
 	<odin:gridColumn header="相关信息" dataIndex="xgxx" hidden="true"/>
  	<odin:gridColumn header="备注"  width="60" dataIndex="aae013" isLast="true"/>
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
		if(record){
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
		var regData = window.dialogArguments;
		var regStore=Ext.getCmp("injuryRegList").store;
  		var rs=new Array(regData.length);
  		for(i=0;i<regData.length;i++){
            rs[i]=new Ext.data.Record({});
  			rs[i].data.aaz227=(regData[i])[0];
  			rs[i].data.aaz226=(regData[i])[1];
  			rs[i].data.aae140=(regData[i])[2];
  			rs[i].data.eae020=(regData[i])[3];
  			rs[i].data.aac003=(regData[i])[4];
  			rs[i].data.aae135=(regData[i])[5];
  			rs[i].data.aaa170=(regData[i])[6];
  			rs[i].data.aae128=(regData[i])[7];
  			rs[i].data.aae129=(regData[i])[8];
  			rs[i].data.ake007=(regData[i])[9];
  			rs[i].data.eke054=(regData[i])[10];				
  			rs[i].data.aae019=(regData[i])[11];
  			rs[i].data.ake024=(regData[i])[12];
  			rs[i].data.eke100=(regData[i])[13];
  			rs[i].data.aae145=(regData[i])[14];
  			rs[i].data.aae013=(regData[i])[15];
  			rs[i].data.aka151=(regData[i])[16];
  			rs[i].data.akb081=(regData[i])[17];
  			rs[i].data.ake036=(regData[i])[18];
  			rs[i].data.elc007=(regData[i])[19];
  			rs[i].data.akb067=(regData[i])[20];
  			rs[i].data.xgxx=(regData[i])[21];
        }
		regStore.removeAll();
  		regStore.add(rs);		
	});
</script>
</odin:base>
</body>
</html>

