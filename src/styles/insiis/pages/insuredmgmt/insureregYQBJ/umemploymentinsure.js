  	////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
}


 function checkPersonInfo(record){
       	var addStore1 = Ext.getCmp('list2').store;
    	 addStore1.removeAll();
     
  	    aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.aac003.value=record.aac003;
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
   	 getysUnits(aaz001_units,getOrgInsureInfoSuccess,getUnitsInsureInfoFailfun);
 }
 
 
   function getUnitsInsureInfoFailfun(response){
		odin.showErrorMessage(response);
		clear();
	}
	
	
	//////返回单位查询险种信息//////////////////////
    function getOrgInsureInfoSuccess(response){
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
     
      function save(){
      		     odin.ext.getCmp('list2').stopEditing(); 
	     odin.getGridJsonData("list2");
	     	odin.submit(document.umemploymentInsure_wanghForm,saveSucc,saveFail);
      }
      
      function saveSucc(response){
      	odin.alert('保存成功');
      	odin.reset();
      }
      
          function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

