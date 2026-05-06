function initPage(){
  var date = new Date();
  var time=date.format('Y-m-d');
  document.all.start.value =time;
  document.all.end.value   =time;
}

function getFinanceBillInfo(){	
	var start =document.all.start.value;
	var end   =document.all.end.value;
	var eaz109= document.all.eaz109.value;
	if(start==""||end==""){
	odin.alert("请输入查询条件(开始或结束时间不能为空)");
	}else{
	getFinanceInfo(start,end,eaz109,getFinanceInfoSuccess,null);
	}
  }

  function getFinanceInfoSuccess(response){
     	var billStore=Ext.getCmp("billgrid").store;
  		var billData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			billData[i]=new Ext.data.Record({});    
  			billData[i].data.check=false;
  			billData[i].data.ead001=response.data[i].ead001;
  			billData[i].data.eaz108=response.data[i].eaz108;
  			billData[i].data.eaz101=response.data[i].eaz101;
  			billData[i].data.eaz105=response.data[i].eaz105;
			billData[i].data.eaz106=response.data[i].eaz106;
  			billData[i].data.aae011=response.data[i].aae011;
            billData[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
			billData[i].data.eaz109=response.data[i].eaz109;
            billData[i].data.aae079=odin.Ajax.formatDateTime(response.data[i].aae079);
		    billData[i].data.eaz110=response.data[i].eaz110;			
  		}       			
  		billStore.removeAll();
  		billStore.add(billData);  		
} 
function save(){
    odin.ext.getCmp('billgrid').stopEditing();
    var grid = Ext.getCmp('billgrid');
	if(grid.store.getCount()<=0){
		odin.alert("请点击查询按钮查询");
	}else{
    odin.getGridJsonData("billgrid");             
	odin.submit(document.finanQueryForm, saveSuccess, null);
   }
}
function saveSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
   odin.reset();
}

function doAddAll(){
	var grid = Ext.getCmp('billgrid');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

function doRemoveAll(){
	var grid = Ext.getCmp('billgrid');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
}

function clear(){
  odin.reset();
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}
function query(){}
function compute(){}



