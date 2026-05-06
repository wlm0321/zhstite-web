var rowNum = null;
	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
		alert(rowNum);
	}

function query(aac001){
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	//alert(aac001);
	takeInfo(aac001,takeSucc,takeFail);
}

//获取已登记信息成功
function takeSucc(response){
	document.all.aac001.value=response.data.aac001;
	odin.setSelectValue("aac004",response.data.aac004);
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	odin.setSelectValue("eab009",response.data.eab009);
	odin.setSelectValue("eab030",response.data.eab030);
	
	//赋值申请人基本信息
	document.all.hkc001.value=response.data.hkc001;
	odin.setSelectValue("hkc009",response.data.hkc009);
	odin.setSelectValue("hkc010",response.data.hkc010);
	odin.setSelectValue("hkc012",response.data.hkc012);
	odin.setSelectValue("hkc013",response.data.hkc013);
	document.all.hkc014.value=response.data.hkc014;	   		
	odin.setSelectValue("hkc015",response.data.hkc015);
	odin.setSelectValue("hkc016",response.data.hkc016);
	odin.setSelectValue("hkc017",response.data.hkc017);
	document.all.hkc070.value=response.data.hkc070;
	document.all.hkc071.value=response.data.hkc071;
	document.all.eac061.value=response.data.eac061;
	document.all.eac060.value=response.data.eac060;
	document.all.aae013.value=response.data.aae013;
	
	//赋值镇街道 经办人和经办时间
    document.all.hkc078_z.value=response.data.hkc078_z;
    document.all.hkc079_z.value=response.data.hkc079_z;
}

function takeFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}


function audit(){	
 	odin.submit(TerTownCheckForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("保存成功！");
	window.returnValue="ok";
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function doReset(){
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

/////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   


function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		return;
	}
	var hkc014=document.all.hkc014.value;
	if(hkc014==""||hkc014==0){
		return;
	}
	document.all.hkc019.value=(hkc018/hkc014);
}

