  	////////////控制日期格式////////////
 function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}
  
 //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  var aac050=document.all.aac050.value;
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
		if(aac050=="01"){
		   odin.setSelectValue("aae160",'15');
		}else{
		   odin.setSelectValue("aae160",'20');
		}
    } 
  
     function cxjbchang(){

		Ext.getCmp('grid3').show();
   }
  
  var aac001;
  var flagg;
  function checkPersonInfo(record){
	var ac01Store=Ext.getCmp("list").store;
	ac01Store.removeAll();

    	aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		
			getPersonReg(aac001,getPersonRegSuccess,null);	
			getPersonJbInfo(aac001,findInfoSuccess,null);
			getJBdjcx(aac001,JBcxSuccess,null); 
				var aaa121=document.all.aaa121.value;
		 if(aaa121=="A20069"){
					checkAc43Aae140(aac001,"12",checkAc43Aae140Success,null);
				}
    }
  
  function JBcxSuccess(response)
  {
  	if(response.data==false){
  		alert("不能重复登记，请处理后再进行操作！");
  		odin.reset();}
  }

  

  
  function checkAc43Aae140Success(response){
  			var aaa121=document.all.aaa121.value;
//  			alert(respose.data);
  			if(!response.data){
  				if(aaa121=="A20067"){
  					alert("该人员已经参加过一次被征地养老！");
  					odin.reset();
  				}else if(aaa121=="A20109"){
  					alert("该人员已经参加过一次农婚知青养老！");
  					odin.reset();
  				}else if(aaa121=="A20069"){
					 alert("该人员已经参加过一次城乡居保养老！");
  					 odin.reset();
				}
  			}
  			
  }
  
  
  function findInfoSuccess(response){
  	odin.setSelectValue('aab301',response.data.aab301);
	 		odin.loadDataForSelectStore('eab009','EAB009',response.data.aab301,null,true);
	 		odin.setSelectValue('eab009',response.data.eab009);
	 		odin.loadDataForSelectStore('eab030','EAB030',response.data.eab009,null,true);
	 		odin.setSelectValue('eab030',response.data.eab030);
	 		odin.loadDataForSelectStore('eac068','EAC068',response.data.eac068,null,true);
	 		odin.setSelectValue('eac068',response.data.eac068);
		
 		document.all.eac101.value=response.data.eac101;
 		
 		document.all.aae006.value=response.data.aae006;
	 		
//	 		if(response.data.aae147!="1"){
// 			
//	 			alert("该人员非本统筹地区");
//	 			odin.reset();
//	 		}
	 		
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
   		}else if(aaa121=="A20069"){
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

 
    
    function bzdchang(){
    	document.getElementById("aaa").style.display=""; 
		document.getElementById("bbb").style.display="none";
		document.getElementById("ccc").style.display="none"; 
		
		 Ext.getCmp('list2grid').show();
		 Ext.getCmp('grid3').hide();
    }
   

   
   function nhzqchang(){
   		document.getElementById("aaa").style.display="none"; 
		document.getElementById("bbb").style.display="none";
		document.getElementById("ccc").style.display="";
		Ext.getCmp('list2grid').show();
		Ext.getCmp('grid3').hide();
   }
    
    function findBZDUnits(){
    	getUnitsInfo('3',findUnitsSuccess,findUnitsFail);
    }
    
    function findJBUnits(){
    	getUnitsInfo('2',findJBUnitsSuccess,findUnitsFail);
    }
    
   function findNHZQUnits(){
   		getUnitsInfo('5',findNHZQUnitsSuccess,findUnitsFail);
   }
    
     function findUnitsFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
	
	function findUnitstwo(){
		 var aaz001=document.all.aab004.value;
		 document.all.aaz001.value=aaz001;
		 var eac066=document.all.eac066.value;
		 var eac066_1=document.all.eac066_1.value;
		 var eac066_2=document.all.eac066_2.value;
		 if(eac066!=''){
		 	var time = document.all.aae035_str.value;
			var aae035=time.substring(0, 4) + time.substring(5,7) ;	
		 	getUnits(aaz001,eac066,aae035,getUnitsSuccess,null);
		 }else if(eac066_1!=''){
		 	getJBUnits(aaz001,eac066_1,getJBUnitsSuccess,null);	
		 }else if(eac066_2!=''){
		 	 getNHZQUnits(aaz001,eac066_2,getUnitsSuccess,null);
		 }	
	}
	
	function findNHZQUnitsSuccess(response){
		odin.reSetSelectData('aab004',response.data);
		odin.setSelectValue('aab004',response.data[0].value);
		document.all.aaz001.value=response.data[0].key;
		var aaz001=document.all.aaz001.value;
		var eac066=document.all.eac066_2.value;
		getNHZQUnits(aaz001,eac066,getUnitsSuccess,null);
	}
	
	function findJBUnitsSuccess(response){
		odin.reSetSelectData('aab004',response.data);
		odin.setSelectValue('aab004',response.data[0].value);
		document.all.aaz001.value=response.data[0].key;
		var aaz001=document.all.aaz001.value;
		var eac066=document.all.eac066_1.value;
		getJBUnits(aaz001,eac066,getJBUnitsSuccess,null);
	}
	
	function findUnitsSuccess(response){
		odin.reSetSelectData('aab004',response.data);
		odin.setSelectValue('aab004',response.data[0].value);
		document.all.aaz001.value=response.data[0].key;
		var aaz001=document.all.aaz001.value;
		var eac066=document.all.eac066.value;
		var time = document.all.aae035_str.value;
		var aae035=time.substring(0, 4) + time.substring(5,7) ;		
		getUnits(aaz001,eac066,aae035,getUnitsSuccess,null);
	}
    
function getUnitsSuccess(response){
   	if(response.data!=null){
   		var addStore = Ext.getCmp('list2').store;
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.aae180_upper = response.data[i].aae180_upper;
				addData[i].data.aae180_lower = response.data[i].aae180_lower;
			}
			addStore.removeAll();
			addStore.add(addData);
   	}else{
   		alert("该单位未参加险种");
   		return false;
   	}
     	
}
    
     function getJBUnitsSuccess(response){
     	if(response.data!=null){
     		var aac013=document.all.hkxz.value;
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
				addData[i].data.aac013 = aac013;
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
			aac013change();
     	}else{
     		alert("该单位未参加险种");
   			return false;
     	}
    		
    }
    
    //////////////得到人员正在参保的险种//////////////
  	function getPersonRegSuccess(response){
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
					//if(response.data[i].aae140=="13"){s=1};// wangc 
					if(response.data[i].aae140=="16"){s=2};
					//if((response.data[i].aae140=="11"||response.data[i].aae140=="10")&&response.data[i].aac008!="4"){s1=1;} //判断人员能否参保 wangc 
					//alert(response.data[i].aae140);
					//alert(response.data[i].aac008);
			}
			
				addStore.removeAll();
			addStore.add(addData);
		
			if(s==1){
				alert("该人员是被征地人员");
				flagg=1;
				}
				if(s==2){
				alert("该人员是农婚知青人员");
				flagg=1;
				}
			if(s1==1){
				alert("该人员参加了企业养老或事业养老");
			//odin.reset();
			}
  	}
  	
  	     //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     
     	var aaa121 = document.all.aaa121.value;
     	
		var gridData=readExcel("12");
	
 		var ac01Store=Ext.getCmp("ac01").store;
 		
  		var ac01Data=new Array();
  		var date=new Date();
  			
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true; 
                ac01Data[i].data.aac003=gridData[i][0];//姓名
	  			ac01Data[i].data.aae135=gridData[i][1];//身份证	  			
	  			ac01Data[i].data.aac013=gridData[i][2];//户口性质
	  			ac01Data[i].data.eac068=gridData[i][3];//居保人员类别
	  			ac01Data[i].data.aaz289=gridData[i][4];//缴费档次
	  			ac01Data[i].data.aab001=gridData[i][5];//单位编码
	  			ac01Data[i].data.aab301=gridData[i][6];//行政区代码
	  			ac01Data[i].data.eab009=gridData[i][7];//街道
	  			ac01Data[i].data.eab030=gridData[i][8];//社区
	  			ac01Data[i].data.aae006=gridData[i][9];//地址
	  			ac01Data[i].data.eac101=gridData[i][10];//联系方式
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonBatchInsureInfo(ac01Json,aaa121,checkPersonBatchInsureSuccess,null);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ac01Data[i] = new Ext.data.Record(response.data[i]);
//            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
//            ac01Data[i].data.aac003=response.data[i].aac003;//姓名
//  			ac01Data[i].data.aae135=response.data[i].aae135;//身份证
//  			ac01Data[i].data.aac007=response.data[i].aac007;//参加工作日期
//  			ac01Data[i].data.aac013=response.data[i].aac013;//用工性质
//  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
    
    function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
    	if(document.all.aaa121.value=="A20067"){
    		var check=Ext.getCmp("list2").store.data.itemAt(rowIndex).get("check");
	    	var aae140_units=Ext.getCmp("list2").store.data.itemAt(rowIndex).get("aae140");
	    	var flag = false;
	    	if(check){
	    		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","2");//新参保
	    		var personStore=Ext.getCmp("list").store;
	    		for(var i=0;i<personStore.data.length;i++){ 
	    			var aac008_person = personStore.data.itemAt(i).get('aac008');
	    		  	var aac031_person = personStore.data.itemAt(i).get('aac031');
	    		  	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
	    		    var aae140_person = personStore.data.itemAt(i).get('aae140');
//	    		  	if((aae140_person=='10' || aae140_person=='11'||aae140_person=='12'||aae140_person=='14'||aae140_person=='15'||aae140_person=='16')&&aac008_person=='1'){
//	    		  	 	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
//				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","0");//已经在参保缴费的
//	    		  	 	alert("该人员已经参加过其他养老险种不能再参加被征地养老");
//	    		  	 	return;
//	    		  	 }else 
					if(aae140_units == aae140_person){
			    		flag = true;
			    		break;	
			    	}
	    		 }
	    		 if(flag){
	    		  	if(aac008_person=="1"&&(aac031_person=="1"||aac031_person=="2")){
	    		  		alert("该人员已经参加过被征地险种！");
	    		  		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","0");//已经在参保缴费的
	    		  		return;
	    		  	}else if(aac008_person=="1"&&(aac031_person!="1"&&aac031_person!="2")){
	    		  		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","1");//新参保
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("aaz159",aaz159_person);
	    		  	}else if(aac008_person=="1"){
	    		  		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","2");//新参保
	    		  	}
	    		 }
	    	}
		}else if(document.all.aaa121.value=="A20109"){
    		var check = Ext.getCmp("list2").store.data.itemAt(rowIndex).get("check");
	    	var aae140_units=Ext.getCmp("list2").store.data.itemAt(rowIndex).get("aae140");
	    	var flag=false;
	    	if(check){
    			Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","2");//新参保
    		    var personStore=Ext.getCmp("list").store;
    		    for(var i=0;i<personStore.data.length;i++){ 
    		  		var aac008_person = personStore.data.itemAt(i).get('aac008');
    		  	 	var aac031_person = personStore.data.itemAt(i).get('aac031');
    		  	 	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
    		  	    var aae140_person = personStore.data.itemAt(i).get('aae140');
    		  	    if(aae140_units == aae140_person){
		    			flag=true;
		    			break;	
		    		}
    		  	}
    		  if(flag){
    		  	 if(aac008_person=="1"&&(aac031_person=="1"||aac031_person=="2")){
    		  		alert("该人员已经参加过农婚知青险种！");
    		  		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
			    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","0");//已经在参保缴费的
    		  		return;
    		  	 }else if(aac008_person=="1"&&(aac031_person!="1"&&aac031_person!="2")){
	    		  		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","1");//新参保
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("aaz159",aaz159_person);
	    		 }else if(aac008_person=="1"){
	    		  		Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
				    	Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","2");//新参保
	    		 }
    		  }
    		}
    	}	
    }
    ///////居保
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
    	    if(document.all.hkxz.value=="3"){//农村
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
		      if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1205"){
			    Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			    for(var q=0;q<addStore.data.length;q++){
		          if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1705"){
			        Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		          }

		        }
			
		      }
		
    	   }	
    	   if(document.all.hkxz.value=="2"){//城镇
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
		     if(Ext.getCmp("list3").store.data.itemAt(rowIndex).get("aaz289")=="1205"){
			   Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);
			   for(var q=0;q<addStore.data.length;q++){
		         if(Ext.getCmp("list3").store.data.itemAt(q).get("aaz289")=="1705"){
			       Ext.getCmp("list3").store.data.itemAt(q).set("check",true);
		         }

		       }
		     }
    	}	
    	if(flagg==1){
    		/*被征地人员可以修改了
    		for(var i=0;i<addStore.data.length;i++){
				addStore.data.itemAt(i).set("check",false);
			}
			Ext.getCmp("list3").store.data.itemAt(3).set("check",true);
			//Ext.getCmp("list3").store.data.itemAt(7).set("check",true);
			Ext.getCmp("list3").store.data.itemAt(8).set("check",true);
			*/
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
    
    
    
    
    
    function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
     
  function checkaae035(){
 	var time = document.all.aae035_str.value;
 	var time1=time.replace(/\s|\-/g, "");//去掉所有空格及"-"

 
     	var data=SysParam.opym.format('Ym');
     	if(time1>data){
     		alert("变动时间大于经办时间");
     		document.all.aae035_str.value=data;
				return;
     	}else{
     		document.all.aae035_str.value=time1.substring(0,4)+'-'+time1.substring(4,6);
     	}
 }
     
     function save(){
     	
     	var aaa121=document.all.aaa121.value;
     	var time = document.all.aae035_str.value;
     	var eab009_s=document.all.eab009.value;
     	var eab030_s=document.all.eab030.value;
		document.all.aae035.value =time ;			
//     	var data=SysParam.opym.format('Ym');
//     	if(aae035_time>data){
//     		alert("变动时间大于经办时间");
//				return;
//     	}
     		
      	odin.ext.getCmp('list3').stopEditing(); 
      	odin.getGridJsonData("list3");
      	odin.getGridJsonData("ac01");
     
  		
  		var list3Store=Ext.getCmp("list3").store;
  var ac01Store=Ext.getCmp("ac01").store;
  	
  		if(list3Store.data.length==0&&ac01Store.data.length==0){
  			alert("没有增加的险种，请不要点击保存");
  			return false;
  		}
if(document.all.aab301.value==""&&ac01Store.data.length==0){
  		alert("请选择所属社区/村");
  		return false;
  	}
  		if(eab009_s==""&&ac01Store.data.length==0){
  		alert("请选择所属镇/街道");
  		return false;
  	}
  	if(document.all.eac068.value==""&&ac01Store.data.length==0){
  		alert("请选择人员类别");
  		return false;
  	}
  		if(eab030_s==""&&ac01Store.data.length==0){
  		alert("请选择所属社区/村");
  		return false;
  	}
  
		var s=0;
		for (var i=0;i<list3Store.data.length;i++){
			if(list3Store.data.itemAt(i).get("check")==null || list3Store.data.itemAt(i).get("check")==false || list3Store.data.itemAt(i).get("check")=="0"){
				s=0;
			}else{
				s=1;
				break;
			}
		}
		if(aaa121=="A20069"){
			if(s==0&&ac01Store.data.length==0){
				alert("没有选择增加的险种，请不要点击保存");
  				return false;
			}
		}
     	odin.submit(document.newpeopleForm,saveSuccess,saveFail);

     }
     
      function saveSuccess(response){
   		alert('保存成功');
   		if( response.data > 0){
   			var reportcode = "JX" + response.data;
   			odin.billPrint(reportcode,"","",true);
   		}
   		odin.reset();
    }
    
     function saveFail(response){

    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    function seteaa082(){
    	var data=SysParam.opym;
		document.all.eaa083.value=data.format('Ym');
    }
    
    function checkeaa082(){
    	var eaa082=document.all.eaa082.value;
    	var eaa083=document.all.eaa083.value;
    	var data=SysParam.opym;
		var time=data.format('Ym');
    	if(eaa082>time){
    		alert("开始年月不能大于当前年月");
    		document.all.eaa082.value=time;
    		return ;
    	}
    	if(eaa083!=''){
    		if(eaa082>eaa083){
    			alert("开始年月不能大于结束年月");
    			document.all.eaa083.value='';
    			return ;
    		}
    	}
    }
    
    function checkeaa083(){
    	var eaa083=document.all.eaa083.value;
    	var eaa082=document.all.eaa082.value;
    	if(eaa083<eaa082){
    		alert("结束年月不能小于开始年月");
    		document.all.eaa083.value='';
    		return ;
    	}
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
		if(flagg==1){
    		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("check",false);
		}
		Ext.getCmp("list3").store.data.itemAt(3).set("check",true);
		//Ext.getCmp("list3").store.data.itemAt(7).set("check",true);
		Ext.getCmp("list3").store.data.itemAt(8).set("check",true);
    	}
    }
    
   function getEab009(){
   	var eab009,eab030;
// 	 odin.setSelectValue("eab009",null);
// 	 clearEab009();
// 	  odin.setSelectValue("eab030",null);
// 	clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	var eab030;
//	 odin.setSelectValue("eab030",null);
//	clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

