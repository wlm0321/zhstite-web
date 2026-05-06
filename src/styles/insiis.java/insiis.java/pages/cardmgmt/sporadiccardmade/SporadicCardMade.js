function findPersonInfo(response){
     var aac001=response.aac001; 
     document.all.aac001.value=aac001;
     getPersonCardInfo(aac001,getPersonCardInfoSucc,null);
}
function getPersonCardInfoSucc(response){
   var ab02Store=Ext.getCmp("ab02").store;
   var ab02Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
			ab02Data[i]=new Ext.data.Record({});
			ab02Data[i].data.check=true;
			ab02Data[i].data.aac001=response.data[i].aac001;
			ab02Data[i].data.eac001=response.data[i].eac001;
			ab02Data[i].data.aae135=response.data[i].aae135;
			ab02Data[i].data.aac003=response.data[i].aac003;
			ab02Data[i].data.aac004=response.data[i].aac004;
			ab02Data[i].data.eac051=response.data[i].eac051;
			ab02Data[i].data.eab001=response.data[i].eab001;
			ab02Data[i].data.aae044=response.data[i].aae044;
		} 
		ab02Store.removeAll();
		ab02Store.add(ab02Data);
}

function getOrgInfo(){
  var aaz001=document.all.aaz001.value;
  getOrgPersonCardInfo(aaz001,getOrgPersonCardInfoSucc,null);
}
function  getOrgPersonCardInfoSucc(response){
     var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=true;
			ab02Data[i].data.aac001=response.data[i].aac001;
			ab02Data[i].data.eac001=response.data[i].eac001;
			ab02Data[i].data.aae135=response.data[i].aae135;
			ab02Data[i].data.aac003=response.data[i].aac003;
			ab02Data[i].data.aac004=response.data[i].aac004;
			ab02Data[i].data.eac051=response.data[i].eac051;
			ab02Data[i].data.aae044=response.data[i].aae044;
			ab02Data[i].data.eab001=response.data[i].eab001;
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function clear(){
   odin.reset();
}
/**
 个人零星制卡
*/
function save(){
 odin.ext.getCmp('ab02').stopEditing();
 odin.getGridJsonData("ab02");   
 odin.submit(document.sporadicCardMadeForm,saveInfoSuccess,null); 
}
//单位零星制卡
function orgsave(){
 save();
}


function saveInfoSuccess(response){
 odin.alert("制卡成功",doOther);
}
function doOther(){
  odin.reset();
}

///回写grid///////
function returnGridSucc(response){
 var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.eac109=response.data[i].eac109;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			ab02Data[i].data.eac054=response.data[i].eac054;
  			ab02Data[i].data.aae005=response.data[i].aae005;
  			ab02Data[i].data.aae006=response.data[i].aae006;
  			var photo=response.data[i].aac156;
			var newpho=photo+".bmp";
  			ab02Data[i].data.aac156=newpho;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function query(){
}
function compute(){}



