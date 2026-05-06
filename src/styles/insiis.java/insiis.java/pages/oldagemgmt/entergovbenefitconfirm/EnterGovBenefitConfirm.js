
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

	function checkEnterbenefitConfirm(response){
		var aac001=response.aac001; 
		var aac004=response.aac004;	 
		var aac006=response.aac006;	
		var aae136=response.aae135;
		odin.formClear(document.enterGovBenefitConfirmForm);
		document.all.aac001.value=aac001;
		document.all.aac004.value=aac004; 
		document.all.aac006.value=aac006;
		
		var date=SysParam.pyym; 
		var year=parseInt(new String(date).substr(0,4))-parseInt(new String(aac006).substr(0,4));
		var month=Number(new String(date).substr(4,2))-Number(new String(aac006).substr(4,2));
		var age=year*12+month;
		
		if(aac004=='1'){//男
			if(60*12>age){
				if(!confirm("该人员年龄小与60周岁，是否继续？")){
					odin.reset();
					return;
				}
			}	
		}else if(aac004=='2'){//女
			if(50*12>age){
				if(!confirm("该人员年龄小与50周岁，是否继续？")){
					odin.reset();
					return;
				}
			}		
	    }	
	    
	    
		var params_1 =MDParam.param1;
		canEnjoyFixBenefit(aac001,params_1,canEnjoyFixBenefitSuccess,doFail);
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
   		
   			document.all.aae140.value=response.data.aae140;
   			document.all.aaz159.value=response.data.aaz159;
   			
			odin.setSelectValue("aic161",response.data.aic161);
			if(!(response.data.aic162==null||response.data.aic162=="")){
				document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
			}

			document.all.aic162t.value = response.data.aic162t;
			document.all.eae007.value = Date.addMonthYM(response.data.aic162t,1);
			
			document.all.aae200.value=response.data.aae200;
			
			if(response.data.aaa154==null ||response.data.aaa154==""){
				odin.setSelectValue("aaa154","000");
			}else{
				odin.setSelectValue("aaa154",response.data.aaa154);
			}
			
			if(!(response.data.aac054==null||response.data.aac054=="")){
				document.all.aac054.value=odin.Ajax.formatDate(response.data.aac054);
			}
			
			if(response.data.aaa152==null ||response.data.aaa152==""){
				odin.setSelectValue("aaa152","00");
			}else{
				odin.setSelectValue("aaa152",response.data.aaa152);
			}
			
			if(response.data.aac019==null ||response.data.aac019==""){
				odin.setSelectValue("aac019","0");
			}else{
				odin.setSelectValue("aac019",response.data.aac019);
			}	
			
			MonthToYM()	;//月转为年月
			
			odin.setSelectValue("aae145","11");
	
			document.all.eae032.value='0';
			document.all.eae033.value='0';
			
			odin.setSelectValue("eab009",response.data.eab009);
			odin.setSelectValue("eab030",response.data.eab030);
			odin.setSelectValue("aac014",response.data.aac014);
			document.all.aae005.value=response.data.aae005;
			document.all.aae006.value=response.data.aae006;
			document.all.aae007.value=response.data.aae007;
			document.all.aic334s.value=response.data.aic334s;
			
			var param1=MDParam.param1;
			retrieveCalcRule(param1,retrieveCalcRulesucc,doFail);
		}
	}
	
	function retrieveCalcRulesucc(response){
		iaa1Lst=response.data;
	  	var gridconStore=Ext.getCmp("gridcon").store;
  		var gridconData=new Array();
	  	var gridresultStore=Ext.getCmp("gridresult").store;
  		var gridresultData=new Array();  	
  		var n=0;
  		var m=0;	
  		for(var i=0;i<iaa1Lst.length;i++){	
  			if(iaa1Lst[i].aaa036 != null && iaa1Lst[i].aaa036 != ""){	//条件列表
  				if(new String(iaa1Lst[i].aaa036).substr(0,2)=="11"){  
  					gridconData[n]=new Ext.data.Record({});
  					gridconData[n].data.eia004=iaa1Lst[i].eia004;
 					gridconData[n].data.aaa036=iaa1Lst[i].aaa036;
 					gridconData[n].data.aaa037=iaa1Lst[i].aaa037;
 					gridconData[n].data.eia008='';
 					n=n+1;
 				}else{	//结果列表
  					gridresultData[m]=new Ext.data.Record({});
  					gridresultData[m].data.eia004=iaa1Lst[i].eia004;
  					gridresultData[m].data.aaa036=iaa1Lst[i].aaa036;
  					gridresultData[m].data.aaa037=iaa1Lst[i].aaa037;
  					m=m+1;
 				}	
  			}			
  		}  
		gridconStore.removeAll();
  		gridconStore.add(gridconData); 
 		gridresultStore.removeAll();
  		gridresultStore.add(gridresultData);
  		var aac001=document.all.aac001.value;
		checkReCalc(aac001,checkReCalcsucc,null);
	}
	
	function checkReCalcsucc(response){
		var tmp=response.data.eae007;
		if(tmp!=1){	
			document.all.eae007.value=tmp;
			if(!confirm("二次计发，是否继续")){
				odin.reset();
				return;
			}else{
				document.all.eie002.value="1";
				document.all.eae033.value="0";

				odin.setSelectValue("aic161",response.data.aic161);
				document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
				document.all.aic162t.value=response.data.aic162t;
				odin.setSelectValue("aae145",response.data.aae145);
				odin.setSelectValue("aae008",response.data.aae008);
				document.all.aae010.value=response.data.aae010;
				document.all.eaz049.value=response.data.eaz049;
				document.all.aae005.value=response.data.aae005;
				document.all.aae006.value=response.data.aae006;
				document.all.aae007.value=response.data.aae007;
				if(response.data.aic334s != null && response.data.aic334s != ''){
					document.all.aic334s.value=response.data.aic334s;
				}
				
				odin.setSelectValue("aac014",response.data.aac014);
				odin.setSelectValue("aac015",response.data.aac015);
				odin.setSelectValue("aac020",response.data.aac020);
				odin.setSelectValue("eic026",response.data.eic026);
				
				var benefitListStore=Ext.getCmp("gridcon").store;	
  				benefitListStore.data.itemAt(1).set("eia008",response.data.gwylj);	
				
				
			}
		}else{
			document.all.eie002.value="0"; 
		}
	}

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
		return;
	}
	
	function cal(){
		
		var aic334s = document.all.aic334s.value;
		if(aic334s==''){
			odin.alert("请先输入档案记载出生年月");
			return;
		}
		
		if(document.all.flag.checked){
			document.all.eie001.value="1";
		}else{
			document.all.eie001.value="0";
		}
		YMToMonth();
		for(var i=0;i<iaa1Lst.length;i++){		
  			if(!(iaa1Lst[i].eia013=="[]")){
				var eia013=iaa1Lst[i].eia013;
				if(document.getElementById(eia013)){
					iaa1Lst[i].eia008=document.getElementById(eia013).value;
				}		
 			}
  			if(iaa1Lst[i].eia006==0 && iaa1Lst[i].eia013=="[]"){
  				var eia004=iaa1Lst[i].eia004;
  				var line=Ext.getCmp("gridcon").store.find("eia004",eia004);
  				if(line!=-1){
  					if(!(odin.ext.getCmp("gridcon").store.getAt(line).get('eia008')==null ||odin.ext.getCmp("gridcon").store.getAt(line).get('eia008')=="")){
  						iaa1Lst[i].eia008=odin.ext.getCmp("gridcon").store.getAt(line).get('eia008');
  					}
  				}
  			}
  		}
		calcBenefit(iaa1Lst,calSucc,calFail);
	}
	
	
	function calSucc(response){
		iaa1Lst=response.data.ruleList;
		var z=0;
		var y=0;
		var gridresultStore=Ext.getCmp("gridresult").store;
  		var gridresultData=new Array(); 
  		var gridconStore=Ext.getCmp("gridcon").store;
  		var gridconData=new Array();
  		
  		for(var i=0;i<iaa1Lst.length;i++){
  			if(iaa1Lst[i].aaa036){
  				if(new String(iaa1Lst[i].aaa036).substr(0,2)=="11"){
  					gridconData[y]=new Ext.data.Record({});
  					gridconData[y].data.eia004=iaa1Lst[i].eia004;
  					gridconData[y].data.eia008=iaa1Lst[i].eia008;
 					gridconData[y].data.aaa036=iaa1Lst[i].aaa036;
 					gridconData[y].data.aaa037=iaa1Lst[i].aaa037;
 					y=y+1;
  				}else{
  					if(iaa1Lst[i].eia008!=0){
  						gridresultData[z]=new Ext.data.Record({});
  						gridresultData[z].data.eia008=iaa1Lst[i].eia008;
  						gridresultData[z].data.aaa036=iaa1Lst[i].aaa036;
  						gridresultData[z].data.aaa037=iaa1Lst[i].aaa037; 
  						z=z+1;
  					}	
  				}
  			}
  			
  			var eia013=iaa1Lst[i].eia013;
  			if(eia013&&eia013!="[]"){
  				if(eia013=="eic019" || eia013=="eic071"){
  					odin.setSelectValue(eia013,iaa1Lst[i].eia008);
  				}else{
  					var el=document.getElementById(eia013);
  					if(el){
  						el.value=iaa1Lst[i].eia008;
	  				}
  				}
  			}  		 				  			  			
  		}
 		gridresultStore.removeAll(); 	
  		gridresultStore.add(gridresultData);
  		gridconStore.removeAll();
  		gridconStore.add(gridconData); 
 		
 		
  		var griddataStore=Ext.getCmp("griddata").store;
  		var gridData=new Array();
  		for(var i=0;i<iaa1Lst.length;i++){
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.eia004=iaa1Lst[i].eia004;
 			gridData[i].data.eia005=iaa1Lst[i].eia005;
 			gridData[i].data.eia008=iaa1Lst[i].eia008;  			
  		}
		griddataStore.removeAll();
  		griddataStore.add(gridData);
  	
  	
//  		var gridconStore=Ext.getCmp("gridcon").store;
//  		var gridconData=new Array();
//  		var j=0;
//  		for(var i=0;i<iaa1Lst.length;i++){
//  			if(iaa1Lst[i].aaa036==null || iaa1Lst[i].aaa036==""){	//条件列表
//  				if((iaa1Lst[i].eia006==0)&& iaa1Lst[i].eia013=="[]"){
//  					gridconData[j]=new Ext.data.Record({});
//  					gridconData[j].data.eia004=iaa1Lst[i].eia004;
// 					gridconData[j].data.eia005=iaa1Lst[i].eia005;
// 					gridconData[j].data.eia008=iaa1Lst[i].eia008;
// 					j++;
//  				}
//  			}			  			
//  		}
//		gridconStore.removeAll();
//  		gridconStore.add(gridconData);
  	
  		var benefitListStore=Ext.getCmp("list1").store;
    	var rs=new Array(response.data.resultList.length);
  		for(i=0;i<response.data.resultList.length;i++){
    		rs[i] = new Ext.data.Record(response.data.resultList[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		var benefitelementList=Ext.getCmp("list").store;
    	var rs1=new Array(response.data.elementList.length+1);
    	var k = response.data.elementList.length;
    	var zsFlag = false;

  		for(i=0;i<response.data.elementList.length;i++){
    		rs1[i] = new Ext.data.Record(response.data.elementList[i]);
    		if(i>=response.data.elementList.length-3){
    			rs1[i].data.aae001 = "";
    			rs1[i].data.eae026 = "";
    			rs1[i].data.grzhlj = "";
    			if(rs1[i].data.eic003 != rs1[i].data.eic002){
    				sjsbFlag=true;
    			}
    		}else{
    			if(rs1[i].data.eic003 > 3){
    				zsFlag = true;
    			}
    		}
    	}
    	
    	if(zsFlag){
  			document.getElementById("hide12").style.display="";
  		}else{
  			document.getElementById("hide12").style.display="none";
  		}
    	
    	if(k>0){
    		rs1[k] = new Ext.data.Record({});
    		rs1[k].data.aae001 = "";
    		rs1[k].data.eae026 = "";
    		rs1[k].data.grzhlj = "";
    		rs1[k].data.eic003 = "";
    		rs1[k].data.eic002 = "";
    	
    		var yeartmp =(rs1[k-1].data.eac003)/12;
    		var monthtmp = (rs1[k-1].data.eac003)%12;
    	
    		if (yeartmp >= 0){
        		yeartmp = Math.floor(yeartmp); 
    		}else{
        		yeartmp = Math.ceil(yeartmp);
    		}  
    	
    		rs1[k].data.eac003 = yeartmp+"年"+monthtmp+"月";
    	
    		benefitelementList.removeAll();
  			benefitelementList.add(rs1);
    	
    	}
  		
  		var oldAgeLowFeeList=Ext.getCmp("list2").store;
    	var rs2=new Array(response.data.oldAgeLowFeeList.length);
  		for(i=0;i<response.data.oldAgeLowFeeList.length;i++){
    		rs2[i] = new Ext.data.Record(response.data.oldAgeLowFeeList[i]);
    		rs2[i].hz='';
    	}
		oldAgeLowFeeList.removeAll();
  		oldAgeLowFeeList.add(rs2);
  		
  		if(document.all.eic071.value=='1'){
  			document.getElementById("hide11").style.display="";
  		}else{
  			document.getElementById("hide11").style.display="none";
  		}
  		  			 			
  		document.all.iaa1data.value=odin.encode(iaa1Lst);//将计发规则存入隐藏字段中
  		if(document.all.eae027.value<0){
  			document.all.eae027.value=0;
  		}
		MonthToYM();
		
		
		var benefitListStore3=Ext.getCmp("list3").store;
    	var rs3=new Array(response.data.oldAgeAccountList.length);
  		for(i=0;i<response.data.oldAgeAccountList.length;i++){
    		rs3[i] = new Ext.data.Record(response.data.oldAgeAccountList[i]);
    	}
		benefitListStore3.removeAll();
  		benefitListStore3.add(rs3);
  		
  		var eic009 = document.all.eic009.value;
  		var eic010 = document.all.eic010.value;
  		var eac063 = document.all.eac063.value;
  		document.all.eic011.value=odin.round(parseFloat(parseFloat(eic009)-parseFloat(eic010)),2);
  		
  		if(MDParam.param1=="RTTRMT_CALC_SYZRSY" && parseFloat(eic009)<parseFloat(eic010) &&　eac063==0){
  			document.all.eac067.value=0;
  		}
		
  		canSave=true;
  		flag1=true;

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
		odin.getGridJsonData("gridresult");
		odin.getGridJsonData("gridcon");
		document.all.params.value=MDParam.param1;
		//alert(document.all.params.value);
 		odin.submit(document.enterGovBenefitConfirmForm,doSuccess,null);
	}
	
	function doSuccess(response){
		aaz002 = response.data;
		odin.alert("退休待遇核定成功！",other);
		
		
		
	}
	
	function other(){
		var aac001=document.all.aac001.value;
		var aic162 = parseFloat(document.all.aic162.value.substring(0,4));//退休时间 
		var eic020=parseFloat(document.all.eic020.value);// 被征地
		if(eic020!=null &&  eic020>0){//被征地
				if(confirm("是否打印被征地农民接续缴费养老待遇核准表？")){
  					odin.billPrint("JX02010242",""," YWRZID "+aaz002+" RYNM  "+aac001,true);	
  					odin.billPrint("JX02010242",""," YWRZID "+aaz002+" RYNM  "+aac001,true);	
  				}	
  				if(aic162!=null && aic162<2006){//06年前
					if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
						odin.billPrint("JX02010057",""," YWRZID "+aaz002,true);
					}		
				}else if(aic162!=null &&  aic162==2006){//06年
					if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
						odin.billPrint("JX02010057",""," YWRZID "+aaz002,true);
					}
				}else if(aic162!=null &&  aic162>2010){//11年
					if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
						odin.billPrint("JX02010100",""," YWRZID "+aaz002,true);
					}	
				}else{
					if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
						odin.billPrint("JX02010057",""," YWRZID "+aaz002,true);
					}
				}			
		}else{
			if(aic162!=null && aic162<2006){//06年前
				if(confirm("是否打印“企业退休核定报表”")){
					odin.billPrint("JX02010058",""," YWRZID "+aaz002+" RYNM  "+aac001,true);	
				}	
				if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
					odin.billPrint("JX02010057",""," YWRZID "+aaz002,true);
				}		
			}else if(aic162!=null &&  aic162==2006){//06年
				if(confirm("是否打印“企业退休核定报表”")){
					odin.billPrint("JX02010059",""," YWRZID "+aaz002+" RYNM  "+aac001,true);
				}	
				if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
					odin.billPrint("JX02010057",""," YWRZID "+aaz002,true);
				}
			}else if(aic162!=null &&  aic162>2010){//11年
				if(confirm("是否打印“企业退休核定报表”")){
					odin.billPrint("JX02010237",""," YWRZID "+aaz002+" RYNM  "+aac001,true);
				}
				if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
					odin.billPrint("JX02010100",""," YWRZID "+aaz002,true);
				}	
			}else{
				if(confirm("是否打印“企业退休核定报表”")){
					odin.billPrint("JX02010056",""," YWRZID "+aaz002+" RYNM  "+aac001,true);
				}
				if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
					odin.billPrint("JX02010057",""," YWRZID "+aaz002,true);
				}
			}
		}
		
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
		Months(document.all.eic016y.value,document.all.eic016m.value);
		document.all.eic016.value=month;
		Months(document.all.eae027y.value,document.all.eae027m.value);
		document.all.eae027.value=month;
		Months(document.all.eac065y.value,document.all.eac065m.value);
		document.all.eac065.value=month;	
		Months(document.all.aae204y.value,document.all.aae204m.value);
		document.all.aae204.value=month;
		Months(document.all.aac022y.value,document.all.aac022m.value);
		document.all.aac022.value=month;
		Months(document.all.aae203y.value,document.all.aae203m.value);
		document.all.aae203.value=month;
		Months(document.all.eic020y.value,document.all.eic020m.value);
		document.all.eic020.value=month;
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
		YMDate(document.all.eic016.value);
		document.all.eic016y.value=year;
		document.all.eic016m.value=month;	
		YMDate(document.all.eae027.value);
		document.all.eae027y.value=year;
		document.all.eae027m.value=month;
		YMDate(document.all.eac065.value);
		document.all.eac065y.value=year;
		document.all.eac065m.value=month;
		YMDate(document.all.aae204.value);
		document.all.aae204y.value=year;
		document.all.aae204m.value=month;
		YMDate(document.all.aac022.value);
		document.all.aac022y.value=year;
		document.all.aac022m.value=month;
		YMDate(document.all.aae203.value);
		document.all.aae203y.value=year;
		document.all.aae203m.value=month;
		YMDate(document.all.eic020.value);
		document.all.eic020y.value=year;
		document.all.eic020m.value=month;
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
	
	function doReady(e){
		
		var grid = e.grid;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var rowData = grid.store.getAt(row);
        var benefitListStore=Ext.getCmp("gridcon").store;
        
        var aaa036 = benefitListStore.data.itemAt(row).get("aaa036");
        if(aaa036 != "111014"){
        	e.cancel = true; 	
        }
	}
	
	function doEdit(e){
		canSave=false;
	}	
	
	function choose1Oncheck(){
		if(document.all.choose1.checked){
			document.all.choose2.checked=false;
		}
	}
	
	function choose2Oncheck(){
		if(document.all.choose2.checked){
			document.all.choose1.checked=false;
		}
	}
	
	function flagOncheck(){
		var check1 = document.all.flag.checked;
		
		canSave=false;
		
		
		var param1=MDParam.param1;
		var check1 = document.all.flag.checked;
		if(param1=='RTTRMT_CALC_SYZRSY' && check1==true){
		////20200108 企业新预发采用1012
		   param1='RTTRMT_CALC_SYZRSY_YF';
		}
		retrieveCalcRule(param1,retrieveCalcRulesucc,doFail);
		
	}
	
	
	
	function query(){}
	function clear(){}
	function compute(){		
		var aac001=document.all.aac001.value;
		jiexi(aac001,document.all.aic162t.value,jiexiSucc,null);	
	}
	function jiexiSucc(){
		cal();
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
	

