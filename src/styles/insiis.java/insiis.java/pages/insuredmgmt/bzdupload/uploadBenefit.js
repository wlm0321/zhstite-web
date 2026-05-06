

function doSelect(response){
	// 获取人员基本信息
	document.all.aac001.value = response.aac001;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	document.all.aac002.value = response.aae135;
	// 获取退休信息和待遇信息
	getBenefitInfo(response.aac001,getBenefitInfoSucc,fail);
}

// 请求成功
function getBenefitInfoSucc(response){
	// 获取aaz001
	document.all.aaz001.value = response.data.aaz001;
	// 退休信息
	document.all.aae199.value = response.data.ae10.aab004;  //退休时所在单位
	odin.setSelectValue('aic161',response.data.ic10.aic161);//离退休类别
	document.all.aic162str.value = response.data.aic162str; // 退休日期  
	document.all.eae007.value = response.data.ac60.eae007;
	
	
	// 过渡期信息
	document.all.aae041g.value = response.data.aae041g;
	document.all.aae042g.value = response.data.aae042g;
	document.all.aae019g.value = response.data.aae019g;
	if(response.data.aae041g == 0){
		document.all.aae041g.value ="";
	}
	if(response.data.aae042g == 0){
		document.all.aae042g.value ="";
	}
	
	odin.setSelectValue('bic111',response.data.bic111);
	
	
	
	// 待遇列表信息 
	var benefitListStore = Ext.getCmp("grid1").store;
   	var rs = new Array(response.data.items.length);
 	for(i=0; i<response.data.items.length; i++){
   		rs[i] = new Ext.data.Record(response.data.items[i]);
   	}
	benefitListStore.removeAll();
 	benefitListStore.add(rs);
 	// 设置grid 数据用于保存
 	document.all.gridData.value = JSON.stringify(response.data.items);
}

// 请求失败 
function fail(response){
	odin.showErrorMessage(response);
}
    

function doReset(){
	odin.reset();
}

// 保存        
function save(){
	odin.submit(document.LandUploadBenefitFormId, saveSucc, fail);
}

function saveSucc(){
	odin.alert("上传企业职工退休信息成功！");
	doReset();
}




