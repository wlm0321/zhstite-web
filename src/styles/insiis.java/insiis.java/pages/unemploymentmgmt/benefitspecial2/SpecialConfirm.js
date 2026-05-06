
function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	
	var aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
}

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}  



	function doSelect(record){
	   var aac001 = record.aac001;
		//人员ID
		document.all.aac001.value = record.aac001;		
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;   	   
	//	checkUnemploymentReg(aac001,calcUnemploymentCheckSuccess,calcUnemploymentCheckFail);		
    }

	function calcUnemploymentCheckSuccess(response){
		document.all.aae145.value="21";
		//document.getElementById("ccc").style.display="";
		//aae145Change();
	}
	
	function calcUnemploymentCheckFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}	
		
 
	function aae145Change(){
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
	
	function save(){
      if(document.all.aae145.value == "21"){
//      	if(!document.all.eae021.value || !document.all.aae133.value || !document.all.aae136.value){
//      		alert("请输入领取人信息");
//      		return;
//      	}
      }
	  odin.submit(document.BenefitSpecial2Form,doSaveSuccess,doSaveFail);
	}
	 
    function doReset(){
    	odin.reset();
    }

	function doSaveSuccess(){
		alert("失业其他补助支付成功!");
		odin.reset();
	}

	function doSaveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

	function query(){}
	function clear(){}
	function compute(){}





