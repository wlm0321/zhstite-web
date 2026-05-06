var aac001;
function findPersonInfo(record){
	 aac001=record.aac001;
}

function getOldAgeInsureInfos(){
	var aae140=document.all.aae140.value;
	  if(aac001==null||aac001==''||aac001==0){
	     	odin.alert('请输入人员信息');
	     	return false;
	  }
	    if(aae140==null||aae140==''||aae140==0){
	     	odin.alert('请输入险种');
	     	return false;
	     }
	         getOldAgeAccountInfo(aac001,aae140,getOldAgeAccountInfoSuccess,null);
}


///////////////////人员养老年度账户和人员养老实时账户/////////////////////////
var aaz159;
	function  getOldAgeAccountInfoSuccess(response){
		if(response.data!=null){
			//人员养老年度账户
  		var oldageYearStore=Ext.getCmp("grid4").store;
  		var oldageYearData=new Array();
  		for(var i=0;i<response.data.ic02Lst.length;i++){
  			oldageYearData[i]=new Ext.data.Record({});	
  			aaz159=response.data.ic02Lst[i].aaz159;	
            oldageYearData[i].data.aaa119=response.data.ic02Lst[i].aaa119;	
  			oldageYearData[i].data.aae001=response.data.ic02Lst[i].aae001;  						
  			oldageYearData[i].data.lastYearMoney=response.data.ic02Lst[i].lastyearmoney;//上年末累计储存额
  			oldageYearData[i].data.lastYearPersonMoney=response.data.ic02Lst[i].lastyearpersonmoney;//上年末累计储存额个人部分
  			oldageYearData[i].data.lastYearAccrual=response.data.ic02Lst[i].lastyearaccrual;//上年末累计储存额利息
  			oldageYearData[i].data.lastYearPersonAccrual=response.data.ic02Lst[i].lastyearpersonaccrual;//上年末累计储存额利息个人部分			
  			oldageYearData[i].data.payBase=response.data.ic02Lst[i].paybase;//本年缴费基数
  			oldageYearData[i].data.payMonths=response.data.ic02Lst[i].paymonths;//本年缴费月数			
  			oldageYearData[i].data.thisYearMoney=response.data.ic02Lst[i].thisyearmoney;//本年累计储存额
  			oldageYearData[i].data.thisYearPersonMoney=response.data.ic02Lst[i].thisyearpersonmoney;//本年末累计储存额个人部分			
            oldageYearData[i].data.thisYearAccrual=response.data.ic02Lst[i].thisyearaccrual;//本年末累计储存额利息 
            oldageYearData[i].data.thisYearPersonAccrual=response.data.ic02Lst[i].thisyearpersonaccrual;//本年末累计储存额利息个人部分 
            oldageYearData[i].data.laterYearMoney=response.data.ic02Lst[i].lateryearmoney;//年末累计储存额
  			oldageYearData[i].data.laterYearPersonMoney=response.data.ic02Lst[i].lateryearpersonmoney;//年末累计储存额个人部分			                 	 					
  			oldageYearData[i].data.eia001=response.data.ic02Lst[i].eia001;
  			oldageYearData[i].data.eac038=response.data.ic02Lst[i].eac038;
  			oldageYearData[i].data.eic209=response.data.ic02Lst[i].eic209;
  			oldageYearData[i].data.eic208=response.data.ic02Lst[i].eic208;	
  			oldageYearData[i].data.eac058=response.data.ic02Lst[i].eac058;
  		} 
  		oldageYearStore.removeAll();
  		oldageYearStore.add(oldageYearData);	
		}else{
			alert("该人员未参加此养老或没有账户信息");
			return false;
		}
	}




function query(){}
 function compute(){} 
 function save(){}

//function checkAae003(){
//	var aae0031=document.all.aae0031.value;
//	var aae0032=document.all.aae0032.value;
//	if(aae0031!=null&&aae0031!=""){
//		alert((SysParam.sysdate).substring(0,4));
//		aae0031>(SysParam.sysdate).toSting().substring(0,4) ;
//		alert("开始时间不能大于本年");
//		return false;
//	}
//	if(aae0032!=null&&aae0032!=""){
//		aae0032>(SysParam.sysdate).toSting().substring(0,4) ;
//		alert("结束时间不能大于本年");
//		return false;
//	}
//}

function billPrintData(){
	var aae0031=document.all.aae0031.value;
	var aae0032=document.all.aae0032.value;
	if(aae0031>aae0032){
		alert("开始时间不能大于结束时间");
		return false;
	}
	
	odin.billPrint("JX04210004",""," AAZ159 "+aaz159+" AAE003 "+aae0031+" AAE004 "+aae0032,true);
	
}

function clear(){
	odin.reset();
}

