function query(){}
function compute(){}
function clear(){
	odin.reset();
}
 
 var aac001;
 function checkPersonInfo(record){
 	document.all.aac001.value=record.aac001;
 	document.all.eac001.value=record.eac001;
 	document.all.aac003.value=record.aac003;
 	document.all.aae135.value=record.aae135;
 	aac001=record.aac001;
 	checkAac008(aac001,checkASuccess,null);

 }
 
 function checkASuccess(response){
 	var mark=response.data;
 	if(mark){
	 	getPersonInfo(aac001,PersoncheckSuccess,checkfail);	  		
 	}else{
 		alert("该人员未正常参保");
 	}
	 	
 }
 
 function PersoncheckSuccess(response){
  		var ab02Store=Ext.getCmp("list").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
			ab02Data[i].data.ezd001=response.data[i].ezd001;
            ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
            ab02Data[i].data.aic020=response.data[i].aic020;
  			ab02Data[i].data.aae030=response.data[i].aae030;	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
 }
 
 	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
}

  //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  	var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "01" : aae160="12";
        break;
        case "02" : aae160="21";
        break; 
        case "03" : aae160="30";
        break;
        case "04" : aae160="40";
        break;
        default :   aae160="12";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);

    }
    
    	////////////////////修改本次参保时间//////////////////////////
     function setTime(){
     	var time = document.all.aae035.value;
     	var data=SysParam.opym;
     	if(time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae035.value=SysParam.opym;
				return;
     	}
     } 
    
    var aaz001;
    function getUnitsInsureInfo(response){
    	aac001=document.all.aac001.value;
  	    if(aac001==null||aac001==""){
  		   alert("请先做人员信息的检索,再检索单位信息");
  		   odin.reset();
  		   return ;
  		}
    	document.all.aaz001.value=response.data.aaz001;
  		aaz001=document.all.aaz001.value;
  		document.all.aab001_.value=response.data.aab001;
  		document.all.aab004_.value=response.data.aab004;
  		checkaaz001(aaz001,checkSuccess,checkfail);
    }
    
    function checkfail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    function checkSuccess(response){
     	if(response.data!=null){
     		var ac01Store=Ext.getCmp("list2").store;
  			var ac01Data=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
				ac01Data[i] = new Ext.data.Record(response.data[i]);
				ac01Data[i].data.check=false;
  			}  		
  			ac01Store.removeAll();
  			ac01Store.add(ac01Data); 
     	}
   		
   } 
    function save(){
    	
  		var listStore=Ext.getCmp("list").store;
  		if(listStore.data.length==0){
  			alert("没有要恢复的险种，请不要点击保存");
  			return false;
  		}
      		odin.ext.getCmp('list').stopEditing(); 
      		odin.getGridJsonData("list");        		
      		odin.submit(document.payrecover_renhqForm,saveSuccess,failfun);
    }
    
      ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		odin.reset(); 
	}
	

		 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 }
	 
	 
	  function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	 		var listStore=Ext.getCmp("list").store;
	 		var aae140=listStore.data.itemAt(rowIndex).get("aae140");
	 		var ezd001=listStore.data.itemAt(rowIndex).get("ezd001");
	 		var check=listStore.data.itemAt(rowIndex).get("check");
	 		var aaz289=listStore.data.itemAt(rowIndex).get("aaz289");
	  }


