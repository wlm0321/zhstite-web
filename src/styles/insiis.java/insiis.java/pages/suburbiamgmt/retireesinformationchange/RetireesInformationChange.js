	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001==""&&aac001==null){
			alert("请先选择人员！");
			return;
		}
		odin.submit(document.RetireesinChangeForm,doSuccess,null);
	}
	function doSuccess(){
		alert("保存成功");
	}
	
	function doFail(){
		alert("保存失败");
	}
   
     function doCount(){}
     
    
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	function loadBasicMessageSucc(response){
		document.all.aaz001.value=response.data.aaz001;
		document.all.aab001.value=response.data.aab001;	
		document.all.aab004.value=response.data.aab004;
		if(response.data.eae007=="0"){
			document.all.eae007.value="";
		}else{
			document.all.eae007.value=response.data.eae007;	
		}
		if(response.data.eae008=="0"){
			document.all.eae008.value="";
		}else{
			document.all.eae008.value=response.data.eae008;
		}
		document.all.aaz159.value=response.data.aaz159;
		document.all.aae005.value=response.data.aae005;	
		document.all.aae006.value=response.data.aae006;
		document.all.aae007.value=response.data.aae007;
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	 function doReset(){
    	odin.reset();
    }
	
	
	
	
	
	
	
	
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
		}
		if(aae145 == "2"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	
    function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
    
    function eic007Change(){
		
		var eic007 = document.all.eic007.value;
		var eic007s = document.all.eic007s.value;
		var eic015 = document.all.eic015.value;
		document.all.eac046.value = Math.round(parseFloat(parseFloat(eic007) + parseFloat(eic007s) - parseFloat(eic015))*100)/100;
		
	}
    
    
     

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

