function checkPersonInfo(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员信息");
	}
	getInfo(aac001,getInfoSucc,null);

}

function getInfoSucc(response){
	document.all.aaz001.value = response.data.aaz001;
	document.all.aab001.value = response.data.aab001;
	document.all.aab004.value = response.data.aab004;
	document.all.ead031_fa.value = response.data.ead031;
	document.all.ead001.value = response.data.ead001;
	compute();
}

function save(){
	odin.submit(document.feereleasereturnForm, saveSucc, null);
}

function saveSucc(response){
	odin.billPrint("JX03010034","","sno "+response.data,true);
	alert("保存成功！");
	odin.reset();
}

function query(){}

function compute(){
	var aae030 = document.all.aae030.value ;
	var day = aae030.substring(6,8);
	var month = aae030.substring(4,6);
	var ys = 1;
	if(day > 22){
		ys = 12 - month - 1;
	}else{
		ys = 12 - month;
	}
	document.all.ead031.value = Math.round(ys * document.all.ead031_fa.value/12,0);
}

function clear(){
	odin.reset();
}


