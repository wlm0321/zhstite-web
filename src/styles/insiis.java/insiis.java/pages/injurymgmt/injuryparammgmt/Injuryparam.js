/**
 * 类说明：工伤参数管理,管理参数信息
 * @author 郭文峰
 */
var records = new Array();
var del = new Array();
var m=0;//用于纪录保存删除参数的标记
/**
获取参数列表
*/
function retriveInfo(){
	retriveInjuryParam(retriveInjuryParamSucc,doFail);
}
/*
获取成功
*/
function retriveInjuryParamSucc(response){
	var InjuryLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<InjuryLst.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.eaz046=InjuryLst[i].eaz046;
  		gridItemData[i].data.ala041=InjuryLst[i].ala041;
  		gridItemData[i].data.ala040=InjuryLst[i].ala040;
  		gridItemData[i].data.alc060=InjuryLst[i].alc060;
  		gridItemData[i].data.aae041=InjuryLst[i].aae041; 
  		if(InjuryLst[i].aae042==0){
  			gridItemData[i].data.aae042="";
  		}else{
  			gridItemData[i].data.aae042=InjuryLst[i].aae042;
  		}
  		gridItemData[i].data.aaa036=InjuryLst[i].aaa036;
  		gridItemData[i].data.eae010=InjuryLst[i].eae010;
  		gridItemData[i].data.eae011=InjuryLst[i].eae011;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
}
/*
增加一条空纪录
*/
function addProject() 
{
	odin.addGridRowData('gridItem',{ala041:"",ala040:"",alc060:"",aae041:"",aae042:"",aaa036:"",eae010:"",eae011:""});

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
 	odin.submit(document.InjuryparamForm,doSuccess,null);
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

