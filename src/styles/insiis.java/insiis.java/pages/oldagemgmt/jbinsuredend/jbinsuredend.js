 //	////////////////////修改本次参保时间//////////////////////////
//     function changeTime(obj){
//     	var time = document.all.aae035_str.value;
//		document.all.aae035.value =time.substring(0, 4) + time.substring(5,7) + time.substring(8, 10);			
//     	var aae035_time=time.substring(0, 4) + time.substring(5,7) + time.substring(8, 10);	
//     	var data=SysParam.sysdate.format('Ymd');
//     	if(aae035_time>data){
//     		alert("参保时间大于经办时间");
//     		document.all.aae035_str.value=SysParam.sysdate.format('Y-m-d');
//				return;
//     	}
//     } 
 
       	////////////控制日期格式////////////
    var eac068 = "";
 	function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
}
 
	
	//////////////////查找人员的险种信息/////////////////////
	var aac001;
	function findPersonInfo(response)
	{   
        aac001=response.aac001;
        document.all.aac001.value=aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aac003.value=response.aac003;
    	if(aac001!=""){   
    		findPersonJBBZ(aac001,findPersonJBBZSucc,null);
    	    findPersonInsureInfoEnd(aac001,findInsureInfoSuccess,findUnitsFail);
    	}
	}
	
	function findPersonJBBZSucc(response){
		eac068 = response.data;
	}
	
	function findUnitsFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function checkaae035(){
 	var time = document.all.aae035_str.value;
     	var data=SysParam.opym;
     	if(time>data){
     		alert("变动时间大于经办时间");
     		document.all.aae035_str.value=data;
				return;
     	}
 }
	
	function findInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(response.data[i].aae140=="12"||response.data[i].aae140=="17"){
  			ab02Data[i].data.check=true;}else{
  				ab02Data[i].data.check=false;
  			}
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aae030=response.data[i].aae030;
			ab02Data[i].data.eac070 = response.data[i].eac070;
            ab02Data[i].data.aaz159=response.data[i].aaz159;
            ab02Data[i].data.eac086=response.data[i].eac086;
  			ab02Data[i].data.aac008=response.data[i].aac008;	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
	}
	
	function clear(){
		odin.reset();
	}
	function query(){}
	function compute(){}
	
	function save(){
		var time = document.all.aae035_str.value;
		document.all.aae035.value =time;	
     	var data=SysParam.opym;
     	if(time>data){
     		alert("变动时间大于经办时间");
				return;
     	}
     	
     	var aae160 = document.all.aae160.value;

     	if(aae160=="J5" && eac068=="15"){
     		alert("企业养老终止人员，不能做居保终止！");
     		return false;
     	}
  	    odin.ext.getCmp('ab02').stopEditing(); 
     	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		if(ab02Store.data.length==0){
  			alert("没有减少的险种，请不要点击保存");
  			return false;
  		}
  		var aa=false;
		for(i=0;i<ab02Store.data.length; i++){
			if(ab02Store.data.itemAt(i).get("check")!=null && ab02Store.data.itemAt(i).get("check")!=false && ab02Store.data.itemAt(i).get("check")!="0"){
				aa=true;
				break;
			}
		}
		if(aa==false){
			alert("没有减少的险种，请不要点击保存");
  			return false;
		}
  		
  		odin.getGridJsonData("ab02"); 
     	 odin.submit(document.JBInsuredEndForm,saveSuccess,saveFail);
	}
	
	
	 function saveSuccess(response)
    {
  		alert('保存成功');
  		odin.reset(); 		
    }
    
     function saveFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
	
//	 //////////////////根据变动类型过滤变动原因////////////////////
//	function filterAae160(){
//	  	var aac050=document.all.aac050.value;
//	   var aae160="";
//	   switch (aac050){
//        case "06" : aae160="60";
//        break; 
//        case "07" : aae160="70";
//        break;
//        default :   aae160="60";
//        } 
//	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
//	   odin.setSelectValue("aae160",aae160);
//    }
//    
    

