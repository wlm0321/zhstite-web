


var aac001;
function checkPersonInfo(record){
	aac001 = record.aac001;
  	document.all.aac001.value = aac001;
  	document.all.eac001.value = record.eac001;
  	document.all.aac003.value = record.aac003;	
  	document.all.aae135.value = record.aae135;			
}





var aaz001_find;
function getUnitsInsureInfo(response){
	if(aac001 == '' || aac001 == null){
	 	alert("请先进行人员搜索！");
        return;
	}
    aaz001_find = response.data.aaz001;
    
  
    document.all.aaz001num.value = aaz001_find;  
    
    
    if(aaz001_find=='' || aaz001_find==null){
        alert("请先填写单位！");
        return;
    }
    // 获取险种档次信息
    getUnitHighGrade(aaz001_find,getUnitHighGradeSucc,null);

    
}



// 获取单位参保高档次
function getUnitHighGradeSucc(response){
	var gridresultStore = Ext.getCmp('list3').store;
    gridresultStore.removeAll();  
    var results = response.data.insureItems;
  	var gridresultData = new Array(results.length); 	
	for (var index in results){
		gridresultData[index] = new Ext.data.Record(results[index]);
	}
	// 加载数据
  	gridresultStore.add(gridresultData); 
  	
  	// 赋值
  	document.all.aic020.value = response.data.aic020; 
  	document.all.aaz289.value = response.data.aaz289; 
  	
  	// 设置为虚拟档次
  	odin.setSelectValue("sfxndc",'1');
    getSfxndc();
  	
  	
  	// 原缴费档次冲抵	 
  	getOffsetMoney(aac001,aaz001_find,response.data.aic020,getOffsetMoneySucc,null); 
  	
}

// 原缴费档次冲抵	 
function getOffsetMoneySucc(response){
 	document.all.offsetMoney.value = response.data.offsetMoney;
 	document.all.payMoney.value = response.data.payMoney;
 	document.all.totalMoney.value = response.data.totalMoney;
 	document.all.balanceMoney.value = response.data.balanceMoney;
}



/**
 * 做保存的JS调用，保存数据的方法调用
 */
function save(){
	// 变动日期
	var time = document.all.aae035_str.value;
	document.all.aae035.value = time ;		
	// 打包数据
	var listStore = Ext.getCmp("list3").store;
	var saveData = new Array(); 
    var j=0;   	    	
	for(var i=0;i<listStore.data.length;i++){  
		var check = listStore.data.itemAt(i).get('check');
  		if(check == true){
	   		saveData[j]={};
	   		saveData[j].aae140 = listStore.data.itemAt(i).get("aae140");
	   		saveData[j].ezd001 = listStore.data.itemAt(i).get("ezd001");
	   		saveData[j].aaz289 = listStore.data.itemAt(i).get("aaz289");
	   		saveData[j].aac013 = listStore.data.itemAt(i).get("aac013");
	   		saveData[j].eac086 = listStore.data.itemAt(i).get("eac086");
	   		saveData[j].aic020 = listStore.data.itemAt(i).get("aic020");
	   		j++;	
 		}
	}	
	//把数组打包成json	
  	document.all.insureItemsJson.value = Ext.util.JSON.encode(saveData); 	
	
	odin.submit(HGInsuredRegisterForm,doSuccess,null);
}	

function doSuccess(response){

  alert("保存成功");
	  
 
	   report6( response.data.waterMarkName, //水印内容，必须要
         	  	response.data.reportName,//报表名称，即放软报表的cpt的文件名
     		  	response.data.aac147,//身份证
      			response.data.report_no,//单据号
      		    response.data.aac003,//姓名
      			response.data.aac004,//性别
      			response.data.aae006,//地址
      			response.data.aaf013,//镇
      			response.data.aaf030,//社区
      			response.data.aac067,//电话
      			response.data.bab110,//征地时间
      			response.data.bac032,//县市区
      			response.data.aaz289,//征地档次
      			response.data.payyear,//每年缴费金额
      			response.data.yearnum,//补缴年限
      			response.data.paylow,//小写金额
      			response.data.payup  //大写金额
      );

	  
	  
  	 
	odin.reset();
}


 ////////////控制日期格式////////////
function time(){
	var data = SysParam.opym;
	document.all.aae035_str.value = data;
	document.all.systimes.value = SysParam.sysdate.format('Y-m-d');
}

 //////////////////根据变动类型过滤变动原因////////////////////
function filterAae160(){
	var aac050=document.all.aac050.value;
	odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	if(aac050=="01"){
	   odin.setSelectValue("aae160",'15');
	}else{
	   odin.setSelectValue("aae160",'20');
	}
} 


function getEab009(){
	var eab009,eab030;
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);

}


function getEab030(){
	var eab030;;
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

 //检查居保险种是否允许参加
function checkJBclick(rowIndex,colIndex,dataIndex,grid){
	var check = Ext.getCmp("list3").store.data.itemAt(rowIndex).get("check");
	var store = Ext.getCmp('list3').store;
	if(check){
	    // 高档次
        if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289") == "1206"){	       
		   for(var q=0; q < store.data.length; q++){
	         if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1706"){
		        Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
	         }else {
	         	Ext.getCmp("list3").store.data.itemAt(q).set("check",false);
	         }
	       } 
	       Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);    
	    }
	    // 虚拟档次
	    if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289") == "1209"){	       
		   for(var q=0; q < store.data.length; q++){
	         if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1709"){
		        Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
	         }else {
	         	Ext.getCmp("list3").store.data.itemAt(q).set("check",false);
	         }
	       } 
	       Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);    
	    }   
	}	
}

function getSfxndc(){
	var store = Ext.getCmp('list3').store;
	var length = store.data.length;
	if(length < 1){
		alert("请先选择单位");
		return;
	}
	var sfxndc = document.all.sfxndc.value;
	if(sfxndc == '1'){// 虚拟档次
	 	for(var q=0; q < length; q++){
	         if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289") == "1209"){
		        Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
	         }else if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289") == "1709"){
	            Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
	         }else {
	         	Ext.getCmp("list3").store.data.itemAt(q).set("check",false);
	         }
	    } 
	}else if(sfxndc == '0'){// 高档次
		for(var q=0; q < length; q++){
	         if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289") == "1206"){
		        Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
	         }else if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289") == "1706"){
	            Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
	         }else {
	         	Ext.getCmp("list3").store.data.itemAt(q).set("check",false);
	         }
	    } 
	}
	
}




