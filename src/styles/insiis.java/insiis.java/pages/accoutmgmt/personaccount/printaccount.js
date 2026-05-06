function clear(){
  odin.reset();
}
	function compute(){}
	
	function query(){}

function save(){
    var aab023=document.all.aab023.value;
    if(aab023==""||aab023==null){
    	aab023='0';
    }
    var aab301=document.all.aab301.value;	
     if(aab301==""||aab301==null){
    	aab301='0';
    }
	var eab009=document.all.eab009.value;
	if(eab009==""||eab009==null){
    	eab009='0';
    }
	var aac031=document.all.aac031.value;
	if(aac031==""||aac031==null){
    	aac031='0';
    }
	var aae140=document.all.aae140.value;	
	if(aae140==""||aae140==null){
    	aae140='0';
    }
    var aab001=document.all.aab001.value;
    if(aab001==""||aab001==null){
    	aab001='0';
    }
	var aab002=document.all.aab002.value;	
	if(aab002==""||aab002==null){
    	aab002='0';
    }
	var eac001=document.all.eac001.value;
	if(eac001==""||eac001==null){
    	eac001='0';
    }
	var eac002=document.all.eac002.value;
	if(eac002==""||eac002==null){
    	eac002='0';
    }	
	var aae001=document.all.aae001.value;	
	if(aae001==""||aae001==null){
    	alert("请填写打印年月");
    }	
	var aae002=document.all.aae002.value;
	
				
	odin.billPrint("JX11041801",""," AAB023 "+aab023+" AAB301 "+aab301+" EAB009 "+eab009+" AAC031 "+aac031
				+" AAE140 "+aae140+" AAB001 "+aab001+" AAB002 "+aab002+" EAC001 "+eac001
				+" EAC002 "+eac002+" AAE001 "+aae001+" AAE002 "+aae002,true);
	
}











		

	
	


