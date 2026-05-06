/////获取单位编码////////////
function check(){
   var eab001=document.all.eab001.value;
         if(eab001!="")
         {
            return false;
         }
         else
         {
             getEab001();
         }
}
function getEab001(){
   	var aae044=document.all.aae044.value;
  		document.all.aae044.value=aae044;
  		if(aae044!=""){
               createEab001(getEab001Success,null);
	  	}
 }
	function getEab001Success(response){
  	    document.all.eab001.value=response.data;
  	} 

function save(){
     odin.submit(document.landtransorginsureregForm,saveSuccess,null);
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
function query(){}
function compute(){}

function filterEaz114(){
	var eab009 = document.all.eab009.value;
	odin.loadDataForSelectStore('eaz114','EAZ114',eab009,null);
}

