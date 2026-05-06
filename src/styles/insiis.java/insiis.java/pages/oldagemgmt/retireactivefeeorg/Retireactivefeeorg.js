
	function query(){}




	function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }
    
	function save(){
		var eib001=document.all.eib001.value;
		var eib002=document.all.eib002.value;
		var eac046=document.all.eac046.value;
		var aae133=document.all.aae133.value;
		var aae136=document.all.aae136.value;
		
		if(document.all.eib001.value == null || document.all.eib001.value == '' || document.all.eib002.value == null || document.all.eib002.value == ''|| document.all.eac046.value == null || document.all.eac046.value == ''|| document.all.aae133.value == null || document.all.aae133.value == ''|| document.all.aae136.value == null || document.all.aae136.value == ''){
    		odin.alert("请先输入信息") 
    		return;     	  			  	
    	}

		odin.submit(document.RetireactivefeeorgForm,saveSuccess,failfun);		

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
	
	function doQuery(){
		var aae001=document.all.aae001.value;
		var aaz001=document.all.aaz001.value;
		
		if(aaz001 == null || aaz001 == ''){
    		odin.alert("请先选择单位");
    		return;
		}
		
		if(document.all.aae001.value == null || document.all.aae001.value == ''){
    		odin.alert("请先选择年度");
    		return;
    	}
	
	
	}
	
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}


