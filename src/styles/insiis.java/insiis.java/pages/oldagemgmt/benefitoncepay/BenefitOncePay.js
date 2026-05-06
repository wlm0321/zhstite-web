
	var canSave = false;
	var canSave2 = false;
	var flag1 = "1";
	var aaz002;
	var year;
	var month;
	var aaz159;
	var flagPrint = false;
    var eie999;
    var countnum;
	
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//参加工作日期
		var aac007s = record.aac007;
		document.all.aac007.value = Math.round(aac007s/100);
		getOtherInfo(record.aac003,record.aae135,record.aac001,getOtherInfoSucc,null);
		checkJoinInsurance(aac001,MDParam.param1,checkJoinInsuranceSucc,checkJoinInsuranceFail);
		
		checkUnemploy(aac001,checkUnemploySucc,null);
		if(MDParam.param1 == "RTTRMT_CALC_CORP_ONCEPAY"){
			
			  checkPersonIsOldageTransferOrNot(aac001,checkPersonIsOldageTransferOrNotSuccess,checkPersonIsOldageTransferOrNotFail); 
				
				var aac004=record.aac004;
		  		var aac006=record.aac006;
		  			document.all.aac006.value=aac006;
		  				document.all.aac004.value=aac004;
//		  		var data=SysParam.sysdate.format('Ymd');
//		  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
//		  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
//		  		var nl=parseInt(parseInt(today)-parseInt(birth));
//		  		if(aac004=="1"){
//		  			if(parseInt(nl)>21600){
//		  				document.all.tueixi.value='1';//到退休年龄
//		  			}else{
//		  				document.all.tueixi.value='0';
//		  			}
//		  		}else if(aac004=="2"){
//		  			if(parseInt(nl)>18000){
//		  					document.all.tueixi.value='1';//到退休年龄
//		  			}else{
//		  				document.all.tueixi.value='0';	  			}
//		  		}
		}
		
		
	}
	

 
    

	function getOtherInfoSucc(response){
		if(response.data.eac157){
			document.all.eac157.value=response.data.eac157;
			doChangeDate(document.all.eac157);
		}else{
			
		}
	}
	function checkUnemploySucc(response){
		document.all.flag_szf.value = response.data;
		if(response.data == true){
			alert("该人员就业局已领取丧葬抚恤金！");
		}
	}
	
	    //////////////////校验人员是否做过养老基金的异地转入回调函数成功////////////////
    function checkPersonIsOldageTransferOrNotSuccess(response){
        if(response.data==true){
             alert("该人员已经做过养老的转出");
             odin.reset();
             return false;
        }
    
    }
	
	    //////////////////校验人员是否做过养老基金的异地转入回调函数失败////////////////
    function checkPersonIsOldageTransferOrNotFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
	
	function checkJoinInsuranceSucc(response){
		if(response.data.err=='0'){
			alert("该人员已做人员转出业务不能办理该业务");
			odin.reset();
		}
		document.all.eic022.value = response.data.eic022;
		
		eie999= response.data.eie999;
		if(eie999=='2'){
			document.getElementById("hide99").style.display="";
		}
		document.all.aaz001.value = response.data.aaz001;
		document.all.aae140.value = response.data.aae140;
		document.all.aab001.value = response.data.aab001;
		document.all.aab004.value = response.data.aab004;
		
		document.all.aaz159.value = response.data.aaz159;
		document.all.aac008.value = response.data.aac008;
		document.all.eac070.value = response.data.eac070;
		//odin.setSelectValue("eis011",response.data.eis011);
		
		odin.setSelectValue("aic161",response.data.aic161);
		document.all.aic162.value = response.data.aic162;
		if(document.all.eac070.value=="2" || document.all.eac070.value=="4"){
			document.all.eae007.value = response.data.eae007;
		}else{
			document.all.eae007.value = "";
		}
		document.all.eac066.value = response.data.eac066;
		
		var aac001 = document.all.aac001.value;
		 aaz159 = document.all.aaz159.value;
		
		if(document.all.eac070.value=="2" && response.data.flag == "1"){
			document.all.aae116.value = "1";
			if(!confirm("该人员是待遇暂停状态的!"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
	    	}	
		}
		
		if(response.data.flagPay == "1"){
//			if(!confirm("该人员在当月存在随月结算的发放记录!"+"\n"+"继续操作点 “确定”")){
//	      		odin.reset();
//	      		return;
//	    	}	

			alert("该人员在当月存在随月结算的发放记录,不能终止！!");
			odin.reset();
		}
		
		
		if(response.data.eic019!=null&&response.data.eic019!=""){//显示被征地信息
		
		// 	Ext.getCmp('mygroupBox').show();
			document.getElementById("hide10").style.display="";
			odin.setSelectValue("eic019",response.data.eic019);
			document.all.eic020.value = response.data.eic020;
			document.all.aae030.value = response.data.aae030;
			document.all.aae031.value = response.data.aae031;		
			MonthToYM();			
		}	

		checkAlreadyConfirm(aac001,aaz159,checkAlreadyConfirmSucc,checkAlreadyConfirmFail);	
		 
		
	}
	
	
	
	function eac044Change(){
    	canSave = false;
    	flag1 = "1";
    	document.all.eac046.value=document.all.eac046_old.value;
    	var aac001 = document.all.aac001.value;
    	var aac004=document.all.aac004.value;
    	 var eac044=document.all.eac044.value;
    	 
    	 if(eac044 == "05"){
	    	document.getElementById("hide111").style.display="";
	    }else{
	    	document.getElementById("hide111").style.display="none";
	    }
    	 
    	 var aae042=document.all.tueixi.value;
    	 var aac006=document.all.aac006.value;
	    if(eac044=="02"||eac044=="03"){
//	    	if(aae042=='1'){//退休
//	    		getCalcAvgWageIndex(aac001,'0',eac044,getcalculateSucc,null);
//	    	}else if(aae042=='0'){
	    		if(aac004=="1"){
	    			aac006=(parseFloat(aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+aac006.toString().substring(4,6);
	    		}else if(aac004=="2"){
	    			aac006=(parseFloat(aac006.toString().substring(0,4))+parseFloat(50)).toString()+""+aac006.toString().substring(4,6);
	    		}
	    		getCalcAvgWageIndex(aac001,aac006,eac044,getcalculateSucc,null);
//	    	}

	    }else{
	    	document.all.eic300.value=0;
	    }
	    
	    
	    

	}
	
	
	function getcalculateSucc(response){
		 		var eic300=(Math.round(response.data.key*100))/100;
		 		document.all.eic300.value=eic300;
		 		var eac046=document.all.eac046_old.value;
		 		document.all.eac046.value=(Math.round((parseFloat(eac046)+parseFloat(eic300))*100))/100;

	}
	
	function MonthToYM(){
		YMDate(document.all.eic020.value);
		document.all.eic020y.value=year;
		document.all.eic020m.value=month;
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
	
	function checkJoinInsuranceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function checkAlreadyConfirmSucc(response){
		
		document.all.aae200.value = 0;
		document.all.aae201.value = 0;
		document.all.eic014.value = 0;//指数化月平均缴费工资
		document.all.eic005.value = 0;//个人帐户累计储存额
		document.all.eic006.value = 0;//个人帐户个人缴费本息
		document.all.eic007.value = 0;//个人帐户应支付金额
		document.all.aic249.value = 0;//丧葬费
		document.all.aic250.value = 0;//抚恤金
		document.all.eic015.value = 0;//扣发养老金
		document.all.aic281.value = 0;
		document.all.aic282.value = 0;
		document.all.eic008.value = 0;
		document.all.eac046.value = 0;//支付总额
		document.all.aae042.value = SysParam.pjym;
		document.all.eic300.value = 0;
		
		var eac046=document.all.eac046.value ;
		document.all.eac046_old.value=eac046;
	}
	
	function checkAlreadyConfirmFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	
	function aae042Change(){
		var aae042 = document.all.aae042.value;//终止年月
    	if(aae042.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201001");
    		document.all.aae042.value = "";
    		canSave = false;
    		return;
    	}
    	canSave = false;
    	flag1 = "1";
    	   	
    	var pyym = SysParam.pyym;
    	if(aae042>pyym){ 		
    		odin.alert("业务期出错，先刷新后重新选择！");
    		return ;
    	}
  		
  		eac044Change();
	}
	
	function aic249Change(){
		canSave = false;
		flag1 = "0";
	}
	
	
	function doCount(){
	doChangeDate(document.all.eac157);
		var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ""){
    		odin.alert("请先选择人员！");
    		return;
    	}	
    	
    	var eac044 = document.all.eac044.value;
		if(eac044 == null || eac044 == ""){
			odin.alert("请先选择终止类型！");
    		return;
    	}	
    	var eac157=document.all.eac157.value;
    	if(eac044 == "05"&&(eac157==null||eac157=='')){
    		odin.alert("终止类型为死亡时，请填写死亡时间");
    		return;
    	}
    	var aae042 = document.all.aae042.value;
    	if(aae042 == null || aae042 == ""){
    		odin.alert("终止年月不能为空！");
    		return;
    	}	
    	var eae007 = document.all.eae007.value;
    	//Date.addMonthYM(SysParam.pjym,1); 
    	
    	var eae007 =parseInt(new String(document.all.eae007.value).substr(0,4))*12+parseInt((new String(document.all.eae007.value)).substr(4,2),10);
	    var aae042 =parseInt(new String(document.all.aae042.value).substr(0,4))*12+parseInt((new String(document.all.aae042.value)).substr(4,2),10);	
    	document.all.countnum.value=aae042-eae007+1;
    	if(eac044=='06' || eac044=='11' || eac044=='12'){
    		document.all.aae200.value = 0;
			document.all.aae201.value = 0;
			document.all.eic014.value = 0;//指数化月平均缴费工资
			document.all.eic005.value = 0;//个人帐户累计储存额
			document.all.eic006.value = 0;//个人帐户个人缴费本息
			document.all.eic007.value = 0;//个人帐户应支付金额
			document.all.aic249.value = 0;//丧葬费
			document.all.aic250.value = 0;//抚恤金
			document.all.eic015.value = 0;//扣发养老金
			document.all.aic281.value = 0;
			document.all.aic282.value = 0;
			document.all.eic008.value = 0;
			document.all.eac046.value = 0;//支付总额
			document.all.eic300.value = 0;
			document.all.aic251.value = 0;
    		canSave = true;
    		return;
    	}
    	
		var dto={};
		dto.aac001 = document.all.aac001.value;
		dto.aae140 = document.all.aae140.value;
		dto.eac070 = document.all.eac070.value;
		dto.eac044 = document.all.eac044.value;
		dto.aae042 = document.all.aae042.value;
		dto.aac007 = document.all.aac007.value;
		dto.aaz159 = document.all.aaz159.value;
		dto.aae200 = document.all.aae200.value;
		dto.aic281 = document.all.aic281.value;
		dto.aic282 = document.all.aic282.value;
		dto.aic249 = document.all.aic249.value;
		dto.aic250 = document.all.aic250.value;
		dto.eac066 = document.all.eac066.value;
		dto.eae007 = document.all.eae007.value;
		dto.eic022 = document.all.eic022.value;
		
		dto.flag1 = flag1;
		
		calculateBenefit(dto,calculateSucc,calculateFail);
		  
	}  
	
	
	function calculateSucc(response){
//		alert(document.all.eie999.value);
		var eac044=document.all.eac044.value;
		document.all.eac045.value = response.data.eac045;//死亡类型
		document.all.eic005.value = response.data.eic005;//个人帐户累计储存额
		document.all.eic006.value = response.data.eic006;//个人帐户个人缴费本息
		if(eac044=="01"){
		 	document.all.eic007.value = response.data.eic006;//个人帐户个人缴费本息
		 	document.all.eac046.value = (Math.round((response.data.eac046-response.data.eic005+response.data.eic006)*100))/100;
		 }else{
		 	document.all.eic007.value = response.data.eic007;//个人帐户应支付金额
		 	document.all.eac046.value = response.data.eac046;//支付总额
		 }
		document.all.eic008.value = response.data.eic008;//折算支付金额
		document.all.aic249.value = response.data.aic249;//丧葬费
		document.all.aic250.value = response.data.aic250;//抚恤金
		document.all.eic015.value = response.data.eic015;//扣发养老金
		document.all.aic281.value = response.data.aic281;//冒领养老金月数
		document.all.aic282.value = response.data.aic282;//冒领养老金金额
		document.all.aic251.value = response.data.aic251;
		if(response.data.szf_byg > 0){
			alert("该人员已在殡仪馆领取丧葬费："+response.data.szf_byg+"元！");
			document.all.aae014.value = "该人员已在殡仪馆领取丧葬费："+response.data.szf_byg+"元！";
		}
		
		if(response.data.eac045=='1005' || response.data.eac045=='1102'||response.data.eac045=='1004'){
			document.all.aae014.value="上一年度全国城镇居民人均可支配收入 "+response.data.czavg+" 元";//
		}
		
		var eac046=document.all.eac046.value ;
		document.all.eac046_old.value=eac046;
		
		odin.setSelectValue("aae145","21"); 
		aae145Change();
		canSave = true;
		
		var aac001 = document.all.aac001.value;
		var eac044=document.all.eac044.value;
		var aae042=document.all.aae042.value;
			 var aae042=document.all.tueixi.value;
    	 var aac006=document.all.aac006.value;
    	 var aac004=document.all.aac004.value;
    	 if(eac044=="02"||eac044=="03"){
//    		if(aae042=='1'){
//	    		getCalcAvgWageIndex(aac001,'0',eac044,getcalculateSucc,null);
//	    	}else if(aae042=='0'){
	    		if(aac004=="1"){
	    			aac006=(parseFloat(aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+aac006.toString().substring(4,6);
	    		}else if(aac004=="2"){
	    			aac006=(parseFloat(aac006.toString().substring(0,4))+parseFloat(50)).toString()+""+aac006.toString().substring(4,6);
	    		}
	    		getCalcAvgWageIndex(aac001,aac006,eac044,getcalculateSucc,null);
//	    	}
    	}else{
    		document.all.eic300.value=0;
    	}
    	
    	document.all.flag2.value = response.data.flag2;
    	if(response.data.flag2 == '1'){
    		flagPrint = true;
    	}
    	
    	
    	
    	
    	
    	
    	if(eie999!='2'){
			
		}else{
		  if(eie999=='2'){
			if(document.all.eis009.value!=null && document.all.eis009.value!='' && document.all.eis010.value!=null && document.all.eis010.value!=''){
			var eis009=document.all.eis009.value;
			var eis010=document.all.eis010.value;
			countnum=document.all.countnum.value;
			//alert(parseFloat(eis009*countnum));//330411195501012860

			var eis009s=0;
			var eis010s=0;		
			eis009s=Math.round(
			(parseFloat(eis009)-((parseFloat(eis009)*parseFloat(countnum))/180))*100 
			)/100;
				if(eis009s<=0){
					document.all.eic008.value=0;
				}else{
					document.all.eic008.value=eis009s;
				}
	
			eis010s=Math.round(
			(parseFloat(eis010)-((parseFloat(eis010)*parseFloat(countnum))/120))*100 
			)/100;
				if(eis010s<=0){
					document.all.eic005.value=0;
					document.all.eic006.value=0;
					document.all.eic007.value=0;
				}else{
					document.all.eic005.value=eis010s;
					document.all.eic006.value=eis010s;
					document.all.eic007.value=eis010s;
				}
				
			}
			
			document.all.eic015.value =0;
			document.all.aic249.value=10000;
			document.all.aic250.value=4000;
			document.all.aic249.value = response.data.aic250;//丧葬费
			document.all.aic250.value = response.data.aic249;//抚恤金
			/////////////////////////////////////////////////////////
			document.all.eic015.value = response.data.eic015;//扣发养老金
			document.all.eac046.value = Math.round((response.data.aic249+response.data.aic250+parseFloat(document.all.eic015.value)+parseFloat(document.all.eic007.value)+parseFloat(document.all.eic008.value))*100)/100;//支付总额		

		 }
		}
  	
	}
	
	function calculateFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function save(){
		var aae135=document.all.aae135.value;
		var aae136=document.all.aae136.value;
//		if(aae135==aae136){
//			alert("领取人和业务人员不能相同");
//			return;
//		}
		
		if(eie999=='2'){
			if(document.all.eis009.value == 0 || document.all.eis010.value == 0){
    			odin.alert("个帐不能为0，请输入！");
    		return;
    		}
		}
		
				
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		var eac044 = document.all.eac044.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}
    	
    	if(eac044=='06' || eac044=='11' || eac044=='12'){
    		odin.setSelectValue("aae145","21"); 
    	}else{
    		if(!canSave){
				odin.alert("请先点击[计算]按钮计算待遇！");
				return;
			}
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


		if(document.all.aae136.value!=null  &&  document.all.aae136.value!=' '   && document.all.aae136.value.length>18){
			odin.alert("身份证位数大于18位，请修改后保存");
			return;
		}
		
		document.all.param1.value = MDParam.param1;
		odin.submit(benefitOncePayForm,doSuccess,doFail);
	}
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
		aaz002 = response.data;
  		odin.alert("保存成功！",other);
  	}
  	
  	function other(){ 
		var aae145 = document.all.aae145.value;
		var aac001 = document.all.aac001.value;
		var eac044 = document.all.eac044.value;

		if(aae145 == "21" && eac044=='05' && MDParam.param1 == "RTTRMT_CALC_CORP"){	//社保直接发放
  			if(confirm("是否打印企业丧葬费、抚恤费、个人帐(专)户一次性支付结算单？")){
  				if(flagPrint){
					//odin.billPrint("JX02010101","","YWRZID "+aaz002,false);
  					//odin.billPrint("JX02010102","","YWRZID "+aaz002,false);
  					//odin.billPrint("JX02010103","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010250","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010251","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010252","","YWRZID "+aaz002,false);  	
				}else{
					//odin.billPrint("JX02010004","","YWRZID "+aaz002,false);
  					//odin.billPrint("JX02010013","","YWRZID "+aaz002,false);
  					//odin.billPrint("JX02010014","","YWRZID "+aaz002,false); 
  					odin.billPrint("JX02010250","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010251","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010252","","YWRZID "+aaz002,false); 		
				}	
  			}	
		}
        else if(MDParam.param1 == "RTTRMT_CALC_CORP_ONCEPAY"){
			if(confirm("是否打印个人帐(专)户一次性支付审批表？")){
  				odin.billPrint("JX01051601",""," AAC001 "+aac001+" GRCBID "+aaz159,true);
  				odin.billPrint("JX01051602",""," AAC001 "+aac001+" GRCBID "+aaz159,true);
  				odin.billPrint("JX01051603",""," AAC001 "+aac001+" GRCBID "+aaz159,true);
  			}
		}else if(aae145 == "21" && eac044=='05' && MDParam.param1 == "RTTRMT_CALC_GOV"){
				if(confirm("是否打印事业丧葬费、抚恤费、个人帐(专)户一次性支付结算单？")){
  				odin.billPrint("JX02010037","","YWRZID "+aaz002,true);
  				odin.billPrint("JX02010038","","YWRZID "+aaz002,false);
  				odin.billPrint("JX02010039","","YWRZID "+aaz002,false); 				
  			}
		}
  		odin.reset(); 
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
 
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	
	function getInfoFail(response){
		var aaz001 = document.all.aaz001.value;
		getBankAccountInfo1(aaz001,getInfoSucc1,getInfoFail1);
	}
	
	function getInfoSucc1(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	
	function getInfoFail1(response){
		odin.showErrorMessage(response);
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
	

	
	
	
	
	  
	
	  
	
		
  function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			var aaz001 = document.all.aaz001.value;
			var aac001 = document.all.aac001.value;
			
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
    		var aae136 = document.all.aae136.value;
    		if(aae136 != null && aae136 != ""){
    			takeBindingBankCard(aae136,gettakeBindingBankCardSussess,null);
    		}
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		
	}
function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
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
	
	function getEac044(){
		findEac044(findEac044Succ,null);
	}
	function findEac044Succ(response){
	   odin.reSetSelectData('eac044',response.data);
	   odin.setSelectValue("eac044","01");
	}
	function getEac044_(){
		  odin.setSelectValue("eac044","05");
	}
	 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aae042 = document.all.aae042.value;
		var deadtime = date.substr(0,6);
		if(aae042!=null && aae042!=''){
			if(deadtime != aae042){
				alert("死亡时间与终止年月不在同一月!");
				document.all.eac157.value='';
				return;
			}
		}
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);
    }
    
    
    
	function eis009Change(){	
		if(eie999!='2'){
			odin.alert("该人员不是被征收地接续人员退休时间在06年之前!");
				document.all.eis009.value='';
				document.all.eis010.value='';
		}		
	}
	
	function aic251change(){
		document.all.eac046.value = Math.round(( parseFloat(document.all.aic249.value) + parseFloat(document.all.aic250.value)+parseFloat(document.all.eic015.value)+parseFloat(document.all.eic007.value)+parseFloat(document.all.eic008.value)+parseFloat(document.all.aic251.value) )*100)/100;//支付总额	
	}
 
 	function aae136change(){
 		var aae136 = document.all.aae136.value;
    	if(aae136 != null && aae136 != ""){
    		takeBindingBankCard(aae136,gettakeBindingBankCardSussess,null);
    	}
 	}
 	
 	
 	function getYHLX(){
		var YHLX = document.all.YHLX.value;
		var aac001 = document.all.aac001.value;
		if(YHLX==1003){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
		}else if(YHLX==1001){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
			sql="select AAE008,AAE010 from KC54 WHERE EAZ050=3 AND AAE100=1 AND AAC001='"+aac001+"' and rownum <= 1 order by eke100 desc";
			query0(sql,query0Success,null);
		}else if(YHLX==1002){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
			sql="select AAE008,AAE010 from KC54 WHERE EAZ050=2 AND AAE100=1 AND AAC001='"+aac001+"' and rownum <= 1 order by eke100 desc";
			query0(sql,query0Success,null);
		}
	}
	function query0Success(response){
		odin.setSelectValue("aae008",response.data[0][0]);
		document.all.aae010.value=response.data[0][1];
	}
 	
    

