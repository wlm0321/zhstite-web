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
     var aaz001;
       	////////////控制日期格式////////////
 function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
}
 function checkaae035(){
 	
 	var time_1 = document.all.aae035_str.value;//缴费截至日期
     	var data=SysParam.opym;//系统日期
     	var time;
     	if(time_1.length==6){
     		time=time_1;
     	}else{
     		time=time_1.substring(0, 4) + time_1.substring(5,7)
     	}
     	if(time>data){
     		alert("变动时间大于经办时间");
     		document.all.aae035_str.value=data;
				return;
     	}
     	if(time<data){//医保系统分离：缴费日期不允许小于当前业务期--20200526沈佳/诸敏强初次测试
     				  //aae035_str标签加入只读属性
     		var ab02Store=Ext.getCmp("ab02").store;
  			for(var i=0;i<ab02Store.data.length;i++){
  				var aae140=ab02Store.data.itemAt(i).get("aae140");
  				var check=ab02Store.data.itemAt(i).get("check");
  				if((aae140=="10"||aae140=="11")&&check==true){
  					if(aac001!=""){
     					checkac43(aac001,time,data,aae140,aaz001,checkSuccess,null);
     				}		
  				}
  			}
     	}

 }
	
	
	
	
	
	 function checkSuccess(response){
     	if(response.data != null && response.data !=''){
     		var month=response.data.length;
     		var sum=0;
     		for(var i=0;i<month;i++){
     				sum=sum+response.data[i].aae022;
     		}
     		alert("产生"+month+"个月的养老退费,总共有"+Math.round(sum*100)/100);
     		 document.all.checked.checked=true;
	   		 document.all.checked.value="1";
	   		 odin.confirm("是否继续做保存?",check0);
     	}
     }
     

    function check0(btn){
		if(btn=="ok"){
			save();	
		}
	 }	

	
		///根据征收方式获取缴费方式
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
	}
	
	 function check1(btn){
		if(btn!="ok"){
			var personStore=Ext.getCmp("ab02").store;
			for(var i=0;i<personStore.data.length;i++){
					personStore.data.itemAt(i).set("check",false);
			}	
			var data=SysParam.opym;
			document.all.aae035_str.value=data;
			return false;
		}
	 }	
	
	//////////////////查找人员的险种信息/////////////////////
	var aac001;
	function findPersonInfo(response)
	{    
        aac001=response.aac001;
        document.all.aac001.value=aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aac003.value=response.aac003;
    	
    	
    	 getPersonnelShuXing(aac001,checkPersonInfoSuccess,null);	
    	
    	
    	
	}
	
	
	
	
	function checkPersonInfoSuccess(response){
		var aac004=response.data.aac004;
  		var aac006=response.data.aac006;
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		var nl=parseInt(parseInt(today)-parseInt(birth));
  		if(aac004=="1"){
  			if(parseInt(nl)>21600){
  				odin.confirm("该人员到了退休年龄，是否还继续做参保?",check10);
  			}else{
  				 getUnitsInfo(aac001,findUnitsSuccess,findUnitsFail); 
  			}
  		}else if(aac004=="2"){
  			if(parseInt(nl)>18000){
  				odin.confirm("该人员到了退休年龄，是否还继续做参保?",check10);
  			}else{	
  				 getUnitsInfo(aac001,findUnitsSuccess,findUnitsFail); 
  			}
  		}else{
  				 getUnitsInfo(aac001,findUnitsSuccess,findUnitsFail); 
  		}
	}
	
	
	
	 function check10(btn){
		if(btn=="ok"){
			if(aac001!=""){   
    	    getUnitsInfo(aac001,findUnitsSuccess,findUnitsFail); 	
    		}
		}else{
			odin.reset();
		}
	 }	
	
	
	 function findUnitsFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
	
	function findUnitsSuccess(response){
		odin.reSetSelectData('aab004',response.data);//测试是否必要
		odin.setSelectValue('aab004',response.data[0].value);
		document.all.aab004.value=response.data[0].key;//测试是否必要
		findInsureInfo();
	}
	
	
	function findInsureInfo(){
		aaz001=document.all.aab004.value;
		if(aaz001==null){
			alert("请先选择单位！");
			return;
		}
		checkPersonCut(aac001,aaz001,checkPersonCutSuccess,findUnitsFail);
		checkAac001(aac001,aaz001,checkAac001Success,null);//判断是否在同一个业务期同一个单位做过增减变动
		findAab001(aaz001,findAab001Succ,null);
		
	}
	
	function findAab001Succ(response){
		document.all.aab001.value = response.data;
	}	
function checkAac001Success(response){
     	if(!response.data){
     		odin.confirm("在同一个业务期同一个单位做过增减变动，是否继续操作?",check90);
     		
     	}
     }
     
     function check90(btn){
     	if(btn!="ok"){
			odin.reset();
		}else{
			if(aaz001==47231){
				oidn.alert("当月做的失业医保参保不能做减少只能做回退业务");
			}else{
						checkPersonCut(aac001,aaz001,checkPersonCutSuccess,findUnitsFail);
			}
		}
     }
	
	function checkPersonCutSuccess(response){
		if(response.data){
			findPersonInsureInfo(aac001,aaz001,findInsureInfoSuccess,findUnitsFail);
		}else{
			odin.confirm("该人员是退休或待退休状态，是否继续操作?",check5);
		}
	}
	
	 function check5(btn){
		if(btn=="ok"){
			findPersonInsureInfo(aac001,aaz001,findInsureInfoSuccess,findUnitsFail);
		}else{
			odin.reset();
		}
	 }	
	
	function findInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aae030=response.data[i].aae030;
            ab02Data[i].data.aic020=response.data[i].aic020;
            ab02Data[i].data.aaz157=response.data[i].aaz157;
			ab02Data[i].data.ezd001 = response.data[i].ezd001;
            ab02Data[i].data.aaz159=response.data[i].aaz159;
            ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aaz001=response.data[i].aaz001;	
  			ab02Data[i].data.aac031=response.data[i].aac031;	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		check();
	}
	
	function check(){
		var ab02Store=Ext.getCmp("ab02").store;
		for(var i=0;i<ab02Store.data.length;i++){
			var aae140=ab02Store.data.itemAt(i).get("aae140");
			var check=ab02Store.data.itemAt(i).get("check");
			if((aae140=="10"||aae140=="11")&&check==true){
				yltxcheck(aac001,yltxcheckSuccess,null);
			}
		}
	}
	
	function yltxcheckSuccess(response){
		if(response.data!=null){
			var time=document.all.aae035_str.value;
			var aac004=response.data[0].aac004;//性别
			var aac006=response.data[0].aac006;// 出生日期
			var flag1=parseFloat(aac006.toString().substring(0,4))*12+parseFloat(aac006.toString().substring(4,6));//出生
			var flag2=parseFloat(time.toString().substring(0,4))*12+parseFloat(time.toString().substring(4,6));//当前时间
			var flag=flag2-flag1;//年龄
			if(aac004=="1"){//男的退休时60女的是55
				if(flag>720||flag==720){
					odin.confirm("该人员到了退休年龄，是否继续做减少，还是做在职转退休?",check2);
				}
			}else if(aac004=="2"){
				if(flag>660||flag==660){
					odin.confirm("该人员到了退休年龄，是否继续进行操纵?",check2);
				}
			}
		}
	}
	
	
	 function check2(btn){
		if(btn!="ok"){
			var personStore=Ext.getCmp("ab02").store;
			for(var i=0;i<personStore.data.length;i++){
					personStore.data.itemAt(i).set("check",false);
			}
		   var aac001=document.all.aac001.value;
	       odin.loadPageInTab("1ff815b0116d4a9367cdaaa18108ffbe","/pages/insuredmgmt/alertretire/OpenalertretireAction.do?aac001="+aac001+"",false,"");	
		}
	 }	
	
	function clear(){
		odin.reset();
	}
	function query(){}
	function compute(){}
	

	function save(){
		var time = document.all.aae035_str.value;
		document.all.aae035.value =time	;
     	var data=SysParam.opym;
     	if(time>data){
     		alert("变动时间大于经办时间");
				return;
     	}
     	
     	var ab02Store=Ext.getCmp("ab02").store;
	 	document.all.aaz001.value=aaz001;
  	    if(aac001==""){
  	    	alert("请输入人员信息，再点保存");
  	    	return false;
  	    }
  	  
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
		 odin.ext.getCmp('ab02').stopEditing(); 
      	odin.getGridJsonData("ab02"); 
     	if(aa){
			odin.submit(document.cutinsure_wanghForm,saveSuccess,saveFail);
		}
	}
	 
	 			
	 
	 
	 
	 
	
	
	 function saveSuccess(response)
    {
  		alert('保存成功');
  		if(aaz001=="1169"||aaz001=="3689"){
     		odin.billPrint("JX20800883","","aaz002 "+response.data,true);
     	}
  		odin.reset(); 		
    }
    
     function saveFail(response){
    	odin.showErrorMessage(response);
    	//odin.reset();
    }
	
	 //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  	var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "05" : aae160="50";
         case "30" : aae160="301";
        break;
        default :   aae160="50";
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
		}else if((aae140=="10" || aae140=="11")&&(check==true)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
					}
				}
		}else if((aae140=="10" || aae140=="11")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}
		
		
    }
    
    
   

