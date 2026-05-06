 function clear(){
 	odin.reset();
 }
 
 function query(){}
 
 function compute(){}
 
 function save(){
 	odin.submit(document.yearinsdatacreateForm, saveSucc, null);
 }
 
 function saveSucc(response){
 	odin.setSelectValue('eab009', response.data.eab009);
 	document.all.dae.value = response.data.daenum;
 	document.all.xiaoe.value = response.data.xiaoenum;
 }

