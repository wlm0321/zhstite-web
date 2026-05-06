//	/////////////获取征缴参数规则类别///////
//	function getRulesType()
//    {
//      getPersonRules(getPersonRulesSuccess,null);
//    }
//   


		//////////////////获取险种规则/////////////////
		function getPersonRulesSuccess(response){
		 var listStore=Ext.getCmp("list").store;
  		var listData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			listData[i]=new Ext.data.Record({});
  			listData[i].data.eaz130=response.data[i].eaz130
  			listData[i].data.aae140=response.data[i].aae140;
  			listData[i].data.eac066=response.data[i].eac066;
  			listData[i].data.ezd001=response.data[i].ezd001;
  			listData[i].data.aae100=response.data[i].aae100;
  		}       			
  		listStore.removeAll();
  		listStore.add(listData); 
		}

//////////////////双击编辑////////////////////////////////
 function doubleclick(grid,rowIndex){
 	odin.setSelectValue("aae140",grid.store.data.itemAt(rowIndex).get("aae140"));
	odin.setSelectValue("eac066",grid.store.data.itemAt(rowIndex).get("eac066"));
	odin.setSelectValue("ezd001",grid.store.data.itemAt(rowIndex).get("ezd001"));
	odin.setSelectValue("aae100",grid.store.data.itemAt(rowIndex).get("aae100"));
	document.all.eaz130.value=grid.store.data.itemAt(rowIndex).get('eaz130');
 }

////////////////////////保存///////////////////////////

function save(){
     odin.submit(document.personrules_wangForm,saveSuccess,null);
}

function saveSuccess(){
	alert("保存成功！");
   odin.reset();
    getPersonRules(getPersonRulesSuccess,null);
}

function clear(){
  odin.reset();
}

function eac066search(){
	var aae140 = document.all.aae140.value;
	var eac066 = document.all.eac066.value;
	getPersoninsureRules(eac066,aae140,getPersonRulesSuccess,null);
}

function aae140search(){
	var aae140 = document.all.aae140.value;
	var eac066 = document.all.eac066.value;
	if(eac066==null||eac066==""){
		alert("请先选择参保身份！");
		return false;
	}
	getPersoninsureRules(eac066,aae140,getPersonRulesSuccess,null);
}

function search(){
	eac066search();
}

function query(){}

function compute(){}




