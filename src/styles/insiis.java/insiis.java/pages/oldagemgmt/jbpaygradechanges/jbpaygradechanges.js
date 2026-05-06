 var aac001;
 var aac009;
 var aac013;
  function checkPersonInfo(record){
	var ac01Store=Ext.getCmp("list").store;
	ac01Store.removeAll();

    	aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		getPersonhk(aac001,getPersonhkSuccess,null);
			getPersonReg(aac001,getPersonRegSuccess,null);	
	
    }
    	function getPersonhkSuccess(response){
//    		aac009=response.data.aac009;
//    		if(aac009=="11"){
//    			alert("参保人为无地居民");
//    		}else if(aac009=="21"){
//    			alert("参保人为有地居民");
    		aac013=response.data;
    		if(aac013=="2"){
    			alert("参保人为城镇居民");
    		}else if(aac013=="3"){
    			alert("参保人为农村居民");    		
    		}else{
    			alert("参保人非有地居民或无地居民请确认参保人户口性质");
    			odin.reset();
    		}
    		
    	}
     //////////////得到人员正在参保的险种//////////////
  	function getPersonRegSuccess(response){
  		var aaz001 = 0;
  		var addStore = Ext.getCmp('list').store;
			var addData = Array(response.data.length);
			var s=0;
			var s1=0;
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz159 = response.data[i].aaz159;
			
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.aae030_str=response.data[i].aae030;
				addData[i].data.aic001=response.data[i].aic001;
				addData[i].data.aac033_str=response.data[i].aac033;
				addData[i].data.aae206_str=response.data[i].aae206;
				addData[i].data.eac070=response.data[i].eac070;
				addData[i].data.aac008=response.data[i].aac008;
				addData[i].data.aab050_str=response.data[i].aab050.toString();
				addData[i].data.aac001=response.data[i].aac001;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz001 = response.data[i].aaz001;
				if(response.data[i].aae140=="12"){
					aaz001 = response.data[i].aaz001;
				}
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				var ezd0011=response.data[i].ezd001;	
				if(ezd0011==''){
					addData[i].data.ezd001="00";
				}else{
					addData[i].data.ezd001 = ezd0011;
				}
				addData[i].data.aic020=response.data[i].aic020;
				addData[i].data.aac031=response.data[i].aac031;
				if(response.data[i].aac008=="1"){
					if(response.data[i].aac031=="1" ){
						addData[i].data.flag1="1";
					}else {
						addData[i].data.flag1="0";
					}
				}
					if(response.data[i].aae140=="13"){s=1};
					if((response.data[i].aae140=="11"||response.data[i].aae140=="10")&&response.data[i].aac008!="4"){s1=1;}//判断人员能否参保
					//alert(response.data[i].aae140);
					//alert(response.data[i].aac008);
			}
			
				addStore.removeAll();
			addStore.add(addData);
		
		if(aaz001 != null && aaz001 != "" && aaz001 != "0"){
			getAab001(aaz001,getAab001Succ,null);
		}
  	}
  
  function 	getAab001Succ(response){
  	document.all.aab001.value = response.data;
  	aab001Change();
  }
  	
  	var aaz001_find;
function getUnitsInsureInfo(response){
		
	 var addStore2 = Ext.getCmp('list3').store;
    	 addStore2.removeAll();
     	aaz001_find=response.data.aaz001;
     
        document.all.aab001.value=response.data.aab001;
        document.all.aaz001_1.value=aaz001_find;
        
            if(aaz001_find=='' || aaz001_find==null){
        	alert("请先填写单位！");
        	return;
        }
        
        checkaaz001_bzd(aaz001_find,checkSuccess,null);
     }
     
 function checkSuccess(response){
   		var eab026=response.data.eab026;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return;
   		}
   		var eab014=response.data.eab014;
   		var aaa121=document.all.aaa121.value;
   		if(aaa121=="A20067"){
   			if(eab014!="3"){
   				alert("该单位不是被征地单位");
   			}else{
   				var eac066=document.all.eac066.value;
   				var time = document.all.aae035_str.value;
				var aae035=time.substring(0, 4) + time.substring(5,7) ;	
   				getUnits(aaz001_find,eac066,aae035,getUnitsSuccess,null); 
   			}
   		}else if(aaa121=="T20098"){
   			if(eab014!="2"){
   				alert("该单位不是居保单位");
   			}else{
   				var eac066=document.all.eac066_1.value;
   				getJBUnits(aaz001_find,eac066,getJBUnitsSuccess,null);
   			}
   		}else if(aaa121=="A20109"){
   			if(eab014!="5"){
   				alert("该单位不是农婚知青单位");
   			}else{
   				var eac066=document.all.eac066_2.value;
   				getNHZQUnits(aaz001_find,eac066,getUnitsSuccess,null);
   			}
   		}
   		
}



 function getJBUnitsSuccess(response){
     	if(response.data!=null){
     		//var aac013=document.all.hkxz.value;
     	var addStore = Ext.getCmp('list3').store;
			var addData = Array(response.data.length);
			var i;
			
			for (i = 0; i < response.data.length; i++) {
			
//				if(aac013=="3" && response.data[i].aaz289!="1202" && response.data[i].aaz289!="11702")
//				{alert(response.data.length);
				addData[i] = new Ext.data.Record({});
//				addData[i].data.check =true;
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;
				addData[i].data.ezd001 = response.data[i].ezd001;
				//addData[i].data.aac013 = aac013;
				addData[i].data.aae180_upper = response.data[i].aae180_upper;
				addData[i].data.aae180_lower = response.data[i].aae180_lower;
				if(parseFloat(response.data[i].aae180_upper)==parseFloat(response.data[i].aae180_lower)){
					addData[i].data.aic020 =response.data[i].aae180_upper ;
				}else{
					addData[i].data.aic020 =0;
				}
			
			
			}
			addStore.removeAll();
			addStore.add(addData);
			
     	}else{
     		alert("该单位未参加险种");
   			return false;
     	}
    		
    }
    function clear(){
     	odin.reset();
     }
     function compute(){}
     function query(){}
     
     
      function save(){
      	
      		odin.getGridJsonData("list3");
      	
      	odin.submit(document.paygradechangsform,doSuccess,null);
      }
      
      
      
function doSuccess(response){
	alert("保存成功！");
	
		if( response.data > 0){
  			var reportcode = "JX" + response.data;
  			odin.billPrint(reportcode,"","",true);
  		}
	
  	odin.reset();
}



        function aftercheckAic020(e){
    	var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
	    var column = e.column;
	    var columnData = grid.store.getAt(column);
	    var rowData=grid.store.getAt(row);
		var aic020=rowData.get("aic020");
    	var aae180_lower=rowData.get("aae180_lower");
    	var aae180_upper=rowData.get("aae180_upper");
    	if(aae180_upper>aic020 && aic020>aae180_lower){
			rowData.set("aic020",aic020);
		}else if(aic020<aae180_lower){
			rowData.set("aic020",aae180_lower);
		}else if(aae180_upper<aic020){
			rowData.set("aic020",aae180_upper);
		}
    }
      //检查居保险种是否允许参加
    function checkJBclick(rowIndex,colIndex,dataIndex,grid){
	
	
    	var check=Ext.getCmp("list3").store.data.itemAt(rowIndex).get("check");
    	if(check){
    		var aaz001=aaz001_find;
    		var eac066=document.all.eac066_1.value;
    		var addStore = Ext.getCmp('list3').store;
    	//alert(aac013);
    	if(aac013=="3"){
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("check",false);
		}
		/*if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1201"||Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1202"||Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1203"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1701"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}*/
		if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1201"){
				Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
				for(var q=0;q<addStore.data.length;q++){
			if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1701"){
				Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
			}
	
			}
			
		}
		if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1202"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1702"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
		if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1203"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1703"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
		
		if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1204"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1704"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
		
    	}	
    	if(aac013=="2"){
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("check",false);
		}
		if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1201"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1701"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
			if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1202"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1702"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
			if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1203"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1703"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
		if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1204"){
			Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			for(var q=0;q<addStore.data.length;q++){
		if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1704"){
			Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		}

		}
			
		}
		
    	}	
    	
    	
    		if(aac001!=null&&aac001!=""){
    			
    			var listStore=Ext.getCmp("list3").store;
		    	var saveData = new Array(); 
		    	var j=0;   
		    	
		    	
		 		for(var i=0;i<listStore.data.length;i++){  
		 			var check = listStore.data.itemAt(i).get('check');
		    		if(check==true){
			    		saveData[j]={};
			    		saveData[j].check=listStore.data.itemAt(i).get("check");
			    		saveData[j].aae140=listStore.data.itemAt(i).get("aae140");
			    		saveData[j].ezd001=listStore.data.itemAt(i).get("ezd001");
			    		saveData[j].aaz289=listStore.data.itemAt(i).get("aaz289");
			    		saveData[j].eac086=listStore.data.itemAt(i).get("eac086");
			    		j++;	
			  		}
		 		}			
		    	var list3Data = Ext.util.JSON.encode(saveData);//把数组打包成json
    			
    			checkPersonInsuer(aaz001,aac001,list3Data,eac066,checkPersonInsuerSuccess,null);
    		}else{
    			alert("请先输入人员");
    		}
    		  
    	}
    	
    	
    }
    
    //检查人员险种成功后
    function checkPersonInsuerSuccess(){
    	
    }
  function aac013change(){
    	var addStore = Ext.getCmp('list3').store;
    	if(addStore.data.length>0){
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("check",false);
			if(document.all.hkxz.value=="3"&&(addStore.data.itemAt(i).get('aaz289')=="1201"||addStore.data.itemAt(i).get('aaz289')=="1701")){
				
			addStore.data.itemAt(i).set("check",true);}
			if(document.all.hkxz.value=="2"&&(addStore.data.itemAt(i).get('aaz289')=="1202"||addStore.data.itemAt(i).get('aaz289')=="1702")){
				
			addStore.data.itemAt(i).set("check",true);}
		}
    	}	
	
    }

