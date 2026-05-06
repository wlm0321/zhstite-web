	
	var canSave = false;
	var canCount = true; 
	var dataCheck1 = true;
	var dataCheck2 = true;
	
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
		//出生日期
		var aac006s = record.aac006;
		document.all.aac006.value = Math.round(aac006s/100);
		//性别
		document.all.aac004.value = record.aac004;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);	//检验是否为工残人员,并读取人员的工伤信息在页面显示	
	}
	
	/**
	 * 加载工伤残人员档案失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		//odin.showErrorMessage(response);
		var aac001 = document.all.aac001.value;
		personSelected(aac001);
	}
	
	/**
	 * 加载工伤残人员档案成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		//单位ID
		document.all.aaz001.value=response.data.aaz001;
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		//人员参保关系ID
		document.all.aaz159.value=response.data.aaz159;
		//工伤认定ID
		document.all.aaz127.value=response.data.aaz127;
		//原伤残等级
		odin.setSelectValue("elc008",response.data.elc008);
		//原护理依赖等级
		odin.setSelectValue("elc009",response.data.elc009);
		//新伤残等级
		odin.setSelectValue("ala040",response.data.elc008);
		//新护理依赖等级
		odin.setSelectValue("alc060",response.data.elc009);
		//前12个月平均缴费基数
		document.all.elc001.value=response.data.elc001;
		//支付方式
		odin.setSelectValue("aae145",response.data.aae145);
		aae145Change();
		//银行行号
		odin.setSelectValue("aae008",response.data.aae008);
		//银行帐号
		document.all.aae010.value=response.data.aae010;
		//银行账户名称
		document.all.aae009.value=response.data.aae009;
		//开户银行名称
		document.all.eaz049.value=response.data.eaz049;
		//收款人姓名
		document.all.eac014.value=response.data.eac014;
		//收款人地址
		document.all.eac015.value=response.data.eac015;
		//收款人邮编
		document.all.eac016.value=response.data.eac016;
		//备注信息
		document.all.aae013.value=response.data.aae013;
		//待遇开始享受时间
		document.all.eae007.value=response.data.eae007;
		//原待遇开始享受时间
		document.all.eae007s.value=response.data.eae007;
		//待遇终止享受时间
		document.all.eae008.value=response.data.eae008;
		//工伤发生时间
		document.all.alc020.value=response.data.alc020;
		
		var alc034old = response.data.alc034old;
		if(alc034old != null && alc034old != ""){
    		var alc034 = alc034old.replace("-","");
			alc034old = alc034.replace("-",""); 
    	}
		//原伤残等级鉴定日期 
		document.all.alc034old.value=alc034old;
		
		var elc013old = response.data.elc013old;
		if(alc034old != null && alc034old != ""){
			var elc013 = elc013old.replace("-","");
			elc013old = elc013.replace("-",""); 
		}
		//原护理依赖等级鉴定日期
		document.all.elc013old.value=elc013old;
		
		var aaz127 = document.all.aaz127.value;
		checkAlreadyConfirm(aaz127,checkSucc,checkFail);//检验某人的某次工伤是否已经办理过工伤等级变更。
	}		
	
	function checkSucc(){
	
	}
	
	function checkFail(response){
		if(!confirm("该人员已经办理过工伤等级变更!"+"\n"+"继续操作点 “确定”")){
	      	odin.reset();
	    }	
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
    	
    	if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		
		if(!dataCheck1){
			alert("请先输入正确的新伤残等级鉴定日期！");
			return;
		}
		
		if(!dataCheck2){
			alert("请先输入正确的新护理等级鉴定日期！");
			return;
		}
		if(document.all.ala040.value != document.all.elc008.value){
    		if(document.all.alc034s.value==null || document.all.alc034s.value=='' ){
    			alert("请先输入正确的新伤残等级鉴定日期！");
			    return;
    		}
    	}
    	if(document.all.alc060.value != document.all.elc009.value){
    		if(document.all.elc013s.value==null || document.all.elc013s.value=='' ){
    			alert("请先输入正确的新护理等级鉴定日期！");
			    return;
    		}
    	}
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		odin.getGridJsonData("list");
		odin.submit(rankAlterForm,doSuccess,doFail);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		alert("变更成功！");
  		odin.reset(); 		
  		var aaz002 = response.data;
		var aae145 = document.all.aae145.value;
		var aae010 = document.all.aae010.value;
		var aae009 = document.all.aae009.value;
		var eaz049 = document.all.eaz049.value;
/*		
		if(aae145 == "21"){	//社保直接发放
			if(aae010==null || aae010=="" || aae009==null || aae009=="" || eaz049==null || eaz049==""){
				if(confirm("是否打印社保基金一次性支付单？")){
  					odin.billPrint("YW02010004","","YWRZID "+aaz002,true);
  				}
			}else{
  				if(confirm("是否打印工伤一次性支付单？")){
  					odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
  				}
			}	
		}
*/
//		if(aae145 == "21"){	//社保直接发放
//  			if(confirm("是否打印工伤一次性支付单？")){
//  				odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
//  			}
//		}
			 	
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
    
  
	function personSelected(aac001){
		//personData=psdata;
		odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/RetrieveInjuryRegInfoAction.do?method=retrieveInjuryRegInfo",
							{'aac001':aac001},retrieveInjuryRegInfoSuccess,null);		
	}
	
	function retrieveInjuryRegInfoSuccess(response){
		var ir;
		if(response.data.length<=0){
			odin.alert("工伤认定信息不存在，请先办理工伤认定登记");
			intelligentSearch_clear();
		}else if(response.data.length==1){
			ir=response.data[0];
		}else{
			var rs=window.showModalDialog(contextPath+"/pages/common/InjuryRegSelect.jsp",response.data,"help:no;status:no;dialogWidth:35;dialogHeight:19");
			if(rs!=null){
				ir=response.data[rs];
			}
		}
		if(ir){
			//原伤残等级
			odin.setSelectValue("elc008",ir.ala040);
			//原护理依赖等级
			odin.setSelectValue("elc009",ir.alc060);
			//新伤残等级
			odin.setSelectValue("ala040",ir.ala040);
			//新护理依赖等级
			odin.setSelectValue("alc060",ir.alc060);
			//单位ID
			document.all.aaz001.value=ir.aaz001;
			//工伤认定ID
			document.all.aaz127.value=ir.aaz127;
			//支付方式
			odin.setSelectValue("aae145","");
			//银行帐号
			document.all.aae010.value="";
			//收款人姓名
			document.all.eac014.value="";
			//收款人地址
			document.all.eac015.value="";
			//收款人邮编
			document.all.eac016.value="";
			//备注信息
			document.all.aae013.value="";
			//工伤发生时间
			document.all.alc020.value=ir.alc020s;
			
			if(ir.alc034 != null && ir.alc034 != ""){
				var alc034old = odin.Ajax.formatDate(ir.alc034);
    			var alc034 = alc034old.replace("-","");
				alc034old = alc034.replace("-","");
				//原伤残等级鉴定日期  
				document.all.alc034old.value=alc034old;
    		}
			
			if(ir.elc013 != null && ir.elc013 != ""){
				var elc013old = odin.Ajax.formatDate(ir.elc013);
    			var elc013 = elc013old.replace("-","");
				elc013old = elc013.replace("-","");
				//原护理依赖等级鉴定日期 
				document.all.elc013old.value=elc013old;
    		}
			
			var aac001 = document.all.aac001.value;
			var aaz001 = document.all.aaz001.value;
			var alc020 = document.all.alc020.value;
			//计算前12个月的平均工资
			calculateAverageSalary(aac001,aaz001,alc020,calculateSucc,null);
		}else{
			odin.reset();
		}
	}
	
	function calculateSucc(response){
		document.all.elc001.value = response.data.salary;
		document.all.eae007.value = response.data.eae007int;
		document.all.eae007s.value = response.data.eae007int;
		ala040Change();
		
		//支付方式
		odin.setSelectValue("aae145","11");
		aae145Change();
		
		var aaz001 = document.all.aaz001.value;
  		loadCompanyInfo(aaz001,loadCompanyInfoSuccfun,loadCompanyInfoFail);		
	}
	
	function loadCompanyInfoSuccfun(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		
		var aaz127 = document.all.aaz127.value;
		checkAlreadyConfirm(aaz127,checkSucc,checkFail);
	}
	
	function loadCompanyInfoFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	
	/*
	 * @param aac001 人员ID
	 * @param eae007 待遇享受时间
	 * @param elc001 平均缴费基数
	 * @param ala040 伤残等级
	 * @param alc060 护理依赖等级
	 * @param alc020 工伤发生时间
	*/
	function doCount(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	if(!canCount){
			alert("请先修改待遇享受开始时间！");
			return;
		}
		
		var aac001 = document.all.aac001.value;//人员ID
		var elc001 = document.all.elc001.value;//平均缴费基数
		var ala040 = document.all.ala040.value;//伤残等级
		var alc060 = document.all.alc060.value;//护理依赖等级
		var alc020 = document.all.alc020.value;//工伤发生时间
		var eae007 = document.all.eae007.value;//待遇享受时间
		if(ala040 == null || ala040 == ""){
    		alert("必须先选定伤残等级！");
    		return;
    	}
		if(alc060 == null || alc060 == ""){
    		alert("必须先选定护理依赖等级！");
    		return;
    	}
    	var biaoji='0';//享受待遇开始时间未改变的
    	var biaoji2='0';//伤残等级未改变的
    	if(document.all.eae007.value != document.all.eae007s.value ){
    		biaoji='1';//享受待遇开始时间已改变的
    	}
    	if(document.all.ala040.value==''){}
    	calculateBenefit(aac001,eae007,elc001,ala040,alc060,alc020,biaoji,biaoji2,calculateBenefitSucc,calculateBenefitFail);
	}
	
	/**
	 * 计算失败时调用的方法
	 */	
	 
	function calculateBenefitFail(response){
		odin.showErrorMessage(response);
	}
	
	/**
	 * 计算成功时调用的方法
	 */
	 	
	function calculateBenefitSucc(response){
		
		document.all.eac046.value=response.data.eac046;
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
    		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
    	benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		canSave= true;
	}
	
	function doChange(){
		canSave= false;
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
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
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
	
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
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

	function alc034Change(obj){
	
		var alc034s = document.all.alc034s.value;
		if(alc034s == null || alc034s == ""){
			dataCheck1 = true;
    		return;
    	}
    	if(controlDate(obj,alc034s.length) == false){
    		document.all.alc034s.value = "";
    		return;
    	}	
    	
		var temp = alc034s.replace("-","");
		var alc034ss = temp.replace("-","");
		
		var alc034old = document.all.alc034old.value;
		if(alc034old == null || alc034old == ""){
    		return;
    	}

		if(alc034ss < alc034old){
			alert("新伤残等级鉴定日期不能早于原伤残等级鉴定日期！");
			dataCheck1 = false;
		}else{
			dataCheck1 = true;
		} 
	}
	
	
	function elc013Change(obj){
		var elc013s = document.all.elc013s.value;
		if(elc013s == null || elc013s == ""){
			dataCheck2 = true;
    		return;
    	}
    	if(controlDate(obj,elc013s.length) == false){
    		document.all.elc013s.value = "";
    		return;
    	}	
    	
    	var temp = elc013s.replace("-","");
		var elc013ss = temp.replace("-","");
		
		var elc013old = document.all.elc013old.value;
		if(elc013old == null || elc013old == ""){
    		return;
    	}
		
		if(elc013ss < elc013old){
			alert("新护理等级鉴定日期不能早于原护理等级鉴定日期！");
			dataCheck2 = false;
		}else{
			dataCheck2 = true;
		} 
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
	
	/**
	 * 当开始享受年月，平均缴费基数发生改变时调用
	 */	
	function eae007Change(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		document.all.eae007.value = "";
    		alert("必须先选定人员！");
    		return;
    	}
    	
    	var eae007 = document.all.eae007.value;//待遇享受开始年月
    	if(eae007.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eae007.value = "";
    		return;
    	}
    	
		var alc020 = document.all.alc020.value;
		var alc020s = alc020.replace("-","");
		var alc020ss = alc020s.substring(0,6);
    	if(eae007 < alc020ss){
    		alert("待遇享受开始年月不能早于"+alc020ss);
    		canCount = false;
    	}else{
    		canCount = true;
    	}
		canSave= false;
	}
	
	function eae008Change(){
		var eae008 = document.all.eae008.value;//待遇享受终止年月
    	if(eae008.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eae008.value = "";
    		return;
    	}
	}
	
	function ala040Change(){
		if(document.all.ala040.value=="05" || document.all.ala040.value=="06" || document.all.ala040.value=="07" || document.all.ala040.value=="08" || document.all.ala040.value=="09" || document.all.ala040.value=="10"){
    		document.all('alc060_combo').readOnly = true;
		   	odin. setComboReadOnly ('alc060',true);
		   	odin.setDateReadOnly("elc013s",true);
  			document.all.elc013s.readOnly=true;
    	}else{
    		document.all('alc060_combo').readOnly = false;
		   	odin. setComboReadOnly ('alc060',false);
		   	odin.setDateReadOnly("elc013s",false);
  			document.all.elc013s.readOnly=false;
    	}
    	
		var ala040 = document.all.ala040.value;
		if(ala040 == "01" || ala040 == "02" || ala040 == "03" || ala040 == "04"){
			//计算出待遇享受终止时间
			var aac006 = document.all.aac006.value;
			var aac004 = document.all.aac004.value;
			if(aac004 == "1"){
				document.all.eae008.value = Date.addMonthYM(aac006,60*12);
			}
			if(aac004 == "2"){
				document.all.eae008.value = Date.addMonthYM(aac006,50*12);
			}
			
			odin.setSelectValue("aae145","11");
			aae145Change();
			
		}else{
			document.all.eae008.value = "";
			
			odin.setSelectValue("aae145","21");
			aae145Change();
			
		}
		canSave= false;
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
	
	

