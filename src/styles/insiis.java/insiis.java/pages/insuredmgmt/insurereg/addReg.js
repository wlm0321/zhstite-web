 ////////////校验人员的基本信息///////////
    var aac001,eac066,aac013;
   	 var documpute = true; 
  function setAic020(){ 
  	 setAic020Value(setAic020ValueSuccess,null);
  }

  function setAic020ValueSuccess(response){
  	var aic020=response.data;
  	document.all.aic020.value=Math.round(aic020);
  }
    
    function checkPersonInfo(record){
    	 document.all.flag0.value='';

    	document.all.aaz001.value='';
    	document.all.aab004.value='';
    	document.all.aab001.value='';
       	var addStore1 = Ext.getCmp('list').store;
    	 addStore1.removeAll();
    	  var addStore2 = Ext.getCmp('list2').store;
    	 addStore2.removeAll();
    	 
  	    aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		document.all.aac007.value=record.aac007;
  		document.all.aae135.value=record.aae135;
  		
  		//alert(record.aaa029);
  		document.all.aaa029.value=record.aaa029;
  		getInsureInfo(aac001,getInsureInfoSucc,getInsureInfoFail);
  		if(aac001!=""){ 
			 getPersonnelShuXing(aac001,checkPersonInfoSuccess,checkPersonInsuStateFail);	 
			 checkInsure(aac001,checkInsureSuccess,null);
			 getInjury(aac001,getInjurySucc,null);	
			 checkJBInsure(aac001,checkJBInsureSuccess,null);
		}  	
		
  	}
 function getInsureInfoSucc(response){
 	if(response.data!=""){
 	alert(response.data);
 	}
 }
 function getInsureInfoFail(){
 alert("失败");
 }
 function checkInsureSuccess(response){
 	if(!response.data){
 		odin.confirm("该人员这个月参加了领取失业金医保请先减少，是否还要继续参保?",check90);
 	}
 }
 function getInjurySucc(response){
	if(response.data==true)
		alert("请先减少单独工伤险种，在做增加!");
}

 function checkJBInsureSuccess(response){
 	//alert(response.data);
 	if(response.data){
 		odin.confirm("该人员当前状态为居保在保，先做居保人员终止后再做职保参保！",null);
 	}
 }
 
  function check90(btn){
		if(btn!="ok"){
			odin.reset();
		}
	 }	
 
 	
 function checkPersonInfoSuccess(response){ 
 	var aac001 = document.all.aac001.value;	
 	
	if(response.data.eac077==null||response.data.eac077==''){
		var a="0";
		odin.setSelectValue('eac077',a);
	}else{
		odin.setSelectValue('eac077',response.data.eac077) ;
	}
	if(response.data.eac125==null||response.data.eac125==''){
		var a="0";
		odin.setSelectValue('eac125',a);
	}else{
		odin.setSelectValue('eac125',response.data.eac125) ;
	}
	 if(response.data.eac147==null||response.data.eac147==''){
		var a="0";
		odin.setSelectValue('eac147',a);
	}else{
		odin.setSelectValue('eac147',response.data.eac147) ;
	}
	if(response.data.eac148==null||response.data.eac148==''){
		var a="0";
		odin.setSelectValue('eac148',a);
	}else{
		odin.setSelectValue('eac148',response.data.eac148) ;
	}
	if(response.data.eac122==null||response.data.eac122==''){
		var a="0";
		odin.setSelectValue('eac122',a);
	}else{
		odin.setSelectValue('eac122',response.data.eac122) ;
	}
	if(response.data.eac122==null||response.data.eac122!=''){
		odin.setSelectValue('aac012',response.data.aac012);
	}
	if(document.all.eac122.value=="0"){
		var aac004=response.data.aac004;
  		var aac006=response.data.aac006;
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		var nl=parseInt(parseInt(today)-parseInt(birth));
  		if(aac004=="1"){
  			if(parseInt(nl)>21600){
  				odin.confirm("该人员到了退休年龄，是否还继续做参保?",check10);
  				//alert("该人员到了退休年龄,不能继续做参保!");
  				//odin.reset();
  			}
  		}else if(aac004=="2"){
  			if(parseInt(nl)>18000){
  				odin.confirm("该人员到了退休年龄，是否还继续做参保?",check10);
  				//alert("该人员到了退休年龄,不能继续做参保!");
  				//odin.reset();
  			}
  		}
	}
	
	document.all.eac101.value=response.data.eac101;
	document.all.aae006.value=response.data.aae006;
	if(response.data.aae005!=null&&response.data.aae005!=''){
		var lenghts=response.data.aae005.length;
		if(lenghts>11){
						document.all.aae005_1.value=response.data.aae005.toString().substring(0,4);
			document.all.aae005_2.value=response.data.aae005.toString().substring(4,lenghts);
		}else{
			document.all.aae005_2.value=response.data.aae005;
		}
	}
	
	
	
	
	if(response.data.eac075==null||response.data.eac075==''){
		odin.setSelectValue('eac075','0');
		document.all.flag0.value="0";//0表示之前其公务员标志就是否；1表示其之前的公务标志不是否
	}else{
		odin.setSelectValue('eac075',response.data.eac075) ;
		if(response.data.eac075!=0){
			document.all.flag0.value="1";
		}
		
	}
	getPersonReg(aac001,getPersonRegSuccess,null);	
	if(response.data.eac151==null||response.data.eac151==''){
		var a="";
		odin.setSelectValue('eac151',a);
	}else{
		odin.setSelectValue('eac151',response.data.eac151) ;
	}	
}
  	
  	
  	
  	 function check10(btn){
		if(btn!="ok"){
			odin.reset();
		}else{
			odin.setSelectValue('eac122',"1");
		}
	 }	
  	
  	//////////////得到人员正在参保的险种//////////////
  	function getPersonRegSuccess(response){
  		var s=0;
  		var addStore = Ext.getCmp('list').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
					addData[i].data.lasttime = response.data[i].lasttime;
				addData[i].data.aae030_str=response.data[i].aae030;
				addData[i].data.aic001=response.data[i].aic001;
				addData[i].data.aac033_str=response.data[i].aac033;
				addData[i].data.eac070=response.data[i].eac070;
				addData[i].data.aac008=response.data[i].aac008;
				if(response.data[i].aac008=="1"){
					s=1;
				}
				addData[i].data.aab050_str=response.data[i].aab050.toString();
				addData[i].data.aac001=response.data[i].aac001;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.aac013 = response.data[i].aac013;
				addData[i].data.aab004 = response.data[i].aab004;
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
				if(response.data[i].aac008="1"){
					if(response.data[i].aac031="1" ){
						addData[i].data.flag1="1";
					}else {
						addData[i].data.flag1="0";
					}
				}
			}
			addStore.removeAll();
			addStore.add(addData);
			
			if(s==1){
				odin.setSelectValue("aac050","02");
	  			odin.loadDataForSelectStore('aae160','AAE160',"02",null);
	  			odin.setSelectValue("aae160","20");
			}
			
		}else{
			addStore.removeAll();
		}
  	}
  	
  	
 


     
     
     
  	
  	////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}
 	 
 	function checkPersonInsuStateFail(response){
  	      odin.showErrorMessage(response);
  	     //odin.reset();
  	}
  	
  


///////////////////////激活荣誉时间///////////////////////////
//
//function fiterAac054(){	  
//	  var aaa154=document.all.aaa154.value;
//	  if(aaa154=="000" ){
//	  	document.all.aac054_str.value="1900-01";
//	  	odin.ext.getCmp('aac054_str').disable();
//	  }else{
//	  	odin.ext.getCmp('aac054_str').enable();
//	  }	
//	}


	function addaac013(response){
		var aac013=document.all.aac013.value;
		var i;
		var addDate=Ext.getCmp('list2').store;
		for(i=0;i<addDate.data.length; i++){
			addDate.data.itemAt(i).set("aac013",aac013);
			if(aac013=="2"){
			if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
					if(addDate.data.itemAt(i).get("aaz289")=="5003"){
						addDate.data.itemAt(i).set("check",true);
					}
			}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==true){
					if(addDate.data.itemAt(i).get("aaz289")=="5002"){
						addDate.data.itemAt(i).set("check",false);
					}
				}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
					if(addDate.data.itemAt(i).get("aaz289")=="5001"){
						addDate.data.itemAt(i).set("check",true);
					}
				}
			}else if(aac013=="3"){
			if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
					if(addDate.data.itemAt(i).get("aaz289")=="5003"){
						addDate.data.itemAt(i).set("check",true);
					}
				}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==true){
					if(addDate.data.itemAt(i).get("aaz289")=="5001"){
						addDate.data.itemAt(i).set("check",false);
					}
				}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
					if(addDate.data.itemAt(i).get("aaz289")=="5002"){
						addDate.data.itemAt(i).set("check",true);
					}
				}
			}
		}
	}
	

	
	
	function aic020check(response){
		var i;
		var aic020=document.all.aic020.value;
		var addDate=Ext.getCmp('list2').store;
		for(i=0;i<addDate.data.length; i++){
				var aae180_upper=addDate.data.itemAt(i).get("aae180_upper");
				var aae180_lower=addDate.data.itemAt(i).get("aae180_lower");
				var aae140=addDate.data.itemAt(i).get("aae140");
				if(aae180_upper>aic020 && aic020>aae180_lower){
					//alert(Math.round(aic020*1.0/10)*10);
					addDate.data.itemAt(i).set("aic020",Math.ceil(aic020));
					if(aae140 == "10" || aae140 == "11"){
						document.all.aic020.value=Math.ceil(aic020);
					}
					
				}else if(aic020<aae180_lower||aic020==aae180_lower){
					addDate.data.itemAt(i).set("aic020",aae180_lower);
					if(aae140 == "10" || aae140 == "11"){
						document.all.aic020.value=aae180_lower;
					}
				}else if(aae180_upper<aic020||aic020==aae180_upper){
					addDate.data.itemAt(i).set("aic020",aae180_upper);
					if(aae140 == "10" || aae140 == "11"){
						document.all.aic020.value=aae180_upper;
					}
				}
		}
     }



//
//		function getEaa023Succfun(response){
//				var eaa023=response.data;
//				 var addDate=Ext.getCmp('list2').store;
//				if(eaa023==''||eaa023==null||eaa023==0){
//					var aic020=document.all.aic020.value;
//					for(var i=0;i<addDate.data.length; i++){
//						if(addDate.data.itemAt(i).get("aae140")=='20'||addDate.data.itemAt(i).get("aae140")=='21'||addDate.data.itemAt(i).get("aae140")=='22'||addDate.data.itemAt(i).get("aae140")=='23'){
//							//getAic020ByAaz001(addDate.data.itemAt(i).get("aaz289"),getAic020Succfun,null);
//						 	var aae180_upper=addDate.data.itemAt(i).get("aae180_upper");
//							var aae180_lower=addDate.data.itemAt(i).get("aae180_lower");
//							if(aae180_upper>aic020 && aic020>aae180_lower){
//								addDate.data.itemAt(i).set("aic020",aic020);
//							}else if(aic020<aae180_lower){
//								addDate.data.itemAt(i).set("aic020",aae180_lower);
//							}else if(aae180_upper<aic020){
//								addDate.data.itemAt(i).set("aic020",aae180_upper);
//							}
//						}
//					}
//				}else{
//					for(var i=0;i<addDate.data.length; i++){
//						if(addDate.data.itemAt(i).get("aae140")=='20'||addDate.data.itemAt(i).get("aae140")=='21'||addDate.data.itemAt(i).get("aae140")=='22'||addDate.data.itemAt(i).get("aae140")=='23'){
//							 addDate.data.itemAt(i).set("aic020",eaa023);
//						}
//					}
//				}
//		}
		
function aic020changes(e){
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
	}else if(aic020<aae180_lower||aic020==aae180_lower){
		rowData.set("aic020",aae180_lower);
	}else if(aae180_upper<aic020||aae180_upper==aic020){
		rowData.set("aic020",aae180_upper);
	}
	
	var time_new=rowData.get("alerttime");
	var data=SysParam.opym;
	var systime=data;
	if(time_new>systime){
		alert("险种的变更时间大于当前业务时间");
		rowData.set("alerttime",systime);
		return ;
	}
	var aac007=document.all.aac007.value;
	aac007=aac007.replace(/\s|\-/g, "");
	aac007=(aac007.toString()).substring(0,6);
	if(time_new<aac007){
		alert("险种的变更时间不能小于参加工作时间");
		rowData.set("alerttime",systime);
		return ;
	}
	var aac001_time=document.all.aac001.value;
	var aae140_time=rowData.get("aae140");
	findcuttime(aac001_time,aae140_time,findcuttimeSuccfun,null);
	
		
		
	}


function findcuttimeSuccfun(response){
			var cuttime=response.data;
			var newtime=document.all.aae035_str.value;
			if(cuttime!=null||cuttime!=0){
				if(newtime<cuttime){
					alert("参保时间必须大于等于最后一次减少时间"+cuttime);
			rowData.set("alerttime",systime);
				return;
				}
			}
			
			
//			var i;
//			var addDate=Ext.getCmp('list2').store;
//			for(i=0;i<addDate.data.length; i++){
//				var aae140=addDate.data.itemAt(i).get("aae140");
//				//当自谋职业（aab001=997000 aaz001=1169）参保登记是，养老保险变更时间可以往前变更，医保只能是当月
//				if((aae140=="20" || aae140=="21") && aaz001_units=="1169" ){
//					addDate.data.itemAt(i).set("alerttime",SysParam.opym);
//				}
//				//当个体工商户（aab001=997001 aaz001=3689）参保登记是，养老和医保只能是当月，不能往前变更时间
//				if((aae140=="10" || aae140=="20" || aae140=="21") && aaz001_units=="3689" ){
//					addDate.data.itemAt(i).set("alerttime",SysParam.opym);
//				}
//			}
			
			
		}


 function changes(e){
 	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
	if(rowData.get("aae140")=='20'||rowData.get("aae140")=='21'||rowData.get("aae140")=='22'||rowData.get("aae140")=='23'){
    	if(column==15){
    		var aic020=document.all.aic020.value;
	   		if(rowData.get("aic020")==aic020){
	   			 e.cancel = false;
	   		}else{
	   			e.cancel=true;
	   		}	
	   }
    }
 }





	 var aaz001_units;


function getUnitsInsureInfo(){
  	    var aac001=document.all.aac001.value;
  	    if(aac001==null||aac001==""){
  		   alert("请先做人员信息的检索,再检索单位信息");
  		   odin.reset();
  		   return ;
  		}
  		
  		aaz001_units=document.all.aaz001.value;
  		checkAac001(aac001,aaz001_units,checkAac001Success,null);//判断是否在同一个业务期同一个单位做过增减变动
  		checkaaz001(aaz001_units,checkSuccess,null);
  		
     }
     
     
     function checkAac001Success(response){
     	if(!response.data){
     		odin.alert("在同一个业务期同一个单位做过增减变动!");
     	}
     }
     
     
   function checkSuccess(response){
   		var eab026=response.data.eab026;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return;
   		}
   		var aab019=response.data.aab019;
   		if(aab019=="10" || aab019=="40" ||aab019=="50"){
   			odin.setSelectValue('aac012','21');
   		}else if(aab019=="20" || aab019=="21" ||aab019=="22"||aab019=="23"||aab019=="24"){
   			odin.setSelectValue('aac012','13');
   		}else if(aab019=="30" ){
   			odin.setSelectValue('aac012','11');
   		}else if(aab019=="31" ){
   			odin.setSelectValue('aac012','12');
   		}else if(aab019=="60" ){
   			odin.setSelectValue('aac012','28');
   		}else if(aab019=="00"){
   			odin.setSelectValue('aac012','51');
   		}else if(aab019=="70"){
   			odin.setSelectValue('aac012','22');
   		}else{
   			odin.setSelectValue('aac012','21');
   		}
   		document.all.eab014.value=response.data.eab014;
   		
   		if(response.data.aaa148=="2"){
   			alert("该单位为领军人才参保单位请谨慎选择医保险种");
   		}
   		
   		eac151check();
   }
   
   

   
///////////得到参保身份///////////
function eac151check(){
	if(aaz001_units=='' || aaz001_units==null){
		alert("请先选择单位！");
		return ;
	}
	var eac147=document.all.eac147.value;
	var aac012=document.all.aac012.value;	
	var eac075=document.all.eac075.value;
	if(aac012=='91'){
		odin.setSelectValue('eac148','1');
	}else{
		odin.setSelectValue('eac148','0');
	}
	if(aac012=='90'){
		odin.setSelectValue('eac147','1');
	}else{
		if(eac147=='1'){
			odin.setSelectValue('eac147','1');
		}else{
			odin.setSelectValue('eac147','0');
		}
	}
	
	if(aac012=='11'||aac012=='12'){
		odin.setSelectValue('eac075','1');
	}else{
		if(eac075=='1'){
			odin.setSelectValue('eac075','1');
		}else{
			odin.setSelectValue('eac075','0');
		}
	}
	
	if(aac012=="23"){
		alert("该单位为领军人才参保单位请谨慎选择医保险种");
	}
	
	findEac066(aac012,findEac066Success,null); 
}

function findEac066Success(response){
	odin.reSetSelectData('eac066',response.data);
	odin.setSelectValue('eac066',response.data[0].key);
	geteac151();
}

function geteac151(){
	var eac066_units=document.all.eac066.value;
	if(eac066_units==null || eac066_units==''){
		alert("请填写参保身份！");
	}else{
	 if(eac066_units=="50" ){
	  	odin.ext.getCmp('eac151').enable();
	  }else{
	  	odin.ext.getCmp('eac151').disable();
	  }	 
	}
  	if(aaz001_units!=""){
  		var aae035=document.all.aae035_str.value;
		 getUnits(aaz001_units,eac066_units,aae035,getOrgInsureInfoSuccess,getUnitsInsureInfoFailfun);
  	}	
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
    	var eac066=document.all.eac066.value;
	 	if(eac066=="50"||eac066=="40"||eac066=="100" ){
	  		aic020=5520;
	  		document.all.aic020.value=aic020;
	  		if(document.all.aac050.value=="01"){
	  			odin.setSelectValue('aae160','14');
	  		}else if(document.all.aac050.value=="02"){
	  			odin.setSelectValue('aae160','23');
	  		}
	  	}	 
    	var data=document.all.aae035_str.value;
    	 aac013=document.all.aac013.value;
    	
     	var addStore = Ext.getCmp('list2').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check =true; 
				if(document.all.aaz001.value == 36758 && response.data[i].eaa018=='0'){
					addData[i].data.check = false; 
				}
				
				if(response.data[i].aae140=="10"||response.data[i].aae140=="11"){
					addData[i].data.alerttime=data;
				}else{
					addData[i].data.alerttime=SysParam.opym;
				}
				
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				addData[i].data.eaa018 = response.data[i].eaa018;
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.aae180_upper=response.data[i].aae180_upper;
				var aae180_upper=response.data[i].aae180_upper;
				addData[i].data.aae180_lower=response.data[i].aae180_lower;
				var aae180_lower=response.data[i].aae180_lower;
				addData[i].data.aac013 = aac013;
					if(aae180_upper > aic020 && aic020 > aae180_lower){
						addData[i].data.aic020=aic020;
					}else if(aic020 < aae180_lower||aic020 == aae180_lower){
						addData[i].data.aic020=aae180_lower;
					}else if(aae180_upper < aic020||aae180_upper == aic020){
						addData[i].data.aic020=aae180_upper;
					}
				addData[i].data.aac001 = aac001;
				addData[i].data.aic001=response.data[i].aic001;
			}
			
			addStore.removeAll();
			addStore.add(addData);
			check();
			
		}else{
			addStore.removeAll();
		}
     }
     	



function check(){
   for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
     	var check=Ext.getCmp("list2").store.data.itemAt(h).get("check");
		var aae140_units=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
		var aaz289_units=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
		var eac086_units=Ext.getCmp("list2").store.data.itemAt(h).get("eac086");
		var ezd001_units=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
		var aaz001_units=Ext.getCmp("list2").store.data.itemAt(h).get("aaz001");
		if((aae140_units=="22" ||aae140_units=="20"||aae140_units=="23")&&check==true){
			 if(aae140_units=="22"){
			 	if(document.all.eac066.value!="30"){
				 		Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
			 		Ext.getCmp("list2").store.data.itemAt(h).set("flag1","9");
				}else{
					odin.setSelectValue("eac075","1");
					Ext.getCmp("list2").store.data.itemAt(h).set("flag1","9");
				}
			 }
			 if(aae140_units=="20"){
			 		checkAae140(aac001,aae140_units,checkAae140Success,null);
			 }else{
			 //	checkAae140(aac001,aae140_units,checkAae140Success,null);
			 	checkAae140(aac001,"20",checkAae140Success,null);
			 }
			
		}
		if(aaz289_units=="2022"||aaz289_units=="2005"||aaz289_units=="2302"||
			aaz289_units=="2020"||aaz289_units=="2010"||aaz289_units=="2202"||
			aaz289_units=="2002"||aaz289_units=="2204"||aaz289_units=="2304"){
			Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
		}
     	var unitsStore=Ext.getCmp("list2").store;
	    var personStore=Ext.getCmp("list").store;
	    var flag=false;
	    if(Ext.getCmp("list2").store.data.itemAt(h).get('check')){
	    	 //先把当前行当做新增处理，在进行条件改值
		    Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
		    Ext.getCmp("list2").store.data.itemAt(h).set("flag1","2");
		    for(var i=0;i<personStore.data.length;i++){ 
		    	var aae140_person = personStore.data.itemAt(i).get('aae140');
		    	var aac031_person = personStore.data.itemAt(i).get('aac031');
		    	var aac008_person = personStore.data.itemAt(i).get('aac008');
		    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
		    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
		    	var aic020_person = personStore.data.itemAt(i).get('aic020');
		    	var eac086_person = personStore.data.itemAt(i).get('eac086');
		    	var aaz289_person = personStore.data.itemAt(i).get('aaz289');
		    	var aac013=document.all.aac013.value;
		    	if(aae140_units == aae140_person){
		    		flag=true;
		    		break;	
		    	}
		    }
		    //alert("flag:"+flag+";aac008_person:"+aac008_person+";aac031_person:"+aac031_person+";aaz289_person:"+aaz289_person+";aaz289_units:"+aaz289_units);
		    if(flag){
				 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
				 		if(aaz289_person==3004){
				 			if(aaz289_person==aaz289_units){
				 				Ext.getCmp("list2").store.data.itemAt(h).set("check",null);
				 			}else{
				 				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
				 			}
		    				Ext.getCmp("list2").store.data.itemAt(h).set("flag1","1");//已经在保不能再保
		    				Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
				    		Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
				 		}else{
				 			Ext.getCmp("list2").store.data.itemAt(h).set("check",null);//去掉勾选
		    				Ext.getCmp("list2").store.data.itemAt(h).set("flag1","0");//已经在保不能再保
				 		}
					}else if( aac008_person=="1" && (aac031_person !="1"&&aac031_person!="2")){
		    			if(aae140_units == "20"){
			    			if(eac086_units==eac086_person){
			    				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("flag1","1");//续保不更新
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
				    			//Ext.getCmp("list2").store.data.itemAt(h).set("aic020",aic020_person);
				    		}else{
			    				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("flag1","3");//续保更新
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
				    			//Ext.getCmp("list2").store.data.itemAt(h).set("aic020",aic020_person);
			    			}
		    			}else{
		    				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
		    				Ext.getCmp("list2").store.data.itemAt(h).set("flag1","1");//续保不更新
		    				Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
		    				Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
		    				//Ext.getCmp("list2").store.data.itemAt(h).set("aic020",aic020_person);
		    									if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}
												    		}
		    				
		    			}
		    			
		    		}else if(aac008_person!="1"){
		    			Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
		    			Ext.getCmp("list2").store.data.itemAt(h).set("flag1","2");//新增
		    			Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
		    			Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
		    			
		    										if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}
												    		}
		    		}
		    }
		    if(unitsStore.data.itemAt(h).get("check") && unitsStore.data.itemAt(h).get("flag1")=="2"){
		    												if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}
												    		}
		    }
	    }else{
	    	 Ext.getCmp("list2").store.data.itemAt(h).set("check",null);
	    }
     }
     
     //选择
     aae140checktrue();
}
     	
     	
     	function aae140checktrue(){
     		var eac066=document.all.eac066.value;
     		
	     	if(eac066=="10"){
	     			//养老
	     		for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     			if(aae140=="11"){
	     				Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     			}
	     		}
	     		var qyyl=0;
	     		for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     			var check=Ext.getCmp("list2").store.data.itemAt(h).get("check");
	     			var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     			var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
	     			if(aae140=="10" && check==true && ezd001=="00"){
	     				qyyl=1;
	     				break;
	     			}else if(aae140=="10" && check==true && ezd001=="11"){
	     				qyyl=2;
	     				break;
	     			}
	     		}
	     		if(qyyl==1){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				if(aae140=="10" && ezd001!="00"){
	     					Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     				}
	     			}
	     		}else if(qyyl==0){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				if(aae140=="10" && ezd001!="10"){
	     					Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     				}
	     			}
	     		}else if(qyyl==2){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				if(aae140=="10" && ezd001!="11"){
	     					Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     				}
	     			}
	     		}
     		}else if(eac066=="20" || eac066=="30"){
     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     			if(aae140=="10"){
	     				Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     			}
	     		}
	     		var syyl=0;
	     		for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     			var check=Ext.getCmp("list2").store.data.itemAt(h).get("check");
	     			var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     			var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
	     			if(aae140=="11" && check==true && ezd001=="00"){
	     				syyl=1;
	     				break;
	     			}
	     		}
	     		if(syyl==1){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				if(aae140=="11" && ezd001!="00"){
	     					Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     				}
	     			}
	     		}else if(syyl==0){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				if(aae140=="11" && ezd001!="10"){
	     					Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     				}
	     			}
	     		}
     		}else if(eac066=="50"){
     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     			var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
	     			if((aae140=="10"&&aaz289!="1011")||aae140=="50"){
	     				Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     			}
	     		}
     		}
     		
     		//医疗
     		var yb=0;
     		for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
     			var check=Ext.getCmp("list2").store.data.itemAt(h).get("check");
     			var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
     			var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
     			if(aae140=="20"&&check==true&&ezd001=="20"){
     				yb=1;
     				break;
     			}
     		}
     		if(yb==1){
     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
     				var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
     				
     				
     				
     				
     				if(aae140=="20"){
     					if(ezd001!="20"){
     						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
     					}
     				}else if(aae140=="21"){
     					if(aaz289!=2101&&aaz289!="2106"){
     						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
     					}
     				}
     			}
     		}else if(yb==0){
     			var s=0;
     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     			var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     			var check=Ext.getCmp("list2").store.data.itemAt(h).get("check");
	     			var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     			var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
	     			if(aae140=="20"&&check==true&&ezd001=="24"){
	     				s=1;
	     				break;
	     			}
	     		}
	     		if(s==1){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
	     				if(aae140=="20"){
	     					if(ezd001!="24"){
	     						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     					}
	     				}else if(aae140=="21"){
	     					if(aaz289!=2101){
	     						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     					}
	     				}
	     			}
	     		}else if(s==0){
	     			for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
	     				var aae140=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
	     				var ezd001=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
	     				var aaz289=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
	     				if(aae140=="20"){
	     					if(ezd001!="29"){
	     						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     					}
	     				}else if(aae140=="21"){
	     					if(aaz289!=2102){
	     						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
	     					}
	     				}
	     			}
	     		}
     		}
     		
     		checkzgry();
     	}
     	
     	function checkzgry(){
     		var ybcheck=0,ylcheck=0;
     		var listDate=Ext.getCmp('list').store;
			for(var i=0;i<listDate.data.length; i++){
				var aae140=listDate.data.itemAt(i).get("aae140");
				var aac031=listDate.data.itemAt(i).get("aac031");
				if(aae140=="20"&&aac031=="1"){
					ybcheck=1;
					break;
				}
			}	
			for(var i=0;i<listDate.data.length; i++){
				var aae140=listDate.data.itemAt(i).get("aae140");
				var aac031=listDate.data.itemAt(i).get("aac031");
				if(aae140=="10"&&aac031=="1"){
					ylcheck=1;
					break;
				}
			}
		
			if(ybcheck==1){
				var list2Data=Ext.getCmp('list2').store;
				for(var i=0;i<list2Data.data.length; i++){
					var aae140=list2Data.data.itemAt(i).get("aae140");
					if(aae140=="20"){
						list2Data.data.itemAt(i).set("check",false);
					}
				}
			}	
				
			if(ylcheck==1){
				var list2Data=Ext.getCmp('list2').store;
				for(var i=0;i<list2Data.data.length; i++){
					var aae140=list2Data.data.itemAt(i).get("aae140");
					if(aae140=="10"){
						list2Data.data.itemAt(i).set("check",false);
					}
				}
			}	
     	}
     	
 	function getAic020Succfun(response){
		var aic020=document.all.aic020.value;
		var aaz289=document.all.aaz289.value;
		var aae180_upper=response.data.aae180_upper;
		var aae180_lower=response.data.aae180_lower;
		if(aic020>aae180_upper){
				aic020=aae180_upper;
		}else if(aic020<aae180_lower){
				aic020=aae180_lower;
		}else if(aae180_upper>aic020 && aic020>aae180_lower){
				aic020=aic020;
		}
		var addDate=Ext.getCmp('list2').store;
		for(i=0;i<addDate.data.length; i++){
			if(addDate.data.itemAt(i).get("aaz289")==aaz289){
				addDate.data.itemAt(i).set("aic020",aic020);
			}
		}	
	}
     	
     	
     			
     	
     	
  function allcheckBoxClick(gridName,dataIndex){
     for(var h=0;h<Ext.getCmp("list2").store.data.length;h++){
     	var check=Ext.getCmp("list2").store.data.itemAt(h).get("check");
		var aae140_units=Ext.getCmp("list2").store.data.itemAt(h).get("aae140");
		var aaz289_units=Ext.getCmp("list2").store.data.itemAt(h).get("aaz289");
		var eac086_units=Ext.getCmp("list2").store.data.itemAt(h).get("eac086");
		var ezd001_units=Ext.getCmp("list2").store.data.itemAt(h).get("ezd001");
		if((aae140_units=="22" ||aae140_units=="20"||aae140_units=="23")&&check==true){
			 if(aae140_units=="22"){
			 	if(document.all.eac066.value!="30"){
			 		alert("该人员不是公务员不能参加公务员补助");
			 		Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
				}else{
					odin.setSelectValue("eac075","1");
				}
			 }
			 if(aae140_units=="20"){
			 			checkAae140(aac001,aae140_units,checkAae140Success,null);
			 }else{
			 				checkAae140(aac001,"20",checkAae140Success,null);
			 }

		}
     	var unitsStore=Ext.getCmp("list2").store;
	    var personStore=Ext.getCmp("list").store;
	    var flag=false;
	    if(Ext.getCmp("list2").store.data.itemAt(h).get('check')){
	    	 //先把当前行当做新增处理，在进行条件改值
		    Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
		    Ext.getCmp("list2").store.data.itemAt(h).set("flag1","2");
		    for(var i=0;i<personStore.data.length;i++){ 
		    	var aae140_person = personStore.data.itemAt(i).get('aae140');
		    	var aac031_person = personStore.data.itemAt(i).get('aac031');
		    	var aac008_person = personStore.data.itemAt(i).get('aac008');
		    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
		    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
		    	var eac086_person = personStore.data.itemAt(i).get('eac086');
		    	var aac013=document.all.aac013.value;
		    	if(aae140_units == aae140_person){
		    		flag=true;
		    		break;	
		    	}
		    }
		    if(flag){
				 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
//				 		if(aae140_units=="30"){
//				 			if(aaz001_person == aaz001_units){
//								alert("该人员在本单位已经参加过工伤保险！");
//								Ext.getCmp("list2").store.data.itemAt(h).set("check",null);
//			    				Ext.getCmp("list2").store.data.itemAt(h).set("flag1","0");//已经在参保缴费的
//							}else{
//								Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
//			    				Ext.getCmp("list2").store.data.itemAt(h).set("flag1","1");//续保不更新
//			    				Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
//			    				Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
//							}	
//				 		}else{
				 			 Ext.getCmp("list2").store.data.itemAt(h).set("check",null);//去掉勾选
		    				 Ext.getCmp("list2").store.data.itemAt(h).set("flag1","0");//已经在保不能再保
		    				 alert("该人员这个险种已经有正在参保缴费！");
//				 		}
					}else if( aac008_person=="1" && (aac031_person !="1"&&aac031_person!="2")){
		    			if(aae140_units == "20"){
			    			if(eac086_units==eac086_person){
			    				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("flag1","1");//续保不更新
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
				    		}else{
			    				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("flag1","3");//续保更新
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
				    			Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
			    			}
		    			}else{
		    				Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
		    				Ext.getCmp("list2").store.data.itemAt(h).set("flag1","1");//续保不更新
		    				Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
		    				Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
		    									if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}
												    		}
		    				
		    			}
		    			
		    		}else if(aac008_person!="1"){
		    			Ext.getCmp("list2").store.data.itemAt(h).set("check",true);
		    			Ext.getCmp("list2").store.data.itemAt(h).set("flag1","2");//新增
		    			Ext.getCmp("list2").store.data.itemAt(h).set("aaz159",aaz159_person);
		    			Ext.getCmp("list2").store.data.itemAt(h).set("aac013",aac013);
		    										if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}
												    		}
		    		}
		    }
		    if(unitsStore.data.itemAt(h).get("check") && unitsStore.data.itemAt(h).get("flag1")=="2"){
		    												if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(h).set("check",false);
												    				}
												    			}
												    		}
		    }
	    }else{
	    	 Ext.getCmp("list2").store.data.itemAt(h).set("check",null);
	    }
     }
  }
     	
     	
     	
     	
     function checkAae140Success(response){
     	if(response.data!=null){
     		var aae140_units=response.data[0].aae140;
	     	if(response.data[0].flag2){
	     		if(aae140_units=="20"){
	     			odin.confirm("职工基本医疗连续中断超过三个月，是否继续进行操纵?",check1);
	     		}
				  
				 if(aae140_units=="22"){
				 	 odin.confirm("公务员补助连续中断超过三个月，是否继续进行操纵?",check2);
				 }
				  
				 if(aae140_units=="23"){
				 	 odin.confirm("企事业补助连续中断超过三个月，是否继续进行操纵?",check3);
				 }
				  
	     	}
     	}
     }
     
     
     				 function check1(btn){
							if(btn=="ok"){
								 var unitsStore=Ext.getCmp("list2").store;
//								for(var i=0;i<unitsStore.data.length;i++){
//									var aae140_next=unitsStore.data.itemAt(i).get('aae140');
//									if(aae140_next=="21"||aae140_next=="20"){
//										unitsStore.data.itemAt(i).set("check",true);
//									}
//								}	
							}else{
								var unitsStore=Ext.getCmp("list2").store;
								//for(var i=0;i<unitsStore.data.length;i++){
									//var aae140_next=unitsStore.data.itemAt(i).get('aae140');
									//if(aae140_next=="21"||aae140_next=="20"){
										//unitsStore.data.itemAt(i).set("check",false);
									//}
								//}	
							}
						 }	
  
  
  					 function check2(btn){
							if(btn=="ok"){
								var unitsStore=Ext.getCmp("list2").store;
								for(var i=0;i<unitsStore.data.length;i++){
				     				var aae140_next=unitsStore.data.itemAt(i).get('aae140');
				     				if(aae140_next=="22"){
				     					unitsStore.data.itemAt(i).set("check",true);
				     				}
				     			}
							}else{
								var unitsStore=Ext.getCmp("list2").store;
				     			//for(var i=0;i<unitsStore.data.length;i++){
				     				//var aae140_next=unitsStore.data.itemAt(i).get('aae140');
				     				//if(aae140_next=="22"){
				     					//unitsStore.data.itemAt(i).set("check",false);
				     				//}
				     			//}
							}
  					 }
  					 
  					  function check3(btn){
							if(btn=="ok"){
								var unitsStore=Ext.getCmp("list2").store;
								for(var i=0;i<unitsStore.data.length;i++){
				     				var aae140_next=unitsStore.data.itemAt(i).get('aae140');
				     				if(aae140_next=="23"){
				     					unitsStore.data.itemAt(i).set("check",true);
				     				}
				     			}
							}else{
								var unitsStore=Ext.getCmp("list2").store;
				     			//for(var i=0;i<unitsStore.data.length;i++){
				     				//var aae140_next=unitsStore.data.itemAt(i).get('aae140');
				     				//if(aae140_next=="23"){
				     				//	unitsStore.data.itemAt(i).set("check",false);
				     				//}
				     			//}
							}
  					 }
  					 
  					 	function check4(btn){
							if(btn=="ok"){
								odin.setSelectValue("eac075","1");
							}else{
								var unitsStore=Ext.getCmp("list2").store;
								// for(var i=0;i<unitsStore.data.length;i++){ 
								 //	var aae140=unitsStore.data.itemAt(i).get("aae140");
								 //	if(aae140=="22"){
								 //		unitsStore.data.itemAt(i).set("check",false);
								 //	}
								 //}
							}
  					 }
     	
     //////////检查该险种人员在保状态///////////	
    function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
		var aae140_units=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var ezd001_units=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("ezd001");
		var aaz289_units=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aaz289");
		var eac086_units=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("eac086");
		var ezd001_units=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("ezd001");
		var unitsStore=Ext.getCmp("list2").store;
	    var personStore=Ext.getCmp("list").store;
		if((aae140_units=="22" ||aae140_units=="20"||aae140_units=="23"||aae140_units=="21"||aae140_units=="40")&&check==true){
			 if(aae140_units=="22"){
			 	if(document.all.eac066.value!="30"){
			 		alert("该人员不是公务员不能参加公务员补助");
			 		unitsStore.data.itemAt(rowIndex).set("check",false);
				}else{
					odin.setSelectValue("eac075","1")
				}
			 }
			 if(aae140_units=="21"){
			 	checkAae140(aac001,"20",checkAae140Success,null);
			 }else{
			 	 if(aae140_units=="20"){
			 			checkAae140(aac001,aae140_units,checkAae140Success,null);
			 	 }else{
			 	 	checkAae140(aac001,"20",checkAae140Success,null);
			 	 }
			 	
			 	
			 }
		}
	    var flag=false;
	    
	    ///////基本医疗
     	if(aae140_units=="20"){
		    if(check){
		    	unitsStore.data.itemAt(rowIndex).set("check",true);
			    unitsStore.data.itemAt(rowIndex).set("flag1","2");
			    for(var i=0;i<personStore.data.length;i++){ 
			    	var aae140_person = personStore.data.itemAt(i).get('aae140');
			    	var aac031_person = personStore.data.itemAt(i).get('aac031');
			    	var aac008_person = personStore.data.itemAt(i).get('aac008');
			    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
			    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
			    	var eac086_person = personStore.data.itemAt(i).get('eac086');
			    	if(aae140_units == aae140_person){
			    		flag=true;
			    		break;	
			    	}
			    }
			    
				//new todo
				if(aaz289_units=='2001'||aaz289_units=='2004'){
					for(var i=0;i<unitsStore.data.length;i++){
						var aae140_next=unitsStore.data.itemAt(i).get('aae140');
						if(aae140_next=="40"||aae140_next=="21"){
							unitsStore.data.itemAt(i).set("check",true);
						}
					}
				}
		
			    if(flag){
					 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
					 			unitsStore.data.itemAt(rowIndex).set("check",false);//去掉勾选
			    				unitsStore.data.itemAt(rowIndex).set("flag1","0");//已经在保不能再保
			    				alert("该人员这个险种已经有正在参保缴费！");
			    				if(ezd001_units=="29"){
			    					for(var j=0;j<unitsStore.data.length;j++){
										var aae140_next=unitsStore.data.itemAt(j).get('aae140');
										var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2102){
											unitsStore.data.itemAt(j).set("check",false);
										}
				    				}
			    				}else if(ezd001_units=="20"||ezd001_units=="24"){
			    					for(var j=0;j<unitsStore.data.length;j++){
										var aae140_next=unitsStore.data.itemAt(j).get('aae140');
										var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2101){
											unitsStore.data.itemAt(j).set("check",false);
										}
				    				}
			    				}else if(aaz289_units=="2011"){
			    					for(var j=0;j<unitsStore.data.length;j++){
										var aae140_next=unitsStore.data.itemAt(j).get('aae140');
										var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2012){
											unitsStore.data.itemAt(j).set("check",false);
										}
				    				}
			    				}
		  						return;
						}else if( aac008_person=="1" && (aac031_person!="1"&&aac031_person!="2")){
				    			if(eac086_units==eac086_person){
				    				unitsStore.data.itemAt(rowIndex).set("check",true);
					    			unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
					    			unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_person);
					    			if(ezd001_units=="29"){
					    				for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21"&&aaz289_next==2102){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
				    					}
					    			}else if(aaz289_units=="2011"){
				    					for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21" &&aaz289_next==2104){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
					    				}
			    					}
			    					else if(aaz289_units=="2003"){
				    					for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21" &&aaz289_next==2106){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
					    				}
			    					}
					    			else if(ezd001_units=="20"||ezd001_units=="24"){
					    				for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21"&&aaz289_next==2101){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
				    					}
					    			}
					    		}else{
				    				unitsStore.data.itemAt(rowIndex).set("check",true);
					    			unitsStore.data.itemAt(rowIndex).set("flag1","3");//续保更新
					    			unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_person);
					    			if(ezd001_units=="29"){
					    				for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21"&&aaz289_next==2102){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
				    					}	
					    			}else if(aaz289_units=="2011"){
					    				for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21"&&aaz289_next==2104){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
				    					}	
					    			}else if(aaz289_units==2003){
					    				for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21"&&aaz289_next==2106){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//新增
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
						    			}
					    			}
					    			else if(ezd001_units=="20"||ezd001_units=="24"){
					    				for(var j=0;j<unitsStore.data.length;j++){
											var aae140_next=unitsStore.data.itemAt(j).get('aae140');
											var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
											if(aae140_next=="21"&&aaz289_next==2101){
												unitsStore.data.itemAt(j).set("check",true);
												unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
												for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(j).set("aaz159",aaz159_old);
											}
				    					}	
					    			}
				    			}
			    		}else if(aac008_person!="1"){
			    			unitsStore.data.itemAt(rowIndex).set("check",true);
			    			unitsStore.data.itemAt(rowIndex).set("flag1","2");//新增
			    			if(ezd001_units=="29"){
			    				for(var j=0;j<unitsStore.data.length;j++){
									var aae140_next=unitsStore.data.itemAt(j).get('aae140');
									var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
									if(aae140_next=="21"&&aaz289_next==2102){
										unitsStore.data.itemAt(j).set("check",true);
										unitsStore.data.itemAt(j).set("flag1","2");//新增
									}
				    			}
			    			}else if(aaz289_units=="2011"){
			    				for(var j=0;j<unitsStore.data.length;j++){
									var aae140_next=unitsStore.data.itemAt(j).get('aae140');
									var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
									if(aae140_next=="21"&&aaz289_next==2104){
										unitsStore.data.itemAt(j).set("check",true);
										unitsStore.data.itemAt(j).set("flag1","2");//新增
									}
				    			}
			    			}else if(aaz289_units==2003){
			    				for(var j=0;j<unitsStore.data.length;j++){
									var aae140_next=unitsStore.data.itemAt(j).get('aae140');
									var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
									if(aae140_next=="21"&&aaz289_next==2106){
										unitsStore.data.itemAt(j).set("check",true);
										unitsStore.data.itemAt(j).set("flag1","2");//新增
									}
				    			}
			    			}
			    			else if(ezd001_units=="20"||ezd001_units=="24"){
			    				for(var j=0;j<unitsStore.data.length;j++){
									var aae140_next=unitsStore.data.itemAt(j).get('aae140');
									var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
									if(aae140_next=="21"&&aaz289_next==2101){
										unitsStore.data.itemAt(j).set("check",true);
										unitsStore.data.itemAt(j).set("flag1","2");//新增
									}
				    			}
			    			}
			    		}
			    }
			    if(unitsStore.data.itemAt(rowIndex).get("check") &&	unitsStore.data.itemAt(rowIndex).get("flag1")=="2"){
			    	if(ezd001_units=="29"){
			    		for(var j=0;j<unitsStore.data.length;j++){
							var aae140_next=unitsStore.data.itemAt(j).get('aae140');
							var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
							if(aae140_next=="21"&&aaz289_next==2102){
								unitsStore.data.itemAt(j).set("check",true);
								unitsStore.data.itemAt(j).set("flag1","2");//新增
							}
				    	}
			    	}else if(aaz289_units=="2011"){
			    				for(var j=0;j<unitsStore.data.length;j++){
									var aae140_next=unitsStore.data.itemAt(j).get('aae140');
									var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
									if(aae140_next=="21"&&aaz289_next==2104){
										unitsStore.data.itemAt(j).set("check",true);
										unitsStore.data.itemAt(j).set("flag1","2");//新增
									}
				    			}
			    			}else if(aaz289_units=="2003"){
			    				for(var j=0;j<unitsStore.data.length;j++){
									var aae140_next=unitsStore.data.itemAt(j).get('aae140');
									var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
									if(aae140_next=="21"&&aaz289_next==2106){
										unitsStore.data.itemAt(j).set("check",true);
										unitsStore.data.itemAt(j).set("flag1","2");//新增
									}
				    			}
			    			}
			    	else if(ezd001_units=="20"||ezd001_units=="24"){
			    		for(var j=0;j<unitsStore.data.length;j++){
							var aae140_next=unitsStore.data.itemAt(j).get('aae140');
							var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
							if(aae140_next=="21"&&aaz289_next==2101){
								unitsStore.data.itemAt(j).set("check",true);
								unitsStore.data.itemAt(j).set("flag1","2");//新增
							}
				    	}
			    	}
			    }
		    }else{
		    	unitsStore.data.itemAt(rowIndex).set("check",false);
		    	//new todo
		    	if(aaz289_units=="2001"||aaz289=="2004"){
					for(var i=0;i<unitsStore.data.length;i++){
						var aae140_next=unitsStore.data.itemAt(i).get('aae140');
						if(aae140_next=="40"||aae140_next=="21"){
							unitsStore.data.itemAt(i).set("check",false);
						}
					}
				}
		    	if(ezd001_units=="29"){
		    		for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						if(aae140_next=="21"&&aaz289_next==2102){
							unitsStore.data.itemAt(j).set("check",false);
						}
				    }
		    	}
//		    	else if(ezd001_units=="20"||ezd001_units=="24"){
//		    		for(var j=0;j<unitsStore.data.length;j++){
//						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
//						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
//						if(aae140_next=="21"&&aaz289_next==2101){
//							unitsStore.data.itemAt(j).set("check",false);
//						}
//				    }
//		    	}
		    	else if(aaz289_units=="2011"){
			    			for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						if(aae140_next=="21"&&aaz289_next==2104){
							unitsStore.data.itemAt(j).set("check",false);
						}
				    }
			    			}
		    }
		}
		////////医疗补助
		else if(aae140_units=="21"){
			 if(check){
			 	unitsStore.data.itemAt(rowIndex).set("check",true);
			    unitsStore.data.itemAt(rowIndex).set("flag1","2");
			   if(aaz289_units==2102){
				   	for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						var ezd001_next=unitsStore.data.itemAt(j).get('ezd001');
						if(aae140_next=="40"){//new todo
							unitsStore.data.itemAt(j).set("check",true);
						}
						if(aae140_next=="20"&&(aaz289_next=="2001"||aaz289_next=="2004")){
							unitsStore.data.itemAt(j).set("check",true);
						}
						if(aae140_next=="20"&&ezd001_next=="29"){
							unitsStore.data.itemAt(j).set("check",true);
				   			 unitsStore.data.itemAt(j).set("flag1","2");
							 for(var i=0;i<personStore.data.length;i++){ 
						    	var aae140_person = personStore.data.itemAt(i).get('aae140');
						    	var aac031_person = personStore.data.itemAt(i).get('aac031');
						    	var aac008_person = personStore.data.itemAt(i).get('aac008');
						    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
						    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
						    	var eac086_person = personStore.data.itemAt(i).get('eac086');
						    	if(aae140_next == aae140_person){
						    		flag=true;
						    		break;	
						    	} 
							}
							if(flag){
								 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
								 			unitsStore.data.itemAt(j).set("check",false);//去掉勾选
						    				unitsStore.data.itemAt(j).set("flag1","0");//已经在保不能再保
						    				unitsStore.data.itemAt(rowIndex).set("check",false);//去掉勾选
						    				unitsStore.data.itemAt(rowIndex).set("flag1","0");//已经在保不能再保
						    				alert("基本医疗已经正在参保缴费，补充医疗不能再参加");
					  						return;
									}else if( aac008_person=="1" && (aac031_person!="1"&&aac031_person!="2")){
							    			if(eac086_units==eac086_person){
							    				unitsStore.data.itemAt(j).set("check",true);
								    			unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
								    			unitsStore.data.itemAt(j).set("aaz159",aaz159_person);
								    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    					unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						    					for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
								    		}else{
							    				unitsStore.data.itemAt(j).set("check",true);
								    			unitsStore.data.itemAt(j).set("flag1","3");//续保更新
								    			unitsStore.data.itemAt(j).set("aaz159",aaz159_person);
								    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    					unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						    					for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
							    			}
						    		}else if(aac008_person!="1"){
						    			unitsStore.data.itemAt(j).set("check",true);
						    			unitsStore.store.data.itemAt(j).set("flag1","2");//新增
						    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    			unitsStore.data.itemAt(rowIndex).set("flag1","2");//新增
						    		}
						  	 }
					    }
				   }
			   }else if(aaz289_units==2101){
			   			for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var ezd001_next=unitsStore.data.itemAt(j).get('ezd001');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						if(aae140_next=="40"){//new todo
							unitsStore.data.itemAt(j).set("check",true);
						}
						if(aae140_next=="20"&&(aaz289_next=="2001"||aaz289_next=="2004")){//new todo
							unitsStore.data.itemAt(j).set("check",true);
						}
						if(aae140_next=="20"&&(ezd001_next=="29"||ezd001_next=="20"||ezd001_next=="24") ){
							//unitsStore.data.itemAt(j).set("check",true);
				   			 unitsStore.data.itemAt(j).set("flag1","2");
							 for(var i=0;i<personStore.data.length;i++){ 
						    	var aae140_person = personStore.data.itemAt(i).get('aae140');
						    	var aac031_person = personStore.data.itemAt(i).get('aac031');
						    	var aac008_person = personStore.data.itemAt(i).get('aac008');
						    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
						    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
						    	var eac086_person = personStore.data.itemAt(i).get('eac086');
						    	if(aae140_next == aae140_person){
						    		flag=true;
						    		break;	
						    	} 
							}
							if(flag){
								 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
								 			unitsStore.data.itemAt(j).set("check",false);//去掉勾选
						    				unitsStore.data.itemAt(j).set("flag1","0");//已经在保不能再保
						    				unitsStore.data.itemAt(rowIndex).set("check",false);//去掉勾选
						    				unitsStore.data.itemAt(rowIndex).set("flag1","0");//已经在保不能再保
						    				alert("基本医疗已经正在参保缴费，补充医疗不能再参加");
					  						return;
									}else if( aac008_person=="1" && (aac031_person!="1"&&aac031_person!="2")){
							    			if(eac086_units==eac086_person){
							    				unitsStore.data.itemAt(j).set("check",true);
								    			unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
								    			unitsStore.data.itemAt(j).set("aaz159",aaz159_person);
								    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    					unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						    					for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
								    		}else{
							    				unitsStore.data.itemAt(j).set("check",true);
								    			unitsStore.data.itemAt(j).set("flag1","3");//续保更新
								    			unitsStore.data.itemAt(j).set("aaz159",aaz159_person);
								    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    					unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						    					for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
							    			}
						    		}else if(aac008_person!="1"){
						    			unitsStore.data.itemAt(j).set("check",true);
						    			unitsStore.store.data.itemAt(j).set("flag1","2");//新增
						    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    			unitsStore.data.itemAt(rowIndex).set("flag1","2");//新增
						    		}
						  	 }
					    }
				   }
			   }else if(aaz289_units==2012){
			   		for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var ezd001_next=unitsStore.data.itemAt(j).get('ezd001');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						if(aae140_next=="20"&&aaz289_next=="2011"){
							unitsStore.data.itemAt(j).set("check",true);
				   			 unitsStore.data.itemAt(j).set("flag1","2");
							 for(var i=0;i<personStore.data.length;i++){ 
						    	var aae140_person = personStore.data.itemAt(i).get('aae140');
						    	var aac031_person = personStore.data.itemAt(i).get('aac031');
						    	var aac008_person = personStore.data.itemAt(i).get('aac008');
						    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
						    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
						    	var eac086_person = personStore.data.itemAt(i).get('eac086');
						    	if(aae140_next == aae140_person){
						    		flag=true;
						    		break;	
						    	} 
							}
							if(flag){
								 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
								 			unitsStore.data.itemAt(j).set("check",false);//去掉勾选
						    				unitsStore.data.itemAt(j).set("flag1","0");//已经在保不能再保
						    				unitsStore.data.itemAt(rowIndex).set("check",false);//去掉勾选
						    				unitsStore.data.itemAt(rowIndex).set("flag1","0");//已经在保不能再保
						    				alert("基本医疗已经正在参保缴费，补充医疗不能再参加");
					  						return;
									}else if( aac008_person=="1" && (aac031_person!="1"&&aac031_person!="2")){
							    			if(eac086_units==eac086_person){
							    				unitsStore.data.itemAt(j).set("check",true);
								    			unitsStore.data.itemAt(j).set("flag1","1");//续保不更新
								    			unitsStore.data.itemAt(j).set("aaz159",aaz159_person);
								    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    					unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						    					for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
								    		}else{
							    				unitsStore.data.itemAt(j).set("check",true);
								    			unitsStore.data.itemAt(j).set("flag1","3");//续保更新
								    			unitsStore.data.itemAt(j).set("aaz159",aaz159_person);
								    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    					unitsStore.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						    					for(var k=0;k<personStore.data.length;k++){
													if(personStore.data.itemAt(k).get('aae140')=="21"){
														var aaz159_old=personStore.data.itemAt(k).get('aaz159');
													}
												} 
												unitsStore.data.itemAt(rowIndex).set("aaz159",aaz159_old);
							    			}
						    		}else if(aac008_person!="1"){
						    			unitsStore.data.itemAt(j).set("check",true);
						    			unitsStore.store.data.itemAt(j).set("flag1","2");//新增
						    			unitsStore.data.itemAt(rowIndex).set("check",true);
						    			unitsStore.data.itemAt(rowIndex).set("flag1","2");//新增
						    		}
						  	 }
					    }
				   }
			   }
			 }else{
			 	unitsStore.data.itemAt(rowIndex).set("check",false);
			 	if(aaz289_units==2102){
			 		for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var ezd001_next=unitsStore.data.itemAt(j).get('ezd001');
						if(aae140_next=="20"&&ezd001_next=="29"){
							unitsStore.data.itemAt(j).set("check",false);
						}
						if(aae140_next=="40"){
							unitsStore.data.itemAt(j).set("check",false);
						}
				    }
			 	}else if(aaz289_units==2101){
			 		for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var ezd001_next=unitsStore.data.itemAt(j).get('ezd001');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						if(aae140_next=="20"&&(ezd001_next=="20"||ezd001_next=="24")){
							unitsStore.data.itemAt(j).set("check",false);
						}
						if(aae140_next=="20"&&(aaz289_next=="2001"||aaz289_next=="2004")){
							unitsStore.data.itemAt(j).set("check",false);
						}
						if(aae140_next=="40"){
							unitsStore.data.itemAt(j).set("check",false);
						}
				    }
			 	}else if(aaz289_units==2012){
			 		for(var j=0;j<unitsStore.data.length;j++){
						var aae140_next=unitsStore.data.itemAt(j).get('aae140');
						var ezd001_next=unitsStore.data.itemAt(j).get('ezd001');
						var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
						if(aae140_next=="20"&&aaz289_next==2011){
							unitsStore.data.itemAt(j).set("check",false);
						}
						if(aae140_next=="40"){
							unitsStore.data.itemAt(j).set("check",false);
						}
				    }
			 	}
			 }
		}
		///////企业养老和机关养老
		else if(aae140_units=="10" || aae140_units=="11"){
			if(check){
				unitsStore.data.itemAt(rowIndex).set("check",true);
			    unitsStore.data.itemAt(rowIndex).set("flag1","2");
				for(var i=0;i<personStore.data.length;i++){ 
			   	 	var aae140_person = personStore.data.itemAt(i).get('aae140');
					var aac031_person = personStore.data.itemAt(i).get('aac031');
					var aac008_person = personStore.data.itemAt(i).get('aac008');
					var aaz159_person = personStore.data.itemAt(i).get('aaz159');
					var aaz001_person = personStore.data.itemAt(i).get('aaz001');
					var eac086_person = personStore.data.itemAt(i).get('eac086');
					if(aae140_units == aae140_person){
					   flag=true;
					   break;	
					}
				}
				if(flag){
					if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
					 	unitsStore.data.itemAt(rowIndex).set("check",false);//去掉勾选
						unitsStore.data.itemAt(rowIndex).set("flag1","0");//已经在保不能再保
						alert("养老已经有正在参保缴费！");
						return;
					}else if( aac008_person=="1" && (aac031_person!="1"&&aac031_person!="2")){
						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","1");//续保不更新
						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("aaz159",aaz159_person);
						var t;
						for(t=0;t<unitsStore.data.length;t++){
							var aae140_next=unitsStore.data.itemAt(t).get('aae140');
							var aaz289_next=unitsStore.data.itemAt(t).get('aaz289');
							if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
								unitsStore.data.itemAt(t).set("check",true);
					    		unitsStore.data.itemAt(t).set("flag1","2");//新增
					    		var flag2=false;
					    		for(var i=0;i<personStore.data.length;i++){ 
								///////判断
									    var aae140_person1 = personStore.data.itemAt(i).get('aae140');
									    var aac031_person1 = personStore.data.itemAt(i).get('aac031');
									    var aac008_person1 = personStore.data.itemAt(i).get('aac008');
									    var aaz159_person1 = personStore.data.itemAt(i).get('aaz159');
									    var aaz001_person1 = personStore.data.itemAt(i).get('aaz001');
									    var eac086_person1 = personStore.data.itemAt(i).get('eac086');
									    if(aae140_next == aae140_person1){
									    	flag2=true;
									    	break;	
									    }
								 }
								if(flag2){
											 	if( aac008_person1=="1" && (aac031_person1=="1"||aac031_person1=="2")){
//											 		if(aae140_next=="30"){
//											 			if(aaz001_person == aaz001_units){
//															alert("该人员在本单位已经参加过工伤保险！");
//															Ext.getCmp("list2").store.data.itemAt(t).set("check",false);
//										    				Ext.getCmp("list2").store.data.itemAt(t).set("flag1","0");//已经在参保缴费的
//															return;
//														}else{
//															Ext.getCmp("list2").store.data.itemAt(t).set("check",true);
//										    				Ext.getCmp("list2").store.data.itemAt(t).set("flag1","1");//续保不更新
//										    				Ext.getCmp("list2").store.data.itemAt(t).set("aaz159",aaz159_person);
//														}	
//											 		}else{
											 			 Ext.getCmp("list2").store.data.itemAt(t).set("check",false);//去掉勾选
									    				 Ext.getCmp("list2").store.data.itemAt(t).set("flag1","0");//已经在保不能再保
									    				 alert("该人员这个险种已经有正在参保缴费！");
								  						 
//											 		}
												}else if( aac008_person1=="1" && (aac031_person1!="1"&&aac031_person1!="2")){
									    				Ext.getCmp("list2").store.data.itemAt(t).set("check",true);
									    				Ext.getCmp("list2").store.data.itemAt(t).set("flag1","1");//续保不更新
									    				Ext.getCmp("list2").store.data.itemAt(t).set("aaz159",aaz159_person);
									    					if(aae140_next=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_next=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(t).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_next=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(t).set("check",false);
												    				}
												    			}
												    		}
									    		}else if(aac008_person1!="1"){
									    			Ext.getCmp("list2").store.data.itemAt(t).set("check",true);
									    			Ext.getCmp("list2").store.data.itemAt(t).set("flag1","2");//新增
									    			Ext.getCmp("list2").store.data.itemAt(t).set("aaz159",aaz159_person);
									    				if(aae140_next=="50"){
											    			var aac013=document.all.aac013.value;
											    			if(aac013=="2"){
											    				if(aaz289_next=="5002"){
											    						Ext.getCmp("list2").store.data.itemAt(t).set("check",false);
											    				}
											    			}else if(aac013=="3"){
											    				if(aaz289_next=="5001"){
											    						Ext.getCmp("list2").store.data.itemAt(t).set("check",false);
											    				}
											    			}
											    		}
									    		}
								 }
									   ///结束
							}
						}	    			
					}else if(aac008_person!="1"){
						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","2");//新增
						for(var j=0;j<unitsStore.data.length;j++){
							var aae140_next1=unitsStore.data.itemAt(j).get('aae140');
							var aaz289_next1=unitsStore.data.itemAt(j).get('aaz289');
							if(aae140_next1=="30"||aae140_next1=="40"||aae140_next1=="50"){
								unitsStore.data.itemAt(j).set("check",true);
					    		unitsStore.data.itemAt(j).set("flag1","2");//新增
					    		var flag2=false;
					    		for(var i=0;i<personStore.data.length;i++){ 
								///////判断
									    var aae140_person1 = personStore.data.itemAt(i).get('aae140');
									    var aac031_person1 = personStore.data.itemAt(i).get('aac031');
									    var aac008_person1 = personStore.data.itemAt(i).get('aac008');
									    var aaz159_person1 = personStore.data.itemAt(i).get('aaz159');
									    var aaz001_person1 = personStore.data.itemAt(i).get('aaz001');
									    var eac086_person1 = personStore.data.itemAt(i).get('eac086');
									    if(aae140_next1 == aae140_person1){
									    	flag2=true;
									    	break;	
									    }
								 }
								if(flag2){
											 	if( aac008_person1=="1" && (aac031_person1=="1"||aac031_person1=="2")){
//											 		if(aae140_next=="30"){
//											 			if(aaz001_person == aaz001_units){
//															alert("该人员在本单位已经参加过工伤保险！");
//															Ext.getCmp("list2").store.data.itemAt(t).set("check",false);
//										    				Ext.getCmp("list2").store.data.itemAt(t).set("flag1","0");//已经在参保缴费的
//															return;
//														}else{
//															Ext.getCmp("list2").store.data.itemAt(t).set("check",true);
//										    				Ext.getCmp("list2").store.data.itemAt(t).set("flag1","1");//续保不更新
//										    				Ext.getCmp("list2").store.data.itemAt(t).set("aaz159",aaz159_person);
//														}	
//											 		}else{
											 			 Ext.getCmp("list2").store.data.itemAt(j).set("check",false);//去掉勾选
									    				 Ext.getCmp("list2").store.data.itemAt(j).set("flag1","0");//已经在保不能再保
									    				 alert("该人员这个险种已经有正在参保缴费！");
								  					
//											 		}
												}else if( aac008_person1=="1" && (aac031_person1!="1"&&aac031_person1!="2")){
									    				Ext.getCmp("list2").store.data.itemAt(j).set("check",true);
									    				Ext.getCmp("list2").store.data.itemAt(j).set("flag1","1");//续保不更新
									    				Ext.getCmp("list2").store.data.itemAt(j).set("aaz159",aaz159_person);
									    					if(aae140_next1=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_next1=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(j).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_next1=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(j).set("check",false);
												    				}
												    			}
												    		}
									    		}else if(aac008_person1!="1"){
									    			Ext.getCmp("list2").store.data.itemAt(j).set("check",true);
									    			Ext.getCmp("list2").store.data.itemAt(j).set("flag1","2");//新增
									    			Ext.getCmp("list2").store.data.itemAt(j).set("aaz159",aaz159_person);
									    				if(aae140_next1=="50"){
											    			var aac013=document.all.aac013.value;
											    			if(aac013=="2"){
											    				if(aaz289_next1=="5002"){
											    						Ext.getCmp("list2").store.data.itemAt(j).set("check",false);
											    				}
											    			}else if(aac013=="3"){
											    				if(aaz289_next1=="5001"){
											    						Ext.getCmp("list2").store.data.itemAt(j).set("check",false);
											    				}
											    			}
											    		}
									    		}
								 }
					    		
					    		
					    		if(aae140_next1=="50"){
					    			var aac013=document.all.aac013.value;
					    			if(aac013=="2"){
					    				if(aaz289_next1=="5002"){
					    					unitsStore.data.itemAt(j).set("check",false);
					    				}
					    			}else if(aac013=="3"){
					    				if(aaz289_next1=="5001"){
					    					unitsStore.data.itemAt(j).set("check",false);
					    				}
					    			}
					    		}
							}
						}
					}
				} 
	
				if(personStore.data.length==0){
					 if(unitsStore.data.itemAt(rowIndex).get("check") && unitsStore.data.itemAt(rowIndex).get("flag1")=="2"){
				    	for(var j=0;j<unitsStore.data.length;j++){
							var aae140_next=unitsStore.data.itemAt(j).get('aae140');
							var aaz289_next=unitsStore.data.itemAt(j).get('aaz289');
							if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
								unitsStore.data.itemAt(j).set("check",true);
						    	unitsStore.data.itemAt(j).set("flag1","2");//新增	
						    	    	
						    	if(aae140_next=="50"){
						    			var aac013=document.all.aac013.value;
						    			if(aac013=="2"){
						    				if(aaz289_next=="5002"){
						    					unitsStore.data.itemAt(j).set("check",false);
						    				}
						    			}else if(aac013=="3"){
						    				if(aaz289_next=="5001"){
						    					unitsStore.data.itemAt(j).set("check",false);
						    				}
						    			}
						    		}
							}
				    	}
				    }	
				}
				
			    
			    	    	
			}else{
				unitsStore.data.itemAt(rowIndex).set("check",false);
				for(var i=0;i<unitsStore.data.length;i++){
					var aae140_next=unitsStore.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						unitsStore.data.itemAt(i).set("check",false);
					}
				}
			}
		}else if(aae140_units=="40"){
		if(check){
			unitsStore.data.itemAt(rowIndex).set("check",true);
				for(var i=0;i<unitsStore.data.length;i++){
					var aae140_next=unitsStore.data.itemAt(i).get('aae140');
					var aaz289_next=unitsStore.data.itemAt(i).get('aaz289');
					if((aae140_next=="20"&&(aaz289_next=='2001'||aaz289_next=='2004'))||
					aae140_next=="21"){
						unitsStore.data.itemAt(i).set("check",true);
					}
				}
		}else{
			unitsStore.data.itemAt(rowIndex).set("check",false);
				for(var i=0;i<unitsStore.data.length;i++){
					var aae140_next=unitsStore.data.itemAt(i).get('aae140');
					var aaz289_next=unitsStore.data.itemAt(i).get('aaz289');
					if((aae140_next=="20"&&(aaz289_next=='2001'||aaz289_next=='2004'))||
					(aae140_next=="21")){
						unitsStore.data.itemAt(i).set("check",false);
					}
				}
		}
			
		}
		///////其他险种
		else{
		    if(check){
		    	 //先把当前行当做新增处理，在进行条件改值
			    unitsStore.data.itemAt(rowIndex).set("check",true);
			    unitsStore.data.itemAt(rowIndex).set("flag1","2");
			    for(var i=0;i<personStore.data.length;i++){ 
			    	var aae140_person = personStore.data.itemAt(i).get('aae140');
			    	var aac031_person = personStore.data.itemAt(i).get('aac031');
			    	var aac008_person = personStore.data.itemAt(i).get('aac008');
			    	var aaz159_person = personStore.data.itemAt(i).get('aaz159');
			    	var aaz001_person = personStore.data.itemAt(i).get('aaz001');
			    	var eac086_person = personStore.data.itemAt(i).get('eac086');
			    	if(aae140_units == aae140_person){
			    		flag=true;
			    		break;	
			    	}
			    }
			    if(flag){
					 	if( aac008_person=="1" && (aac031_person=="1"||aac031_person=="2")){
//					 		if(aae140_units=="30"){
//					 			if(aaz001_person == aaz001_units){
//									alert("该人员在本单位已经参加过工伤保险！");
//									Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
//				    				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","0");//已经在参保缴费的
//									return;
//								}else{
//									Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
//				    				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","1");//续保不更新
//				    				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("aaz159",aaz159_person);
//								}	
//					 		}else{
					 			 Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);//去掉勾选
			    				 Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","0");//已经在保不能再保
			    				 alert("该人员这个险种已经有正在参保缴费！");
		  						 return;
//					 		}
						}else if( aac008_person=="1" && (aac031_person!="1"&&aac031_person!="2")){
			    				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
			    				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","1");//续保不更新
			    				Ext.getCmp("list2").store.data.itemAt(rowIndex).set("aaz159",aaz159_person);
			    										if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
												    				}
												    			}
												    		}
			    		}else if(aac008_person!="1"){
			    			Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",true);
			    			Ext.getCmp("list2").store.data.itemAt(rowIndex).set("flag1","2");//新增
			    			Ext.getCmp("list2").store.data.itemAt(rowIndex).set("aaz159",aaz159_person);
			    									if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
												    				}
												    			}
												    		}
												    		
												    		if(aae140_units=="22"){
												    			if(document.all.flag0.value=="0"){
												    				odin.reSetSelectData("eac075","1");
												    			}
												    		}
			    		}
			    }
			    if(unitsStore.data.itemAt(rowIndex).get("check") && unitsStore.data.itemAt(rowIndex).get("flag1")=="2"){
			    
			    										if(aae140_units=="50"){
												    			var aac013=document.all.aac013.value;
												    			if(aac013=="2"){
												    				if(aaz289_units=="5002"){
												    						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
												    				}
												    			}else if(aac013=="3"){
												    				if(aaz289_units=="5001"){
												    						Ext.getCmp("list2").store.data.itemAt(rowIndex).set("check",false);
												    				}
												    			}
												    		}
												    		if(aae140_units=="22"){
												    			if(document.all.flag0.value=="0"){
												    				odin.reSetSelectData("eac075","1");
												    			}
												    		}
												    		
			    }
		    }else{
		    	 unitsStore.data.itemAt(rowIndex).set("check",false);
		    	 									if(aae140_units=="22"){
		    	 										if(document.all.eac066.value!="30"){
											 		unitsStore.data.itemAt(rowIndex).set("check",false);
												}else{
													odin.setSelectValue("eac075","1")
												}
												    			if(document.all.flag0.value=="0"){
												    				odin.reSetSelectData("eac075","0");
												    			}
												    		}
				
		    }
		}
						
						
						
						if(aae140_units=="22" ){
		    	 				if(document.all.eac066.value!="30"){
										unitsStore.data.itemAt(rowIndex).set("check",false);
								}else{
									odin.setSelectValue("eac075","1")
								}
							if(document.all.flag0.value=="0"){
									odin.reSetSelectData("eac075","0");
							}
						}
												    		
     	
    }	
	
     	
     	
     	
			
     			
     					
     
     //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "01" : aae160="10";
        break;
        case "02" : aae160="21";
        break; 
        case "03" : aae160="30";
        break;
        case "04" : aae160="40";
        break;
        case "20" : aae160="G2";
        break;
        case "21" : aae160="G3"
        break;
        default :   aae160="12";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);

    }
	
     	
     	
     	
			
     			
     					
     
     //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "01" : aae160="10";
        break;
        case "02" : aae160="21";
        break; 
        case "03" : aae160="30";
        break;
        case "04" : aae160="40";
        break;
        case "20" : aae160="G2";
        break;
        case "21" : aae160="G3"
        break;
        default :   aae160="12";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);

    }
	
		
		
     
     function save(){
     	//var choose_zhu=document.all.choose_zhu.checked;
     	/*if(choose_zhu){
     		document.all.check_gsbj.value="1";
     	}else{*/
     		document.all.check_gsbj.value="0";
     	//}
     	if(documpute == true){
     		var aae005_1=document.all.aae005_1.value;
			var aae005_2=document.all.aae005_2.value;
			document.all.aae005.value=aae005_1+""+aae005_2;
		     	
		     	
		     	var eac066=document.all.eac066.value;
		     	var eac151=document.all.eac151.value;
		//	 	if(eac066=="50" ){
		//	  		if(eac151==null|| eac151=='' ){
		//	  			alert("自谋职业者必须填写自谋职业临时征收号！");
		//	  			return;
		//	  		}
		//	  	}
		     	
		     	
		     	var aic020=document.all.aic020.value;
				document.all.aic020.value=aic020.replace(/\s/g, "");
				
				
				
				
		     	
		     	var aa=false
		     	odin.ext.getCmp('list2').stopEditing(); 
		      	odin.getGridJsonData("list2"); 
		     	var ab02Store=Ext.getCmp("list2").store;
		  		var ab02Data=new Array(ab02Store.data.length);
		  		if(ab02Store.data.length==0){
		  			alert("没有增加的险种，请不要点击保存");
		  			return false;
		  		}
		     	for(i=0;i<ab02Store.data.length; i++){
					if(ab02Store.data.itemAt(i).get("check")!=null && ab02Store.data.itemAt(i).get("check")!=false && ab02Store.data.itemAt(i).get("check")!="0"){
						aa=true;
						break;
					}
				}
				if(aa==false){
					alert("没有增加的险种，请不要点击保存");
		  			return false;
				}
		     	
		     	
		     		var bb=0;
		     		var cc=0;
		     		var dd=0;
					for(var k=0;k<ab02Store.data.length; k++){
						var aae140=ab02Store.data.itemAt(k).get("aae140");
						var check=ab02Store.data.itemAt(k).get("check");
						if(aae140=="20"&&check==true){
							bb=bb+1;
						}else if(aae140=="23"&&check==true){
							cc=cc+1;
						}else if(aae140=="30"&&check==true){
							dd=dd+1;
						}
						
					}
					if(bb>1){
						alert("不能同时增加多个基本医疗险种");
						return false;
					}
					if(cc>1){
						alert("不能同时增加多个企事业补助险种");
						return false;
					}
					if(dd>1){
						alert("不能同时增加多个工伤险种");
						return false;
					}
		     	
		     		 
			  	
		  
		     	var grid = Ext.getCmp('list2').store;
				for(var j=0;j<grid.data.length;j++){
					if(grid.data.itemAt(j).get('check')=='1' || grid.data.itemAt(j).get('check')=='true' ){
						if((grid.data.itemAt(j).get('aic020')=='' || grid.data.itemAt(j).get('aic020')==null)&&grid.data.itemAt(j).get('aae140')!='40'){
							alert("缴费基数不能为空！");
							return;
						}
					}
				}
				
				// 校验基数是否一致
				var grid2 =  Ext.getCmp('list2').store;
				var checkaic020 = document.all.aic020.value;
				for(var j=0;j<grid2.data.length;j++){
					if(grid.data.itemAt(j).get('check')=='1' || grid.data.itemAt(j).get('check')=='true' ){
						if(grid.data.itemAt(j).get('aae140')!='22' && grid.data.itemAt(j).get('aae140')!='23'){
							if(grid.data.itemAt(j).get('aic020')!=checkaic020){
								alert("险种缴费基数与录入基数需要保持一致");
								return;
							}
						}
					}
				}
		  	var time = document.all.aae035_str.value;
		     		document.all.aae035.value=time;
		  
		     	if(aa){
					odin.submit(document.addreg_wangForm,saveSuccess,failfun);
				}
				documpute = false;
     	}else{
     		odin.alert("已点过保存不能多次保存");
     	}
     	 		
     	
     }
     
     var aac001suess,eac001suess;
     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		if(response.data.sum!=null&&response.data.sum!=0){
			alert("产生补缴总额为"+(Math.round(response.data.sum*100))/100+"元");
		}
		
    	aac001suess=document.all.aac001.value;
    	eac001suess=document.all.eac001.value;
    	var aac050=document.all.aac050.value;
    	var s=0;
    	var ab02Store=Ext.getCmp("list2").store;
     	for(var i=0;i<ab02Store.data.length; i++){
     		var aae140=ab02Store.data.itemAt(i).get("aae140");
     		var check=ab02Store.data.itemAt(i).get("check");
     		if((aae140=="10"||aae140=="11")&&check==true&&aac050=="01"){
     			s=1;
     			break;
     		}
     	}
     	var aaz001=document.all.aaz001.value;
     	
     	
    	if(s==1){
    				alert("保存成功");
    				if(aaz001=="1169"||aaz001=="3689"||aaz001=='246852'||aaz001=='246853'){
			     		odin.billPrint("JX20800882","","aaz002 "+response.data.aaz002,true);
			     	}
    				odin.reset();
    	}else{
    		alert("保存成功");
    		if(aaz001=="1169"||aaz001=="3689"||aaz001=='246852'||aaz001=='246853'){
	     		odin.billPrint("JX20800882","","aaz002 "+response.data.aaz002,true);
	     	}
    		checkac23(aac001,checkac23Suss,null);
    		function checkac23Suss(response){
    			if(response.data.sum){
    				odin.confirm("保存成功,是否跳到补缴页面",doOther,"提示");
    				odin.reset();
    			}else{
    					odin.reset();
    			}
    		}
    	
    	}
   
	}
	
     
     
      function doOther(btn)
    {   
    	if(btn=="ok"){
    			var tabs=top.main.tabs;
			var aid="4e337404e1ef0eb06d8c91465fb28d7f"; //模块编码，非子系统编码 	   
			var tab=tabs.getItem(aid);
			if (tab){tabs.remove(tab);}
    		odin.loadPageInTab("4e337404e1ef0eb06d8c91465fb28d7f","/pages/insuredmgmt/stopsixmonths/OpenstopsixmonthsAction.do?aac001="+aac001+"",true,"");
    				
    					odin.reset();
    	}else{
    	    odin.reset();
    	}
    } 
     
    function saveFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
//    function doOther(btn)
//    {   
//    	if(btn=="ok"){
//    		odin.billPrint("YW01010006","","AAC0011 "+aac001suess,true);
//    		odin.reset();
//    	}else{
//    	    odin.reset();
//    	}
//    } 
     
     
     
     
     
     
     /////////////////////回调失败//////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
	
     
     function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
	
	function doGridezd001ColSelect(){}
	
	   function getEab009(){
 	 odin.setSelectValue("eab009",null);
 	 clearEab009();
 	  odin.setSelectValue("eab030",null);
 	clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	 odin.setSelectValue("eab030",null);
	clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}



	
	function change(){
		var eac066_new=document.all.eac066.value;
		var aae035=document.all.aae035_str.value;
		 getUnits(aaz001_units,eac066_new,aae035,getOrgInsureInfoSuccess,getUnitsInsureInfoFailfun);
		 getPersonReg(aac001,aaz001_units,eac066_new,getPersonRegSuccess,null);
	
	}
	
	function beforeedit(e){
		var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
	    var column = e.column;
	    var rowData = grid.store.getAt(row);
	    if(column == 4){
	    	var flag1 = rowData.get('flag1');
	    	if(flag1==1 || flag1==3){
	    		e.cancel=false;
	    	}else{
	    		e.cancel=true;
	    	}
	    } 

	}
	
	////////////////////修改本次参保时间//////////////////////////
     function changeTime(obj){
     	//var choose_zhu=document.all.choose_zhu.checked;
     
     	if(aaz001_units=='' || aaz001_units==null){
			alert("请先选择单位，再修改时间！");
			document.all.aae035_str.value=SysParam.opym;
			return ;
		}
     	
     	var time = document.all.aae035_str.value;
     		document.all.aae035.value=time;
     	var data=SysParam.opym;
     	if(time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae035_str.value=SysParam.opym;
				return;
     	}else{
			var i;
			var addDate=Ext.getCmp('list2').store;
			for(i=0;i<addDate.data.length; i++){
				var aae140=addDate.data.itemAt(i).get("aae140");
				/*if(choose_zhu){
				if(aae140=="10"||aae140=="11"||aae140=="30"||((aaz001_units=="1169" || aaz001_units=="47206"  || aaz001_units=="3689"
				||aaz001_units=="246852" || aaz001_units=="246853"  || aaz001_units=="246854")&&(aae140=="20"||aae140=="21"))){
					addDate.data.itemAt(i).set("alerttime",time);
					//findlasttime(aac001,aae140,checklasttimeSuccfun,null);
					findcuttime(aac001,aae140,findcuttimeSuccfun,null);
				}}else{*/
					if(aae140=="10"||aae140=="11"||((aaz001_units=="1169" || aaz001_units=="47206"  || aaz001_units=="3689"
					||aaz001_units=="246852" || aaz001_units=="246853"  || aaz001_units=="246854")&&(aae140=="20"||aae140=="21"))){
					addDate.data.itemAt(i).set("alerttime",time);
					//findlasttime(aac001,aae140,checklasttimeSuccfun,null);
					findcuttime(aac001,aae140,findcuttimeSuccfun,null);
					}
				//}
			}
     	}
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





//检查联系电话(固话)
function checkPhone_gu1(){
	var aae005_1 = document.all.aae005_1.value;
	if(aae005_1 != null){
		if(!IsTel_1(aae005_1)){
				alert("区号输入不合法!");
				document.all.aae005_1.value='';
				return false;
		}
	}
}

//检查联系电话(固话)
function checkPhone_gu2(){

	var aae005_2 = document.all.aae005_2.value;
	if(aae005_2 != null){
		if(!IsTel_2(aae005_2)){
				alert("联系电话输入不合法!");
				document.all.aae005.value="";
				return false;
		}
	}
}


//检查普通电话区号
function IsTel_1(tel){
	var patrn=/^[+]{0,1}(\d){1,4}$/; 
	if (!patrn.exec(tel)) 
		return false;
	 else
	 	return true;
}
//检查普通电话
function IsTel_2(tel){
	
	var patrn=/^(\d){1,12}$/; 
	if (!patrn.exec(tel)) 
		return false;
	 else
	 	return true;
}

function changeMainBox(){
	//var choose_zhu=document.all.choose_zhu.checked;
	
	var time = document.all.aae035_str.value;
	/*if(choose_zhu){
			var i;
			var addDate=Ext.getCmp('list2').store;
			for(i=0;i<addDate.data.length; i++){
				var aae140=addDate.data.itemAt(i).get("aae140");
				if(aae140=="30"){
					addDate.data.itemAt(i).set("alerttime",time);
				}
			}
	}else{*/
			var i;
			var addDate=Ext.getCmp('list2').store;
			for(i=0;i<addDate.data.length; i++){
				var aae140=addDate.data.itemAt(i).get("aae140");
				if(aae140=="30"){
					addDate.data.itemAt(i).set("alerttime",SysParam.sysdate.format('Ym'));
				}
			}
	//}
}



