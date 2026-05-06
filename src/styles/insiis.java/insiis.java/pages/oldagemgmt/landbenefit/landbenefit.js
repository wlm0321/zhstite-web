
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
	function checkTradeRepeadSecc(response){
  		if(response.data=="该人员存在城乡居保待遇、农村养老保险待遇和社会救助待遇不可与此待遇重复"){
  			alert("该人员存在城乡居保待遇、农村养老保险待遇和社会救助待遇不可与此待遇重复");
  		}
  	}
	function checkEnterbenefitConfirm(response){
		var aac001=response.aac001; //人员id
		var aac004=response.aac004;	 
		var aac006=response.aac006;		
		document.all.aac001.value=aac001;
		document.all.aac004.value=aac004; 
		document.all.aac006.value=aac006;	
		checkTradeRepead(aac001,checkTradeRepeadSecc,null);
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
   			
   			
   			document.all.aaz001s.value=response.data.aaz001s;//原单位
   			document.all.aab001.value=response.data.aab001;
   			aab001Change();
   		
   			document.all.aae140.value=response.data.aae140;
	
			if(!(response.data.aic162==null||response.data.aic162=="")){
				document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
			}

			document.all.aic162t.value = response.data.aic162t;
			document.all.eae007.value = Date.addMonthYM(response.data.aic162t,1);
			
			document.all.aae200.value=response.data.aae200;
			document.all.aae201.value=response.data.aae201;
			document.all.eic022.value=response.data.eic022;
			document.all.eac304.value=response.data.eac304;
			
			
			if(response.data.eic022 > 180){
				if(!confirm("该人员累计缴费年限大于15年!"+"\n"+"继续操作点 “确定”")){
	      			odin.reset();
	      			return;
	    		}	
			}
			
			MonthToYM()	;//月转为年月
			
			odin.setSelectValue("aae145","11");                                                                       
	
			document.all.eae032.value='0';
			document.all.eae033.value='0';
			
			document.all.eic110.value=response.data.eic110;
			odin.setSelectValue("eab009",response.data.eab009);
			odin.setSelectValue("eab030",response.data.eab030);
		
		    odin.setSelectValue("aae008",response.data.aae008);
			document.all.aae010.value=response.data.aae010;
			document.all.eaz049.value=response.data.eaz049;
			
			document.all.aae005.value=response.data.aae005;
			document.all.aae006.value=response.data.aae006;
			document.all.aae007.value=response.data.aae007;
			
			document.all.eic009.value=response.data.eic009;
			document.all.eic112.value=response.data.eic112;
			document.all.aic165.value=response.data.aic165;
			document.all.eic006.value=response.data.eic006;
			document.all.aic167.value=response.data.aic167;
			document.all.aaz159.value=response.data.aaz159;
			
			document.all.aab001o.value=response.data.aab001o;
			document.all.aab004o.value=response.data.aab004o;
			document.all.eic022oy.value=response.data.eic022oy;
			document.all.eic022om.value=response.data.eic022om;
			document.all.aic162o.value=response.data.aic162o;
			document.all.eae007o.value=response.data.eae007o;
			odin.setSelectValue("eac115o",response.data.eac115o);
			odin.setSelectValue("eac310",response.data.eac310);
			
			var benefitListStore=Ext.getCmp("list2").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    			
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  			
  			var benefitListStore1=Ext.getCmp("list1").store;
    		var rs1=new Array(response.data.list1.length);
  			for(i=0;i<response.data.list1.length;i++){
    			rs1[i] = new Ext.data.Record(response.data.list1[i]);
    			
    		}
			benefitListStore1.removeAll();
  			benefitListStore1.add(rs1);

			var benefitListStore2=Ext.getCmp("list").store;
    		var rs2=new Array(response.data.list2.length);
  			for(i=0;i<response.data.list2.length;i++){
    			rs2[i] = new Ext.data.Record(response.data.list2[i]);
    			
    		}
			benefitListStore2.removeAll();
  			benefitListStore2.add(rs2);

			if(document.all.aae200.value > 0 ){
				var benefitListStore3=Ext.getCmp("list3").store;
    			var rs3=new Array(response.data.list3.length);
  				for(i=0;i<response.data.list3.length;i++){
    				rs3[i] = new Ext.data.Record(response.data.list3[i]);
    			}
				benefitListStore3.removeAll();
  				benefitListStore3.add(rs3);
  				document.getElementById("hide").style.display="";	
			}
			
			
  			
		}
	}

	
	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
		return;
	}
	
	function cal(){
		
		if(document.all.flag.checked){
			document.all.eie001.value="1";
		}else{
			document.all.eie001.value="0";
		}
		
		var aac001=document.all.aac001.value;
		var eae007=document.all.eae007.value;
		var eic009=document.all.eic009.value;
		var eie001=document.all.eie001.value;
		var eic022=document.all.eic022.value;
		
		//calcBenefit(aac001,eae007,eic009,calSucc,calFail);
		calcBenefit(aac001,eae007,eic009,eie001,eic022,calSucc,calFail);
	}
	
	function calSucc(response){
		
		if(document.all.flag.checked){
			
			var benefitListStore=Ext.getCmp("list2").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    			
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  			
  			var benefitListStore1=Ext.getCmp("list1").store;
    		var rs1=new Array(response.data.list1.length);
  			for(i=0;i<response.data.list1.length;i++){
    			rs1[i] = new Ext.data.Record(response.data.list1[i]);
    			
    		}
			benefitListStore1.removeAll();
  			benefitListStore1.add(rs1);

			var benefitListStore2=Ext.getCmp("list").store;
			benefitListStore2.removeAll();
  			
  			document.all.eic009.value=response.data.eic009;
  			document.all.eic112.value=response.data.eic112;
		
		}
		
		
		document.all.eac062.value=response.data.eac062;
		document.all.eac063.value=response.data.eac063;
		canSave=true;
	}
	
	function calFail(response){
		odin.showErrorMessage(response);
	}
	
	function save(){
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇");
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
		odin.getGridJsonData("list2");
		//findaae010();//判断账号是否有重复
		odin.submit(LandbenefitForm,doSuccess,doFail);
 	
	}
	
	
	
	
	
	function doSuccess(response){
		aaz002 = response.data;
		odin.alert("退休待遇核定成功！",other);
	}
	
	function other(){
		
	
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
		Months(document.all.eac304y.value,document.all.eac304m.value);
		document.all.eac304.value=month;
		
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
		
		YMDate(document.all.eac304.value);
		document.all.eac304y.value=year;
		document.all.eac304m.value=month;	
		
	}






	function print(aaz002,x){
	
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
			document.getElementById("hide").style.display="none";
		}else{
			if(document.all.aae200.value > 0){
				document.getElementById("hide").style.display="";
			}else{
				document.getElementById("hide").style.display="none";
			}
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
	
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}

	
	
	

