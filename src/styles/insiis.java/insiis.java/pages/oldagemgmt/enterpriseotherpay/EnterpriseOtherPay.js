	var aaz001;
	var aaz159;
	var aac001;
	var canSave = false;
	function doSelect(record){		
		 aac001 = record.aac001;
	 	
		loadBasicMessage(aac001,loadBasicMessageSucc,failfun);		
	}
	
	function loadBasicMessageSucc(response){
		
	
		 aaz159=response.data.aaz159;
		 aaz001=response.data.aaz001;
		 canSave = true;

		
	}
	function save(){
		
		if(!canSave){
			odin.alert("请先查找人员信息！");
			return;
		}
		
		document.all.aac001.value=aac001;
		document.all.aaz159.value=aaz159;
		document.all.aaz001.value=aaz001;
	
	
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				odin.alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
	
	
		odin.submit(EnterpriseOtherPayForm,saveSuccess,failfun);
	
	}
	function saveSuccess(response){
		
  			
  				var	aaz002 = response.data;
  				odin.alert("保存成功");
  			   if(confirm("是否打印其他一次性支付结算单？")){
  				odin.billPrint("JX02010032","","YWRZID "+aaz002,true);
  				odin.billPrint("JX02010033","","YWRZID "+aaz002,false);
  				odin.billPrint("JX02010034","","YWRZID "+aaz002,false); 				
  			}
  			
  			
  			
  			odin.reset();
		}
	function doOther(){
   			odin.reset();
		}
	function clear(){
  			odin.reset();
		}
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}	
   
     function doCount(){
     	
     }
     
		
	 function doReset(){
    	odin.reset();
    }
	
  function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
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
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
 	

