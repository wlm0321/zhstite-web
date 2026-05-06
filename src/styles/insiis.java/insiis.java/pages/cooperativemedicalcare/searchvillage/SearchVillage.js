function query(){
	
}

function clear(){
	odin.reset();
}


function compute(){
	
}

function setEac130(){
	 odin.setSelectValue("eac130",null);
	 clearEac131();
	 var aab301=document.all.aab301.value;
	 odin.loadDataForSelectStore('eac130','EAC130',aab301,null,true);
}
/////////清空村/社区选项///////////
function clearEac131()
{
   	var store = odin.ext.getCmp("eac130_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
}

function save(){

}
function doQuery(){
	var eac130 = document.all.eac130.value;
	//alert("bbbb"+aaz001);
	if(eac130 == null || eac130 == ''){
		alert("请输入要查询的镇");
		return false;
	}else{
		var querySQL="Select a.aaa102,a.aaa103 From aa10 a Where a.aaa100='EAC131' And a.aaa105="+eac130;
	}
	var params = {};
    	params.querySQL = querySQL;
//    	odin.alert(querySQL);
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('grid', params);	
}



