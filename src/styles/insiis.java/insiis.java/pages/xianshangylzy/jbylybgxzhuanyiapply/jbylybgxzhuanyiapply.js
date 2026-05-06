/**
 * 转移接续线上申请
 * @author 
 */
 

  var aac001;
  function checkPersonTransoutState(response){
        aac001=response.aac001;
        //alert(aac001);
  		document.all.aac001.value=aac001;
  		var aac003=response.aac003;
        var aae135=response.aae135;
   		document.all.aac003.value=aac003;
  		document.all.aae135.value=aae135;
  }
  
  
  

    
    /////////////////转移接续线上申请///////////////////////
    function save(){ 
    	var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ''){
    		alert("请选择人员");
    		return false;
    	}
    	
    	// 执行保存
    	odin.submit(JbylybgxZhuanyiApplyForm,doSaveSuccess,doSavefailure);
    }
	function doSaveSuccess(response){
		var saveflag=response.data;
		var aga001 = document.all.aga001.value;
		if(saveflag==0){
			alert("转移接续线上申请成功！");	
			odin.reset();
		}else{
			alert("转移接续线上申请失败！"+aga001+"");	
			odin.reset();
		}
			
		
	}
    function doSavefailure(response){
    	odin.showErrorMessage(response);	
    	odin.reset();
    		//var aga001 = document.all.aga001.value;
    		//alert("转移接续线上申请失败！"+aga001+"");	
			//odin.reset();
	}
    
	
	////////////////////清屏//////////////////////////////
	function clear(){
		odin.reset();
	}
	
	function query(){
		var aac001 = document.all.aac001.value;
		var aga001 = document.all.aga001.value;
		if(aac001 == null || aac001 == ''){
    		alert("请选择人员！");
    		return false;
    	}
    	if(aga001 != null && aga001 != ''){
    		alert("该人员已有流水号！");
    		return false;
    	}
		getAGA001(aac001,agaSucc,null,null,null);
	}
  
  	function agaSucc(response){
  		document.all.aga001.value = response.data.aga001;
  		document.all.aaz308.value = response.data.aaz308;
  		
  	}
  	
    function getAab031()
   {
   	odin.setSelectValue("aab031",null);
   	clearAab031();
   	var aab031_1=document.all.aa031.value;
   	aab031_1=aab031_1.slice(0,4)+"%";
   	if(aab031_1=='3300%'){ 		
   		aab031_1=aab031_1.slice(0,2)+"99%";
   	}
   	var str="aaa102 like ('"+aab031_1+"')";
   	odin.loadDataForSelectStore('aab031','AAA027',null,str,true);
   	
   }
    
   /////////清空行业代码小///////////
   function clearAab031()
   {
   	var store = odin.ext.getCmp("aab031_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   } 
   
   
    function getAaa027()
   {
   	odin.setSelectValue("aaa027",null);
   	clearAaa027();
   	var aab027_1=document.all.aa027.value;
   	aab027_1=aab027_1.slice(0,4)+"%";
   	if(aab027_1=='3300%'){
		
   		aab027_1=aab027_1.slice(0,2)+"99%";
   	}
   	
   	var str="aaa102 like ('"+aab027_1+"')";
   	odin.loadDataForSelectStore('aaa027','AAA027',null,str,true);
   	
   }
    
   /////////清空行业代码小///////////
   function clearAaa027()
   {
   	var store = odin.ext.getCmp("aaa027_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   } 
   
   
   
   
    
    /////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
	
    
     

