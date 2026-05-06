


function querySendData(){
	//alert("1");
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var flag = 1;//1：按乡镇检索 2：按村检索 3:按个人编号
	
	 
    var aac001 = document.all.aac001.value;
 
	var aaz001 = document.all.aaz001.value;
    var ezd005 = document.all.ezd005.value;
    
	var selectvalue =null;
	 
	if (ezd005 == ""){ezd005 = null }
	if (aaz001 == ""){aaz001 = null }
	if (aac001 == ""){aac001 = null }
	
	if(ezd005 == null && aaz001 == null && aac001 == null){
		
		alert('请选择一种查询方式：1.按乡镇 2.按单位 3.按个人');
		return ;
	}

		
	if(aac001 !=null && aac001 != ""){
	
		flag = 3;
		selectvalue  = aac001;
		
	}else{
		if(ezd005 != null&&ezd005 !=""){
			flag =1 ;
		selectvalue = ezd005;
		}else{
			flag =2;
			selectvalue = aaz001;
			
		}
		
	}

	 odin.loadPageGridWithQueryParams("adf2list",{begin:begin,end:end,flag:flag,selectValue:selectvalue});
	//querySendInfo(begin,end,selectvalue,flag,querySuccess,failfun);
	
	
	
}

////查询个人已经发送数据
//function querySondDataforPerson(){
//	 
//	var begin = document.all.begin2.value;
//	var end = document.all.end2.value;
//	var flag = 3;//1：按乡镇检索 2：按村检索:3
//	alert("1");
//	var eab009 = document.all.EAB009.value;
//	var aac001 = document.all.aac001.value;
//	 if(aac001== null && aac001==""){
//	 	alert("请先查询个人信息");
//	 	return ;
//	 }
//   
//   // alert("2");
//	querySendInfo(begin,end,aac001,flag,querySuccessForPerson,failfun);
//	
//	
//	
//}


function querySuccess(response){
	var adf2Store = Ext.getCmp('adf2list').store;
		if (response.data != null && response.data !='') {
			var adf2Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf2Data[i] = new Ext.data.Record({});
				adf2Data[i].data.check = false;
				adf2Data[i].data.ezd001 = response.data[i].ezd001;
				adf2Data[i].data.eac001 = response.data[i].eac001;
				adf2Data[i].data.aac003 = response.data[i].aac003;
				adf2Data[i].data.aae135 = response.data[i].aae135;
				adf2Data[i].data.ezd003 = response.data[i].ezd003;
				adf2Data[i].data.ezd005 = response.data[i].ezd005;
				adf2Data[i].data.ezd007 = response.data[i].ezd007;
				adf2Data[i].data.aae036 = odin.Ajax.formatDate(response.data[i].aae036);
				adf2Data[i].data.ezd404 = response.data[i].ezd404;

			}
			adf2Store.removeAll();
			adf2Store.add(adf2Data);
		}else{
			adf2Store.removeAll();		
		}
}

function querySuccessForPerson(response){
	   // alert("4");
	    
		var adf2Store = Ext.getCmp('adf2list').store;
		if (response.data != null && response.data !='') {
			var adf2Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf2Data[i] = new Ext.data.Record({});
				adf2Data[i].data.check = false;
				adf2Data[i].data.ezd001 = response.data[i].ezd001;
				adf2Data[i].data.eac001 = response.data[i].eac001;
				adf2Data[i].data.aac003 = response.data[i].aac003;
				adf2Data[i].data.aae135 = response.data[i].aae135;
				adf2Data[i].data.ezd003 = response.data[i].ezd003;
				adf2Data[i].data.ezd005 = response.data[i].ezd005;
				adf2Data[i].data.ezd007 = response.data[i].ezd007;
				adf2Data[i].data.aae036 = odin.Ajax.formatDate(response.data[i].aae036);
				adf2Data[i].data.ezd404 = response.data[i].ezd404;

			}
			adf2Store.removeAll();
			adf2Store.add(adf2Data);
		}else{
			adf2Store.removeAll();		
		}
	
}



function failfun(){
	alert('发送失败');
}


function clear(){
	odin.reset();
}

function clear1(){
 
     odin.setSelectValue("aaz001","");
	 odin.setSelectValue("aac001","");
 
}

function clear2(){
     odin.setSelectValue("ezd005","");
	 odin.setSelectValue("aac001","");
	 
}

function clear3(){
     odin.setSelectValue("ezd005","");
	 odin.setSelectValue("aaz001","");
	 // alert('3');
	 
}


function save(){
	odin.getGridJsonData("adf2list");
	odin.submit(document.financeresidentsendform,doSuccess,null);
}




function doSuccess(rm){
 alert("发送成功！");
}

function doSelect(record){
	document.all.aac001.value =  record.aac001;
}

function doReset(){
	odin.reset();
}
function orgSucc(){
	
}
 function orgSearch(){
 }

