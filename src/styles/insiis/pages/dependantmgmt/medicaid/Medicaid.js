	var flag=true;
	
	function eac155finds(){
	
			var aac001=document.all.aac001.value;
			if(aac001==null || aac001==''){
				odin.alert("请先选择人员");
				return;
			}
		
		eac155find(aac001,eac155findSuccess,doFail);


	}
	
	
	function eac155findSuccess(response){
	
		var eac155ss=response.data.eac155;
		var flagss=response.data.flag;                                                            
		if(flagss!='00'){
			if(document.all.eac155.value!=eac155ss){
					odin.alert("人员只能有一种救助类型" );
			odin.setSelectValue("eac155",eac155ss);
			odin.setComboReadOnly("eac155",true);
			document.all.eac155.readOnly=true;	
			}
		}

	}
		
	function  eac046finds(){
		var aaa=document.all.aaaa.value;
		if(aaa==''){
				var aac001=document.all.aac001.value;
				if(aac001==null || aac001==''){
					odin.alert("请先选择人员");
					return;
				}
				var eac155=document.all.eac155.value;
				if(eac155==null || eac155==''){
					odin.alert("请先选择救助类型");
					return;
				}		
				var aae001=document.all.aae001.value;
				eac046find(aac001,eac155,aae001,eac046Success,doFail);
		}else{
			var  eac046 	=document.all.eac046.value;
			if(document.all.eac155.value==01){			
				if((parseFloat(aaa)+parseFloat(eac046))>40000){
					odin.alert("累计救助金额已经大于40000");
					document.all.eac046.value='';
					return
				}else{
					document.all.bbb.value=eac046;
				}
			}else if(document.all.eac155.value==02 || document.all.eac155.value==03){
				if((parseFloat(aaa)+parseFloat(eac046))>30000){
					odin.alert("累计救助金额已经大于30000");
					document.all.eac046.value='';
					return
				}else{
					document.all.bbb.value=eac046;
				}
			}
		}
	
	}
	
	
	function eac046Success(response){
		var aaa=response.data.ekc094_ica3;
		//alert(aaa);
		var eac046=document.all.eac046.value;
		if(eac046=='' || eac046==0){
			if(document.all.eac155.value==01){					
				document.all.aaa.value=response.data.ekc094_ica3;
				var bbb=document.all.bbb.value;
				if((parseFloat(bbb)+parseFloat(aaa))>40000){
					odin.alert("累计救助金额已经大于40000");
					document.all.eac046.value='';
					return
				}else{
					document.all.eac046.value=bbb;
				}
			}else if(document.all.eac155.value==02 || document.all.eac155.value==03){	
						document.all.aaa.value=response.data.ekc094_ica3;
					var bbb=document.all.bbb.value;
					if((parseFloat(bbb)+parseFloat(aaa))>30000){
						odin.alert("累计救助金额已经大于30000");
						document.all.eac046.value='';
						return
					}else{
						document.all.eac046.value=bbb;
					}
			}
		}else{
			if(document.all.eac155.value==01){					
				if((parseFloat(eac046)+parseFloat(aaa))>40000){
					odin.alert("累计救助金额已经大于40000");
					document.all.eac046.value='';
					return
				}else{
					document.all.bbb.value=eac046;
				}
			}else if(document.all.eac155.value==02 || document.all.eac155.value==03){			
				if((parseFloat(eac046)+parseFloat(aaa))>30000){
					odin.alert("累计救助金额已经大于30000");
					document.all.eac046.value='';
					return
				}else{
					document.all.bbb.value=eac046;
				}
		}
	}
	}

	function eac001Change(record){
		var aac001=record.aac001;
		document.all.aac001.value=record.aac001;
		
		if(aac001==null || aac001==" ") {
			return;
		}	
		var aae001=document.all.aae001.value;
		checkStatus(aac001,aae001,checkStatusSucc,doFail);		
	}	
	
	
	
	function checkStatusSucc(response){

		document.all.aaz001.value=response.data.aaz001;
		
		
		//odin.alert(response.data.flag);			
		if(response.data.flag==null || response.data.flag==''){
			document.all.ekc094.value=response.data.ekc094_kc40;
		}else{		
				if(response.data.flag==3){
					document.all.ekc094.value=0;
				}							
		 		if(response.data.flag==2){
					if(!confirm("该人员就诊金额为0，是否继续？")){
						odin.reset();
					}
					document.all.ekc094.value=0;
				}		 		
		 		if(response.data.flag==1){
					if(!confirm("该人员无就诊记录，是否继续？")){
						odin.reset();
					}
					document.all.ekc094.value=0;
				}
		}	
			
 	}	
 	
 	
 	
	function doCount(){
		if(document.all.eac155.value==""){
			odin.alert("请先选择救助类型");
			return;
		}
		
	 	if(document.all.aac001.value==""){
			odin.alert("请先搜索人员信息");
			return;
		}
//		if(flag=false){
//			odin.alert("救助金额已修改，不能再计算");
//			return;
//		}
var aaa=document.all.aaa.value;
		if(aaa==''){ 	
			var eac155=document.all.eac155.value;
			var ekc094=document.all.ekc094.value;
			calculateAnnuities(eac155,ekc094,calculateAnnuitiesSucc,doFail);
		}
		
	
	}
	
	
	
	function calculateAnnuitiesSucc(response){	
	
					
		document.all.bbb.value=response.data.eac046;
		eac046finds()
					
	}

		
	function save(){
		if(document.all.aac001.value==''){
			odin.alert("请先查找人员");
			return;
		}
			var eac155=document.all.eac155.value;
			if(eac155==''){
				odin.alert("请先选择救助类型");
				return;
			}
		
		if(document.all.eac046.value==''){
			odin.alert("请先计算");
			return;
		}	
		if(document.all.eac046.value==0 || document.all.eac046.value<=0){
			odin.alert("救助金额错误，无法保存！");
			return;
		}
		
		var aaa=document.all.aaa.value;
		var bbb=document.all.bbb.value;
	
		if(eac155=='01'){
			if((parseFloat(bbb)+parseFloat(aaa))>40000){
				odin.alert("累计救助金额已经达上限，不能保存");
			}
		}else if(eac155=='02' || eac155=='03'){
			if((parseFloat(bbb)+parseFloat(aaa))>30000){
				odin.alert("累计救助金额已经达上限，不能保存");
			}
		}
		
		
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

		odin.submit(MedicaidForm,doSuccess,doFail);
	}
	
	
	
	function doSuccess(response){
		odin.alert("保存成功！",doOther);
	}
  		
  		
	function doOther(){
		odin.reset();
	}		
	
	
	function doFail(response){
		odin.showErrorMessage(response);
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
		//	getBankAccountInfo(aaz001,getInfoSucc,null); 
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
 function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		return;
    	}
	}
    
  

