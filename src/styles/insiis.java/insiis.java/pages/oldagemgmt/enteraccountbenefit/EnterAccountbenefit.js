
	//检索是否审批过
	var iaa1Lst;
	var flag1 = true;
	var x=1;
	var canSave=false;
	var year;
	var month;
	var message;
	var aaz002;
	var sjsbFlag=false;
	var aac001;
	function checkEnterbenefitConfirm(response){
		document.all.aac001.value=response.aac001;
		aac001=response.aac001; 
		var aae136=response.aae135;
		canEnjoyFixBenefit(aac001,canEnjoyFixBenefitSuccess,doFail);
		
		//获取绑定银行账号
		getBankAcc(aae136,getBankAccSucc,null);
	} 	
	function getBankAccSucc(response)
	{
		if(response.data.aae008==''||response.data.aae010==null)
		{
			alert("无绑定账号!");
		}
		else
		{
			odin.setSelectValue('aae008',response.data.aae008);
			document.all.aae010.value=response.data.aae010;
		}
	}
	function canEnjoyFixBenefitSuccess(response){ 
	
		if(response.data){	
   			
   			document.all.aab001.value=response.data.aab001;
   			aab001Change();
   		
			odin.setSelectValue("aic161",response.data.aic161);
			
			document.all.aic162t.value = response.data.aic162t;
			document.all.eae007.value = Date.addMonthYM(response.data.aic162t,1);
			
			document.all.aae200.value=response.data.aae200;
			document.all.aae201.value=response.data.aae201;
			document.all.eic022.value=response.data.aae200+response.data.aae201;
			
			MonthToYM()	;//月转为年月
			
			odin.setSelectValue("aae145","11");
	
			odin.setSelectValue("eab009",response.data.eab009);
			odin.setSelectValue("eab030",response.data.eab030);
			document.all.aae005.value=response.data.aae005;
			document.all.aae006.value=response.data.aae006;
			document.all.aae007.value=response.data.aae007;
			document.all.aic334s.value=response.data.aic334s;
			
			odin.setSelectValue("aae008",response.data.aae008);
			document.all.aae010.value=response.data.aae010;
			
			document.all.eic083.value=response.data.eic083;
			document.all.eic084.value=response.data.eic084;
			document.all.eic085.value=response.data.eic085;
			document.all.eic086.value=response.data.eic086;
			
			document.all.eic087.value=response.data.eic110;
			document.all.eic009.value=response.data.eic009;
			
			var benefitListStore=Ext.getCmp("gridcon").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);	
  			
  			var benefitListStore1=Ext.getCmp("gridresult").store;
    		var rs1=new Array(response.data.list1.length);
  			for(i=0;i<response.data.list1.length;i++){
    			rs1[i] = new Ext.data.Record(response.data.list1[i]);
    		}
			benefitListStore1.removeAll();
  			benefitListStore1.add(rs1);	
  			
  			canSave=true;
			
		}
	}
	
	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
		return;
	}
	

	function save(){
		if(!canSave){
			odin.alert("请先输入人员");
			return;
		}
		var aae145=document.all.aae145.value;
		if(aae145=="11"){//银行
			if(!document.all.aae008.value){
				odin.alert("请选择发放银行！");
				return;
			}
		}
		YMToMonth();
 		odin.submit(document.EnterAccountbenefitForm,doSuccess,null);
	}
	
	
	
	
	
	function doSuccess(response){
		aaz002 = response.data;
		odin.alert("退休待遇核定成功！",other);
	}
	
	function other(){
				odin.billPrint("JX02010109",""," YWRZID "+aaz002+" RYNM  "+aac001,false);
  				odin.billPrint("JX02010109",""," YWRZID "+aaz002+" RYNM  "+aac001,false);
		odin.reset();
	}
	
	function refresh(){ 
		odin.reset();
		return;
	}

	function monthAdd(obj){
		var aic162 =document.all.aic162.value;
		if(aic162){
			document.all.eae007.value=Date.getYM(Date.addMonth(Date.parseDate(aic162,"Y-m-d"),1));
		}else{
			document.all.eae007.value="";
		}
		eae007Change();
	}

	function eae007Change(){
		canSave=false;
	}

	function aac021Date(obj){
		var aac021=document.all.aac021.value;
		if(controlDate(obj,aac021.length)==false){
			document.all.aac021.value="";
		}
	}
	
	function aac054Date(obj){
		var aac054=document.all.aac054.value;
		if(controlDate(obj,aac054.length)==false){
			document.all.aac054.value="";
		}
	}
	
	function aic162Date(obj){
		var aic162=document.all.aic162.value;
		if(controlDate(obj,aic162.length)==false){
			document.all.aic162.value="";
			return;
		}
		
    	var temp = aic162.replace("-","");
		document.all.eae007.value = Date.addMonthYM(temp.substr(0,6),1);
	}
	
	function aic162Change(){
		var aic162t=document.all.aic162t.value;
    	if(aic162t.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201001");
    		var aic162=document.all.aic162.value;
    		var temp = aic162.replace("-","");
    		document.all.aic162t.value = temp.substr(0,6);
    		return;
    	}
    	
    	document.all.aic162.value = new String(aic162t).substr(0,4)+"-"+new String(aic162t).substr(4,6)+"-01";
		document.all.eae007.value = Date.addMonthYM(aic162t,1);
		canSave=false;
	}
	
	
	function aic334sDate(obj){
		var aic334s=document.all.aic334s.value;
		if(controlDate(obj,aic334s.length)==false){
			document.all.aic334s.value="";
			return;
		}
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

	function Months(y,m){
		month=Number(y)*12+Number(m);
	}

	function YMToMonth(){
		Months(document.all.aae200y.value,document.all.aae200m.value);
		document.all.aae200.value=month;
		Months(document.all.aae201y.value,document.all.aae201m.value);
		document.all.aae201.value=month;
		Months(document.all.eic022y.value,document.all.eic022m.value);
		document.all.eic022.value=month;
	}

	function MonthToYM(){
		YMDate(document.all.aae200.value);
		document.all.aae200y.value=year;
		document.all.aae200m.value=month;
		YMDate(document.all.aae201.value);
		document.all.aae201y.value=year;
		document.all.aae201m.value=month;
		YMDate(document.all.eic022.value);
		document.all.eic022y.value=year;
		document.all.eic022m.value=month;	
	}






	function print(aaz002,x){
		if(confirm("是否打印"+message)){
			odin.billPrint(x,"","YWRZID "+aaz002,true);
		}
		var eie002 = document.all.eie002.value;
		var aae010 = document.all.aae010.value;
		if((eie002=0 || eie002=="0") && (aae010==null || aae010=="")){
			if(confirm("是否打印“义乌社保管理处介绍信”")){
				odin.billPrint("YW02010001","","YWRZID "+aaz002,true);
			}
		}	
	}

	function aae030Change(){
    	var aae030 = document.all.aae030.value;
    	if(aae030.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200905");
    		document.all.aae030.value = "";
    		return;
    	}
    }
    
    function aae031Change(){
    	var aae031 = document.all.aae031.value;
    	if(aae031.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200905");
    		document.all.aae031.value = "";
    		return;
    	}
    }
    
    function defaultSumRender(v, params, data){
    	if(v==""){
    		return "";
    	}
		return odin.round(v,5);
	}

	function eab009Change(){
		var eab009 = document.all.eab009.value;
		if(eab009 == null || eab009 == ""){
    		return; 
    	}
		filter="aaa105='"+eab009+"'";
		odin.loadDataForSelectStore('eab030','EAB030',null,filter);
		odin.setSelectValue("eab030","");
	}
	
	function flagOncheck(){
		var check1 = document.all.flag.checked;
		if(check1){
			document.getElementById("hide10").style.display="none";
		}else{
			document.getElementById("hide10").style.display="";
		}
		canSave=false;
	}
	
	function query(){}
	function clear(){}
	function compute(){
		cal();
	}
	
	function findaae010(){
		var aae010=document.all.aae010.value;
		var aac001=document.all.aac001.value;	
		searchaae010(aae010,aac001,searchSuccess,findaae010Fail);
	
	}
	function findaae010Fail(response){
		odin.showErrorMessage(response);
	
	}
	
	function searchSuccess(){
		odin.submit(document.EnterbenefitConfirmForm,doSuccess,null);
	}

	
	
	

