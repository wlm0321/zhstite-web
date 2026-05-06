//str前后的空格除去
function trim(str)
{
    var returnstr="";
    if(str == "")
       return "";
    var i = 0;
    for(i = 0;i<str.length;i++)
    {
        if(str.charAt(i) == ' ')
        {
            continue;
         }
        break;
    }
	//str = "" + str;
    str = str.substring(i,str.length);
    if(str =="")
       return "";
    for(i=str.length-1;i>=0;i--)
    {
        if(str.charAt(i)==' ')
        {
            continue;
         }
         break;
     }
     returnstr = str.substring(0,i+1);
     return returnstr;
}
	//check empty
function isEmpty(e){
 var newString  = trim(e);
 if(newString==null||newString=="")
   return true;
 else
   return false;
}


    function check(){
      if(isEmpty(document.all.aac001.value)){
       alert("请选择失业人员信息！");
       return false;
      }
      if(isEmpty(document.all.amc020.value)){
       alert("生育发生日期不能为空！");
       return false;
      }            
	   return true;
    }


	function save(){
      if(check()){	
      	if(document.all.aae145.value==0){
      		if(!document.all.eae021.value || !document.all.aae133.value || !document.all.aae136.value){
      			alert("请输入领取人信息");
      			return;
      		}
      	}
	  	odin.submit(document.meternitySubsidyForm,doSaveSuccess,doSaveFail);
	  }
	  
	}
  
    
    function doReset(){
    	odin.reset();
    }
/*
计算失业生育待遇生育补助
*/	
	function checkReg(){
		var aac001 = document.all.aac001.value;
		var amc020 = document.all.amc020.value;

		if(check()){		
		calcMeternitySubsidy(aac001,amc020,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);
		}
	}
	
	
	function calcUnemploymentBenefitSuccess(response){
      document.all.ajc151.value = response.data.ajc151;
      document.all.emc004.value = response.data.emc004;       
	}
	function calcUnemploymentBenefitFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
/*
判断失业人员性别，
*/
	function doSelect(record){
        var aac001 = record.aac001;  
		//人员ID
		document.all.aac001.value = record.aac001;		
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;          
		/*if(record.aac004 !=2 ){
		alert("只有女性才能享受失业生育待遇！");
		odin.reset();
		}*///男性也可以享受生育补助
		document.all.aac001.value = record.aac001;   
		calcLastEjc001(aac001,doCheckSuccess,doCheckFail);
    }
    
	function doCheckSuccess(response){
        if(!response.data){
        	if(!confirm("该人员已经享受过失业生育补助！"))
			{
				odin.reset();
				return;
			}
        }
            
	}
	function doCheckFail(response){
	odin.showErrorMessage(response);
		odin.reset();
	}
	function calcUnemploymentCheckSuccess(response){

	}
	function calcUnemploymentCheckFail(response){
	odin.showErrorMessage(response);
		odin.reset();
	}	
function doSaveSuccess(response){
	alert("失业生育待遇核定成功");
	print(response.data);
	odin.reset();
}

function doSaveFail(response){
	odin.showErrorMessage(response);
}
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";

		}
		if(aae145 == "2"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
		}
		if(aae145 == "3"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
		}
	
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
function aic162Date(obj){
	var aic162=document.all.aic162.value;
	if(controlDate(obj,aic162.length)==false){
		document.all.aic162.value="";
	}
	
}

function canEnjoyBenefit(){
	var aac001=document.all.aac001.value;
	var amc020=document.all.amc020.value;
	canEnjoy(aac001,amc020,canEnjoySucc,doFail);
}
function canEnjoySucc(){}

function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
function print(aaz002){
	if(confirm("是否打印失业职工生育补助金审批表？")){
		odin.billPrint("YW02010006","","YWRZID "+aaz002,true);
	}
}

function query(){}
function clear(){}
function compute(){
	checkReg();
}

