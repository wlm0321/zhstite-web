function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	//alert(aac001);
	checkPersonCollect(aac001,checkPersonCollectSucc,null);
	odin.loadPageGridWithQueryParams("grid",{aac001:aac001});
	getdangci(aac001,getdangciSucc,getdangciFail)
}
	function getdangciSucc(response){
		var dangci=response.data.split(",");
		document.all.eac068.value=dangci[0];
		document.all.aaz289.value=dangci[1];
	}
	function getdangciFail(){
	}

function doReset(){
    odin.reset();
}

function query(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员信息");
	}
	checkPersonCollect(aac001,checkPersonCollectSucc,null);
    odin.loadPageGridWithQueryParams("grid",{aac001:aac001});
}

function checkPersonCollectSucc(response){
	if(response.data == "1"){
		alert("该人员当年度已有缴费，不允许进行此操作");
		odin.reset();
	}
}

function save(){
	odin.submit(document.jubaosinglefundcalcForm, saveSucc, null);
}

function saveSucc(response){
	alert("保存成功")
	var aac001 = document.all.aac001.value;

	if(aac001 == null || aac001 == ""){
		aac001 = 0;
	}
	if(document.all.aaz289.value=='1204'&&(document.all.eac068.value=='12'
	||document.all.eac068.value=='14'||document.all.eac068.value=='18')){
	}else{
		if(confirm("是否使用格式单据打印？")){
			odin.billPrint("JX01019033","","aaz001 "+0+" aac001 "+aac001,true);
		}
		else{
			if(confirm("是否使用白纸打印？")){
				odin.billPrint("JX01019035","","aaz001 "+0+" aac001 "+aac001,true);
			}
			}
	}
	odin.reset();
}

function clear(){}

function compute(){}

