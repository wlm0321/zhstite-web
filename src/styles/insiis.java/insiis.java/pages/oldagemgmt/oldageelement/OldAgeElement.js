/**
 * 类说明：养老指数管理,管理指数信息
 * @author 郭文峰
 */

/**
获取参数列表
*/
var row;

function retriveInfo(response){
	document.all.aac001.value=response.aac001;
	var aac001=document.all.aac001.value;
	loadAzz001Info(aac001,loadAzz001Succ,doFail);
}

function loadAzz001Succ(response){
	var aac001=document.all.aac001.value;
	document.all.aaz001.value=response.data.aaz001;
	document.all.aae042.value=response.data.aae042;
	retriveElementsInfo(aac001,retriveElementsInfoSucc,doFail);
}

function retriveElementsInfoSucc(response){
	var deadLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<deadLst.length;i++){	//显示项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.hz="明细";
  		gridItemData[i].data.aac001=deadLst[i].aac001;
  		gridItemData[i].data.aaz001=deadLst[i].aaz001;
  		gridItemData[i].data.aae001=deadLst[i].aae001;
  		gridItemData[i].data.aic020=deadLst[i].aic020;
  		gridItemData[i].data.eac003=deadLst[i].eac003; 
  		gridItemData[i].data.eae026=deadLst[i].eae026;
  		gridItemData[i].data.eic003=deadLst[i].eic003;
  		gridItemData[i].data.eic002=deadLst[i].eic002;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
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
	var benefitListStore=Ext.getCmp("gridItem").store;
	if(benefitListStore.data.length==0){
		odin.alert("无需要保存的指数！");
		return;
	}
	var data=odin.getGridJsonData("gridItem");
 	odin.submit(document.OldAgeElementForm,doSuccess,null);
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

function newInfo(){
	var aac001=document.all.aac001.value;
	var aae042=document.all.aae042.value;
	newElementInfo(aac001,aae042,retriveElementsInfoSucc,doFail);
}

function accountInfo(){
	var aac001=document.all.aac001.value;
	var aae042=document.all.aae042.value;
	newAccountInfo(aac001,aae042,newAccountInfoSucc,doFail);
}

function newAccountInfoSucc(response){
	odin.alert("帐户结息成功");
}

/*
增加一条空纪录
*/
function addProject() 
{
	var aac001=document.all.aac001.value;
	odin.addGridRowData('gridItem',{aac001:aac001,aaz001:document.all.aaz001.value,aae001:"",aic020:"",eac003:"",eae026:"",eie003:"0",hz:"明细",eic002:""});

}
/*
减少待遇项目,选中一条删除一条
*/
function reduceProject() 
{
	var grid=Ext.getCmp('gridItem').store;
	var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
	var count = records.length;
	for(var i=0;i<count;i++){
		grid.remove(records[i]);
	}
}

function afteredit(e){
    row = e.row;
    var column = e.column;
    var field = e.field;
    var aic020=odin.ext.getCmp('gridItem').store.getAt(row). get('aic020');
	var eae026=odin.ext.getCmp('gridItem').store.getAt(row). get('eae026');
	var aae001=odin.ext.getCmp('gridItem').store.getAt(row). get('aae001');
    if(aic020 !=null && aic020 !="" && eae026 !=null && eae026 !="" && column==2){
		retriveEae026Value(aae001,retriveEae026ValueSucc,doFail);
		if(eae026==0){
			odin.alert("上年省平均工资为0");
			return;
		}
		retriveEic002Value(aic020,eae026,retriveEic002ValueSucc,doFail);
	}	
	else if(column==2){	
		if(new String(aae001).length!=4){
			odin.alert("输入的年度不合法");
			return;
		}
		retriveEae026Value(aae001,retriveEae026ValueSucc,doFail);
	}else if(column==3 ||column==5){
		if(eae026==0){
			odin.alert("上年省平均工资为0"); 
			return;
		}
		retriveEic002Value(aic020,eae026,retriveEic002ValueSucc,doFail);
	}  
}
function retriveEae026ValueSucc(response){
	var eae026=response.data;
	odin.ext.getCmp('gridItem').store.data.itemAt(row).set('eae026',eae026);
	odin.ext.getCmp('gridItem').store.focus;
}
function retriveEic002ValueSucc(response){
	var eic002=response.data;
	odin.ext.getCmp('gridItem').store.data.itemAt(row).set('eic002',eic002);
	odin.ext.getCmp('gridItem').store.data.itemAt(row).set('eic003',eic002);
	odin.ext.getCmp('gridItem').store.focus;
}
function defaultSumRender(v, params, data){
		return odin.round(v,5);
	}
function query(){}
function clear(){}
function compute(){}

