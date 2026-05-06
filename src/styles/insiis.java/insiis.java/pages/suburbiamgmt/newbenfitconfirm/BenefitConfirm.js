	var canSave=false;
	var year;
	var month;
	
	function doSelect(record){
		
	
		if(MDParam.param1=='RTTRMT_CALC_CORP_PATCH'){//二次计发
	 		if(!confirm("二次计发，是否继续")){
				odin.reset();
				return;
			}
		}
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//出生日期
		document.all.aac006.value = record.aac006;
		//性别
		document.all.aac004.value = record.aac004;
		var aac001 = document.all.aac001.value;
		var aac006 = document.all.aac006.value; 
		document.all.params.value=MDParam.param1;
		 
		basicVerify(aac001,aac006,MDParam.param1,basicVerifySucc,basicVerifyFail);		
		lastAcount(aac001,selAae079Succ,null);
	}
	function selAae079Succ(response){	
		document.all.aae079.value=response.data;
	}
	 function basicVerifySucc(response){
	 	 
	  if(MDParam.param1=='RTTRMT_CALC_CORP'){//计发
	 	document.all.aic165.value=0;
	 	document.all.enc003.value=0;
	 	document.all.enc005.value=0;
	 	document.all.enc002.value=0;
	 	document.all.enc004.value=0;
	 	document.all.enc006.value=0;
	 	document.all.eic009.value=0;
	 	document.all.eac062.value=0;
	 	document.all.eac063.value=0;	 
	 		
	 	document.all.aaz159.value=response.data.aaz159;
	 	document.all.aaz159s.value=response.data.aaz159s;
	 	
	 	document.all.aae201.value=response.data.aae201;
	 	document.all.aac022.value=0;
	 	
	 
		document.all.aic162.value=response.data.aic162;
		//alert(response.data.eae007);
		document.all.eae007.value = response.data.eae007;
		
		odin.setSelectValue("enc001","00");
		odin.setSelectValue("enc010","0");
	 	
	 	document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
	
		aab001Change();
	 	
	 	MonthToYM()	;//月转为年月
	 	}else if(MDParam.param1=='RTTRMT_CALC_CORP_PATCH'){//二次计发
	 		
	 			document.all.eie002.value="1";					
				//document.all.aic162.value=Date.parseDate(response.data.aic162,"Y-m-d");			
				document.all.aic162.value=new String(response.data.aic162).substr(0,10);
				//alert(response.data.aae201);
				document.all.aae201.value=response.data.aae201;
				odin.setSelectValue("aae145",response.data.aae145);
				odin.setSelectValue("aae008",response.data.aae008);
				document.all.aae010.value=response.data.aae010;
				document.all.aac022.value=0;
				document.all.aae005.value=response.data.aae005;
				document.all.aae006.value=response.data.aae006;
				document.all.aae007.value=response.data.aae007;
				document.all.enc010.value=response.data.enc010;
				document.all.eae007.value=response.data.eae007;
				odin.setSelectValue("enc001",response.data.enc001);
				odin.setSelectValue("enc010",response.data.enc010);
			MonthToYM()	;//月转为年月
	 	}
	 	odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
	 	document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
	 	document.all.aaz159.value=response.data.aaz159;
	 	document.all.aaz159s.value=response.data.aaz159s;
	 	document.all.cxshbt.value=response.data.cxshbt;
		aab001Change();
	    
	 	var aac001=document.all.aac001.value;
	 	takeBindingBankCard(aac001,gettakeBindingBankCardSussess,null);
	 	getOldAgeAccountInfo(aac001,'',getOldAgeAccountInfoSuccess,getOldAgeAccountInfoFail);
	 	
	 }  
	 //获取绑定银行账号
	 function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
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
  			oldageYearData[i].data.eac058=response.data.ic02Lst[i].eac058;
  		} 
  		oldageYearStore.removeAll();
  		oldageYearStore.add(oldageYearData);

  	/**	//人员养老实时账户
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
  		oldageRealtimeStore.add(oldageRealtimeData);	**/	
	}
	function  getOldAgeAccountInfoFail(response){
	    odin.showErrorMessage(response);
	}
	
	 
	 
	function basicVerifyFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function MonthToYM(){
    	YMDate(document.all.aae201.value);
		document.all.aae201y.value=year;
		document.all.aae201m.value=month;	
		
//		YMDate(document.all.aac022.value);
//		document.all.aac022y.value=year;
//		document.all.aac022m.value=month;
    }
    function YMToMonth(){
    	Months(document.all.aae201y.value,document.all.aae201m.value);
		document.all.aae201.value=month;
		
//		Months(document.all.aac022y.value,document.all.aac022m.value);
//		document.all.aac022.value=month;
    	
    }
    function Months(y,m){
		month=Number(y)*12+Number(m);
	}
    function YMDate(time){
		year=time/12;
		month=time%12;
	 	if (year >= 0){
        	year = Math.floor(year); //返回值为小于等于其数值参数的最大整数值。
    	}else{
        	year = Math.ceil(year); //返回值为大于等于其数字参数的最小整数。
    	}  
	}
    
    
    
    
    	
	function doCount(){
		
		var enc001 = document.all.enc001.value;
		var aac001 = document.all.aac001.value;
		
		var aic162 = document.all.aic162.value;
		var eae007 = document.all.eae007.value;
		if(enc001==null || enc001==''){
			odin.alert("请选择人员类型");
		}
		if(aac001==null || aac001==''){
			odin.alert("请查找人员");
		}
		if(aic162==null || aic162==''){
			odin.alert("请选择退休时间");
		}
		if(eae007==null || eae007==''){
			odin.alert("请选择待遇开始年月");
		}
		
		
			
		var aae201=document.all.aae201.value;	
		var aaz159=document.all.aaz159.value;	
		var aaz159s=document.all.aaz159s.value;	
		var aic162=document.all.aic162.value;
			
		if(enc001!='01'){//普通人员
				document.all.aac022.value=0;
//				document.all.aac022y.value=0;
//				document.all.aac022m.value=0;
			calCommon(aac001,aaz159,aaz159s,aic162,aae201,eae007,MDParam.param1,doCountSuccess,basicVerifyFail);
			
		}
		if(enc001=='01'){//退伍军人
		
		YMToMonth();	//军龄换成月份		
			
		var aac022=	parseInt(new String(document.all.aac022.value))*12
			calSoldier(aac001,aaz159,aaz159s,aic162,aae201,aac022,eae007,MDParam.param1,doCountSuccess,basicVerifyFail);
			
			
		}
	
	}
	//
	function doCountSuccess(response){
			var aa=0;
			document.all.aic165.value=response.data.aic165;
			document.all.aic167.value=response.data.aic167;
			document.all.enc003.value=response.data.enc003;
			document.all.enc005.value=response.data.enc005;
			document.all.enc002.value=response.data.enc002;
			document.all.enc004.value=response.data.enc004;
			document.all.enc006.value=response.data.enc006;
			document.all.eic009.value=response.data.eic009;
			document.all.eac062.value=response.data.eac062;

			
			
			
//			var eic009=document.all.eic009.value;
//			//计算补发月数 
//	
//			var eae007 = document.all.eae007.value;		
//			//var 	month_now=new Date(SysParam.sysdate);
//			var 	month_now=new Date();
//			var eac062=(month_now.getYear()*12+month_now.getMonth()+1) -(eae007.toString().substr(0,4)  *12+eae007.toString().substr(4,2) *1 -1);
//			document.all.eac062.value=eac062;
//			  //补发金额
//			document.all.eac063.value= eac062*eic009;	
			
			
		
			
			var eic009_1=0.0;
			var benefitListStore=Ext.getCmp("list").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    			eic009_1=eic009_1+parseFloat(response.data.list[i].aae019);
    				
    			aa=aa+parseFloat(response.data.list[i].eac063);
   
    			
    		}
    		
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  						
			document.all.eac063.value=aa.toFixed(2);
			
			if(MDParam.param1=='RTTRMT_CALC_CORP_PATCH'){//二次计发			
				
				//aa=aa-response.data.eac063;
				//document.all.eac063.value=aa.toFixed(2);
				//document.all.eic009.value=eic009_1.toFixed(2);	
				document.all.eac063.value=response.data.eac063;
				document.all.eic009.value=response.data.eic009;
					
			}		
			 
			
			
			canSave=true;
	}
	
	/**
	 * 获取绑定银行卡信息
	 */
	function aae136change()
	{
		var aac001=document.all.aac001.value;
		getReciAcc(aac001,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
	}
	
	
	function save(){
		
		var aac001 = document.all.aac001.value;
		if(aac001==null || aac001==''){
			odin.alert("请查找人员");
			return;
		}
		
		if(!canSave){
			odin.alert("请先计算");
			return;
		}
		
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				odin.alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		
		
		odin.getGridJsonData("list"); 
		odin.submit(benefitSuburbiamgmtForm,doSuccess,basicVerifyFail);
	
		
	}

	function doSuccess(response){
		
		
		var sfdy = response.data.sfdy;
		if(sfdy="1"){
			report7(response.data.aac003,
				      'report7',
				      response.data.aac147,//身份证
				      response.data.djnum,//单据号
				      response.data.aac003,//姓名
				      response.data.aac004,//性别
				      response.data.aae006,//地址
				      response.data.aaf013,//镇
				      response.data.aaf030,//社区
				      response.data.aac067,//电话
				      response.data.bab110,//征地时间
				      response.data.bac032,//县市区
				      response.data.eae007a,//
				      response.data.eae007b,//
				      response.data.aae010kh,//
				      response.data.aae008,//
				      response.data.aae010,//
				      response.data.aae013// 
				      ); 
			
		} 
  		odin.alert("保存成功",doReset);
  	}
    
    function doReset(){
    	odin.reset();
    }

	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	



	function aic162Date(obj){
		var aic162 = document.all.aic162.value;
    	if(aic162 == null || aic162 == ""){
    		return; 
    	}  
    	if(controlDate(obj,aic162.length) == false){
    		document.all.aic162.value = "";
    		return;
    	}    
    	var aic162s = document.all.aic162.value;
		var aic162ss = aic162s.replace("-","");
		aic162s = aic162ss.replace("-",""); 	
		document.all.eae007.value = Date.addMonthYM((parseInt(aic162s)/100),1);
		canSave = false; 
	}

	function eae007Change(){
		canSave=false;
	}

	function enc001Change(){
		var enc001=document.all.enc001.value;
		if(enc001=="00"){
					document.all.enc002.value=0;
					document.all.enc004.value=0;
					document.all.enc006.value=0;
			}
	canSave=false;
	}
  function aac022Change(){
  	canSave=false;
  }
  function aac022Change(obj){	
		
		
		if(parseInt(new String(document.all.aac022_start.value))>parseInt(new String(document.all.aac022_end.value))){
				odin.alert("参军开始时间不能大于结束时间，请重先输入！");
				document.all.aac022.value='';
				
    			return;
		}	
		if(document.all.aac022_start.value!=null && document.all.aac022_end.value!=null  &&  document.all.aac022_start.value!='' && document.all.aac022_end.value!=''        ){		
		var aac022_start =	parseInt(new String(document.all.aac022_start.value).substr(0,4))*12+parseInt((new String(document.all.aac022_start.value)).substr(4,2)*1);
	    var aac022_end =	parseInt(new String(document.all.aac022_end.value).substr(0,4))*12+parseInt((new String(document.all.aac022_end.value)).substr(4,2)*1);		
		document.all.aac022.value= Math.ceil((aac022_end+1 -aac022_start)/12);			
		}
		canSave = false; 
	}
	  function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}


