  	////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
}

var  aac001=null;
 function checkPersonInfo(record){
  	document.all.erz002.value="";
 	document.all.erz003.value="";
 	odin.setSelectValue("erz001","");
 	aac001=record.aac001;
    document.all.aac001.value=aac001;
//    document.all.aac001.value = response.aac001;
//	document.all.aac006.value = response.aac006;
//	document.all.aac004.value = response.aac004;
//	document.all.aae135.value = response.aae135;
//	document.all.aac003.value = response.aac003;
	setGrid1();	
	getErz001(aac001,setErz001,null);
//	searchperson(aac001,searchpersonsucc,getUnitsInsureInfoFailfun);
  		
 }
 function setErz001(response){
    if(response.data.erz001!=null&&response.data.erz001!=''){
 		alert("该人员已补录信息！");
 	odin.setSelectValue("erz001",response.data.erz001);
 	document.all.erz002.value=response.data.erz002;
 	document.all.erz003.value=response.data.erz003;
 	}	
 }
 
 
 function searchpersonsucc(){
 	
 }
 var aaz001_units
 function getUnitsInsureInfo(response){
  	    var aac001=document.all.aac001.value;
  	   
  	    if(aac001==null||aac001==""){
  		   alert("请先做人员信息的检索,再检索单位信息");
  		   odin.reset();
  		   return ;
  		}
  		aaz001_units= document.all.aaz001.value;
  		 document.all.aaz001_1.value=aaz001_units;
  		sycheckaaz001(aaz001_units,checkSuccess,null);	
  		setGrid1();	
}

 function checkSuccess(response){
   		var eab026=response.data.eab026;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return false;
   		}
   	 getysUnits(aaz001_units,getOrgInsureInfoSuccess,getUnitsInsureInfoFailfun);
 }
 
 
   function getUnitsInsureInfoFailfun(response){
		odin.showErrorMessage(response);
		clear();
	}
	
	function setGrid1(){
		var aac001= document.all.aac001.value;
		var aaz001= document.all.aaz001.value;
		var sql =" select a.aae002 aae002,a.aae140 aae140,a.aae022,a.aae024,a.aae058,a.eae045,a.eae046,a.enc110  from Acn1 a where 1=1";
		if(aac001!=null&&aac001!=''){
			sql=sql+" and a.aac001="+aac001;		
		}
		if(aaz001!=null&&aaz001!=''){
			sql=sql+" and a.aaz001="+aaz001;		
		}
//		odin.alert(sql);
		var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid1', params);
	}
	
	//////返回单位查询险种信息//////////////////////
    function getOrgInsureInfoSuccess(response){
// 
     }
     
     function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
     
      function dother(){
      	      	odin.reset();
      }
     
      function save(){
	     //	odin.submit(InsureForm2,saveSucc,saveFail);
	     getErz001(document.all.aac001.value,save2,null);
      }
      function save2(response){
      if(response.data!=null){
       if(response.data.erz001!=null&&response.data.erz001!=''){
 			alert("该人员已补录信息！");
 			return;
 			}}
        odin.submit(InsureForm2,saveSucc,saveFail);
      }
      function saveSucc(response){
      	alert('保存成功');   	
		dother();
      }
      
    function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

