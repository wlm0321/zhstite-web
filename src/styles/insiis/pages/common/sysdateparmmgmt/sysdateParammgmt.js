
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
	var nd=document.all.nd.value;
	if(nd ==null || nd ==""){
		alert("请输入年度");
		return;
	}
	if(nd.length !=4){
		alert("输入的年度有误");
		return;
	}
	retriveSysdateParam(nd,retriveBenefitItemParamSucc,doFail);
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
  		gridItemData[i].data.aae002=benefitItemLst[i].aae002;
  		gridItemData[i].data.eaz062=odin.Ajax.formatDate(benefitItemLst[i].eaz062);
  		gridItemData[i].data.eaz063=odin.Ajax.formatDate(benefitItemLst[i].eaz063);
  		gridItemData[i].data.eaz064=odin.Ajax.formatDate(benefitItemLst[i].eaz064);
  		gridItemData[i].data.eaz065=odin.Ajax.formatDate(benefitItemLst[i].eaz065);
  		gridItemData[i].data.eaz066=odin.Ajax.formatDate(benefitItemLst[i].eaz066);
  		gridItemData[i].data.eaz067=odin.Ajax.formatDate(benefitItemLst[i].eaz067);
  		gridItemData[i].data.aae002.edited="false"; 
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
	update[n]=odin.ext.getCmp('gridItem').store.getAt(row). get('aae002');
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
	}

/*
增加一条空纪录
*/
function addProject() 
{
	var date=SysParam.sysdate.format('Y-m-d');
	odin.addGridRowData('gridItem',{flag:0,aae002:"",eaz062:date,eaz063:date,eaz064:date,eaz065:date,eaz066:date,eaz067:date});

}
/*
减少待遇项目,选中一条删除一条
*/
function reduceProject() 
{
	var grid=Ext.getCmp('gridItem').store;
	var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
	del[m]=records[0].get('aae002');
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
 	odin.submit(document.SysdateParamForm,doSuccess,null);
}
/*
提交数据并保存,保存成功

*/
function doSuccess()
{
	alert("保存成功");
	odin.reset();
}

function nextSysdate(){
	var year=new String(SysParam.pjym+100).substr(0,4);
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=1;i<13;i++){	
  		if(i==1 || i==3 || i==5 || i==7 || i==8){
  			gridItemData[i-1]=new Ext.data.Record({});
  			gridItemData[i-1].data.flag=0;
  			gridItemData[i-1].data.aae002=year+"0"+new String(i);
  			gridItemData[i-1].data.eaz062=year+"-0"+i+"-01";
  			gridItemData[i-1].data.eaz063=year+"-0"+i+"-31";
  			gridItemData[i-1].data.eaz064=year+"-0"+i+"-31";
  			gridItemData[i-1].data.eaz065=year+"-0"+i+"-01";
  			gridItemData[i-1].data.eaz066=year+"-0"+i+"-31";
  			gridItemData[i-1].data.eaz067=year+"-0"+i+"-31";
  			gridItemData[i-1].data.aae002.edited="false"; 
  		}else if(i==10 || i==12){
  			gridItemData[i-1]=new Ext.data.Record({});
  			gridItemData[i-1].data.flag=0;
  			gridItemData[i-1].data.aae002=year+new String(i);
  			gridItemData[i-1].data.eaz062=year+"-"+i+"-01";
  			gridItemData[i-1].data.eaz063=year+"-"+i+"-31";
  			gridItemData[i-1].data.eaz064=year+"-"+i+"-31";
  			gridItemData[i-1].data.eaz065=year+"-"+i+"-01";
  			gridItemData[i-1].data.eaz066=year+"-"+i+"-31";
  			gridItemData[i-1].data.eaz067=year+"-"+i+"-31";
  			gridItemData[i-1].data.aae002.edited="false";  			
  		}else {
  			if(i==2){
  				gridItemData[i-1]=new Ext.data.Record({});
  				gridItemData[i-1].data.flag=0;
  				gridItemData[i-1].data.aae002=year+"0"+new String(i);
  				gridItemData[i-1].data.eaz062=year+"-0"+i+"-01";
  				gridItemData[i-1].data.eaz063=year+"-0"+i+"-28";
  				gridItemData[i-1].data.eaz064=year+"-0"+i+"-28";
  				gridItemData[i-1].data.eaz065=year+"-0"+i+"-01";
  				gridItemData[i-1].data.eaz066=year+"-0"+i+"-28";
  				gridItemData[i-1].data.eaz067=year+"-0"+i+"-28";
  				gridItemData[i-1].data.aae002.edited="false"; 
  			}else if(i==11){
  				gridItemData[i-1]=new Ext.data.Record({});
  				gridItemData[i-1].data.flag=0;
  				gridItemData[i-1].data.aae002=year+new String(i);
  				gridItemData[i-1].data.eaz062=year+"-"+i+"-01";
  				gridItemData[i-1].data.eaz063=year+"-"+i+"-30";
  				gridItemData[i-1].data.eaz064=year+"-"+i+"-30";
  				gridItemData[i-1].data.eaz065=year+"-"+i+"-01";
  				gridItemData[i-1].data.eaz066=year+"-"+i+"-30";
  				gridItemData[i-1].data.eaz067=year+"-"+i+"-30";
  				gridItemData[i-1].data.aae002.edited="false";   				
  			}else{
  				gridItemData[i-1]=new Ext.data.Record({});
  				gridItemData[i-1].data.flag=0;
  				gridItemData[i-1].data.aae002=year+"0"+new String(i);
  				gridItemData[i-1].data.eaz062=year+"-0"+i+"-01";
  				gridItemData[i-1].data.eaz063=year+"-0"+i+"-30";
  				gridItemData[i-1].data.eaz064=year+"-0"+i+"-30";
  				gridItemData[i-1].data.eaz065=year+"-0"+i+"-01";
  				gridItemData[i-1].data.eaz066=year+"-0"+i+"-30";
  				gridItemData[i-1].data.eaz067=year+"-0"+i+"-30";
  				gridItemData[i-1].data.aae002.edited="false"; 
  			}
  				
  		}
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
	
}
function query(){
	retriveInfo();
}
function clear(){}
function compute(){}

