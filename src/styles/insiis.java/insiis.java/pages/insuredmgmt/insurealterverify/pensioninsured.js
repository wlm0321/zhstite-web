////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
}

  function checkPersonInfo(record){
    	document.all.aaz001.value='';
    	document.all.aab004.value='';
    	document.all.aab001.value='';
       	var addStore1 = Ext.getCmp('list2').store;
    	 addStore1.removeAll();
    	  var addStore2 = Ext.getCmp('list2').store;
    	 addStore2.removeAll();
    	 
  	    aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		document.all.aae135.value=record.aae135;
  		if(aac001!=""){ 
			 getPersonnelShuXing(aac001,checkPersonInfoSuccess,null);	
			  checkAac001(aac001,checkAac001Success,checkAac001fail); 
		}  	
		
  	}
 
 
  function checkAac001fail(response){
 	odin.showErrorMessage(response);
		odin.reset();
 }
 
 function checkAac001Success(response){
 	if(response.data=="1"){
 		odin.alert("该人员已退保，是否有领取养老账户，请核查,再到恢复模块中做");
 		odin.reset();
 	}
 }


 
   function checkPersonInfoSuccess(response){
  			odin.setSelectValue('aab301',response.data.aab301);
	 		odin.loadDataForSelectStore('eab009','EAB009',response.data.aab301,null,true);
	 		odin.setSelectValue('eab009',response.data.eab009);
	 		odin.loadDataForSelectStore('eab030','EAB030',response.data.eab009,null,true);
	 		odin.setSelectValue('eab030',response.data.eab030);
	 		if(response.data.aac022!=""&&response.data.aac022!=null&&response.data.aac022!=0){
	 			document.all.aac022.value=response.data.aac022;
	 			odin.setSelectValue('eac301',"1");
	 		}
	 		
	 			   	  
	   	  document.all.aae005.value=response.data.aae005;
	   	  document.all.aae006.value=response.data.aae006;
	   	  document.all.eac101.value=response.data.eac101;
	 		
	 		
  }
  
  //检查手机
function checkPhone_shou(){
 
  var i,j,strTemp;
		 var TEL=document.all.eac101.value;
		 strTemp="0123456789-－()#";
		 if(TEL.length<11)
		 {
		    alert("电话格式不对(例:13588445907)");
		   document.all.eac101.value="";
		   return false;
		 }
		 for (i=0;i<TEL.length;i++)
		 {
		  j=strTemp.indexOf(TEL.charAt(i)); 
		  if (j==-1)
		  {
		   alert("电话格式不对(例:13588445907)");
		   document.all.eac101.value="";
		   return false;
		  }
		 }
		 return true;
}
  
     function getEab009(){
   	var eab009,eab030;
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }
   
   function getEab030(){
	var eab030;
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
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
}

 function checkSuccess(response){
   		var eab026=response.data.eab026;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return false;
   		}
   	 getysUnits(aaz001_units,"10",getOrgInsureInfoSuccess,getUnitsInsureInfoFailfun);
 }
 
 
   function getUnitsInsureInfoFailfun(response){
		odin.showErrorMessage(response);
		clear();
	}
	
	
	//////返回单位查询险种信息//////////////////////
    function getOrgInsureInfoSuccess(response){
    	 var aic020=document.all.aic020.value;
    	 if(aic020=='' || aic020==null){
    	 	alert("请先填写申报缴费基数！");
    	 }
     	var addStore = Ext.getCmp('list2').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check =false; 
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aac013 = response.data[i].aac013;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.aae180_upper=response.data[i].aae180_upper;
				var aae180_upper=response.data[i].aae180_upper;
				addData[i].data.aae180_lower=response.data[i].aae180_lower;
				var aae180_lower=response.data[i].aae180_lower;
				if(aae180_upper > aic020 && aic020 > aae180_lower){
						addData[i].data.aic020=aic020;
					}else if(aic020 < aae180_lower||aic020 == aae180_lower){
						addData[i].data.aic020=aae180_lower;
					}else if(aae180_upper < aic020||aae180_upper == aic020){
						addData[i].data.aic020=aae180_upper;
					}
			}
			addStore.removeAll();
			addStore.add(addData);
			check();
		}else{
			addStore.removeAll();
		}
     } 
 
 
 function clear(){
     	odin.reset();
}

function query(){}
     
function compute(){}
     

	
	
	function aic020check(response){
		var i;
		var aic020=document.all.aic020.value;
		var addDate=Ext.getCmp('list2').store;
		for(i=0;i<addDate.data.length; i++){
				var aae180_upper=addDate.data.itemAt(i).get("aae180_upper");
				var aae180_lower=addDate.data.itemAt(i).get("aae180_lower");
				if(aae180_upper>aic020 && aic020>aae180_lower){
					addDate.data.itemAt(i).set("aic020",aic020);
				}else if(aic020<aae180_lower||aic020==aae180_lower){
					addDate.data.itemAt(i).set("aic020",aae180_lower);
				}else if(aae180_upper<aic020||aic020==aae180_upper){
					addDate.data.itemAt(i).set("aic020",aae180_upper);
				}
		}
     }
     
   function setAic020(){
  	 setAic020Value(setAic020ValueSuccess,null);
  }
  
  function setAic020ValueSuccess(response){
  	var aic020=response.data;
  	document.all.aic020.value=Math.round(aic020);
  }
  
  
  
  
  
  
  function save(){
  		
  	 
      odin.ext.getCmp('list2').stopEditing(); 
	     odin.getGridJsonData("list2");
	     	odin.submit(document.pensininsured_wanghForm,saveSucc,saveFail);
      }
      
      function saveSucc(response){
      	odin.alert('保存成功');
      	odin.reset();
      }
      
          function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

