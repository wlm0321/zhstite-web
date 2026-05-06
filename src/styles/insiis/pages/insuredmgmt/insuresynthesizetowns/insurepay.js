function query(){}
function compute(){}
function clear(){
	odin.reset();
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
 	
 	checkPersonInsuredInStraightpipeunits(aac001,checkPersonInsuredInStraightpipeunitsSuccess,null);
 	
 }
 
 function checkPersonInsuredInStraightpipeunitsSuccess(response){
 	if(response.data){
 		alert("该人员是直管在保人员，不能再录入");
 		clear();
 	}else{
 		checkPerson(aac001,PersoncheckSuccess,checkfail);
 		checkAc39Ad10(aac001,checkAc39Ad10Success,null);
 	}
 }
 
 
 function checkAc39Ad10Success(response){
 	if(response.data=="1"){
 		alert("该人员财务记录没有到账");
 		clear();
// 		  odin.alert("该人员财务记录没有到账，是否继续",check10);
 	}else if(response.data=="0"){
 		alert("该人员医保移交费用未测算");
 		clear();
// 		  odin.alert("该人员医保移交费用未测算，是否继续",check10);	
 	}
 }
 
 function check10(btn){
		if(btn!="ok"){
			clear();
		}
	}
 
 
 function PersoncheckSuccess(response){
 	var flag5=response.data.flag5;
 	document.all.flag5.value=flag5;
 	var flag6=response.data.flag6;
 	document.all.flag6.value=flag6;
// 	if(flag5=="1"&&flag6=="1"){
// 		alert("养老医疗都在正常参保不能参加双缴双保");
// 		odin.reset();
// 	}
 	
 	var flag3=response.data.flag3;
 	document.all.flag3.value=flag3;
 	var flag4=response.data.flag4;
 	document.all.flag4.value=flag4;
// 	if(flag3=="1"&&flag4=="1"){
// 		alert("养老医疗都正在参加双缴双保不能再参加");
// 		odin.reset();
// 	}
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
    	document.all.aaz001.value=response.data.aaz001;
  		aaz001=document.all.aaz001.value;
  		document.all.aab001_.value=response.data.aab001;
  		document.all.aab004_.value=response.data.aab004;
  		checkaaz001(aaz001,checkSuccess,checkfail);
//  		if(aac001!=null&&aac001!=""){
//  			 checkaac001(aac001,aaz001,checkaac001Success,null);
//  		}
    }
    
    function checkaac001Success(response){
    	if(response.data==null){
    		alert("在该单位下未参保过");
    		var ac01Store=Ext.getCmp("list").store;
    		ac01Store.removeAll();
    	}else{
    		if(response.data[0].flag3=="1"){
    			document.all.flag3.value="1";
    		}
    		if(response.data[0].flag4=="1"){
    			document.all.flag4.value="1";
    		}
    		
    		for(var i=0;i<response.data.length;i++){
    			var aae140=response.data[i].aae140;
    			if(aae140=="10"){
    				document.all.flag1.value="1";
    			}
    			if(aae140=="20"){
    				document.all.flag2.value="1";
    			}
    		}
    	}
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
		var gridData=readExcel("4");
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
	  			ac01Data[i].data.aae035=gridData[i][3];//变更年月
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        if(aaz001==null||aaz001==""){
        	alert("请先选择双缴双保单位");
        	odin.reset();
        }else{
        	        checkPersonInsureInfo(ac01Json,aaz001,checkPersonBatchInsureSuccess,null);  
        }
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var listStore=Ext.getCmp("list").store;
	 	var ylcheck=0
	 	var ybcheck=0;
	 	for(var i=0;i<listStore.data.length;i++){
	 		var aae140=listStore.data.itemAt(i).get("aae140");
		  	var check=listStore.data.itemAt(i).get("check");
	 		if(aae140=="10"&&check==true){
	 			ylcheck=1;
	 		}else if(aae140=="20"&&check==true){
	 			ybcheck=1;
	 		}
	 	}
	 	
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ac01Data[i] = new Ext.data.Record(response.data[i]);
			ac01Data[i].data.num=i;//序号
			ac01Data[i].data.aac001=response.data[i].aac001;
			ac01Data[i].data.ylcb=response.data[i].flag1;
			ac01Data[i].data.ybcb=response.data[i].flag2;
			ac01Data[i].data.yljf=response.data[i].flag3;
			ac01Data[i].data.ybjf=response.data[i].flag4;
			if(response.data[i].flag1=="1"&&ylcheck==1){
				ac01Data[i].data.error="养老正在参保缴费不能参加双缴双保"
				ac01Data[i].data.check=false;
			}else{
				ac01Data[i].data.error=response.data[i].error;
				ac01Data[i].data.check=response.data[i].check;
			}
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	   var num=1;
    function changeFlag(){
    	if(aac001!=null&&aac001!=""){
    		alert("人员搜索框已经选择了人不能再用这个功能");
    		document.all.checked.checked=false;
    		return false;
    	}else{
    		var aaz001_1=document.all.aaz001.value;
		       num++;
			   if(num%2==0){
			      if(aaz001_1!=null&&aaz001_1!=""){
			         getPersonInfoByAaz001(aaz001_1,PersonInfoByAaz001Success,null);
			      }else{
			      	alert("请先输入单位");
			      	document.all.checked.checked=false;
			      	return;
			      }
			   }else{
			   	  document.all.checked.checked=false;
			   	  var ac01Store=Ext.getCmp("ac01").store;
			   	  ac01Store.removeAll();
			   }
    	}
    	
    } 
    
    	   /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function PersonInfoByAaz001Success(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=true;
            ac01Data[i].data.num=i;//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 
  		var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonInsureInfo(ac01Json,aaz001,checkPersonBatchInsureSuccess,null);	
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
      		
      		odin.submit(document.InsurePayForm_zt,saveSuccess,failfun);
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
	 	//odin.reset();
	 }
	 
	 
	  function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	  		var flag3=document.all.flag3.value;
	 		var flag4=document.all.flag4.value;
	 		var flag2=document.all.flag2.value;
	 		var flag1=document.all.flag1.value;
	 		var flag5=document.all.flag5.value;
	 		var flag6=document.all.flag6.value;
	 		var listStore=Ext.getCmp("list").store;
	 		var aae140=listStore.data.itemAt(rowIndex).get("aae140");
	 		var ezd001=listStore.data.itemAt(rowIndex).get("ezd001");
	 		var check=listStore.data.itemAt(rowIndex).get("check");
	 		var aaz289=listStore.data.itemAt(rowIndex).get("aaz289");
	  	if(aac001!=null&&aac001!=""){
	 		if(aae140=="10"&&check==true){
	 			if(flag3=="1"){
	 				alert("养老已经参加过双缴双保");
					listStore.data.itemAt(rowIndex).set("check",false);
					return false;
	 			}
	 			if(flag5=="0"){
	 				alert("养老没有正常参保不能参加双缴双保");
					listStore.data.itemAt(rowIndex).set("check",false);
					return false;
	 			}else if(flag5=="1"){
	 				alert("养老正常参保缴费不能参加双缴双保");
					listStore.data.itemAt(rowIndex).set("check",false);
					return false;
	 			}
	 		}else if(aae140=="20"&&check==true){
//	 			if(flag4=="1"){
//	 				alert("基本医疗已经参加过双缴双保");
//					listStore.data.itemAt(rowIndex).set("check",false);
//  					for(var i=0;i<listStore.data.length;i++){
//  						var aae004_next=listStore.data.itemAt(i).get(aae140);
//  						if(aae004_next=="20"||aae004_next=="21"){
//  							listStore.data.itemAt(i).set("check",false);
//  						}
//  					}
//					return false;
//	 			}
//	 			 if(flag6=="0"){
//	 					alert("基本医疗没有正常参保");
//					listStore.data.itemAt(rowIndex).set("check",false);
//  					for(var i=0;i<listStore.data.length;i++){
//  						var aae004_next=listStore.data.itemAt(i).get(aae140);
//  						if(aae004_next=="20"||aae004_next=="21"){
//  							listStore.data.itemAt(i).set("check",false);
//  						}
//  					}
//					return false;
//	 			}

	 			if(flag4!="1"){
	 				if(aaz289=="2015"){
	 					var list1Store=Ext.getCmp("list").store;
		 				for(var i=0;i<list1Store.data.length;i++){
			  				var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  				var ezd001_next=list1Store.data.itemAt(i).get("ezd001");
			  				var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  				var check_next=list1Store.data.itemAt(i).get("check");
			  				if(aae004_next=="21"&&aaz289_next=="2105"){
			  					list1Store.data.itemAt(i).set("check",true);
			  				}
			  			}
	 				}else{
	 					var list1Store=Ext.getCmp("list").store;
		 				for(var i=0;i<list1Store.data.length;i++){
			  				var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  				var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  				if(aae004_next=="21"&&aaz289_next!="2105"){
			  					list1Store.data.itemAt(i).set("check",true);
			  				}else if(aae004_next=="20"&&aaz289_next!=aaz289&&check_next==true){
			  						list1Store.data.itemAt(rowIndex).set("check",false);
			  				}
			  			}
	 				}
	 				
	 			}
	 		}else if(aae140=="21"&&check==false){
	 			if(aaz289=="2105"){
	 				var list1Store=Ext.getCmp("list").store;
		 			for(var i=0;i<list1Store.data.length;i++){
			  			var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  			var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  			if(aae004_next=="20"&&aaz289_next=="2015"){
			  				list1Store.data.itemAt(i).set("check",false);
			  			}
			  		}
	 			}else{
	 				var list1Store=Ext.getCmp("list").store;
		 			for(var i=0;i<list1Store.data.length;i++){
			  			var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  			var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  			if(aae004_next=="20"&&aaz289_next!="2015"){
			  				list1Store.data.itemAt(i).set("check",false);
			  			}
			  		}
	 			}
	 			
	 		}else if(aae140=="20"&&check==false){
	 			if(aaz289!="2015"){
	 				var list1Store=Ext.getCmp("list").store;
		 			for(var i=0;i<list1Store.data.length;i++){
			  			var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  			var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  			var check_next=list1Store.data.itemAt(i).get("check");
			  			if(aae004_next=="21"&&check_next==true&&aaz289_next!="2105"){
			  				var k=0;
			  				for(var j=0;j<list1Store.data.length;j++){
			  					var aae004_next1=list1Store.data.itemAt(j).get("aae140");
			  					var check_next1=list1Store.data.itemAt(j).get("check");
			  					var aaz289_next1=list1Store.data.itemAt(j).get("aaz289");
			  					if(aae004_next1=="20"&&check_next1==true&&aaz289_next1!="2015"){
			  						k=1;
			  						break;
			  					}
			  				}
			  				if(k==0){
			  					list1Store.data.itemAt(i).set("check",false);
			  				}
			  			}
			  		}
	 			}else{
	 				var list1Store=Ext.getCmp("list").store;
	 				for(var j=0;j<list1Store.data.length;j++){
			  			var aae004_next1=list1Store.data.itemAt(j).get("aae140");
			  			var check_next1=list1Store.data.itemAt(j).get("check");
			  			var aaz289_next1=list1Store.data.itemAt(j).get("aaz289");
			  			if(aae004_next1=="21"&&check_next1==true&&aaz289_next1=="2105"){
			  					list1Store.data.itemAt(j).set("check",false);	
			  			}
	 				}
	 			
	 		}
	  	}
	  }else{
		  	if(aae140=="20"&&check==true){
		  		if(aaz289=="2015"){
	 					var list1Store=Ext.getCmp("list").store;
		 				for(var i=0;i<list1Store.data.length;i++){
			  				var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  				var ezd001_next=list1Store.data.itemAt(i).get("ezd001");
			  				var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  				var check_next=list1Store.data.itemAt(i).get("check");
			  				if(aae004_next=="21"&&aaz289_next=="2105"){
			  					list1Store.data.itemAt(i).set("check",true);
			  				}
			  			}
	 				}else{
	 					var list1Store=Ext.getCmp("list").store;
		 				for(var i=0;i<list1Store.data.length;i++){
			  				var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  				var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  				if(aae004_next=="21"&&aaz289_next!="2105"){
			  					list1Store.data.itemAt(i).set("check",true);
			  				}else if(aae004_next=="20"&&aaz289_next!=aaz289&&check_next==true){
			  						list1Store.data.itemAt(rowIndex).set("check",false);
			  				}
			  			}
	 				}
		  	}else if(aae140=="21"&&check==false){
	 			if(aaz289=="2105"){
	 				var list1Store=Ext.getCmp("list").store;
		 			for(var i=0;i<list1Store.data.length;i++){
			  			var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  			var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  			if(aae004_next=="20"&&aaz289_next=="2015"){
			  				list1Store.data.itemAt(i).set("check",false);
			  			}
			  		}
	 			}else{
	 				var list1Store=Ext.getCmp("list").store;
		 			for(var i=0;i<list1Store.data.length;i++){
			  			var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  			var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  			if(aae004_next=="20"&&aaz289_next!="2015"){
			  				list1Store.data.itemAt(i).set("check",false);
			  			}
			  		}
	 			}
	 			
	 		}else if(aae140=="20"&&check==false){
	 			if(aaz289!="2015"){
	 				var list1Store=Ext.getCmp("list").store;
		 			for(var i=0;i<list1Store.data.length;i++){
			  			var aae004_next=list1Store.data.itemAt(i).get("aae140");
			  			var aaz289_next=list1Store.data.itemAt(i).get("aaz289");
			  			var check_next=list1Store.data.itemAt(i).get("check");
			  			if(aae004_next=="21"&&check_next==true&&aaz289_next!="2105"){
			  				var k=0;
			  				for(var j=0;j<list1Store.data.length;j++){
			  					var aae004_next1=list1Store.data.itemAt(j).get("aae140");
			  					var check_next1=list1Store.data.itemAt(j).get("check");
			  					var aaz289_next1=list1Store.data.itemAt(j).get("aaz289");
			  					if(aae004_next1=="20"&&check_next1==true&&aaz289_next1!="2015"){
			  						k=1;
			  						break;
			  					}
			  				}
			  				if(k==0){
			  					list1Store.data.itemAt(i).set("check",false);
			  				}
			  			}
			  		}
	 			}else{
	 				var list1Store=Ext.getCmp("list").store;
	 				for(var j=0;j<list1Store.data.length;j++){
			  			var aae004_next1=list1Store.data.itemAt(j).get("aae140");
			  			var check_next1=list1Store.data.itemAt(j).get("check");
			  			var aaz289_next1=list1Store.data.itemAt(j).get("aaz289");
			  			if(aae004_next1=="21"&&check_next1==true&&aaz289_next1=="2105"){
			  					list1Store.data.itemAt(j).set("check",false);	
			  			}
	 				}
	 			
	 		}
	  	}
	  			
	  }
	}
	 
	 
	 function allcheckBoxClick(gridName,dataIndex){
	 	if(aac001!=null&&aac001!=""){
	 		var flag3=document.all.flag3.value;
	 		var flag4=document.all.flag4.value;
	 		var flag5=document.all.flag5.value;
	 		var flag6=document.all.flag6.value;
	 		var flag2=document.all.flag2.value;
	 		var flag1=document.all.flag1.value;
	 		var listStore=Ext.getCmp("list").store;
	 		for(var i=0;i<listStore.data.length;i++){
	 			var aae140=listStore.data.itemAt(i).get("aae140");
	 			var check=listStore.data.itemAt(i).get("check");
	 			if(aae140=="10"&&check==true){
		 			if(flag3=="1"){
		 				alert("养老已经参加过双缴双保");
						listStore.data.itemAt(i).set("check",false);
		 			}
//		 			if(flag1=="1"){
//		 				alert("企业养老正在参保缴费不能参加双缴双保");
//						listStore.data.itemAt(i).set("check",false);
//						return false;
//	 				}
	 				if(flag5=="0"){
		 				alert("养老没有正常参保不能参加双缴双保");
						listStore.data.itemAt(i).set("check",false);
						return false;
		 			}else if(flag5=="1"){
		 				alert("养老正常参保缴费不能参加双缴双保");
						listStore.data.itemAt(rowIndex).set("check",false);
						return false;
		 			}
		 		}else if(aae140=="20"&&check==true){
//		 			if(flag4=="1"){
//		 				alert("基本医疗已经参加过双缴双保");
//						listStore.data.itemAt(i).set("check",false);
//		 			}
//		 			if(flag2=="1"){
//		 				alert("基本医疗正在参保缴费不能参加双缴双保");
//						listStore.data.itemAt(i).set("check",false);
//		 			}
//		 			 if(flag6=="0"){
//	 					alert("基本医疗没有正常参保");
//						listStore.data.itemAt(i).set("check",false);
//	  					for(var j=0;j<listStore.data.length;j++){
//	  						var aae004_next=listStore.data.itemAt(j).get("aae140");
//	  						if(aae004_next=="20"||aae004_next=="21"){
//	  							listStore.data.itemAt(j).set("check",false);
//	  						}
//	  					}
//						return false;
//		 			}
		 		}
	 		}
	 	}
	 }



