   /////////////////医保划账成功//////////////////////
   function computeSuccess(response){
   	  odin.alert("医保划账成功",doOther);
   }
   /////////////////结转失败//////////////////////
   function computeFail(response){
   	  odin.showErrorMessage(response);
   }
   
   function doOther(){
   	  odin.reset();
   }
   
   
   function compute(){
   	  odin.submit(document.mederRemit_wanghForm,computeSuccess,computeFail,true,true);
   }
   
   function clear(){
   	  odin.reset();
   }

