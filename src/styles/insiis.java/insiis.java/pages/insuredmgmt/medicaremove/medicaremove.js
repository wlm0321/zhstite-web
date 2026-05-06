 function query(){}
function compute(){}
function clear(){
	odin.reset();
}

 	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.aae035.value=data;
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
 
 var aac001;
 function checkPersonInfo(record){
 	aac001=record.aac001;
 	eac001=record.eac001;
 	aac003=record.aac003;
 	aae135=record.aae135;
 	document.all.aac001.value=aac001;
 	document.all.eac001.value=eac001;
 	document.all.aac003.value=aac003;
 	document.all.aae135.value=aae135;
 	checkPerson(aac001,checkPersonSuccess,checkfail);
 	checkAc39Ad10(aac001,checkAc39Ad10Success,null);
 }
 
 
function checkPersonSuccess(response){
	
}
 
  function checkAc39Ad10Success(response){
 	if(response.data=="1"){
 		  odin.alert("该人员财务记录没有到账，是否继续",check10);
 	}else if(response.data=="0"){
 		  odin.alert("该人员医保移交费用未测算，是否继续",check10);	
 	}
 }
 
 function check10(btn){
		if(btn!="ok"){
			clear();
		}
}



 var aaz001;
    function getUnitsInsureInfo(response){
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
     		var ac01Store=Ext.getCmp("list").store;
  			var ac01Data=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
				ac01Data[i] = new Ext.data.Record(response.data[i]);
				ac01Data[i].data.check=false;
  			}  		
  			ac01Store.removeAll();
  			ac01Store.add(ac01Data); 
     	}
   		
   }
   
   
    //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("3");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	  			 ac01Data[i].data.num=gridData[i][0];//序号
                ac01Data[i].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i].data.aae135=gridData[i][2];//身份证
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        if(aaz001==null||aaz001==""){
        	alert("请先选择移交单位");
        	odin.reset();
        }else{
        	  checkPersonInsureInfo(ac01Json,aaz001,checkPersonBatchInsureSuccess,null);  
        }
	 }
    
    
    
     /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ac01Data[i] = new Ext.data.Record(response.data[i]);
			ac01Data[i].data.num=i;//序号
			ac01Data[i].data.aac001=response.data[i].aac001;
			ac01Data[i].data.error=response.data[i].error;
			ac01Data[i].data.check=response.data[i].check;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 
function save(){
    	
  		var listStore=Ext.getCmp("list").store;
  		if(listStore.data.length==0){
  			alert("没有减少的险种，请不要点击保存");
  			return false;
  		}
  		var s=1;
  		for(i=0;i<listStore.data.length; i++){
			if(listStore.data.itemAt(i).get("check")!=null && listStore.data.itemAt(i).get("check")!=false && listStore.data.itemAt(i).get("check")!=""){
				s=2;
				break;
			}
		}
		if(s==1){
			alert("没有勾选险种，请不要点击保存");
			return false;
		}
		
		
		for(var i=0;i<listStore.data.length;i++){
		  	var aae004=listStore.data.itemAt(i).get("aae140");
		  	var check=listStore.data.itemAt(i).get("check");
		  	if(aae004=="21"&&check==true){
		  		var k=0;
		  		for(var j=0;j<listStore.data.length;j++){
		  			  	var aae004=listStore.data.itemAt(j).get("aae140");
					  	var check=listStore.data.itemAt(j).get("check");
					  	if(aae004=="20"&&check==true){
					  		k=1;
					  		break;
					  	}
		  		}
		  		if(k==0){
		  			alert("选择了补充医疗没有选择基本医疗，请勾选");
		  			return false;
		  		}
		  	}
		}
	
	
		if(aac001==null||aac001==""){
			var ac01Store=Ext.getCmp("ac01").store;
			if(ac01Store.data.length==0){
	  			alert("没有人，请不要点击保存");
	  			return false;
	  		}
			var ss=1;
	  		for(i=0;i<ac01Store.data.length; i++){
				if(ac01Store.data.itemAt(i).get("check")!=null && ac01Store.data.itemAt(i).get("check")!=false && ac01Store.data.itemAt(i).get("check")!=""){
					ss=2;
					break;
				}
			}
			if(ss==1){
				alert("没有勾选人，请不要点击保存");
				return false;
			}
		}
		
		
    		odin.ext.getCmp('ac01').stopEditing(); 
      		odin.getGridJsonData("ac01");
      		odin.ext.getCmp('list').stopEditing(); 
      		odin.getGridJsonData("list");  
      		
      		odin.submit(document.mediacaremove_wanghForm,saveSuccess,failfun);
    }
    
      ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		
		var addStore = Ext.getCmp('ac01').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == false){
				listData[j]={};		
				listData[j].num=addStore.data.itemAt(i).get('num');	
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].ylcb=addStore.data.itemAt(i).get('ylcb');
				listData[j].yljf=addStore.data.itemAt(i).get('yljf');
				listData[j].ybjf=addStore.data.itemAt(i).get('ybjf');
				listData[j].error=addStore.data.itemAt(i).get('error');
								
				j++;
			   }	
		}
     	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}	
    	addStore.removeAll();
  		addStore.add(addData);
  		
  		var ac01Store = Ext.getCmp('ac01').store;	
  		if(ac01Store.data.length==0){
  			odin.reset();	
  		}

	}
	
		  //退休失败导出
     function expExcelData2(){
		expExcel("ac01");	
     }
	
		 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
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

