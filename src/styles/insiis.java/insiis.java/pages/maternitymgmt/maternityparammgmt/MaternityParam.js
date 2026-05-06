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
	retriveMaternityParam(retriveMaternityParamSucc,doFail);
}
/*
获取成功
*/
function retriveMaternityParamSucc(response){
	var MaternityLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<MaternityLst.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.eaz046=MaternityLst[i].eaz046;
  		if(MaternityLst[i].amc026==0){
  			gridItemData[i].data.amc026="";
  		}else{
  			gridItemData[i].data.amc026=MaternityLst[i].amc026;
  		}
  		if(MaternityLst[i].amc028==0){
  			gridItemData[i].data.amc028="";
  		}else{
  			gridItemData[i].data.amc028=MaternityLst[i].amc028;
  		}
  		gridItemData[i].data.aae041=MaternityLst[i].aae041; 
  		if(MaternityLst[i].aae042==0){
  			gridItemData[i].data.aae042="";
  		}else{
  			gridItemData[i].data.aae042=MaternityLst[i].aae042;
  		}
  		gridItemData[i].data.aaa036=MaternityLst[i].aaa036;
  		gridItemData[i].data.eae010=MaternityLst[i].eae010;
  		gridItemData[i].data.eae012=MaternityLst[i].eae012;
  		gridItemData[i].data.eae011=MaternityLst[i].eae011;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
}
/*
增加一条空纪录
*/
function addProject() 
{
	odin.addGridRowData('gridItem',{amc026:"",amc028:"",aae041:"",aae042:"",aaa036:"",eae010:"",eae012:"",eae011:""});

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
 	odin.submit(document.MaternityParamForm,doSuccess,null);
}
/*
提交数据并保存,保存成功

*/
function doSuccess()
{
	alert("保存成功");
	odin.reset();
}

function query(){
	retriveInfo();
}
function clear(){}
function compute(){}

