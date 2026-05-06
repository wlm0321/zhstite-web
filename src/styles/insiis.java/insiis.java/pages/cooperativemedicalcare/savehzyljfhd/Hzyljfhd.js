function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
//	var aac001 = document.all.aac001.value;
//	checkPersonCollect(aac001,nd,checkPersonCollectSucc,null);
//	odin.loadPageGridWithQueryParams("grid",{aac001:aac001});
}
	


function changend(){
    var gridStore=Ext.getCmp("grid").store;
	gridStore.removeAll();
}


function doReset(){
    odin.reset();
}

function query(){
	//alert(aac001);
	var aac001 = document.all.aac001.value;
	var nd = document.all.nd.value;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员信息");
	}
    odin.loadPageGridWithQueryParams("grid",{aac001:aac001,nd:nd});
}


function save(){
	var gridItemStore=Ext.getCmp("grid").store;
	var len = gridItemStore.data.length;
	if(len <= 0){
		alert("该人员不是基本医疗人员 或者已经做过缴费核定缴费审核了 不能保存");
	}else if(len == 1){
		
		document.all.bzje.value = gridItemStore.data.itemAt(0).get('bzje');
		document.all.chje.value = gridItemStore.data.itemAt(0).get('chje');
		document.all.aaz289.value = gridItemStore.data.itemAt(0).get('aaz289');
		
		odin.submit(document.HzyljfhdForm, saveSucc, null);	
	}else{
		alert("数据有误 不能保存");
	}
}
var aaz002;
function saveSucc(response){
	alert('保存成功');	
    odin.reset();
}
 function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	var nd = document.all.nd.value;
    	 	odin.billPrint("JX11071908","","sno "+aaz002+" aac001 "+document.all.aac001.value+" jfnd "+nd,true);
    	 }
         odin.reset();
    }

function clear(){}

function compute(){}

function changejflx(){
	var nd = document.all.nd.value;
	if(nd == null || nd == ""){
		alert("年度信息出错");
		return false;
	}
	if(nd == "2014"){
		odin.setSelectValue("jflx","0");
		odin.setComboReadOnly("jflx",true);
	}
	if(nd == "2015"){
		odin.setSelectValue("jflx",null);
		odin.setComboReadOnly("jflx",false);
	}
	if(nd == "2016"){
		odin.setSelectValue("jflx",null);
		odin.setComboReadOnly("jflx",false);
	}
	if(nd == "2017"){
		odin.setSelectValue("jflx",null);
		odin.setComboReadOnly("jflx",false);
	}
	
}

function bank(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员");
		return false;
	}
	checkBank(aac001,checkBankSuccess,checkBankFail);
}

function checkBankSuccess(response){
	var jflx = document.all.jflx.value;
	if(jflx == null || jflx == ""){
		alert("缴费类型信息出错");
	}
	if(jflx == "1"){
		if(response.data == null || response.data == ""){
			alert("获取绑定银行卡信息有误");
		}
		if(response.data == "1"){
			alert("该人员没有市民卡或者市民卡不正常，请不要选择批扣");
			odin.setSelectValue("jflx",null);
			return false;
		}
		if(response.data == "2"){
			alert("该人员的市民卡没有绑定银行卡，请不要选择批扣");
			odin.setSelectValue("jflx",null);
			return false;
		}
	}
	
}

function checkBankFail(response){
	odin.showErrorMessage(response);
}

