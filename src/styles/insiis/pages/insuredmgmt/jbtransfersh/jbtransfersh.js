

    function checkPersonState(response){
        var aac001=response.aac001;
        var aac003=response.aac003;
        var eac001=response.eac001;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=eac001;  
  		document.all.aae135.value=response.aae135;
  		var aac004=response.aac004;
  		var aac006=response.aac006;
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		getAaz159(aac001,"12",getAaz159Succ,null);
    } 
    function getAaz159Succ(respense){
    	document.all.aaz159.value=respense.data;
    }
	function save(){
    	odin.submit(JBtransfershForm,saveSucc,null)
	}
  
    var aaz002
    function saveSucc(response){
    var aac001=document.all.aac001.value;
    if(aac001==null||aac001==""){
    	alert("请选择人员");
    	return;
    }
    	alert("保存成功");
    	var aa=response.data;
    	
    	aaz002=aa;
    	odin.confirm('是否打印接收函',showResult,'tip');    
	}
    	
	showResult=function (btn){
		if(btn=="ok"){
			odin.billPrint("JX01019097",''," aaz002 "+aaz002,'true');
			odin.billPrint("JX01019098",""," aaz002 "+aaz002,true);
		}
		odin.reset();
	}
    function saveFail(response){
        odin.showErrorMessage(response);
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
	
 


	/////////////////////////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
	}	
	
	function clear(){
		odin.reset();
	}
	
	function query(){}
  	
    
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
			getSIInfo(aac079,getSIInfoSuess,null);       
        }
    }
    


