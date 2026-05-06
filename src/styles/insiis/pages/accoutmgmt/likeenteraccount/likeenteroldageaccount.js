function clear(){
	odin.reset();
}

function doReset(){
	odin.reset();
}

function doSelect(record){
	var aac001 = record.aac001;
	var aac003 = record.aac003;
	if(aac001 == null || aac001 == ''){
		odin.alert('人员不能为空');
		return;
	}
	document.all.aac001.value = aac001;
	document.all.aac003.value = aac003;
}

function getAae140Success(response){
	odin.reSetSelectData('aae140',response.data);
}

function change(){
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	if(aac001 == null || aac001 == ''){
		odin.alert('人员不能为空');
		odin.reset();
		return;
	}
	if(aae140 == null || aae140 == ''){
		odin.alert('险种类型不能为空');
		return;
	}
	getAaz159(aac001,aae140,getAaz159Success,null);
}
function getAaz159Success(response){
	var aaz159 = response.data;
	if(aaz159 == null || aaz159 == '' ){
		odin.alert('该人员不存在正常参保的养老险种');
		return;
	}
	document.all.aaz159.value = aaz159;
}

function query(){
	var aaz159 = document.all.aaz159.value;
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	if(aac001 == null || aac001 == ''){
		odin.alert('人员不能为空');
		return;
	}
	if(aae140 == null || aae140 == ''){
		odin.alert('险种类型不能为空');
		return;
	}
	if(aaz159 == null || aaz159 == ''){
		odin.alert('该人员不存在正常参保的养老险种');
		return;
	}
	getOldAgeAccountDetail(aaz159,getOldAgeAccountDetailSuccess,null);
}

function getOldAgeAccountDetailSuccess(response){
	var ic53Store = Ext.getCmp("ic53list").store;
		if (response.data != null && response.data !='') {
			var ic53Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ic53Data[i] = new Ext.data.Record({});
				ic53Data[i].data.aaa119 = response.data[i].aaa119;
				ic53Data[i].data.aae058 = response.data[i].aae058;
				ic53Data[i].data.aae021 = response.data[i].aae021;
				ic53Data[i].data.aae023 = response.data[i].aae023;
				ic53Data[i].data.aae025 = response.data[i].aae025;
				ic53Data[i].data.aae027 = response.data[i].aae027;
				ic53Data[i].data.aae029 = response.data[i].aae029;
				ic53Data[i].data.aae228 = response.data[i].aae228;
				ic53Data[i].data.aae003 = response.data[i].aae003;
				ic53Data[i].data.aae180 = response.data[i].aae180;
				ic53Data[i].data.eac003 = response.data[i].eac003;
				ic53Data[i].data.eic004 = response.data[i].eic004;
				ic53Data[i].data.aaa097 = response.data[i].aaa097;
				ic53Data[i].data.eac074 = response.data[i].eac074;
			}
			ic53Store.removeAll();
			ic53Store.add(ic53Data);
		}else{
			ic53Store.removeAll();	
			
		}
}


function save(){
	var aaz159 = document.all.aaz159.value;
	var aac001 = document.all.aac001.value;
	var aae228 = document.all.aae228.value;
	var aae140 = document.all.aae140.value;
	if(aac001 == null || aac001 == ''){
		odin.alert('人员不能为空');
		return;
	}
	if(aae140 == null || aae140 == ''){
		odin.alert('险种类型不能为空');
		return;
	}
	if(aaz159 == null || aaz159 == ''){
		odin.alert('该人员不存在正常参保的养老险种');
		return;
	}
	
	if(aae228 == null || aae228 == ''){
		odin.alert('到帐日期不能为空');
		return;
	}
	odin.submit(document.likeEnterOldAgeAccountForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("执行成功");
		odin.reset();
  		
}
function compute(){}

