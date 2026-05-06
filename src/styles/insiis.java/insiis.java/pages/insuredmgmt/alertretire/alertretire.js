		var row;
		var aac004;
		var aaz001=0;
		var checkedyb=true;
       	////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;

}
 function checkTradeRepeadSecc(response){
  		if(response.data=="该人员存在城乡居保待遇、农村养老保险待遇和社会救助待遇不可与此待遇重复"){
  		//alert("该人员存在城乡居保待遇、农村养老保险待遇和社会救助待遇不可与此待遇重复");
  		//odin.reset();
  		}else if(response.data){
  			alert(response.data)
  		}else{
  		}
  	}

 //////////////////查找人员的险种信息/////////////////////
	var aac001;
	function findPersonInfo(record)
	{     
        aac001=record.aac001;
    	document.all.aac003.value=record.aac003;
    	document.all.aae135_.value=record.aae135;
    	document.all.eac001_.value=record.eac001;
    	document.all.aac001.value=aac001;
    	document.all.aac004.value=record.aac004;
    	aac004=record.aac004;
    	checkDoubleDown(aac001,checkDoubleDownSuccess,checkDoubleDownFail);//方法用于判断是否是双低人员
    	checkTradeRepead(aac001,checkTradeRepeadSecc,null);
    	document.all.params.value=MDParam.param1;
    	if(MDParam.param1=="jubao"){
    	lastAcount(aac001,selAae079Succ,null);//获取居民医保最后一次交费时间
    	}
	}
	function selAae079Succ(response){	
		document.all.aae079.value=response.data;
	}
	function checkDoubleDownSuccess(response){
		if(response.data == null || response.data == ""){
			alert("判断双低人员出错");
		}
		
		if(response.data == "1"){
			alert("该人员是双低人员！");
		}
		
		var aac001 = document.all.aac001.value;
		var aac004 = document.all.aac004.value;
		var aic162 = document.all.aae035_str.value;
		if(aac001!=""){   
    	 	checkcxjb(aac001,checkcxjbSuccess,checkcxjbFail); 	
    	 	checdependant(aac001,checdependantSucc,null);
    	 	getAgeLimit(aac001,aac004,aic162,getAgeLimitSucc,null);
    	}
	}
	
	function checkDoubleDownFail(response){
		odin.showErrorMessage(response);
	}
	
	function getAgeLimitSucc(response)
	{
		document.all.yl.value=response.data.yl;
		document.all.yb.value=response.data.yb;
		document.all.bjyb.value=response.data.bjyb;
		document.all.yly.value=response.data.yly;
		document.all.ylm.value=response.data.ylm;
		document.all.yby.value=response.data.yby;
		document.all.ybm.value=response.data.ybm;
		document.all.yl15.value=response.data.yl15;
		document.all.bjyby.value=response.data.bjyby;
		document.all.bjybm.value=response.data.bjybm;
		document.all.yly15.value=response.data.yly15;
		document.all.ylm15.value=response.data.ylm15;
		document.all.yby15.value=response.data.yby15;
		document.all.ybm15.value=response.data.ybm15;
		document.all.yby15dj.value=response.data.yby15dj;
		document.all.ybm15dj.value=response.data.ybm15dj;
		document.all.ylsty.value=response.data.ylsty;
		document.all.ylstm.value=response.data.ylstm;
		document.all.ylst.value=response.data.ylst;
	}
	
	function changeylst(){
	     
		if(document.all.aac001.value=="" || document.all.aac001.value== null){
			alert("请先输入人员");
			return;
		}
		var aac001 = document.all.aac001.value;
		var ylsty=document.all.ylsty.value;
		var ylstm=document.all.ylstm.value;
		var ylst=document.all.ylst.value;
		var yl15=document.all.yl15.value;
		var ylst_1=parseInt(ylsty*12,  10)+parseInt(ylstm,  10);
		
		getAgeYlst(aac001,ylst,ylst_1,yl15,getAgeylstSucc,null)
		//getAgeYbnx(aac001,yl15,yl15_1,yb,getAgeyl15Succ,null);
	}
	function getAgeylstSucc(response){
		document.all.ylst.value=response.data.ylst;
		document.all.yly15.value=response.data.yly15;
		document.all.ylm15.value=response.data.ylm15;
		//document.all.yl15.value=response.data.yl15;
		//alert(response.data.yl15);
		changeyl15();
	}
	
	
	function changeyl15(){
	    // alert("----");
		if(document.all.aac001.value=="" || document.all.aac001.value== null){
			alert("请先输入人员");
			return;
		}
		var aac001 = document.all.aac001.value;
		var yly15=document.all.yly15.value;
		var ylm15=document.all.ylm15.value;
		var yl15=document.all.yl15.value;
		var yb=document.all.yb.value;
		var yl15_1=parseInt(yly15*12,  10)+parseInt(ylm15,  10);
		//alert("---"+yl15);
		getAgeYbnx(aac001,yl15,yl15_1,yb,getAgeyl15Succ,null);
	}
	
	function getAgeyl15Succ(response){
		document.all.yb.value=response.data.yb;
		document.all.yby.value=response.data.yby;
		document.all.ybm.value=response.data.ybm;
		document.all.yl15.value=response.data.yl15;
		//alert(response.data.yl15);
		changeybnx();
	}
	
	function changeybnx(){
	     
		if(document.all.aac001.value=="" || document.all.aac001.value== null){
			alert("请先输入人员");
			return;
		}
		var aac001 = document.all.aac001.value;
		var aac004 = document.all.aac004.value;
		var aic162 = document.all.aae035_str.value;
		var yby=document.all.yby.value;
		var ybm=document.all.ybm.value;
		var ybnx=parseInt(yby*12,  10)+parseInt(ybm,  10);
		getAgebj(aac001,aac004,aic162,ybnx,getAgebjSucc,null);
		
	}
	
	function getAgebjSucc(response){
		document.all.yb.value=response.data.yb;
		document.all.bjyb.value=response.data.bjyb;
		document.all.yby.value=response.data.yby;
		document.all.ybm.value=response.data.ybm;
		document.all.bjyby.value=response.data.bjyby;
		document.all.bjybm.value=response.data.bjybm;
	}
	
	function checkcxjbFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function checkcxjbSuccess(response){
		if(!response.data){
			odin.confirm("居保和职保不能同时存在，是否继续?",check09);
		}else{
			findInsureInfo();
		}
	}
	
	 function check09(btn){
		if(btn=="ok"){
				findInsureInfo();
		}else{
			odin.reset();
		}
	 }	

	function checdependantSucc(response){
		
		if(response.data){
			document.all.depentant.value = "1";
		}
	}
	
	 function check09(btn){
		if(btn=="ok"){
				findInsureInfo();
		}else{
			odin.reset();
		}
	 }							
	
	
	////////////////////修改本次参保时间//////////////////////////
     function changeTime(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date;

     	var aae035_time=date;
     	var data=SysParam.opym;
     	if(aae035_time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae035_str.value=SysParam.opym;
				return;
     	}
     	var aic162 = document.all.aae035_str.value;
     	
     	getAgeLimit(aac001,aac004,aic162,getAgeLimitSucc,null);
     	
     
     	if(aae035_time<data)
     	{
     		var end=Date.addMonthYM(data,-1);
     		aae035_time=Date.addMonthYM(aae035_time,1);
     		ab02Store=Ext.getCmp("ab02").store;
  			for(var i=0;i<ab02Store.data.length;i++)
  			{
  				var aae140=ab02Store.data.itemAt(i).get("aae140");
  				var check=ab02Store.data.itemAt(i).get("check");
  				if((aae140=="10"||aae140=="11")&&check==true)
  				{
  					if(aac001!="")
  					{
     					checkac43(aac001,aae035_time,end,aae140,aaz001,checkSuccess,null);
     				}		
  				}
  			}
     	}
     } 
     function checkSuccess(response)
     {
     	if(response.data != null && response.data !='')
     	{
     		var ylmonth,ylmoney;
     		for(var i=0;i<response.data.length;i++)
     		{
     			if(response.data[i].key=="10"||response.data[i].key=="11")
     			{
     				ylmonth=response.data[i].msg;
     				ylmoney=(Math.round(response.data[i].value*100))/100;
     			}
     		}
     		if(ylmoney!="0")
     		{
     			alert("产生养老"+ylmonth+"个月共"+ylmoney+"退费");
     		 	document.all.checked.checked=true;
	   			 document.all.checked.value="1";	
     		}
     		var changemonth=document.all.yl.value-ylmonth;
     		document.all.yl.value=changemonth;
     		document.all.yln.value=changemonth/12;
     		document.all.ylm.value=changemonth%12;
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
	
	
	 function findUnitsFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
	
	
	function findUnitsSuccess(response){
		odin.reSetSelectData('aab004',response.data);
		odin.setSelectValue('aab004',response.data[0].value);
		document.all.aab004.value=response.data[0].key;
		findInsureInfo();
	}
	
	function findInsureInfo(){
//		aaz001=document.all.aab004.value;
//		if(aaz001==null){
//			alert("请先选择单位！");
//			return;
//		}
         var aaz001_1=0;
         var aae035=document.all.aae035_str.value;
		var time=aae035.replace(/\s|\-/g, "");
		findPersonInsureInfo(aac001,aaz001_1,time,findInsureInfoSuccess,findUnitsFail);
	}
	
	function findInsureInfoSuccess(response){
		var param1 = MDParam.param1;
		var j = 0;
		var length = 0;
  		var ab02Store=Ext.getCmp("ab02").store;
  		if(param1 != null &&  param1 != "" && param1 == "jubao"){
  			length = 2;
  		}else{
  			length = response.data.length;
  		}
  		var ab02Data=new Array(length);
  		
  		for(var i=0;i<response.data.length;i++){
  		  if(param1 != null &&  param1 != "" && param1 == "jubao"){
				if(response.data[i].aae140 == "12" || response.data[i].aae140 == "17"){
					ab02Data[j]=new Ext.data.Record({});
  					ab02Data[j].data.check=true;
  					ab02Data[j].data.aae140=response.data[i].aae140;
  					ab02Data[j].data.eac070=response.data[i].eac070;
            		ab02Data[j].data.aic001=response.data[i].aic001;
            		ab02Data[j].data.aaz001=response.data[i].aaz001;
           			ab02Data[j].data.eac086=response.data[i].eac086;
            		ab02Data[j].data.aaz159=response.data[i].aaz159;
          			ab02Data[j].data.aac008=response.data[i].aac008;
          			ab02Data[j].data.aac004=response.data[i].aac004;
          			ab02Data[j].data.aic079=response.data[i].aic079;
          			ab02Data[j].data.tong=response.data[i].tong;
          			j = j + 1;
				}
		  }
		  else{
  			ab02Data[i]=new Ext.data.Record({});
  			if(response.data[i].aae140 == "10"){
  				ab02Data[i].data.check=false;
  			}else{
  				ab02Data[i].data.check=true;
  			}
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.eac070=response.data[i].eac070;
            ab02Data[i].data.aic001=response.data[i].aic001;
            ab02Data[i].data.aaz001=response.data[i].aaz001;
            ab02Data[i].data.eac086=response.data[i].eac086;
            ab02Data[i].data.aaz159=response.data[i].aaz159;
          	ab02Data[i].data.aac008=response.data[i].aac008;
          	ab02Data[i].data.aac004=response.data[i].aac004;
          	ab02Data[i].data.aic079=response.data[i].aic079;
          	ab02Data[i].data.tong=response.data[i].tong;
          	if(response.data[i].aae140=="10"||response.data[i].aae140=="11"){
          		aaz001=response.data[i].aaz001;
          	}
          	if(response.data[i].aae140=='20'||response.data[i].aae140=='21'||response.data[i].aae140=='25')
          	{
          		checkedyb=false;
          	//	document.all.checkyb_s.checked=false;
          	}
		  }
          	
  		} 
  		document.all.checkyb_s.checked=checkedyb;
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		forallcheck();
	}
	
	
	
							
						
						
						
						
						
						
	
	
	
function forallcheck(){
	var  personStore=Ext.getCmp("ab02").store;
	var aae035=document.all.aae035_str.value;
	var time=aae035.replace(/\s|\-/g, "");
		for(var j=0;j<personStore.data.length;j++){
			var aae140=personStore.data.itemAt(j).get("aae140");
			var check=personStore.data.itemAt(j).get("check");
			var aaz159=personStore.data.itemAt(j).get("aaz159");
			var aac008=personStore.data.itemAt(j).get("aac008");
			var aae140=personStore.data.itemAt(j).get("aae140");
			var aac004_old=personStore.data.itemAt(j).get("aac004");
			if(aae140.substring(0,1)=="1"&&check==true){
						checkYear(aaz159,aac008,aae140,time,checksuccfun5,null);//检查年龄
						 function checksuccfun5(response){
						     	month=response.data.key+response.data.value+response.data.tongzhang;
//						     	document.all.aic001.value=response.data.key;
//						     	document.all.aic079.value=response.data.value+response.data.tongzhang;
								errors=response.data.msg;
								if(month<180){
										var month1=parseInt(month)%12;
										var year=parseInt(month-month1)/12;
										odin.confirm("人员养老累计缴费月数只有"+year+"年"+month1+"个月不满15年，是否继续？"+errors,check4);
												
								}else{
									for(var i=0;i<personStore.data.length;i++){
										var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
										if(aae140_next=="11"||aae140_next=="40"){
											Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
										}
									}
								}
						}
	
						 //////养老选择后
						 function check4(btn){
							if(btn=="ok"){
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
									if(aae140_next=="11"||aae140_next=="40"){
										Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
									}
								}
	
								for(var j=0;j<personStore.data.length;j++){
									var aae140=personStore.data.itemAt(j).get("aae140");
									var check=personStore.data.itemAt(j).get("check");
									var aaz159=personStore.data.itemAt(j).get("aaz159");
									var aac008=personStore.data.itemAt(j).get("aac008");
									var aae140=personStore.data.itemAt(j).get("aae140");
									var aac004_old=personStore.data.itemAt(j).get("aac004");
									if((aae140=="20" || aae140=="21")&&check==true){
											checkYear(aaz159,aac008,aae140,time,checksuccfun7,null);//检查年龄
											function checksuccfun7(response){
														month=response.data.key+response.data.value+response.data.tongzhang;
														errors=response.data.msg;
														aac004=aac004_old;
														if(aac004=="1"){//是男性的
															if(month<300){
																var month1=parseInt(month)%12;
																var year=parseInt(month-month1)/12;
																odin.confirm("医疗累计缴费月数只有"+year+"年"+month1+"个月不满25年，是否继续?"+errors,check1);
															}else {////满足年限
																for(var i=0;i<personStore.data.length;i++){
																	var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
																	if(aae140_next=="21"||aae140_next=="20"){
																		Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
																	}
																}	
															}
														}else if(aac004=="2"){//女性
															if(month<240){
																var month1=parseInt(month)%12;
																var year=parseInt(month-month1)/12;
																odin.confirm("医疗累计缴费月数只有"+year+"年"+month1+"个月不满20年，是否继续?"+errors,check1);
															}else {////满足年限
																for(var i=0;i<personStore.data.length;i++){
																	var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
																	if(aae140_next=="21"||aae140_next=="20"){
																		Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
																	
																	}
																}	
															}
														}else{
															odin.confirm("人员性别不明，无法进行缴费月数判断，是否要继续进行操纵?"+errors,check1);
														}
											}
									}
									
									
								}

							}else{
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
									if(aae140_next=="11"||aae140_next=="40"||aae140_next=="11"){
										Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
									}
								}
								return false;
							}
						 }	
						
				}else if((aae140=="20" || aae140=="21")&&check==true){
				
			if(aae140=="20"){
					checkYear(aaz159,aac008,aae140,time,checksuccfun4,null);//检查年龄
					
						function checksuccfun4(response){
								month=response.data.key+response.data.value+response.data.tongzhang;
								errors=response.data.msg;
								aac004=aac004_old;
								if(aac004=="1"){//是男性的
									if(month<300){
										var month1=parseInt(month)%12;
										var year=parseInt(month-month1)/12;
										odin.confirm("医疗累计缴费月数只有"+year+"年"+month1+"个月不满25年，是否继续?"+errors,check3);
									}else {////满足年限
										for(var i=0;i<personStore.data.length;i++){
											var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
											if(aae140_next=="21"||aae140_next=="20"){
												Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
											}
										}	
									}
								}else if(aac004=="2"){//女性
									if(month<240){
										var month1=parseInt(month)%12;
										var year=parseInt(month-month1)/12;
										odin.confirm("医疗累计缴费月数只有"+year+"年"+month1+"个月不满20年，是否继续?"+errors,check3);
									}else {////满足年限
										for(var i=0;i<personStore.data.length;i++){
											var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
											if(aae140_next=="21"||aae140_next=="20"){
												Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
											
											}
										}	
									}
								}else{
									odin.confirm("人员性别不明，无法进行缴费月数判断，是否要继续进行操纵?"+errors,check3);
								}
					}
						
						
						//////基本医疗选择后
						 function check3(btn){
							if(btn=="ok"){
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=personStore.data.itemAt(i).get('aae140');
									if(aae140_next=="21"||aae140_next=="20"){
										personStore.data.itemAt(i).set("check",true);
									}
								}
								
								
								for(var j=0;j<personStore.data.length;j++){
									var aae140=personStore.data.itemAt(j).get("aae140");
									var check=personStore.data.itemAt(j).get("check");
									var aaz159=personStore.data.itemAt(j).get("aaz159");
									var aac008=personStore.data.itemAt(j).get("aac008");
									var aae140=personStore.data.itemAt(j).get("aae140");
									if((aae140=="10"||aae140=="11")&&check==true){
										checkYear(aaz159,aac008,aae140,time,checksuccfun6,null);//检查年龄
									}
									
								}
								 function checksuccfun6(response){
								     	month=response.data.key+response.data.value+response.data.tongzhang;
										errors=response.data.msg;
										if(month<180){
												var month1=parseInt(month)%12;
												var year=parseInt(month-month1)/12;
												odin.confirm("人员养老累计缴费月数只有"+year+"年"+month1+"个月不满15年，是否继续"+errors,check2);
														
										}else{
											for(var i=0;i<personStore.data.length;i++){
												var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
												if(aae140_next=="11"||aae140_next=="40"){
													Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
												}
											}
										}
								}
							}else{
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=personStore.data.itemAt(i).get('aae140');
									if(aae140_next=="21"||aae140_next=="20"){
										personStore.data.itemAt(i).set("check",false);
									}
								}	
								return false;
							}
						 }	
					
					
				}else if(aae140=="21"){
					for(var i=0;i<personStore.data.length;i++){
						var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
						var aaz159_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aaz159');
						var aac008_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aac008');
						if(aae140_next=="20"){
							checkYear(aaz159_next,aac008_next,aae140_next,time,checksuccfun4,null);//检查年龄
						}
					}
				}

			}
		}	
}
	
	

	
	
	
	
	
	
	
	
//	
//	function checkBoxAll(gridName,dataIndex){
//		var  personStore=Ext.getCmp("ab02").store;
//		for(var j=0;j<personStore.data.length;j++){
//			var aae140=personStore.data.itemAt(j).get("aae140");
//			var check=personStore.data.itemAt(j).get("check");
//			var aaz159=personStore.data.itemAt(j).get("aaz159");
//			var aaz157=personStore.data.itemAt(j).get("aaz157");
//			var aac008=personStore.data.itemAt(j).get("aac008");
//			var aae140=personStore.data.itemAt(j).get("aae140");
//			var aac004_old=personStore.data.itemAt(j).get("aac004");
//			row=j;
//			////////基本医疗
//			if((aae140=="20" || aae140=="21")&&(check==true)){
//				if(aae140=="20"){
//					checkYear(aaz157,aac008,aae140,checksuccfun1,null);//检查年龄
//					 function checksuccfun1(response){
//								month=response.data.key+response.data.value;
//								errors=response.data.msg;
//							if(aac004_old=="1"){//是男性的
//								if(month<300){
//									var month1=parseInt(month)%12;
//									var year=parseInt(month-month1)/12;
//									odin.confirm("人员基本医疗缴费月数只有"+year+"年"+month1+"个月还不满25年，是否继续进行操纵?"+errors,check1);
//								}else {////满足年限
//									for(var i=0;i<personStore.data.length;i++){
//										var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//										if(aae140_next=="21"){
//											Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
//											
//										}
//									}	
//								}
//							}else if(aac004_old=="2"){//女性
//								if(month<240){
//									var month1=parseInt(month)%12;
//									var year=parseInt(month-month1)/12;
//									odin.confirm("人员基本医疗缴费月数只有"+year+"年"+month1+"个月不满20年，是否继续进行操纵?"+errors,check1);
//								}else {////满足年限
//									for(var i=0;i<personStore.data.length;i++){
//										var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//										if(aae140_next=="21"){
//											Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
//										
//										}
//									}	
//								}
//							}else{
//								odin.confirm("人员性别不明，无法进行缴费月数判断，是否要继续进行操纵?"+errors,check1);
//							}
//					}
//				}else if(aae140=="21"){
//					for(var i=0;i<personStore.data.length;i++){
//						var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//						var aaz159_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aaz159');
//						var aaz157_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aaz157');
//						var aac008_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aac008');
//						if(aae140_next=="20"){
//							checkYear(aaz157_next,aac008_next,aae140_next,checksuccfun2,null);//检查年龄
//							function checksuccfun2(response){
//								month=response.data.key+response.data.value;
//								errors=response.data.msg;
//								aac004=aac004_old;
//								if(aac004=="1"){//是男性的
//									if(month<300){
//										var month1=parseInt(month)%12;
//										var year=parseInt(month-month1)/12;
//										odin.confirm("人员基本医疗缴费月数只有"+year+"年"+month1+"个月加上视同年限不满25年，是否继续进行操纵?"+errors,check1);
//									}else {////满足年限
//										for(var i=0;i<personStore.data.length;i++){
//											var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//											if(aae140_next=="21"||aae140_next=="20"){
//												Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
//											}
//										}	
//									}
//								}else if(aac004=="2"){//女性
//									if(month<240){
//										var month1=parseInt(month)%12;
//										var year=parseInt(month-month1)/12;
//										odin.confirm("人员基本医疗缴费月数只有"+year+"年"+month1+"个月加上视同年限不满20年，是否继续进行操纵?"+errors,check1);
//									}else {////满足年限
//										for(var i=0;i<personStore.data.length;i++){
//											var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//											if(aae140_next=="21"||aae140_next=="20"){
//												Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
//											
//											}
//										}	
//									}
//								}else{
//									odin.confirm("人员性别不明，无法进行缴费月数判断，是否要继续进行操纵?"+errors,check1);
//								}
//							}
//						}
//					}
//				}
//			}else if((aae140=="20" || aae140=="21")&&(check==false)){
//					for(var i=0;i<personStore.data.length;i++){
//						var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//						if(aae140_next=="21" || aae140_next=="20"){
//							Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
//						}
//					}
//			}
//			///////养老
//			else if((aae140=="10" || aae140=="11")&&(check==true)){
//						checkYear(aaz157,aac008,aae140,checksuccfun3,null);//检查年龄
//	   			 		 function checksuccfun3(response){
//	     					month=response.data.key+response.data.value;
//							errors=response.data.msg;
//							if(month<180){
//								var month1=parseInt(month)%12;
//								var year=parseInt(month-month1)/12;
//								odin.confirm("人员养老缴费月数只有"+year+"年"+month1+"个月不满15年，是否继续进行操纵"+errors,check2);
//							}else{
//								for(var i=0;i<personStore.data.length;i++){
//									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//									if(aae140_next=="10"||aae140_next=="11"||aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
//										Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
//									}
//								}
//							}
//						}
//						
//			}else if((aae140=="10" || aae140=="11")&&(check==false)){
//					for(var i=0;i<personStore.data.length;i++){
//						var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
//						if(aae140_next=="10"||aae140_next=="11"||aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
//							Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
//						}
//					}
//			}
//		}
//	}
//	
//	
		
		
	 function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	 	var aae035=document.all.aae035_str.value;
		var time=aae035.replace(/\s|\-/g, "");
		var aae140=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
		var aaz159=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aaz159");
		var aac008=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aac008");
		var aae140=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var aac004_old=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aac004");
		var personStore=Ext.getCmp("ab02").store;
		row=rowIndex;
		////////基本医疗
		if((aae140=="20" || aae140=="21")&&(check==true)){
			if(aae140=="20"){
				checkYear(aaz159,aac008,aae140,time,checksuccfun1,null);//检查年龄
				 function checksuccfun1(response){
							month=response.data.key+response.data.value+response.data.tongzhang;
							errors=response.data.msg;
						if(aac004_old=="1"){//是男性的
							if(month<300){
								var month1=parseInt(month)%12;
								var year=parseInt(month-month1)/12;
								odin.confirm("医疗累计缴费月数只有"+year+"年"+month1+"个月还不满25年，是否继续?"+errors,check1);
							}else {////满足年限
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
									if(aae140_next=="21"){
										Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
										
									}
								}	
							}
						}else if(aac004_old=="2"){//女性
							if(month<240){
								var month1=parseInt(month)%12;
								var year=parseInt(month-month1)/12;
								odin.confirm("医疗累计缴费月数只有"+year+"年"+month1+"个月不满20年，是否继续?"+errors,check1);
							}else {////满足年限
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
									if(aae140_next=="21"){
										Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
									
									}
								}	
							}
						}else{
							odin.confirm("人员性别不明，无法进行缴费月数判断，是否要继续进行操纵?"+errors,check1);
						}
				}
			}else if(aae140=="21"){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					var aaz159_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aaz159');
					var aac008_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aac008');
					if(aae140_next=="20"){
						checkYear(aaz159_next,aac008_next,aae140_next,time,checksuccfun2,null);//检查年龄
						function checksuccfun2(response){
							month=response.data.key+response.data.value+response.data.tongzhang;
							errors=response.data.msg;
							aac004=aac004_old;
							if(aac004=="1"){//是男性的
								if(month<300){
									var month1=parseInt(month)%12;
									var year=parseInt(month-month1)/12;
									odin.confirm("医疗缴费月数只有"+year+"年"+month1+"个月不满25年，是否继续?"+errors,check1);
								}else {////满足年限
									for(var i=0;i<personStore.data.length;i++){
										var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
										if(aae140_next=="21"||aae140_next=="20"){
											Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
										}
									}	
								}
							}else if(aac004=="2"){//女性
								if(month<240){
									var month1=parseInt(month)%12;
									var year=parseInt(month-month1)/12;
									odin.confirm("医疗缴费月数只有"+year+"年"+month1+"个月不满20年，是否继续?"+errors,check1);
								}else {////满足年限
									for(var i=0;i<personStore.data.length;i++){
										var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
										if(aae140_next=="21"||aae140_next=="20"){
											Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
										
										}
									}	
								}
							}else{
								odin.confirm("人员性别不明，无法进行缴费月数判断，是否要继续进行操纵?"+errors,check1);
							}
						}
					}
				}
			}
		}else if((aae140=="20" || aae140=="21")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="21" || aae140_next=="20"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}
		///////养老
		else if((aae140=="10" || aae140=="11")&&(check==true)){
					checkYear(aaz159,aac008,aae140,time,checksuccfun3,null);//检查年龄
   			 		 function checksuccfun3(response){
     					month=response.data.key+response.data.value+response.data.tongzhang;
						errors=response.data.msg;
						if(month<180){
							var month1=parseInt(month)%12;
							var year=parseInt(month-month1)/12;
							odin.confirm("人员养老累计缴费月数只有"+year+"年"+month1+"个月不满15年，是否继续"+errors,check2);
						}else{
							for(var i=0;i<personStore.data.length;i++){
								var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
								if(aae140_next=="11"||aae140_next=="40"){
									Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
								}
							}
						}
					}
					
		}else if((aae140=="10" || aae140=="11")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="11"||aae140_next=="30"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}
		
    }
    
    
    
    
    
 					//////基本医疗选择后
						 function check1(btn){
							if(btn=="ok"){
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=personStore.data.itemAt(i).get('aae140');
									if(aae140_next=="21"||aae140_next=="20"){
										personStore.data.itemAt(i).set("check",true);
									}
								}	
							}else{
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=personStore.data.itemAt(i).get('aae140');
									if(aae140_next=="21"||aae140_next=="20"){
										personStore.data.itemAt(i).set("check",false);
									}
								}	
								return false;
							}
						 }	
						 
						 
						 //////养老选择后
						 function check2(btn){
							if(btn=="ok"){
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
									if(aae140_next=="11"||aae140_next=="40"){
										Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
									}
								}
							}else{
								var personStore=Ext.getCmp("ab02").store;
								for(var i=0;i<personStore.data.length;i++){
									var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
									if(aae140_next=="11"||aae140_next=="40"){
										Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
									}
								}
								return false;
							}
						 }	
	

  
        
    
    
    function save(){
    	
    	//是否参加医保
    	var checkyb=document.all.checkyb_s.checked;
    	if(checkyb==true)
    	{
    		document.all.checkyb.value='1';
    	}
    	else
    	{
    		document.all.checkyb.value='0';
    	}

    	document.all.auflag.value = MDParam.auflag;
    	var flag = 0;
    	var flag2 = 0;
		var time = document.all.aae035_str.value;
		document.all.aae035.value =time.replace(/\s|\-/g, "");		
     	var aae035_time=time.replace(/\s|\-/g, "");	
     	var data=SysParam.opym;
     	if(aae035_time>data){
     		alert("变动时间大于经办时间");
				return;
     	}
     	
  	    if(aac001==""){
  	    	alert("请输入人员信息，再点保存");
  	    	return false;
  	    }
  	    odin.ext.getCmp('ab02').stopEditing(); 
      	odin.getGridJsonData("ab02"); 
     	
     	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		if(ab02Store.data.length==0){
  			alert("没有减少的险种，请不要点击保存");
  			return false;
  		}
  		
  		for(var i=0;i<ab02Store.data.length;i++){
  			var aae140=ab02Store.data.itemAt(i).get('aae140');
  			var check=ab02Store.data.itemAt(i).get("check");
  			if((aae140=="20")&&check==true){
  			 	document.all.changeFlag.value=1;
  			}
  			if(document.all.depentant.value == "1" && check == true && (aae140=="10" || aae140=="11" || aae140=="13")){
  				alert("该人员享受社会救助待遇，不允许做在职转退休业务！");
  				return false;
  			}
  			if(check == true && (aae140=="10" || aae140=="11")){
  				flag = 1;
  				
  			}
  			if(check == true && (aae140=="12" || aae140=="17")){
  				flag2 = 1;
  				
  			}
  			
  		}
  		if(flag == 1 && flag2 == 1){
  			alert("不允许人员在职转退休时同时进行养老和居保操作！");
  			return false;
  		}
  		
  		
  		
  		
  		var jj=0,s=0,ss=0;
  		for(var i=0;i<ab02Store.data.length;i++){
  			var aae140=ab02Store.data.itemAt(i).get('aae140');
  			var check=ab02Store.data.itemAt(i).get("check");
  			var aaz159=ab02Store.data.itemAt(i).get("aaz159");
  			if((aae140=="11")&&check==true){
  				jj=1;
  				break;
  			}
  		}
  		if(jj==1){
  				syqfcheck(aaz159,aae035_time,syqfcheckSuss,saveFail);
  				function syqfcheckSuss(response){
  					if(response.data){
  						alert("事业历年养老金有欠费存在不能做在职转退休!");
  						return false;
  					}else{
  						for(var i=0;i<ab02Store.data.length;i++){
				  			var aae140=ab02Store.data.itemAt(i).get('aae140');
				  			var check=ab02Store.data.itemAt(i).get("check");
				  			if((aae140=="10"||aae140=="11")&&check==false){
				  				s=2;
				  			
				  				break;
					  			}
					  		}
					  		for(var i=0;i<ab02Store.data.length;i++){
					  			var aae140=ab02Store.data.itemAt(i).get('aae140');
					  			var check=ab02Store.data.itemAt(i).get("check");
					  			 if(aae140=="20"&&check==false){
					  				ss=2;
					  
					  				break;
					  			}
					  		}
					  		if(s==2&&ss==2){
					  			alert("养老在职转退休医疗也要做在职转退休");
					  			return false;
					  		}
					  		
					     odin.submit(document.alertretire_wanghForm,saveSuccess,saveFail);
  					}
  				}
  				
  				
  		}else{
  			for(var i=0;i<ab02Store.data.length;i++){
	  			var aae140=ab02Store.data.itemAt(i).get('aae140');
	  			var check=ab02Store.data.itemAt(i).get("check");
	  			if((aae140=="10"||aae140=="11")&&check==false){
	  				s=2;
	  				break;
		  			}
		  		}
		  		for(var i=0;i<ab02Store.data.length;i++){
		  			var aae140=ab02Store.data.itemAt(i).get('aae140');
		  			var check=ab02Store.data.itemAt(i).get("check");
		  			 if(aae140=="20"&&check==false){
		  				ss=2;
		  				break;
		  			}
		  		}
		  		if(s==2&&ss==2){
		  			alert("养老在职转退休医疗也要做在职转退休");
		  			return false;
		  		}
		  		
		     odin.submit(document.alertretire_wanghForm,saveSuccess,saveFail);
  		}
	}
	
	
	
//	function checkaccountSucc(response){
//		//alert(response.data);
//		if(response.data == false){
//			alert("该人员还未进行账号绑定！");
//			//return false;
//			odin.reset();
//		}
//	}
	

	 function saveSuccess(response)
    {
  		alert('保存成功');
  		
  		var changeFlag=document.all.changeFlag.value;
  		var txny = document.all.aae035_str.value;
  		if(changeFlag==1){
  			//如果医保的年限女满20年，男满25年，链接到医保退休核定模块，如果医保的年限女未满20年，男未满25年，链接到职工补缴医保缴费年限申请模块，
  			var aac004 = document.all.aac004.value;
  			var yby = document.all.yby.value;
  			if(aac004 == "1"){
  				//男
  				if(yby >= 20){
  					var tabs=top.main.tabs;
					var aid="7FEE76C5B9DED2E38A0B477C537E84E2"; //模块编码，非子系统编码 	   
					var tab=tabs.getItem(aid);
					if (tab){tabs.remove(tab);}
    				odin.loadPageInTab("7FEE76C5B9DED2E38A0B477C537E84E2","/pages/medicalmgmt/medicalretirebenefit/Openmedicalretirebenefit1Action.do?aac001="+aac001+"",true,"");
  				}else{
  					var tabs=top.main.tabs;
					//var aid="4028c7be170ed0f701170f393cd9000f"; //模块编码，非子系统编码 	
					var aid="1dbab47173dbab1875b370a233d9074b"; 
					   
					var tab=tabs.getItem(aid);
					if (tab){tabs.remove(tab);}
    				//odin.loadPageInTab("4028c7be170ed0f701170f393cd9000f","/pages/fundcollection/fillmedyearapply/OpenfillmedyearapplyAction.do?aac001="+aac001+"",true,"");
    				odin.loadPageInTab("1dbab47173dbab1875b370a233d9074b","/pages/fundcollection/fillmedyearapply2020new/Openfillmedyearapply2020newAction.do?aac001="+aac001+"",true,"");
  				
  				}
  			}else if(aac004 == "2"){
  				//女
  				//if(txny<=201912){
  				   if(yby >= 20){
	  					var tabs=top.main.tabs;
						var aid="7FEE76C5B9DED2E38A0B477C537E84E2"; //模块编码，非子系统编码 	   
						var tab=tabs.getItem(aid);
						if (tab){tabs.remove(tab);}
	    				odin.loadPageInTab("7FEE76C5B9DED2E38A0B477C537E84E2","/pages/medicalmgmt/medicalretirebenefit/Openmedicalretirebenefit1Action.do?aac001="+aac001+"",true,"");
	  				}else{
	  					var tabs=top.main.tabs;
						//var aid="4028c7be170ed0f701170f393cd9000f"; //模块编码，非子系统编码 
						var aid="1dbab47173dbab1875b370a233d9074b"; 	   
						var tab=tabs.getItem(aid);
						if (tab){tabs.remove(tab);}
	    				//odin.loadPageInTab("4028c7be170ed0f701170f393cd9000f","/pages/fundcollection/fillmedyearapply/OpenfillmedyearapplyAction.do?aac001="+aac001+"",true,"");
	    				odin.loadPageInTab("1dbab47173dbab1875b370a233d9074b","/pages/fundcollection/fillmedyearapply2020new/Openfillmedyearapply2020newAction.do?aac001="+aac001+"",true,"");
	  				}
  				//}else{
  				   //if(yby >= 21){
	  				//	var tabs=top.main.tabs;
					//	var aid="7FEE76C5B9DED2E38A0B477C537E84E2"; //模块编码，非子系统编码 	   
					//	var tab=tabs.getItem(aid);
					//	if (tab){tabs.remove(tab);}
	    			//	odin.loadPageInTab("7FEE76C5B9DED2E38A0B477C537E84E2","/pages/medicalmgmt/medicalretirebenefit/Openmedicalretirebenefit1Action.do?aac001="+aac001+"",true,"");
	  				//}else{
	  				//	var tabs=top.main.tabs;
					//	var aid="1dbab47173dbab1875b370a233d9074b"; //模块编码，非子系统编码 	   
					//	var tab=tabs.getItem(aid);
					//	if (tab){tabs.remove(tab);}
	    			//	odin.loadPageInTab("1dbab47173dbab1875b370a233d9074b","/pages/fundcollection/fillmedyearapply2020new/Openfillmedyearapply2020newAction.do?aac001="+aac001+"",true,"");
	  				//}
  				//}
  				
  			}
  			
  			
  		}
  			
    		
  		odin.reset(); 		
    }
    
     function saveFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    function clear(){
		odin.reset();
	}
	
	function query(){}
	function compute(){}
	
	 //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
		var aae160;
	   odin.loadDataForSelectStore('aae160','AAE160',"08",null);
	   odin.setSelectValue("aae160",aae160);

    }

