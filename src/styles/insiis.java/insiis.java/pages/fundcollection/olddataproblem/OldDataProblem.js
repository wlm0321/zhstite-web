function getPerInfo(response){
   var aac001= response.aac001;
   document.all.aac001.value=aac001;
   document.all.aac003.value=response.aac003;
   document.all.eac001.value=response.eac001;
   var parm=MDParam.param1;
   if(parm=='10'){
    alert(parm);
    getOldAc43DetailInfo(aac001,getOldAc43DetailInfoSuccess,null);
   }else if(parm=='20'){
   getAc43DetailInfo(aac001,getAc43DetailInfoSuccess,null);
   }
}
function getAc43DetailInfoSuccess(response){
   var ac43Store=Ext.getCmp("ac43").store;
   var ac43Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
			ac43Data[i]=new Ext.data.Record({});
			ac43Data[i].data.check=true;
			ac43Data[i].data.aac001=response.data[i].aac001;
			ac43Data[i].data.aae140=response.data[i].aae140;
			ac43Data[i].data.aae003=response.data[i].aae003;
			ac43Data[i].data.aaz223=response.data[i].aaz223;
			ac43Data[i].data.aae180=response.data[i].aae180;
			ac43Data[i].data.aae078=response.data[i].aae078;
			ac43Data[i].data.aae020=response.data[i].aae020;
			ac43Data[i].data.aae022=response.data[i].aae022;
			ac43Data[i].data.aae058=response.data[i].aae058;
		} 
		ac43Store.removeAll();
		ac43Store.add(ac43Data);
		sum();
}
function getOldAc43DetailInfoSuccess(response){
var ac43Store=Ext.getCmp("ac43").store;
   var ac43Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
			ac43Data[i]=new Ext.data.Record({});
			ac43Data[i].data.check=true;
			ac43Data[i].data.aac001=response.data[i].aac001;
			ac43Data[i].data.aae140=response.data[i].aae140;
			ac43Data[i].data.aae003=response.data[i].aae003;
			ac43Data[i].data.aaz223=response.data[i].aaz223;
			ac43Data[i].data.aae180=response.data[i].aae180;
			ac43Data[i].data.aae078=response.data[i].aae078;
			ac43Data[i].data.aae020=response.data[i].aae020;
			ac43Data[i].data.aae022=response.data[i].aae022;
			ac43Data[i].data.aae058=response.data[i].aae058;
		} 
		ac43Store.removeAll();
		ac43Store.add(ac43Data);
		sum();
}
function save(){
 	odin.getGridJsonData("ac43");
	odin.submit(document.oldDataProblemForm,doSuccess,null);
}
function doSuccess(){
 odin.alert("保存成功",doOther);
}
function doOther(){
 odin.reset();
}
function doAddAll(){
	var grid = Ext.getCmp('ac43');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
	sum();
}

function doRemoveAll(){
	var grid = Ext.getCmp('ac43');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
	sum();
}
function sum(){
	var i = 0;
	var sum = 0.00;
	var grid = odin.ext.getCmp('ac43');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += (grid.store.getAt(j).get('aae058'));
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
}



function clear(){
 odin.reset();
}
function query(){}
function compute(){}

