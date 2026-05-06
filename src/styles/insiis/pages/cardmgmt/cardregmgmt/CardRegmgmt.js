
function save(){
   var aaa121=document.all.aaa121.value;
  
   var eaz042=document.all.eaz042.value;
   
   var eaz042_11 = document.all.eaz042_11.value;
 
   if((aaa121=='A20092')&&(parseInt(eaz042)>parseInt(eaz042_11))){//卡销毁登记
      alert("销毁卡数量不能大于废卡余量！");
      return false;
   }
   odin.submit(document.CardRegMgmtForm,saveInfoSuccess,null);
}
function saveInfoSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
   //odin.loadPageInTab("7378b3b414c2a9c13316b9e7a924f11f","/pages/cardmgmt/madecard/OpenMadeCardAction.do?aac001="+aac001+"",true,"");
   odin.reset();
}


    
	function init(){
		initQuery(succfun,failfun,true,true)
		
	}
	
	function failfun(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    
    
    function succfun(response){
       
        document.all.eaz042_1.value=response.data.eaz042_1;
        document.all.eaz042_2.value=response.data.eaz042_2;
        document.all.eaz042_3.value=response.data.eaz042_3;
        document.all.eaz042_10.value=response.data.eaz042_10;
  		document.all.eaz042_4.value=response.data.eaz042_4;
        document.all.eaz042_5.value=response.data.eaz042_5;
        document.all.eaz042_6.value=response.data.eaz042_6;
        document.all.eaz042_11.value=response.data.eaz042_11;
        
        document.all.eaz042_7.value=response.data.eaz042_7;
        document.all.eaz042_8.value=response.data.eaz042_8;
        document.all.eaz042_9.value=response.data.eaz042_9;
        document.all.eaz042_12.value=response.data.eaz042_12;
    }
function query(){}
function compute(){}
function clear() {}

