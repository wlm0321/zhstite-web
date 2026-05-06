/**
 * 线上医保转入受理
 * @author 
 */
 

  function get7102(){
  		var aaz308_7102=document.all.aaz308_7102.value;
  		
  		if(aaz308_7102!="null"&&aaz308_7102!=""){
             get7102aaz308(aaz308_7102,succfun7102,null,null,null);
        }
  }
  
  function succfun7102(response){
  	  document.all.aae007.value=response.data.aae005;
  }
 
    
    /////////////////保存线上医保转入受理///////////////////////
    function save(){ 
    	var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ''){
    		alert("请选择人员");
    		return false;
    	}
    	var aac077 = document.all.aac077.value;
    	var aaz308_7102 = document.all.aaz308_7102.value;
    	if(( aac077 == null || aac077 == '') && ( aaz308_7102 == null || aaz308_7102 == '')){
    		alert("请输入对方社保机构名称");
    		return false;
    	}
    	// 执行保存
    	odin.submit(XsYbzyslFrom,saveSIInfoSuess,null);
    }
    // 保存成功后提示是否打印
    function saveSIInfoSuess(response){
    	alert("保存成功!");	
    	document.all.printNum.value = response.data;
    	odin.confirm("是否打印医保转入受理联系函？",doOther,"提示");
    } 
    // 如果是ok执行打印
    function doOther(btn){
    	var aaz308 = document.all.printNum.value;
    	if(btn == "ok"){	
    		odin.billPrint("JX0101002B","","aaz308 " + aaz308,true);    
    	}
        odin.reset();
    }
    
    
	
	////////////////////清屏//////////////////////////////
	function clear(){
		odin.reset();
	}
	
	function query(){
		var aga001 = document.all.aga001.value;
		queryInfoByAGA001(aga001,agaSucc,null);
	}
  
  	function agaSucc(response){
  		document.all.aae007.value = response.data.aae005;
  		document.all.aac077.value = response.data.aab303;	
  		document.all.aac079.value = '000000';
  		document.all.aac001.value = response.data.aac001;
  		document.all.aac003.value = response.data.aac003;
  		document.all.aae135.value = response.data.aac002; 
  		document.all.aaz308_7102.value = response.data.aaz308;
  		document.getElementById("urlaaa").href = response.data.bke554;
    	document.all.b1dz.value = response.data.bke554;
  		var aac001 = response.data.aac001;
 		if(aac001 != "null" && aac001 != ""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
		                   {'personId':aac001},
		                   intelligentSearch_setPersonDetails,
		                   null);
  		}	
  	}
  	
  	
    
      ///////////////////获取历史社保机构信息///////////////////////// 
    function getSIMsg(){
    	var aac079=document.all.aac079.value;//对方社保机构邮编
    	if(aac079!=""){
		    if(IsNumeric(aac079)==false)
			{
			  alert("对方邮编必须输入数字！");
			  document.all.aac079.value="";
			  return false;
			} 
			if(aac079.length<6){
			  alert("对方邮编必须输入6位的数字！");
			  return false;
			}
		var aaa121=document.all.aaa121.value;
		if(aaa121){
			aac079=aac079+","+aaa121;	    
			getSIInfo(aac079,getSIInfoSuess,null); 
			}else{
				alert("请输入转入类型");
			}      
        }
    }
    
     function getSIInfoSuess(response){
    	//加载社保机构信息
    	if(response.data.aac076!=""){
    		document.all.aac076.value=response.data.aac076;
    	}else{
//    		document.all.aac076.value="";
    	}
    	if(response.data.aac077!=""){
    		document.all.aac077.value=response.data.aac077;
    	}else{
//    		document.all.aac077.value="";
    	}
//    	if(response.data.aac079!=""){
//    		document.all.aac079.value=response.data.aac079;
//    	}else{
//    		document.all.aac079.value="";
//    	}
    	if(response.data.aae004!=""){
    		document.all.aae004.value=response.data.aae004;
    	}else{
//    		document.all.aae004.value="";
    	}
    	
    	if(response.data.eac073!=""){
    		document.all.eac073.value=response.data.eac073;
    	}else{
//    		document.all.aae004.value="";
    	}
    	
    	if(response.data.aac080!=""){
    		document.all.aac080.value=response.data.aac080;
    	}else{
//    		document.all.aae004.value="";
    	}
    	
    	if(response.data.aac078!=""){
    		document.all.aac078.value=response.data.aac078;
    	}else{
//    		document.all.aae004.value="";
    	}
    	if(response.data.aae007){
    		document.all.aae007.value=response.data.aae007;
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
	
    
     

