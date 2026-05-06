/**
 * 类说明：生育参数管理,管理参数信息
 * @author 郭文峰
 */
var records = new Array();
var del = new Array();
var m=0;//用于纪录保存删除参数的标记
/**
获取参数列表
*/
function retriveInfo(){
	retriveDependantParam(retriveDependantParamSucc,doFail);
}
/*
获取成功
*/
function retriveDependantParamSucc(response){
	var MaternityLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<MaternityLst.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.eac049=MaternityLst[i].eac049;
  		gridItemData[i].data.aae019=MaternityLst[i].aae019;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
}
/*
增加一条空纪录
*/
function addProject() 
{
	odin.addGridRowData('gridItem',{eac049:"",aae019:""});

}
/*
减少待遇项目,选中一条删除一条
*/
function reduceProject() 
{
	var grid=Ext.getCmp('gridItem').store;
	var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
	del[m]=records[0].get('eac049');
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
 	odin.submit(document.DependantParamForm,doSuccess,null);
}
/*
提交数据并保存,保存成功

*/
function doSuccess()
{
	odin.alert("保存成功",dOther);
}
function doOther(){
		odin.reset();
	}

function query(){
	retriveInfo();
}
function clear(){}
function compute(){}

