/**
 * 类说明：养老死亡待遇参数管理,管理参数信息
 * @author 郭文峰
 */
var records = new Array();
var del = new Array();
var update=new Array();
var m=0;//用于纪录保存删除参数的标记
var n=0;
/**
获取参数列表
*/
function retriveInfo(){
	retriveDeadParam(retriveDeadParamSucc,doFail);
}
/*
获取成功
*/
function retriveDeadParamSucc(response){
	var deadLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<deadLst.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.flag=1;
  		gridItemData[i].data.eaz046=deadLst[i].eaz046;
  		gridItemData[i].data.eac045=deadLst[i].eac045;
  		gridItemData[i].data.aae041=deadLst[i].aae041; 
  		if(deadLst[i].aae042==0){
  			gridItemData[i].data.aae042="";
  		}else{
  			gridItemData[i].data.aae042=deadLst[i].aae042;
  		}
  		gridItemData[i].data.aic249=deadLst[i].aic249;
  		gridItemData[i].data.aic250=deadLst[i].aic250;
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
	update[n]=odin.ext.getCmp('gridItem').store.getAt(row). get('eaz046');
	if(odin.ext.getCmp('gridItem').store.getAt(row). get('flag')==1){
		odin.ext.getCmp('gridItem').store.data.itemAt(row).set('flag',2);	
	}    
	odin.afterEditForEditGrid(e);
}
/*
增加一条空纪录
*/
function addProject() 
{
	odin.addGridRowData('gridItem',{flag:0,eac045:"",aae041:"",aae042:"",aic249:"",aic250:""});
}
/*
减少待遇项目,选中一条删除一条
*/
function reduceProject() 
{
	var grid=Ext.getCmp('gridItem').store;
	var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
	del[m]=records[0].get('eaz046');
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
 	odin.submit(document.BenefitDeadParamForm,doSuccess,null);
}
/*
提交数据并保存,保存成功

*/
function doSuccess()
{
	odin.alert("保存成功");
	odin.reset();
}
function query(){
	retriveInfo();
}
function clear(){}
function compute(){}

