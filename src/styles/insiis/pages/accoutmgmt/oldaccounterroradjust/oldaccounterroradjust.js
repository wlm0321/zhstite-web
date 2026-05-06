function getPersonInfo(recode){
	document.all.aac001.value=recode.aac001;
	document.all.aae135.value=recode.aae135;
	document.all.eac001.value=recode.eac001;
	document.all.aac003.value=recode.aac003;
	getIc02();
	
}
function getIc02(){
	var sql=" select aaz117,aaa119,aac001,aaz159,aae001,aic079,aic042,eac040,eac039 from ic02 where aaa119='10' ";
	
	if(document.all.aac001.value){
		sql+=" and aac001 ="+document.all.aac001.value;
	}else{
		alert("请输入人员");
		return;
	}
	sql+=" order by aae001"
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
	grid1=setGridValue("grid1");
}

function save(){
	var gridItemStore=Ext.getCmp("grid1").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					}
			j++;
		 }		 
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveData.value=store;
    	if(store==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(OldAccountErrorAdjustForm,doSuccess,null)
}
function doSuccess(){
	alert("保存成功");
}
function clear(){
}

