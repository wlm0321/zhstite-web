/**
检索人员信息
*/
function retrivePersonInfo(response){
	var aae002 = document.all.aae002.value;		
	if(aae002 == null || aae002 == ""){
    	odin.alert("查询条件不能为空！");
    	return;
    }	
	retrivePerson(aae002,retrivePersonSucc,doFail);
}

function retrivePersonSucc(response){

	var personInfoLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
	var itemData = new Array(personInfoLst.length);	
	for(var i=0;i<personInfoLst.length;i++){
		
		itemData[i] = new Ext.data.Record({});
		itemData[i].data.flag = true;
		itemData[i].data.aac001 = personInfoLst[i].aac001;
		itemData[i].data.eac001 = personInfoLst[i].eac001;
		itemData[i].data.aac003 = personInfoLst[i].aac003;
		itemData[i].data.aae135 = personInfoLst[i].aae135;
		itemData[i].data.aic161 = personInfoLst[i].aic161;
		itemData[i].data.eae007 = personInfoLst[i].eae007;
		itemData[i].data.aaz159 = personInfoLst[i].aaz159;
		itemData[i].data.aic162 = odin.Ajax.formatDate(personInfoLst[i].aic162);
	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
}
//保存
function save()
{	
	var gridItemStore=Ext.getCmp("gridItem").store;
	var records="";
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('flag')){
			records=records+gridItemStore.data.itemAt(i).get('aac001')+",";	
		}		
	}
	if(!records){
		odin.alert("请选择人员");
		return;
	}
	records=records.substr(0,records.length-1); 
	document.all.gridAac001.value=records; 
 	odin.submit(document.BenefitBatchPauseForm,doSuccess,null);
}

//提交数据并保存
function doSuccess()
{
	odin.alert("暂停成功");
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

