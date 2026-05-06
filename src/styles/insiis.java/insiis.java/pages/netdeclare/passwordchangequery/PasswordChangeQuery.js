function clear(){
	odin.reset();
}
function findPersonInfo(response){
	document.all.aae135.value=response.aae135;
	
}
function query(){
	var aae135 = document.all.aae135.value;
	var eab001 = document.all.eab001.value;
	var time   = document.all.changedate.value;
	getPswChangeInfo(aae135,eab001,time,getPswChangeInfoSuccess,null);
	
}
function getPswChangeInfoSuccess(response){
	var ab02Store=Ext.getCmp("grid").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eab001=response.data[i].eab001;
  			ab02Data[i].data.aae135=response.data[i].numberid;
  			ab02Data[i].data.aae044=response.data[i].aae044;
  			ab02Data[i].data.o_psw=response.data[i].o_psw;
  			ab02Data[i].data.n_psw=response.data[i].n_psw;
  			ab02Data[i].data.type=response.data[i].type;
  			ab02Data[i].data.changedate=odin.Ajax.formatDate(response.data[i].changedate);
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function compute(){	
}
function save(){
}
		

