
	function retrivePersonInfo(response){
		var aae002 = document.all.aae002.value;
		var eab036 = document.all.eab036.value;
		var eab037 = document.all.eab037.value;
		retrivePerson(aae002,eab036,eab037,retrivePersonSucc,doFail);
	}
	
	
function retrivePersonSucc(response){
	var aae002 = document.all.aae002.value;
	var personInfoLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
	
	var itemData = new Array(personInfoLst.length);	
	for(var i=0;i<personInfoLst.length;i++){
		itemData[i] = new Ext.data.Record({});
		itemData[i].data.flag = false;
		itemData[i].data.aae002 = aae002;
		itemData[i].data.aac001 = personInfoLst[i].aac001;
		itemData[i].data.ejc004 = personInfoLst[i].ejc004;
		itemData[i].data.ejc001 = personInfoLst[i].ejc001;
		itemData[i].data.eac001 = personInfoLst[i].eac001;
		itemData[i].data.aac003 = personInfoLst[i].aac003;
		itemData[i].data.ajc097 = personInfoLst[i].ajc097;
		itemData[i].data.aae135 = personInfoLst[i].aae135;
		itemData[i].data.ajc151 = personInfoLst[i].ajc151;
		itemData[i].data.ejc018 = personInfoLst[i].ejc018;
		itemData[i].data.ejc019 = personInfoLst[i].ejc019;
	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
}


	function eab036Change(){
		var eab036 = document.all.eab036.value;
		if(eab036 == null || eab036 == ""){
    		return; 
    	}
		filter="aaa105='"+eab036+"'";
		odin.loadDataForSelectStore('eab037','EAB037',null,filter);
		odin.setSelectValue("eab037","");
	}


//保存
function save(){
		
	var gridItemStore=Ext.getCmp("gridItem").store;
	var listData = new Array();
	var j=0;
	for(var i=0; i<gridItemStore.data.length;i++){
		var flag = gridItemStore.data.itemAt(i).get('flag');
		if(flag == true){
			listData[j]={};	
			listData[j].flag=gridItemStore.data.itemAt(i).get('flag');
			listData[j].aae002=gridItemStore.data.itemAt(i).get('aae002');			
			listData[j].aac001=gridItemStore.data.itemAt(i).get('aac001');
			listData[j].ejc004=gridItemStore.data.itemAt(i).get('ejc004');
			listData[j].ejc001=gridItemStore.data.itemAt(i).get('ejc001');
			listData[j].eac001=gridItemStore.data.itemAt(i).get('eac001');
			listData[j].aac003=gridItemStore.data.itemAt(i).get('aac003');
			listData[j].ajc097=gridItemStore.data.itemAt(i).get('ajc097');
			listData[j].eae007=gridItemStore.data.itemAt(i).get('eae007');
			listData[j].eae008=gridItemStore.data.itemAt(i).get('eae008');
			listData[j].ajc151=gridItemStore.data.itemAt(i).get('ajc151');
			listData[j].ejc018=gridItemStore.data.itemAt(i).get('ejc018');
			listData[j].ejc019=gridItemStore.data.itemAt(i).get('ejc019');
			listData[j].aae135=gridItemStore.data.itemAt(i).get('aae135');
			j++;
		}	
	}
	
	if(j==0){
		odin.alert("请先选中人员");
    	return;
	}
	var addData = Array(j);
	for (var i = 0; i < j; i++) {
		addData[i] = new Ext.data.Record(listData[i]);
	}
	var gridJsonStr = Ext.util.JSON.encode(addData);
	gridItemStore.removeAll();
  	gridItemStore.add(addData);
  	
	document.all.gridAac001Data.value=odin.getGridJsonData("gridItem");
 	odin.submit(document.unemploypricesubsidypauseForm,doSuccess,null);
}

//提交数据并保存
function doSuccess()
{
	alert("暂停成功");
	odin.reset();
}
//校验失败
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
function query(){
	retrivePersonInfo();
}
function clear(){}
function compute(){}
	function eab035Change(){
		var eab035 = document.all.eab035.value;
		if(eab035 == null || eab035 == ""){
    		return; 
    	}
		filter="aaa105='"+eab035+"'";
		odin.loadDataForSelectStore('eab036','EAB036',null,filter);
		odin.setSelectValue("eab036","");
	}
	
function find(){
	var aa = true;
	var gridItemStore=Ext.getCmp("gridItem").store;
	for(var i=0; i<gridItemStore.data.length;i++){
		if(document.all.aae135.value!=null  &&　document.all.aae135.value!=""){
			if(document.all.aae135.value==gridItemStore.data.itemAt(i).get('aae135')){
				var row = i+1;
				alert("该人员在第"+row+"行");	
				aa = false
				break;		
			}
		}
		if(document.all.ejc001.value!=null  &&　document.all.ejc001.value!=""){
			if(document.all.ejc001.value==gridItemStore.data.itemAt(i).get('ejc001')){
				var row = i+1;
				alert("该人员在第"+row+"行");	
				aa = false
				break;		
			}
		}
		if(document.all.aac003.value!=null  &&　document.all.aac003.value!=""){
			if(document.all.aac003.value==gridItemStore.data.itemAt(i).get('aac003')){
				var row = i+1;
				alert("该人员在第"+row+"行");	
				aa = false
				break;		
			}
		}	
	}
	if(aa){
			alert("无该人员信息！");
	}
}	
	

