/**
 * 养老年度账户结转JS
 * @author 周兆巍
*/
   ////////////////养老年度账户结转//////////////////////////
   var dto ={};
   function compute(){
   	  dto.aae002=document.all.aae002.value;
   	  odin.submit(document.yearEndAccountForm_acc,computeSuccess,computeFail,true,true);
   }
   ////////////////清屏///////////////////////
   function clear(){
   	  odin.reset();
   }
   
   /////////////////结转成功//////////////////////
   function computeSuccess(response){
   	  odin.alert("养老年度账户结转成功",doOther);
   }
   /////////////////结转失败//////////////////////
   function computeFail(response){
   	  odin.showErrorMessage(response);
   }
   
   function doOther(){
   	  odin.reset();
   }
   
   function changeCheckBox1(){
	  var old10=document.all.old10.checked;
      if(old10==true){
    	document.all.old10_v.value='10';
      }	  
   }    
   function changeCheckBox2(){
	  var old11=document.all.old11.checked;
      if(old11==true){
    	document.all.old11_v.value='11';
      }	  
   }
   function changeCheckBox3(){
	  var old12=document.all.old12.checked;
      if(old12==true){
    	document.all.old12_v.value='12';
      }	  
   }
   function changeCheckBox4(){
	  var old13=document.all.old13.checked;
      if(old13==true){
    	document.all.old13_v.value='13';
      }	  
   }
   function changeCheckBox5(){
	  var old14=document.all.old14.checked;
      if(old14==true){
    	document.all.old14_v.value='14';
      }	  
   }
   function changeCheckBox6(){
	  var old15=document.all.old15.checked;
      if(old15==true){
    	document.all.old15_v.value='15';
      }	  
   }   
   
   
   function changeCheckBox7(){
	  var old10=document.all.old10_r.checked;
      if(old10==true){
    	document.all.old10_rv.value='10';
      }	  
   }    
   function changeCheckBox8(){
	  var old11=document.all.old11_r.checked;
      if(old11==true){
    	document.all.old11_rv.value='11';
      }	  
   }
   function changeCheckBox9(){
	  var old12=document.all.old12_r.checked;
      if(old12==true){
    	document.all.old12_rv.value='12';
      }	  
   }
   function changeCheckBox10(){
	  var old13=document.all.old13_r.checked;
      if(old13==true){
    	document.all.old13_rv.value='13';
      }	  
   }
   function changeCheckBox11(){
	  var old14=document.all.old14_r.checked;
      if(old14==true){
    	document.all.old14_rv.value='14';
      }	  
   }
   function changeCheckBox12(){
	  var old15=document.all.old15_r.checked;
      if(old15==true){
    	document.all.old15_rv.value='15';
      }	  
   }          

