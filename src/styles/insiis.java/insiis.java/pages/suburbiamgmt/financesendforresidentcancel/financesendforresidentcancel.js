


function querySendData(){
	//alert("1");
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var flag = 1;//1：按乡镇检索 2：按村检索 3:按个人编号
	
	var selectvalue = document.all.EAB009.value;
	 
//	if (EAB009==""){EAB009 = null }
//	if (EAB030 == ""){EAB030 = null }
//	
//	if(EAB009 == null && EAB030 == null){
//		alert('请选择所属乡镇或者街道');
//	}
//	if(EAB009 == null){
//		flag =2
//	    EAB009 = EAB030
//	}
	querySendInfo(begin,end,selectvalue,flag,querySuccess,failfun);
	
	
	
}

//查询个人已经发送数据
function querySondDataforPerson(){
	 
	var begin = document.all.begin2.value;
	var end = document.all.end2.value;
	var flag = 3;//1：按乡镇检索 2：按村检索:3

	//var EAB009 = document.all.EAB009.value;
	var aac001 = document.all.aac001.value;
	 if(aac001 == null && aac001 == ""){
	 	alert("请先查询个人信息");
	 	return ;
	 }
   
    //alert("2");
	querySendInfo(begin,end,aac001,flag,querySuccessForPerson,failfun);
	
	
	
}




function querySuccessForPerson(response){
	    
	    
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
	alert('eror');
}


function clear(){
	odin.reset();
}



function clear2(){
	odin.reset();
}


//function save(){
//	odin.getGridJsonData("adf2list");
//	odin.submit(document.financezerosendform,doSuccess,null);
//}

function deleteDate(){
	//alert('1');
    var gridstring = odin.getGridJsonData("adf2list");
    //alert(gridstring);
    odin.submit(document.financeforresidentcancel,doSuccess,null);

	
	
}



function doSuccess(rm){
	
	
	alert("取消成功！");
}

function doSelect(record){
	document.all.aac001.value =  record.aac001;
}

function doReset(){
	odin.reset();
}


