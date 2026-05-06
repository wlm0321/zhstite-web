function getOrgFundInfo(){	
	var aaz001=document.all.aaz001.value;
	var aae140=document.all.aae140.value;
	var start =document.all.start.value;
	var end   =document.all.end.value;
	var flag   =document.all.flag.value;
	if(aaz001!=""){
	getOrgAd10Info(aaz001,aae140,start,end,flag,getAd10InfoSuccess,null);
	}
  }
  function getAd10InfoSuccess(response){
     	var ad10Store=Ext.getCmp("ad10").store;
  		var ad10Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ad10Data[i]=new Ext.data.Record({});    
  			ad10Data[i].data.check=true;
  			ad10Data[i].data.ead001=response.data[i].ead001;
  			ad10Data[i].data.aae002=response.data[i].aae002;
  			ad10Data[i].data.eab001=document.all.eab001.value;
  			ad10Data[i].data.aae044=document.all.aae044.value;
  			ad10Data[i].data.aae140=response.data[i].aae140;
  			ad10Data[i].data.aaa121=response.data[i].aaa121;
  			ad10Data[i].data.aab033=response.data[i].aab033;
  			ad10Data[i].data.aae020=response.data[i].aae020;
  			ad10Data[i].data.aae022=response.data[i].aae022;
  			ad10Data[i].data.ead136=response.data[i].ead136;
  			
  		}       			
  		ad10Store.removeAll();
  		ad10Store.add(ad10Data);  		
} 
function save(){
    odin.ext.getCmp('ad10').stopEditing();
    var grid = Ext.getCmp('ad10');
	if(grid.store.getCount()<=0){
		odin.alert("请点击查询按钮查询单位要核销的信息");
	}else{
    odin.getGridJsonData("ad10");                    
	odin.submit(document.orgFundCancleForm, saveSuccess, null);
   }
}
function saveSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
   odin.reset();
}

function doAddAll(){
	var grid = Ext.getCmp('ad10');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

function doRemoveAll(){
	var grid = Ext.getCmp('ad10');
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



