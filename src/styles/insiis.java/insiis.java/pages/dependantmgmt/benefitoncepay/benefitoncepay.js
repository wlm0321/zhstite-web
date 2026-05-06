	var canSave = false;
	var aaz002=null;	
	function eac001Change(record){
		var aac001=record.aac001;
		document.all.aac001.value=record.aac001;
		if(aac001==null || aac001==" ") {
		return;
		}
	
		checkStatus(aac001,checkStatusSucc,doFail);	 	
 	}
 	function checkStatusSucc(response){		
 		document.all.aic249.value=response.data.aic249;
 		document.all.aic250.value=response.data.aic250;
 		document.all.eic015.value=response.data.eic015;
 		
 		document.all.aaz001.value=response.data.aaz001;
 		document.all.aaz159.value=response.data.aaz159;
 		document.all.eac049.value=response.data.eac049;
 		
 		
 	}	
 	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	function aic249Change(){
		var eic015=document.all.eic015.value;			
		var aic249=document.all.aic249.value;
		var aic250=document.all.aic250.value;		
		var eac046=odin.round((aic249-(-aic250)-eic015),4);		
		document.all.eac046.value=eac046;
	}

	function doCount(){
		
		if(document.all.aac001.value==""){
			odin.alert("请先搜索人员信息");
			return;
		}		
		if(document.all.aae042.value==""){
			odin.alert("请先输入终止年月");
			return;
		}
		var aac001=document.all.aac001.value;
		var aae042 = document.all.aae042.value;
		calculateAnnuities(aac001,aae042,calculateAnnuitiesSucc,doFail);
		
	}

	function calculateAnnuitiesSucc(response){
				
		document.all.eic015.value=response.data.eic015;
		var eic015=document.all.eic015.value;			
		var aic249=document.all.aic249.value;
		var aic250=document.all.aic250.value;		
		var eac046=odin.round((aic249-(-aic250)-eic015),4);		
		document.all.eac046.value=eac046;
		 canSave = true;
	}


	function save(){
	
		if(document.all.aac001.value==''){
			odin.alert("请先查找人员");
			return;
		}
		if(document.all.eic015.value==''){
			odin.alert("请先计算");
			return;
		}	
		if(canSave==false){
			odin.alert("请先计算!");
			return;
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
	
		odin.submit(SupportBenefitOncePayForm,doSuccess,doFail);
		
	}
	function doSuccess(response){
		aaz002=response.data;
		odin.alert("保存成功！",doOther);
		
	}
  
	function doOther(){
		if(confirm("是否打印生活困难补助费、丧葬费结算表？")){
				
  					odin.billPrint("JX02010002","","YWRZID "+aaz002,true);
  					odin.billPrint("JX02010061","","YWRZID "+aaz002,true);
  					odin.billPrint("JX02010062","","YWRZID "+aaz002,true);
  					odin.billPrint("JX02010063","","YWRZID "+aaz002,true);
  				}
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
			var aac001 = document.all.aac001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
    		takeBindingBankCard(aac001,gettakeBindingBankCardSussess,null);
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
function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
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

