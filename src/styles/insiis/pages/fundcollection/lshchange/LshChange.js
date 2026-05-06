function save(){
    odin.ext.getCmp('db04').stopEditing();
    odin.getGridJsonData("db04");                    
	odin.submit(document.lshChangeForm, saveSuccess, null);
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
function query(){
   var eab001 = document.all.eab001.value;
   var aae140 = document.all.aae140.value;
   var aae002 = document.all.aae002.value;
   getDb04Info(eab001,aae140,aae002,getDb04InfoSuccess,null);
}
function getDb04InfoSuccess(response){
     	var db04Store=Ext.getCmp("db04").store;
  		var db04Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			db04Data[i]=new Ext.data.Record({});    
  			db04Data[i].data.check=true;
  			db04Data[i].data.id=response.data[i].id;
 	        db04Data[i].data.ywlsh=response.data[i].ywlsh;
		    db04Data[i].data.dsqybm=response.data[i].dsqybm;
			db04Data[i].data.aae140=response.data[i].aae140;
		    db04Data[i].data.aae002=response.data[i].aae002;
	        db04Data[i].data.yzje=response.data[i].yzje;
	        db04Data[i].data.lx=response.data[i].lx;
	        db04Data[i].data.flag=response.data[i].flag; 			
  		}       			
  		db04Store.removeAll();
  		db04Store.add(db04Data);  		
} 
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}


function compute(){}




