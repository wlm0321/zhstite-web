function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
//	checkPersonCollect(aac001,checkPersonCollectSucc,null);
	odin.loadPageGridWithQueryParams("grid",{aac001:aac001});
}
	

function doReset(){
    odin.reset();
}

function query(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员信息");
	}
//	checkPersonCollect(aac001,checkPersonCollectSucc,null);
//    odin.loadPageGridWithQueryParams("grid",{aac001:aac001});
}

//function checkPersonCollectSucc(response){
//	if(response.data == "1"){
//		alert("该人员当年度已有缴费，不允许进行此操作");
//		odin.reset();
//	}else{
//		var aac001 = document.all.aac001.value;
//		if(aac001 == null || aac001 == ""){
//			alert("请输入人员信息");
//		}
//		odin.loadPageGridWithQueryParams("grid",{aac001:aac001});
//	}
//}

//function checkPersonCollectSucc(response){
//	if(response.data == "1"){
//		var aac001 = document.all.aac001.value;
//		if(aac001 == null || aac001 == ""){
//			alert("请输入人员信息");
//		}
//		checkPersonNowTreatment(aac001,checkPersonNowTreatmentSucc,null);
//	}else{
//		alert("该人员当年度没有缴费，不允许进行此操作");
//		odin.reset();
//	}
//}

function checkPersonNowTreatmentSucc(response){
	if(response.data == "1"){
		alert("该人员当年度已经开通了待遇了");
		odin.reset();
	}else{
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
			alert("请输入人员信息");
		}
		odin.loadPageGridWithQueryParams("grid",{aac001:aac001})
	}
}

function save(){
	var gridItemStore=Ext.getCmp("grid").store;
	var len = gridItemStore.data.length;
	if(len <= 0){
		alert("该人员不是基本医疗人员或者已经到账或者不是特殊人员 不能保存");
	}else if(len == 1){
		odin.submit(document.SpecialAccountFrom, saveSucc, saveFail);	
	}else{
		alert("数据有误 不能保存");
	}
}
var aaz002;
function saveSucc(response){
	aaz002=response.data;
	alert("保存成功");
	odin.reset();
//	odin.confirm("保存成功，是否打印嘉兴市城乡居民基本医疗保险缴费通知书",doOther,"提示");
}
function saveFail(response){
	odin.showErrorMessage(response);
	 odin.reset();
}
 function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	odin.billPrint("JX11071908","","sno "+aaz002+" aac001 "+document.all.aac001.value,true);
    	 }
         odin.reset();
    }

function clear(){}

function compute(){}

