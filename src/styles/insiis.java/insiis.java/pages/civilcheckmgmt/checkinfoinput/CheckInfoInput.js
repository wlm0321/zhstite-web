var rowNum = null;
	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
		alert(rowNum);
	}

//查询人员之后调用校验程序
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	document.all.flag.value="";
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}


function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	//alert(response.data.aac001);
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	
	
	document.all.aae006.value=response.data.aae006;
	document.all.hkc001.value=response.data.hkc001;
	
	//document.all.aae012.value=response.data.hkc078;
	//document.all.aae217.value=response.data.hkc079;
	odin.setSelectValue("hkc142",response.data.hkc142);
	
	odin.setSelectValue("aab301",response.data.aab301);
	odin.setSelectValue("eab009",response.data.eab009);
	odin.setSelectValue("eab030",response.data.eab030);
	
}




function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

/**
 * 根据低保申请类型来获取低保边缘户标准
 */
function changeHkc009Value(){
	var aac001=document.all.aac001.value;
	if(aac001==""){
		alert("请先选择人员！");
		odin.setSelectValue("hkc009","");
		return;
	}
	var hkc009 = document.all.hkc009.value;
	if(hkc009!=""){
		changeHkc009(hkc009,changeSucc,changeFail);
	}
}

function changeSucc(response){
	document.all.hkc098.value=response.data.hkc098;
	document.all.hkc182.value=response.data.hkc182;
	document.all.hkc183.value=response.data.hkc183;
	calHome();
}

function changeHkc013(){
	/*var hkc013=document.all.hkc013.value;
	if(hkc013!=null&&hkc013=="3"){//为混合家庭
		document.getElementById("div_table").style.display="";
		document.getElementById("div_table2").style.display="";
		document.getElementById("hkc098SpanId").style.display="none";
		document.getElementsByName("hkc098")[0].style.display="none";
	}else{
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("hkc098SpanId").style.display="";
		document.getElementsByName("hkc098")[0].style.display="";
	}*/
	calHome();
}


function changeFail(response){
	odin.showErrorMessage(response);
}

//点击保存调用事件
function save(){
	var benefitListStore=Ext.getCmp("gridItem").store;
	
 		
 		var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
  			saveData[j]={};
  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  		saveData[j].hkc023=benefitListStore.data.itemAt(i).get('hkc023');
	  		saveData[j].aae144=benefitListStore.data.itemAt(i).get('aae144');
	  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
	  		saveData[j].age=benefitListStore.data.itemAt(i).get('age');
	  		saveData[j].aac006=benefitListStore.data.itemAt(i).get('aac006');
	  		saveData[j].aac004=benefitListStore.data.itemAt(i).get('aac004');
	  		saveData[j].hkc073=benefitListStore.data.itemAt(i).get('hkc073');
	  		saveData[j].hkc026=benefitListStore.data.itemAt(i).get('hkc026');
	  		saveData[j].hkc025=benefitListStore.data.itemAt(i).get('hkc025');
	  		saveData[j].hkc027=benefitListStore.data.itemAt(i).get('hkc027');
	  		saveData[j].hkc028=benefitListStore.data.itemAt(i).get('hkc028');
	  		saveData[j].hkc029=benefitListStore.data.itemAt(i).get('hkc029');
	  		saveData[j].aac011=benefitListStore.data.itemAt(i).get('aac011');
	  		saveData[j].hkc030=benefitListStore.data.itemAt(i).get('hkc030');
	  		saveData[j].hkc031=benefitListStore.data.itemAt(i).get('hkc031');
	  		saveData[j].aae044=benefitListStore.data.itemAt(i).get('aae044');
	  		saveData[j].hkc032=benefitListStore.data.itemAt(i).get('hkc032');
	  		saveData[j].hkc033=benefitListStore.data.itemAt(i).get('hkc033');
	  		saveData[j].eac149=benefitListStore.data.itemAt(i).get('eac149');
	  		saveData[j].hkc034=benefitListStore.data.itemAt(i).get('hkc034');
	  		saveData[j].hkc167=benefitListStore.data.itemAt(i).get('hkc167');
	  		saveData[j].hkc168=benefitListStore.data.itemAt(i).get('hkc168');
  			j++;	
 		}	
 		if(parseInt(j)<=0){
 			alert("不存在家庭成员信息！")
 			return false;
 		}
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.hkc2Data.value = gridJsonStr;
        //alert(document.all.hkc2Data.value.toString());
	 	odin.submit(CheckInfoInputForm,saveSucc,saveFail);
}

function saveSucc(response){
	var flag=document.all.flag.value;
	if(flag=="modify"){
		alert("修改成功！");
	}else{
		alert("保存成功！");
	}
	odin.reset();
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

function doModify(){
	alert("修改");
}
	
//删除家庭成员信息
function doDelete(aac001){
	if(confirm("确定删除该人员信息！")){
		doDelete1(aac001);
	}
	return;
}

/**
 * 根据传入的人员内码删除其信息
 */
function doDelete1(aac001){
	var grid=Ext.getCmp('gridItem').store;
    var data=grid.data;
    var count = data.length;
    var hkc097=document.all.hkc097.value;
    var hkc179=document.all.hkc179.value;
    var hkc180=document.all.hkc180.value;
    var hkc181=document.all.hkc181.value;
    var hkc176=document.all.hkc176.value;
    var hkc179_c=document.all.hkc179_c.value;
    var hkc097_c=document.all.hkc097_c.value;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("aac001")==aac001){
    		if(data.itemAt(i).get("hkc028")=="6"){
    			//alert(hkc097);
    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c-1;
	    		}
    			hkc097=hkc097-1;
    		}
    		if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c-1;
	    		}
	    		hkc179=hkc179-1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176-1;
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181-1;
	    		}else{
	    			hkc180=hkc180-1;
	    		}
	    		
	    	}
	    	count=count-1;
    		grid.remove(data.itemAt(i));
    	}
	}
	//alert(hkc097);
	document.all.hkc014.value=count;
	document.all.hkc097.value=hkc097;  
	document.all.hkc179.value=hkc179;
	document.all.hkc180.value=hkc180;
	document.all.hkc181.value=hkc181;
	document.all.hkc176.value=hkc176;
	document.all.hkc179_c.value=hkc179_c;
	document.all.hkc097_c.value=hkc097_c;
	changeHkc018();
	calHome();  
	//alert("删除");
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

function changeReadOnly(){
	var hkc142 = document.all.hkc142.value;
//	alert(hkc142);
	if(hkc142=='3'){
		document.all.hkc038.value="";
		document.all.hkc039.value="";
		document.all.hkc040.value="";
		document.all.hkc044.value="";
		document.all.hkc042.value="";
		document.all.hkc046.value="";
		document.all.hkc186.value="";
		Ext.getCmp("hkc038").getEl().dom.readOnly = true;
		Ext.getCmp("hkc039").getEl().dom.readOnly = true;
		Ext.getCmp("hkc040").getEl().dom.readOnly = true;
		Ext.getCmp("hkc044").getEl().dom.readOnly = true;
		Ext.getCmp("hkc042").getEl().dom.readOnly = true;
		Ext.getCmp("hkc046").getEl().dom.readOnly = true;
		Ext.getCmp("hkc186").getEl().dom.readOnly = true;
	}else{
		Ext.getCmp("hkc038").getEl().dom.readOnly = false;
		Ext.getCmp("hkc039").getEl().dom.readOnly = false;
		Ext.getCmp("hkc040").getEl().dom.readOnly = false;
		Ext.getCmp("hkc044").getEl().dom.readOnly = false;
		Ext.getCmp("hkc042").getEl().dom.readOnly = false;
		Ext.getCmp("hkc046").getEl().dom.readOnly = false;
		Ext.getCmp("hkc186").getEl().dom.readOnly = false;
	}
}

