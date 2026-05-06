/**
 * 养老账户的重新结转
 * @author 周兆巍
 */
    ////////////////////////获取养老人员养老年度账户和人员养老实时账户////////////////////////////
    var aac001;
    function getPersonOldAgeAccountInfo(response){
        aac001=response.aac001;
        document.all.aac001.value=aac001;
        document.all.aac003.value=response.aac003;
        if(aac001!=null&&aac001!=""){
            getOldAgeAccountInfo(aac001,getOldAgeAccountInfoSuccess,getOldAgeAccountInfoFail);
            getAae140();
        }   	
    }
	///////////////////人员养老年度账户和人员养老实时账户/////////////////////////
	function  getOldAgeAccountInfoSuccess(response){
 		//人员养老年度账户
  		var oldageYearStore=Ext.getCmp("grid4").store;
  		var oldageYearData=new Array();
  		for(var i=0;i<response.data.ic02Lst.length;i++){
  			oldageYearData[i]=new Ext.data.Record({});		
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
  		} 
  		oldageYearStore.removeAll();
  		oldageYearStore.add(oldageYearData);

  		//人员养老实时账户
  		var oldageRealtimeStore=Ext.getCmp("grid5").store;
  		var oldageRealtimeData=new Array(); 
  		for(var i=0;i<response.data.ic50Lst.length;i++){
  			oldageRealtimeData[i]=new Ext.data.Record({});
            oldageRealtimeData[i].data.aae240=response.data.ic50Lst[i].aae240;	
  			oldageRealtimeData[i].data.eac047=response.data.ic50Lst[i].eac047; 			
  			oldageRealtimeData[i].data.aae238=response.data.ic50Lst[i].aae238;
  			oldageRealtimeData[i].data.aae100=response.data.ic50Lst[i].aae100;
  			oldageRealtimeData[i].data.aae206=response.data.ic50Lst[i].aae206;
  			oldageRealtimeData[i].data.aae237=response.data.ic50Lst[i].aae237;
  		}  
  		oldageRealtimeStore.removeAll();
  		oldageRealtimeStore.add(oldageRealtimeData);		
	}
	//////////////////回调失败////////////////////////
	function getOldAgeAccountInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	//////////////////清屏////////////////////////
	function clear(){
		odin.reset();
	}
	function save(){}
	////////////////////保存/////////////////////////////
	function save1(){
		document.all.flag.value="1";
		odin.submit(document.oldAccountBalanceAccrualForm_acc,saveSuccess,saveFail);
	}
	
	////////////////////保存/////////////////////////////
	function save2(){
		document.all.flag.value="2";
		odin.submit(document.oldAccountBalanceAccrualForm_acc,saveSuccess,saveFail);
	}
	
	function saveSuccess(response){
		odin.alert("保存成功",doOther);
	}
	
	function doOther(){
		if(aac001!=null&&aac001!=""){
            getOldAgeAccountInfo(aac001,getOldAgeAccountInfoSuccess,getOldAgeAccountInfoFail);
        } 
	}
	
	function saveFail(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
	function getAae140KeyAndValueSuccess(response){
       odin.reSetSelectData('aae140',response.data);	
	   odin.setSelectValue("aae140",response.data[0].key);
                
	}
	function getAae140(){
		getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null,true,true);	
	}
	       
       

