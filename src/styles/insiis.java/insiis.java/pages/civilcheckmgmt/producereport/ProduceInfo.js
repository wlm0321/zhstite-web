 var rowNum = null;
	
function doClick(grid,rowIndex,e){
	rowNum = rowIndex;  
	alert(rowNum);
}

function query(hkc001){
	//alert(hkc001.value);
	//alert(hkc001);
	checkPerson(hkc001,takeSucc,takeFail);
}

//获取已登记信息成功
function takeSucc(response){
	//alert(response);
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	//判断是否具有校验不通过的信息
	if(response.data.message!=null&&response.data.message!=""){
		odin.alert(response.data.message);
		odin.reset();
		return;
	}
	
	//alert(response.data);
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	//document.all.aac004.value=response.data.aac004;
	document.all.hkc001.value=response.data.hkc001;
	document.all.eab009.value=response.data.eab009;
	document.all.eab030.value=response.data.eab030;
	document.all.aab301.value=response.data.aab301;
	document.all.hkc009.value=response.data.hkc009;
	document.all.aac003.value=response.data.aac003;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc014.value=response.data.hkc014;
	document.all.hkc165.value=response.data.hkc165;
	document.all.aae006.value=response.data.aae006;
	
	//赋值家庭收入核定情况
	document.all.hkc093.value=response.data.hkc093;
	document.all.hkc094.value=response.data.hkc094;
	document.all.hkc095.value=response.data.hkc095;
	document.all.hkc171.value=response.data.hkc171;
	
	//赋值家庭财产核定情况：房产信息
	document.all.hkc055.value=response.data.hkc055;
	document.all.hkc056.value=response.data.hkc018;
	document.all.hkc057.value=response.data.hkc019;
	document.all.hkc058.value=response.data.hkc058;
	
	//赋值家庭财产核定情况：车辆情况
	document.all.hkc059.value=response.data.hkc059;
	document.all.hkc060.value=response.data.hkc060;
	document.all.hkc061.value=response.data.hkc061;
	document.all.hkc062.value=response.data.hkc062;
	
	//家庭财产核定情况：金融财产情况
	document.all.hkc063.value=response.data.hkc063;
	document.all.hkc064.value=response.data.hkc064;
	document.all.hkc065.value=response.data.hkc065;
	document.all.hkc066.value=response.data.hkc066;
	document.all.hkc067.value=response.data.hkc067;
}




function takeFail(response){
	alert("获取登记信息失败！");
}





//点击保存调用事件
function audit(){
	
	
 	odin.submit(ProduceReportForm,saveSucc,saveFail);
 	
}

function saveSucc(response){
	alert("审核成功！");
	window.returnValue="ok";
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function doReset(){
	odin.reset();
	return;
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in(102,104,106,107,203) ",true);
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
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014);
		}
		
	}
	
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

//日期格式处理
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

