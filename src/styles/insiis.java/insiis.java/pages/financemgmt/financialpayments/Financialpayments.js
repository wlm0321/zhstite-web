var biaoji="0";
//生成
function queryChange(){
	var aae002=document.all.eac064.value;
	query(aae002,querySucc,queryFail);
}
function querySucc(response){
			biaoji="1";
			var ad41ListStore=Ext.getCmp("benefitList").store;
  			var ad41ListData=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
  				ad41ListData[i]=new Ext.data.Record({});
  				ad41ListData[i].data.ead207="";
  				ad41ListData[i].data.eac121=response.data[i].eac121;//序号
  				ad41ListData[i].data.ead210=response.data[i].ead210;//申请基金
  				ad41ListData[i].data.aae013=response.data[i].aae013;//备注（医院名称）
  				if(response.data[i].eaz049=="null" ){
  					ad41ListData[i].data.eaz049=" ";
  				}else{
  					ad41ListData[i].data.eaz049=response.data[i].eaz049;//银行名称
  				}
  				if(response.data[i].aae009=="null"){
  					ad41ListData[i].data.aae009=" ";
  				}else{
  					ad41ListData[i].data.aae009=response.data[i].aae009;//银行帐号
  				}
  				ad41ListData[i].data.aae140=response.data[i].ead208;//险种类型
  				ad41ListData[i].data.ead208=response.data[i].ead208;//项目名称
  				if(response.data[i].aae010=="null"){
  					ad41ListData[i].data.aae010=" ";
  				}else{
  					ad41ListData[i].data.aae010=response.data[i].aae010;///帐号名称
  				}
  				
  				ad41ListData[i].data.ead209=response.data[i].ead209;//资金来源
  				ad41ListData[i].data.ead211="";
  				ad41ListData[i].data.aaa121=response.data[i].aaa121;//业务类型
  		}
		ad41ListStore.removeAll();        			
  		ad41ListStore.add(ad41ListData);  		
		
}
function queryFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
//查询
function print(){
	var aae002 = document.all.eac064.value;
	selectChange(aae002,selectSess,selectFail);
}
function selectSess(response){
		biaoji="1";
		var ad41ListStore=Ext.getCmp("benefitList").store;
  			var ad41ListData=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
  				ad41ListData[i]=new Ext.data.Record({});
  				ad41ListData[i].data.eac121=response.data[i].eac121;//序号
  				ad41ListData[i].data.ead210=response.data[i].ead210;//申请基金
  				ad41ListData[i].data.aae013=response.data[i].aae013;//备注（医院名称）
  				ad41ListData[i].data.eaz049=response.data[i].eaz049;//银行名称
  				ad41ListData[i].data.aae009=response.data[i].aae009;//银行帐号
  				ad41ListData[i].data.aae140=response.data[i].ead208;//险种类型
  				ad41ListData[i].data.ead208=response.data[i].ead208;//项目名称
  				ad41ListData[i].data.aae010=response.data[i].aae010;//帐号名称
  				ad41ListData[i].data.ead209=response.data[i].ead209;//资金来源
  				ad41ListData[i].data.aaa121=response.data[i].aaa121;//业务类型
  				ad41ListData[i].data.ead211=response.data[i].ead211;//核定金额
  				ad41ListData[i].data.ead207=response.data[i].ead207;//编号
  		}
		ad41ListStore.removeAll();     			
  		ad41ListStore.add(ad41ListData);  		
}
function selectFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
//保存
function save(){
	if(biaoji=="1"){
		odin.getGridJsonData("benefitList");
		odin.submit(document.financialpaymentsform,doSaveSuccess,doSaveFail);
	}
	
}
function doSaveSuccess(){
	alert("保存成功");
	biaoji="0";
	var eac064=(document.all.eac064.value).substr(5,2)+"月份";
	if(confirm("是否打印申请单？")){
	odin.billPrint("JX01020021","","temp_data "+document.all.eac064.value,true);
	}
	odin.reset();
}
function doSaveFail(){
	alert("Fail");
}
//清屏
function clear(){
	odin.reset();
}
//添加编号
function findChangea(){//11企业养老
		var ead208a=document.all.ead208a.value;
		var benefitListStore = Ext.getCmp("benefitList").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
		
    	for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
    		if( benefitListStore.data.itemAt(i).get('ead208')=='11'){
					benefitListStore.getAt(i).set('ead207', ead208a);
		  	}	
		}
}
function findChangeb(){//
		var ead208b=document.all.ead208b.value;
		var benefitListStore = Ext.getCmp("benefitList").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
    	for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
    		if( benefitListStore.data.itemAt(i).get('ead208')=='12'){
					benefitListStore.getAt(i).set('ead207', ead208b);
		  	}	
		}
		}
}
function findChangec(){//
		var ead208c=document.all.ead208c.value;
		var benefitListStore = Ext.getCmp("benefitList").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
    	for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
    		if( benefitListStore.data.itemAt(i).get('ead208')=='13'){
					benefitListStore.getAt(i).set('ead207', ead208c);
		  	}	
		}
		}
}
function findChanged(){//
		var ead208d=document.all.ead208d.value;
		var benefitListStore = Ext.getCmp("benefitList").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
    	for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
    		if( benefitListStore.data.itemAt(i).get('ead208')=='15'){
					benefitListStore.getAt(i).set('ead207', ead208d);
		  	}	
		}
		}
}
//function findChangee(){//
//		var ead208e=document.all.ead208e.value;
//		var benefitListStore = Ext.getCmp("benefitList").store;
//    	var listData=new Array();
//    	var i=0;
//		var j=0; 
//    	for(i=0;i<benefitListStore.data.length;i++){  
//    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
//		for(i=0;i<benefitListStore.data.length;i++){  
//    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
//    		if( benefitListStore.data.itemAt(i).get('ead208')=='15'){
//					benefitListStore.getAt(i).set('ead207', ead208e);
//		  	}	
//		}
//		}
//}
function findChangef(){//
		var ead208f=document.all.ead208f.value;
		var benefitListStore = Ext.getCmp("benefitList").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
    	for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
    		if( benefitListStore.data.itemAt(i).get('ead208')=='17'){
					benefitListStore.getAt(i).set('ead207', ead208f);
		  	}	
		}
		}
}
function findChangeg(){//
		var ead208g=document.all.ead208g.value;
		var benefitListStore = Ext.getCmp("benefitList").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
    	for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ead207 = benefitListStore.data.itemAt(i).get('ead207');
    		if( benefitListStore.data.itemAt(i).get('ead208')=='18'){
					benefitListStore.getAt(i).set('ead207', ead208g);
		  	}	
		}
		}
}




