/**
 * 类说明：待遇项目参数管理,管理参数信息
 * @author 郭文峰
 */
 var aae140;
var records = new Array();
var update=new Array();
var del = new Array();
var m=0;//用于纪录保存删除参数的标记
var n=0;
/**
获取参数列表
*/
function retriveInfo(){
	retriveBenefitItemParam(retriveBenefitItemParamSucc,doFail);
}
/*
获取成功
*/
function retriveBenefitItemParamSucc(response){
	var benefitItemLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<benefitItemLst.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.flag=1;
  		gridItemData[i].data.aaa036=benefitItemLst[i].aaa036;
  		gridItemData[i].data.aaa037=benefitItemLst[i].aaa037;
  		gridItemData[i].data.aae140=benefitItemLst[i].aae140;
  		aae140=benefitItemLst[i].aae140;
  		gridItemData[i].data.eae003=benefitItemLst[i].eae003;
  		gridItemData[i].data.eae004=benefitItemLst[i].eae004;
  		gridItemData[i].data.eae005=benefitItemLst[i].eae005;
  		gridItemData[i].data.aaa157=benefitItemLst[i].aaa157;
  		gridItemData[i].data.eae036=benefitItemLst[i].eae036;
  		gridItemData[i].data.aaa036.edited="false"; 
  		gridItemData[i].data.eae050=benefitItemLst[i].eae050;
  		gridItemData[i].data.eae050.edited="false"; 
  		gridItemData[i].data.eae060=benefitItemLst[i].eae060;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
  	
}
/*
修改参数信息
*/
function afteredit(e){
    var row = e.row;
    var column = e.column;
    var field = e.field;
	update[n]=odin.ext.getCmp('gridItem').store.getAt(row). get('aaa036');
	if(odin.ext.getCmp('gridItem').store.getAt(row). get('flag')==1){
		odin.ext.getCmp('gridItem').store.data.itemAt(row).set('flag',2);	
	}    
	odin.afterEditForEditGrid(e);
}
/*
控制已有主键列不能编辑
*/
function beforeedit(e){ 
        var grid = e.grid;
        //var record = e.record;
        var field = e.field;
        //var originalValue = e.originalValue;
        //var value = e.value;
        var row = e.row;
        var column = e.column;
        var rowData = grid.store.getAt(row);
        var value=odin.ext.getCmp('gridItem').store.getAt(row). get('flag');
        if(value==1 && column==1){
        	 e.cancel=true;
        }
        var aae140 = rowData.get('aae140');
        if(field == 'aaa157'){
           odin.loadDataForSelectStore('aae140_filter','AAA157',aae140,null);
        }			
	}

/*
增加一条空纪录
*/
function addProject() 
{
	odin.addGridRowData('gridItem',{flag:0,aaa036:"",aaa037:"",aae140:"",eae003:"",eae004:"",eae005:"",eae036:"",aaa157:"",eae050:"",eae060:""});

}
/*
减少待遇项目,选中一条删除一条
*/
function reduceProject() 
{
	var grid=Ext.getCmp('gridItem').store;
	var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
	del[m]=records[0].get('aaa036');
	m=m+1;
	document.all.delData.value=odin.encode(del);
	var count = records.length;
	for(var i=0;i<count;i++){
		grid.remove(records[i]);
	}
}
/*
校验失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
/*
保存

*/
function save()
{
	var data=odin.getGridJsonData("gridItem");
 	odin.submit(document.BenefitItemParamForm,doSuccess,null);
}
/*
提交数据并保存,保存成功

*/
function doSuccess()
{
	odin.alert("保存成功",other);
}

function other(){
	odin.reset();
}

function query(){
	retriveInfo();
}
function clear(){}
function compute(){}

