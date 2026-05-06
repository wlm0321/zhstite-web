     function clear(){
     	odin.reset();
     }
     

     
     function compute(){}
     

     
            	////////////控制日期格式////////////
 function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
}
     
  function findunitInsureInfo(){
  	 document.all.aaz001.value=document.all.aab004.value;
  	 var aac001= document.all.aac001.value;
  	  var aaz001= document.all.aaz001.value;
  	findPersonInsureInfo(aac001,aaz001,findInsureInfoSuccess,checkFail);
  }
     
     
     //////////////////查找人员的险种信息/////////////////////
	
	var aac001;
	function findPersonInfo(response)
	{    
        aac001=response.aac001;
        document.all.aac001.value=aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aac003.value=response.aac003;
    	document.all.aae135.value=response.aae135;
  		if(aac001!=""){   
    	    checkPersonIsRetireOrNot(aac001,checkSuess,checkFail); 	
    	}
    	
	}
	
	function checkSuess(response){
		if(response.data==true){
    		getUnitsInfo(aac001,findUnitsSuccess,findunitsFail); 
    	}else{
    		alert("该人员已经待退休或者退休，不能做人员险种关系变更");
    		odin.reset();
    	}
	}
	
	function findunitsFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    
	 function checkFail(response){
        odin.showErrorMessage(response);
    }
    
    function findUnitsSuccess(response){
    	odin.reSetSelectData('aab004',response.data);
		odin.setSelectValue('aab004',response.data[0].value);
		document.all.aab004.value=response.data[0].key;
		document.all.aaz001.value=response.data[0].key;
		findInsureInfo();
    }
    
    var aaz001;
	function findInsureInfo(){
		aaz001=document.all.aaz001.value;
		if(aaz001==null){
			alert("请先选择单位！");
			return;
		}
		findPersonInsureInfo(aac001,aaz001,findInsureInfoSuccess,checkFail);
	}
	
	function findInsureInfoSuccess(response){
		  var addStore2 = Ext.getCmp('list1').store;
    	 addStore2.removeAll();
		
  		var list1Store=Ext.getCmp("list1").store;
  		var list1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			list1Data[i]=new Ext.data.Record({});
  			list1Data[i].data.check=false;
  			list1Data[i].data.aae140=response.data[i].aae140;
  			list1Data[i].data.aaz289=response.data[i].aaz289;
  			list1Data[i].data.ezd001=response.data[i].ezd001;
  			list1Data[i].data.aab033=response.data[i].aab033;
  			list1Data[i].data.aaz159=response.data[i].aaz159;
  			list1Data[i].data.aaz157=response.data[i].aaz157;
  		} 
  		list1Store.removeAll();
  		list1Store.add(list1Data);
	}
	
	function findUnitsInfoSuccess(response){
		  var addStore2 = Ext.getCmp('list2').store;
    	 addStore2.removeAll();
		
		var list2Store=Ext.getCmp("list2").store;
  		var list2Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			list2Data[i]=new Ext.data.Record({});
  			list2Data[i].data.check2=true;
  			list2Data[i].data.aae140=response.data[i].aae140;
  			list2Data[i].data.aaz289=response.data[i].aaz289;
  			list2Data[i].data.ezd001=response.data[i].ezd001;
  			list2Data[i].data.aab033=response.data[i].aab033;
  		} 
  		list2Store.removeAll();
  		list2Store.add(list2Data);
	}
	
	
	function doRemoveAll(){
		odin.doFilterGridCueData(Ext.getCmp('list1'),doFilterCheck);	
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('list1'));
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function query(){
		  var addStore2 = Ext.getCmp('list2').store;
    	 addStore2.removeAll();
		
			doRemoveAll();
			
			var list1Store=Ext.getCmp("list1").store;
			if(list1Store.data.length==0){
  				alert("人员变更的险种没有，请不要点击查询");
  				return false;
  			}
			
			var list1Json = odin.getGridJsonData("list1");
			var aaz001s=document.all.aaz001.value;
			if(aaz001s!=null&&aaz001s!=''){
				checkUnitsInsureStatetwo(aaz001s,list1Json,findUnitsInfoSuccess,checkFail);
			}else{
				alert("请先输入人员");
			}
			
			
		
//		var aae140="",aaz289="";
//		var listStore=Ext.getCmp("list1").store;
//		for(var i=0;i<listStore.data.length;i++){
//		  	var check=listStore.data.itemAt(i).get("check");
//		  	if(check==true){
//		  		aae140=listStore.data.itemAt(i).get("aae140");
//		  		aaz289=listStore.data.itemAt(i).get("aaz289");
//		  	}
//		}
//		var aaz001s=document.all.aaz001.value;
//		if(aae140!=""&&aaz289!=""){
//			if(aaz001s!=null&&aaz001s!=''){
//				checkUnitsInsureState(aaz001s,aae140,aaz289,findUnitsInfoSuccess,checkFail);
//			}else{
//				alert("请先输入人员");
//			}
//		}else{
//			alert("请先选择要变更的险种");
//		}
		
	}
	
	
	
	function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
		var personStore=Ext.getCmp("list1").store;
		var check1=personStore.data.itemAt(rowIndex).get('check');
		var aae140=personStore.data.itemAt(rowIndex).get('aae140');
		var flag1=0;
		if(check1==true){
			for(var i=0;i<personStore.data.length;i++){
				var check=personStore.data.itemAt(i).get('check');
				if(check==true){
					flag1=flag1+1;
				}
			}
		}
		
		if(flag1==1){
			if(aae140=='20'&&check1==true){
				var personStores=Ext.getCmp("list1").store;
				for(var h=0;h<personStores.data.length;h++){
					var aae140s=personStores.data.itemAt(h).get('aae140');
					if(aae140s.toString().substring(0,1)=='2'){
						personStores.data.itemAt(h).set('check',true);
					}
				}
			}
		}else if(flag1!=1&&flag1!=0){
			odin.alert("一次只允许一种险种变更");
			personStore.data.itemAt(rowIndex).set('check',false);
			return false;
		}
		
	}
	
	function save(){
	    var list1Store=Ext.getCmp("list1").store;
  		if(list1Store.data.length==0){
  			alert("人员变更的险种没有，请不要点击保存");
  			return false;
  		}
  		var list2Store=Ext.getCmp("list2").store;
  		if(list2Store.data.length==0){
  			alert("单位变更的险种没有，请不要点击保存");
  			return false;
  		}
  		doRemoveAll();
  		
  		 odin.ext.getCmp('list1').stopEditing(); 
      	odin.getGridJsonData("list1"); 
      	 odin.ext.getCmp('list2').stopEditing(); 
      	odin.getGridJsonData("list2"); 
  		odin.submit(document.InsuerAlert_wanghForm,saveSuccess,checkFail);
	}
	
	   ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		odin.reset();
	}
	

