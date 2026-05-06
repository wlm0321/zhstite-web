
function clear(){}
function setinfo(response){

}
function compute(){}



function select1(response){
	document.all.aac001.value=response.aac001;
	setValue();
}

function query(){ 
		var aga001 = document.all.aga001.value;
		queryZyD02ByAga001(aga001,agaSucc,agaFail);
}

function agaSucc(response){
 		document.all.aae009.value = response.data.aae009;
 		document.all.bae005.value = response.data.bae005;	
 		document.all.bae214.value = response.data.bae214;	
 		document.all.eab218.value = response.data.eab218;
 		document.all.aae010.value = response.data.aae010;
 		document.all.bae007.value = response.data.bae007; 
 		document.all.aaz308.value = response.data.aaz308; 
 		var aac001 = response.data.aac001;
		if(aac001 != "null" && aac001 != ""){
		odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);
 		}	
 }
  	
function agaFail(){
 	alert("获取数据异常");
 	odin.reset();
}

// 执行保存
function save(){
    odin.submit(YBzlslForm,saveSuccess,null);
}

function saveSuccess(response){
	alert("修改成功");
	odin.reset();
}



function opsenoToRollbackUrl(nump){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='打印' onclick='print("+nump+")'/>"
}
function print(nump){
	var aa=odin.ext.getCmp('list1').store.data.itemAt(nump-1);
	
	document.all.aaz002.value=aa.get("aaz002");
	document.all.aac001.value=aa.get("aac001");
	document.all.aac077.value=aa.get("aac077");
	document.all.eac001.value=aa.get("eac001");
	document.all.aac003.value=aa.get("aac003");
	odin.submit(ZhuanYForm,saveSuccess,failfun);
	setPrint(aa.get("aac001"),aa.get("aac077"));
}
function setPrint(aac001,aac077){ 
	odin.billPrint("JX0101001A",''," aac001 "+aac001+" aac077 "+aac077,false);
	}
function selePrint(){
	var gridItemStore=Ext.getCmp("list1").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')){
 			nump=gridItemStore.data.itemAt(i).get('nump');
 			print(nump);
 		  }
		}
    odin.reset();
}
function seleAll(){
	var gridItemStore=Ext.getCmp("list1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			  odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',true);
			 }
			}
}




