	var zzz999;
	var flag_1=true;
	var aa;
	var eae008;
	function retrivePersonInfo(response){
		var eab036 = document.all.eab036.value;
		var eab037 = " ";
	    eae008 = document.all.eae008.value;
		
		
		zzz999 = document.all.zzz999.value;
		if(zzz999 == null || zzz999 == ""){
			odin.alert("请选择查询类别");
    		return; 
    	}
    	if(eae008 == null || eae008 == ""){
			odin.alert("请选择领取年月");
    		return; 
    	}		
		retrivePerson(eab036,eab037,zzz999,eae008,retrivePersonSucc,doFail);
	}
	
	function retrivePersonSucc(response){
		var personInfoLst=response.data;
		var gridItemStore=Ext.getCmp("gridItem").store;
		var itemData = new Array(personInfoLst.length);	
		var count=0;
		var femail=0;
		
		var sum=0;
		var banknum=0;
		var num=0;

		for(var i=0;i<personInfoLst.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.flag = false;
			itemData[i].data.aac001 = personInfoLst[i].aac001;
			itemData[i].data.eac001 = personInfoLst[i].eac001;
			itemData[i].data.aac003 = personInfoLst[i].aac003;
			itemData[i].data.aac004 = personInfoLst[i].aac004;
			itemData[i].data.ejc004 = personInfoLst[i].ejc004;
			itemData[i].data.ejc016 = personInfoLst[i].ejc016;
			itemData[i].data.ejc001 = personInfoLst[i].ejc001;
			itemData[i].data.eae007=new String(parseInt(new String(personInfoLst[i].eae007).substr(0,4)))+"-"+(new String(personInfoLst[i].eae007)).substr(4,2);
			itemData[i].data.eae008=new String(parseInt(new String(personInfoLst[i].eae008).substr(0,4)))+"-"+(new String(personInfoLst[i].eae008)).substr(4,2);
			//itemData[i].data.ejc007 = SysParam.sysdate.format('Y-m-d');
			itemData[i].data.aae135 = personInfoLst[i].aae135;
			itemData[i].data.ajc151 = personInfoLst[i].ajc151;
			//itemData[i].data.ajc076 = personInfoLst[i].ajc076;

			if(parseInt(eae008.substr(0,4)+eae008.substr(5,2))!=null && parseInt(eae008.substr(0,4)+eae008.substr(5,2))>201109){
				itemData[i].data.ajc076 = 0;
				itemData[i].data.dantong = 0;		
			}else if (parseInt(eae008.substr(0,4)+eae008.substr(5,2))!=null && parseInt(eae008.substr(0,4)+eae008.substr(5,2))<=201109){
				itemData[i].data.ajc076 = 0;
				itemData[i].data.dantong = 0.0;		
			}				
			num=num+1;
			banknum=banknum+ personInfoLst[i].ajc151;
			sum=sum+ personInfoLst[i].ajc151;		
			if(personInfoLst[i].aac004==2){
				femail=femail+1;
			}

		}
		
		document.all.num.value=parseFloat(num.toFixed(2));
		document.all.sum.value= parseFloat(sum.toFixed(2));
		document.all.banknum.value=parseFloat(banknum.toFixed(2));;
		gridItemStore.removeAll();
		gridItemStore.add(itemData);
	}

	function query(){
		retrivePersonInfo();
	}
	
	function clear(){}
	function compute(){}
	
	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
    }

	function eab036Change(){
		var eab036 = document.all.eab036.value;
		if(eab036 == null || eab036 == ""){
    		return; 
    	}
		filter="aaa105='"+eab036+"'";
		odin.loadDataForSelectStore('eab037','EAB037',null,filter);
		odin.setSelectValue("eab037","");
	}
 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		
		if(date!=null && date!=""){
			date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
			obj.value=date.substr(0,4)+"-"+date.substr(4,2);
			
		}

    }
    
    function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	
	function doCounts(){
		 if(aa!=null && aa!=''){//不为空的为街道用户	
			odin.alert("街道用户无生成名册权限！");
			return;	
		 }	
		var eae008 = document.all.eae008.value;
		var eab036 = document.all.eab036.value;
		var money = document.all.money.value;
		
		if(eae008==null || eae008==""){
			odin.alert("请先输入“领取年月”！");
			return;
		}
		if(eab036==null || eab036==""){
			odin.alert("请先选择“所属镇/街道”！");
			return;
		}
		if(money==null || money==""){
			odin.alert("请先选择“所属镇/街道”！");
			return;
		}
		if(!confirm("是否进行“生成名册”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		
		eae008 = eae008.replace(/\s|\-/g, "");
		dochanges(eae008,money,eab036,doCountsSucc,doCountsFail);
	}
	function doCountsSucc(){
		alert("生成名册成功");
	}
	function doCountsFail(response){
		odin.showErrorMessage(response);
	}
	
	
	function doCount(){
		var eae008 = document.all.eae008.value;
		var eab036 = document.all.eab036.value;
		
		if(eae008==null || eae008==""){
			odin.alert("请先输入“领取年月”！");
			return;
		}
		if(eab036==null || eab036==""){
			odin.alert("请先选择“所属镇/街道”！");
			return;
		}
		if(!confirm("是否进行“记帐”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
	    
	    eae008 = eae008.replace(/\s|\-/g, "");
		payBalance(eae008,eab036,payBalanceSucc,payBalanceFail);
	}	
	
	function payBalanceSucc(response){
		alert("记帐完成！");
	}
	
	function payBalanceFail(response){
		odin.showErrorMessage(response);
	}
	
	
	function doback(){
		if(flag_1==false){
			odin.alert("您无回退操作权限！")
			return;
		}
		
		var eae008 = document.all.eae008.value;
		var eab036 = document.all.eab036.value;
		
		if(eae008==null || eae008==""){
			odin.alert("请先输入“领取年月”！");
			return;
		}
		if(eab036==null || eab036==""){
			odin.alert("请先选择“所属镇/街道”！");
			return;
		}
		if(!confirm("是否进行“记帐回退”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
	    
	    eae008 = eae008.replace(/\s|\-/g, "");
		rollback(eae008,eab036,rollbackSucc,rollbackFail);
	}	
	
	function rollbackSucc(response){
		alert("回退完成！");
	}
	
	function rollbackFail(response){
		odin.showErrorMessage(response);
	}	
	
  	function print(){	
  		var sel_data  = eval("eab036_select");
  		for(var m=0;m<sel_data.length;m++){
	        if(sel_data[m][0] == document.all.eab036.value){
	            var values = sel_data[m][1];
	            break;
	        }
        }      
  	
  		if(zzz999==1){//应发名册
  			var eab036=document.all.eab036.value
  			var eae008=document.all.eae008.value;
  			var eae008s= eae008.substr(0,4)+""+eae008.substr(5,2);
  				
  			odin.reportPrint("JX02030118","Q002"," YWNY "+eae008s+" JD "+eab036+" JDZWM "+values+" year "+eae008.substr(0,4)+" month "+eae008.substr(5,2)+ " AAE011 " +aae011  );
  						
  		}
  		if(zzz999==2){//实发名册
  			var eab036=document.all.eab036.value
  			var eae008=document.all.eae008.value;
  			var eae008s= eae008.substr(0,4)+""+eae008.substr(5,2);
  			
  			odin.reportPrint("JX02030119","Q001"," YWNY "+eae008s+" JD "+eab036+" JDZWM "+values+" year "+eae008.substr(0,4)+" month "+eae008.substr(5,2) + " AAE011 " +aae011 );
  		}
  		if(zzz999==3){//停发名册
  			var eab036=document.all.eab036.value
  			var eae008=document.all.eae008.value;
  			var eae008s= eae008.substr(0,4)+""+eae008.substr(5,2);
  			odin.reportPrint("JX02030120","Q001"," YWNY "+eae008s+" JD "+eab036+" JDZWM "+values+" year "+eae008.substr(0,4)+" month "+eae008.substr(5,2) + " AAE011 " +aae011 );
  		}
  }

