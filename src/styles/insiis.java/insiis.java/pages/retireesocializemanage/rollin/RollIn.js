function clear(){
	odin.reset();
}
function query(){
	var eab009 = document.all.eab009.value;
	if((eab009 == null || eab009 == "") ){
		alert("请输入转入镇街道");
		return false;
	}

	//grid1
	 var sql=" select a.aac001,a.aac003,a.aae135,b.eab009,b.eab009_2 eab0092,b.eab030_2,c.aae006,c.aae005 from ac01 a,if06 b,if01 c where a.aac001 = b.aac001 and b.aac001 = c.aac001 and (b.ifa050 is null or b.ifa050 != '1') and (b.ifa052 is null or b.ifa052 != '1') and b.eab009_2 ='"+eab009+"' " ;
	 var params = {};
	 params.querySQL = sql;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid1', params);
}

function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
}

function save(){
	var canSave = 0;
	var grid=Ext.getCmp('grid1').store;
  	var data=grid.data;
 	var count = data.length;
 	if(count > 0){
 		for(var i=0;i<count;i++){
 			if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
 				if(data.itemAt(i).get("eab0302") == null || data.itemAt(i).get("eab0302") == ''){
    	 			alert("请选择村社区");
    	 			return false;
    	 		}
 			}
 			
 			if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
    	 		if(data.itemAt(i).get("check2") != null && data.itemAt(i).get("check2") == true){
    	 			alert("同一个人员不能即选择转入功能又选择回退功能");
    	 			return false;	
    	 		}	
    	 	}
    	 	
    	 	if((data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true) || (data.itemAt(i).get("check2") != null && data.itemAt(i).get("check2") == true)){
    	 		canSave = 1;	
    	 	}			
 		}
 	}
 	if(canSave == 1){
 		if(!confirm("是否需要更改家庭地址、联系电话？")){
			odin.getGridJsonData("grid1");
			odin.submit(document.rollinForm,saveSuccess,saveFail);		
 		}
 	}else{
 		alert("没有选择要保存的人员");
 		return false;
 	}
}

function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}

