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
    		getJBInfo(aac001, getJBInfoSucc, null);
    	    findPersonInsureInfoEnd(aac001,findInsureInfoSuccess,findUnitsFail);
    	    checkAlate(aac001,checkAlateSuccess,null);
    	}
	}
	function query(){   
        
        var qlsxbh=document.all.qlsxbh.value;
    	
    	if(qlsxbh!=""){
    		qlsxcx(qlsxbh,quertsuss,null);
    	}else{
    		alert("权利流水号为空");
    	}
	}
	function quertsuss(response){ 
		if(response.data.length==0)	{
			alert("查询结果为空")
			return;
		}
		
		var aac001=response.data.aac001;
		
		 if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }
	}
	
	function getJBInfoSucc(response){
		document.all.eac068.value = response.data;
	}
	
	function checkAlateSuccess(response){
		if(!response.data){
			odin.confirm("该人员做过城乡居保在职转退休，是否还要终止?",check10);
		}
	}
	
	 function check10(btn){
		if(btn!="ok"){
			odin.reset();
		}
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
	
	function compute(){}
	
	function save(){
		var time = document.all.aae035_str.value;
		document.all.aae035.value =time;	
     	var data=SysParam.opym;
     	if(time>data){
     		alert("变动时间大于经办时间");
				return;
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
			if(document.all.eac068.value == "15" && ab02Store.data.itemAt(i).get("aae140") == "12"){
				alert("企业终止人员，不允许居保终止！");
				return false;
			}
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
     	 odin.submit(document.EndInsure_xsForm,saveSuccess,saveFail);
	}
	
	
	 function saveSuccess(response)
    {
  		alert('保存成功');
  		sele(response.data,seleSucc,null);
  		tiaozhan();
  		odin.reset(); 
  				
    }
    function tiaozhan(){
    	 var tabs=top.main.tabs;
   		 var aid="58ac0e302a7fbf661b646d159e5d7037"; //模块编码，非子系统编码 	   
  		 var tab=tabs.getItem(aid);
 		 if (tab){tabs.remove(tab);}
  		 odin.loadPageInTab("58ac0e302a7fbf661b646d159e5d7037","/pages/xianshangylzy/medtransoutapply/OpenMedTransOutApplyAction.do?qlsxbh="+document.all.qlsxbh.value+"",true,"");
    }
    function seleSucc(response){
		if(response.data!='交易成功'&&!response.data.match('全民参保【交易成功】持卡库*')&&response.data!=''&&response.data!='此字段变更不发起交易'&&response.data!=null)
		alert(response.data);
	}
     function saveFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
	
	 //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  	var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "06" : aae160="62";
        break; 
        case "07" : aae160="70";
        break;
        default :   aae160="60";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);
	   	
	   

    }
    
   function checkBoxClick(rowIndex,colIndex,dataIndex,grid){

		var aae140=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
			var personStore=Ext.getCmp("ab02").store;
		if((aae140=="20" || aae140=="21")&&(check==true)){
			for(var i=0;i<personStore.data.length;i++){
				var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
				if(aae140_next=="21"||aae140_next=="20"){
					Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
				}
			}	
		}else if((aae140=="20" || aae140=="21")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="21"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}
		else if((aae140=="12")&&(check==true)){
			if(document.all.eac068.value == '15'){
				alert("企业终止人员，不允许居保终止！");
			}
		}		
//		else if((aae140=="10" || aae140=="11")&&(check==true)){
//				for(var i=0;i<personStore.data.length;i++){
//					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
//						Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
//					}
//				}
//		}else if((aae140=="10" || aae140=="11")&&(check==false)){
//				for(var i=0;i<personStore.data.length;i++){
//					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
//						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
//					}
//				}
//		}
		
    }

