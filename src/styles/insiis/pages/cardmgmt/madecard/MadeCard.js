function findPersonInfo(response){
     var aac001=response.aac001; 
     getNewOrgInfoByaac001(aac001,getOrgInfoByaac001Succ,null);
     getNewCardInfoByaac001(aac001,getCardInfoByaac001Succ,null);
   
}
function getCardInfoByaac001Succ(response){
   var ab02Store=Ext.getCmp("ab02").store;
   var ab02Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
			ab02Data[i]=new Ext.data.Record({});
			ab02Data[i].data.check=true;
			ab02Data[i].data.aac001=response.data[i].aac001;
			ab02Data[i].data.aae135=response.data[i].aae135;
			ab02Data[i].data.aac003=response.data[i].aac003;
			ab02Data[i].data.aac004=response.data[i].aac004;
			ab02Data[i].data.aac006=response.data[i].aac006;
			ab02Data[i].data.aae005=response.data[i].aae005;
			ab02Data[i].data.aae006=response.data[i].aae006;
			ab02Data[i].data.eac051=response.data[i].eac051;
			ab02Data[i].data.eac054=response.data[i].eac054;
			ab02Data[i].data.eac057=response.data[i].eac057;
			ab02Data[i].data.eac056=response.data[i].eac056;
			ab02Data[i].data.eac109=response.data[i].eac109;
			var photo=response.data[i].aac156;
			var newpho=photo+".bmp";
			ab02Data[i].data.aac156=newpho;
		} 
		if(response.data.length>0){
			document.all.eac109.value=response.data[0].eac109;
		} 	
		ab02Store.removeAll();
		ab02Store.add(ab02Data);
}
function getOrgInfoByaac001Succ(response){
   document.all.aae044.value=response.data.aae044;
   document.all.eab001.value=response.data.eab001;
   document.all.aaz001.value=response.data.aaz001;
}

function getOrgInf(){
  var aaz001=document.all.aaz001.value;
  getNewCardInfoByAaz001(aaz001,getCardInfoByAaz001Succ,null);
}
function  getCardInfoByAaz001Succ(response){
     var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=false;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.aac004=response.data[i].aac004;
  			ab02Data[i].data.aac006=response.data[i].aac006;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			ab02Data[i].data.eac054=response.data[i].eac054;
  			ab02Data[i].data.eac057=response.data[i].eac057;
  			ab02Data[i].data.eac056=response.data[i].eac056;
  			ab02Data[i].data.aae005=response.data[i].aae005;
  			ab02Data[i].data.aae006=response.data[i].aae006;
  			ab02Data[i].data.aae044=response.data[i].aae044;
  			ab02Data[i].data.eac109=response.data[i].eac109;
  			var photo=response.data[i].aac156;
			var newpho=photo+".bmp";
  			ab02Data[i].data.aac156=newpho;
  		}  	
		if(response.data.length>0){
			document.all.eac109.value=response.data[0].eac109;
		} 	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function clear(){
   odin.reset();
}
function save(){
 odin.ext.getCmp('ab02').stopEditing();
 odin.getGridJsonData("ab02");   
 odin.submit(document.madeCardForm,saveInfoSuccess,null); 
}
function societycardsave(){
 expSocietyText("ab02");
}
function saveInfoSuccess(response){
  getEac109();
}
function getEac109(){
  var ab02Store=Ext.getCmp("ab02").store;
  var eac109=ab02Store.data.itemAt(0).get("eac109");
  odin.confirm("制作批次号为"+eac109+"的医保卡成功",doOther);
}
function doOther(btn){
  if(btn=="ok"){
  	expText("ab02");
  }
  //odin.loadPageInTab("3ffa1ba7f95a52c2424747a60c342938","/pages/cardmgmt/cardreg/OpenCardRegAction.do?aac001="+aac001+"",true,"");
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



