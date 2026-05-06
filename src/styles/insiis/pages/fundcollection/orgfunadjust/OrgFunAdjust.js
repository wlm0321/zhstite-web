function getOrgInfo(){	
	var aaz001=document.all.aaz001.value;
	getAb02Info(aaz001,getAb02InfoSuccess,null);
  }
  function getAb02InfoSuccess(response){
     	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});    
  			ab02Data[i].data.check=false;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aab120=0;
  			ab02Data[i].data.eab024=0;
  			ab02Data[i].data.aae020=0;
  			ab02Data[i].data.aae022=0;
  		}       			
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  		
} 
function save(){
    odin.ext.getCmp('ab02').stopEditing();
    odin.getGridJsonData("ab02");                    
	odin.submit(document.orgFunAdjustForm, saveSuccess, null);
}
function saveSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
   odin.reset();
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

function doAddAll(){
	var grid = Ext.getCmp('ab02');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

function doRemoveAll(){
	var grid = Ext.getCmp('ab02');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
}


