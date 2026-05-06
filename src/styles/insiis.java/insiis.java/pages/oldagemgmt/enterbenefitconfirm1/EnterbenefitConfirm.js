/**
 * 类说明：养老待遇核定，将核定信息录入到ＩＣ０９中，根据养老计发规则核算出固定发放金额和补发金额
 * @author 郭文峰
 */

//检索是否审批过
var iaa1Lst;
var flag1 = true;
var x=1;
var canSave=false;
var year;
var month;
var message;
function checkEnterbenefitConfirm(response){
		var aac001=response.aac001; 
		var aac004=response.aac004;	  
		odin.formClear(document.EnterbenefitConfirmForm);
		document.all.aac001.value=aac001;
		document.all.params.value=MDParam.param1;
		if(MDParam.param1!=("RTTRMT_CALC_GOV") && MDParam.param1!=("RTTRMT_CALC_GOV_PATCH")){
			document.getElementById("hide").style.display="block";	
		}
		if(MDParam.param1==("RTTRMT_CALC_GOV")){
			document.getElementById("hide1").style.display="block";
			//document.getElementById("hide1").style.display="";
			document.all.eac113.value="浙江省义乌市";
		}	
		if(MDParam.param1!=("RTTRMT_CALC_GOV_PATCH") && MDParam.param1!=("RTTRMT_CALC_CORP_PATCH")){
			document.all.aae201y.readOnly=true; 
			document.all.aae201m.readOnly=true;	
		}				
		canEnjoyFixBenefit(aac001,MDParam.param1,canEnjoyFixBenefitSuccess,doFail);
		document.all.aac004.value=aac004; 
} 	
//校验成功
function canEnjoyFixBenefitSuccess(response){ 
	if(response.data){	
		if(response.data.aaa005==0){
			//document.all.eae007.disabled="true";
			odin.setDateReadOnly("eae007",true); 
			document.all.eae007.readOnly=true; 
		} 
   		document.all.eab001.value=response.data.eab001;
   		eab001Change();
		odin.setSelectValue("aae140",response.data.aae140); 
		odin.setSelectValue("aic161",response.data.aic161);
		if(response.data.aaa154==null ||response.data.aaa154==""){
			odin.setSelectValue("aaa154","000");
		}else{
			odin.setSelectValue("aaa154",response.data.aaa154);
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
		document.all.aae204.value=response.data.aae204;
		
		
								
		document.all.aae203.value=response.data.aae203;
		

		document.all.aac022.value=response.data.aac022;
		
		document.all.eac065.value=response.data.eac065;

		document.all.aae200.value=response.data.aae200;
		/*
		var aac007=response.data.aac007;
		if(aac007!=null && aac007!=0){
   			var time=new String(new String(aac007).substr(0,4))+"-"+(new String(aac007)).substr(4,2)+"-"+(new String(aac007)).substr(6,8);
   			document.all.aac007.value=time;
		}	*/
		MonthToYM()	;//月转为年月

		if(!(response.data.aac054==null||response.data.aac054=="")){
			document.all.aac054.value=odin.Ajax.formatDate(response.data.aac054);
		}		
		if(!(response.data.aac021==null|| response.data.aac021=="")){
			document.all.aac021.value=odin.Ajax.formatDate(response.data.aac021);
		} 
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}
		document.all.eae007.value=Date.addMonthYM(SysParam.pyym,1);
		//monthAdd();
		//默认为银行发放
		odin.setSelectValue("aae145","2");
		odin.setSelectValue("aae008",response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		odin.setSelectValue("eae028","0");
		odin.setSelectValue("eac048","0");
		odin.setSelectValue("eae035","0");
		divChange();
	/*var date = odin.Ajax.formatDate(response.data.aic162);  
	var month=(new String(date)).substr(5,2);
	if(month==12){
 		document.all.eae007.value=new String(parseInt(new String(date).substr(0,4))+1)+"01";		
	}
	else{
		if(month<9){
			document.all.eae007.value=new String(date).substr(0,4)+"0"+new String(parseInt(new String(date).substr(5,2))+1);
		}
		else{
			document.all.eae007.value=new String(date).substr(0,4)+new String(parseInt(new String(date).substr(5,2))+1);
		}
	}*/
		document.all.eae032.value=response.data.eae032;
		document.all.ekc002.value=response.data.ekc002;
		YMDate(document.all.ekc002.value);
		document.all.ekc002y.value=year;
		document.all.ekc002m.value=month;
		var param1=MDParam.param1;
		retrieveCalcRule(param1,retrieveCalcRulesucc,doFail);
		
		if(MDParam.param1==("RTTRMT_CALC_GOV")){
			document.getElementById("hide2").style.display="block";
		}
		
		odin.setSelectValue("aac014",response.data.aac014);
		odin.setSelectValue("aac015",response.data.aac015);
		odin.setSelectValue("aac020",response.data.aac020);
		
		odin.setSelectValue("eac115",response.data.eac115);//享受遗嘱标志
		
		document.all.aac007.value=response.data.aac007s;
		var aac007 = response.data.aac007s;

/*		
		if(aac007!=null && aac007!="1900-01-01"){
			odin.setDateReadOnly("aac007",true);
			document.all.aac007.readOnly=true;  		
		}
*/ 
	}
}

/*
根据支付方式显示支付信息
*/
function divChange(){
	if(document.all.aae145.value==3){
		document.getElementById("div_table1").style.display="block";
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
	}
	if(document.all.aae145.value==2){
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="none";
	}
	if(document.all.aae145.value==4){
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="block";
	}
}
//校验失败
function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}
//保存
function save(){
	if(!canSave){
		odin.alert("请先点击[计算]按钮计算待遇");
		return;
	}
	var aae145=document.all.aae145.value;
	if(aae145=="2"){//银行
		if(!document.all.aae008.value){
			odin.alert("请选择发放银行！");
			return;
		}
	}else if(aae145=="3"){//邮寄
		if(!document.all.eac014.value||!document.all.eac016.value||!document.all.eac015.value){
			odin.alert("收款人姓名、邮政编码、地址必须输入！");
			return;
		}
	}
	YMToMonth();
	var data=odin.getGridJsonData("gridresult");
 	odin.submit(document.EnterbenefitConfirmForm,doSuccess,null);
}
//提交数据并保存,审批成功
function doSuccess(response){
	var x;
	odin.alert("退休待遇核定成功！");
	if(MDParam.param1==("RTTRMT_CALC_GOV")){
		message="事业单位退休、退职人员审批表?";
		x="YW02010011";
		print(response.data,x);
	}else if(MDParam.param1==("RTTRMT_CALC_CORP")){
		message="企业职工退休(退职)基本养老金审批表?";
		x="YW02010005";
		print(response.data,x);
	}	
	
	odin.reset();
	return;
}
function refresh(){ 
	odin.reset();
	return;
}
function checkReCalcsucc(response){
	var tmp=response.data.eae007;
	if(tmp!=1)
	{	
		document.all.eae007.value=tmp;
		if(!confirm("二次计发，是否继续"))
		{
			odin.reset();
			return;
		}else{
			document.all.eie002.value=1;
			document.all.eae033.value="0";

			odin.setSelectValue("aic161",response.data.aic161);
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
			odin.setSelectValue("aae145",response.data.aae145);
			odin.setSelectValue("aae008",response.data.aae008);
			document.all.aae010.value=response.data.aae010;
			document.all.eac014.value=response.data.eac014;
			document.all.eac015.value=response.data.eac015;
			document.all.eac016.value=response.data.eac016;
			odin.setSelectValue("eae028",response.data.eae028);
			odin.setSelectValue("eae035",response.data.eae035);
		}
	}else{
		document.all.eie002.value=0; 
	}

}
/*
将计发规则分别显示为条件列表和结果列表
*/
function retrieveCalcRulesucc(response){
		iaa1Lst=response.data;
	  	var gridconStore=Ext.getCmp("gridcon").store;
  		var gridconData=new Array();
	  	var gridresultStore=Ext.getCmp("gridresult").store;
  		var gridresultData=new Array();  	
  		var n=0;
  		var m=0;	
  		for(var i=0;i<iaa1Lst.length;i++){	
  			if(iaa1Lst[i].aaa036==null || iaa1Lst[i].aaa036==""){	//条件列表
  				if((iaa1Lst[i].eia006==0)&& iaa1Lst[i].eia013=="[]"){
  					
  					gridconData[n]=new Ext.data.Record({});
  					gridconData[n].data.eia004=iaa1Lst[i].eia004;
 					gridconData[n].data.eia005=iaa1Lst[i].eia005;
 					gridconData[n].data.eia008=iaa1Lst[i].eia008;
 					n=n+1;
 				}
  			}
  			else{	//结果列表
  					gridresultData[m]=new Ext.data.Record({});
  					gridresultData[m].data.eia004=iaa1Lst[i].eia004;
  					gridresultData[m].data.aaa036=iaa1Lst[i].aaa036;
  					gridresultData[m].data.aaa037=iaa1Lst[i].aaa037;
  					m=m+1;
  			}			
  		}  
		gridconStore.removeAll();
  		gridconStore.add(gridconData); 
 		gridresultStore.removeAll();
  		gridresultStore.add(gridresultData);
  		var aac001=document.all.aac001.value;
		checkReCalc(aac001,checkReCalcsucc,null);
}
/*
结算出养老待遇
*/
function cal(){	
	if(document.all.flag.checked)	{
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
 		if(iaa1Lst[i].aaa036==null || iaa1Lst[i].aaa036==""){	
  			if((iaa1Lst[i].eia006==0)&& iaa1Lst[i].eia013=="[]"){
  				var eia004=iaa1Lst[i].eia004;
  				var line=Ext.getCmp("gridcon").store.find("eia004",eia004);
  				if(line!=-1){
  					if(!(odin.ext.getCmp("gridcon").store.getAt(line).get('eia008')==null ||odin.ext.getCmp("gridcon").store.getAt(line).get('eia008')=="")){
  						iaa1Lst[i].eia008=odin.ext.getCmp("gridcon").store.getAt(line).get('eia008');
  					}else{
  						//iaa1Lst[i].eia008=0;
  						//odin.ext.getCmp("gridcon").store.getAt(0).set('eia008','0');
  					}
  				}
  			}
  		}	
  	}
	calcBenefit(iaa1Lst,calSucc,calFail);
}
/*
计算待遇成功
*/
function calSucc(response){
	iaa1Lst=response.data;
	var z=0;
	var gridresultStore=Ext.getCmp("gridresult").store;
  	var gridresultData=new Array(); 
  	for(var i=0;i<iaa1Lst.length;i++){
  		if(iaa1Lst[i].aaa036){
  			if(iaa1Lst[i].eia008!=0 ){
  				gridresultData[z]=new Ext.data.Record({});
  				gridresultData[z].data.eia008=iaa1Lst[i].eia008;
  				gridresultData[z].data.aaa036=iaa1Lst[i].aaa036;
  				gridresultData[z].data.aaa037=iaa1Lst[i].aaa037; 
  				z=z+1;
  				//var eia013=iaa1Lst[i].eia013;
  				//if(eia013){
  				//var el=document.getElementById(eia013);
  				//} 			
  			}
  		}
  		var eia013=iaa1Lst[i].eia013;
  		if(eia013&&eia013!="[]"){
  			var el=document.getElementById(eia013);
  			if(el){
	  			el.value=iaa1Lst[i].eia008;
	  		}
  		}  		 			
  		//odin.setSelectValue("eac048",document.all.eac048.value);
  		/*if(iaa1Lst[i].aaa036!=null || iaa1Lst[i].aaa036!=""){
  			var eia004=iaa1Lst[i].eia004;
  			var line=Ext.getCmp("gridresult").store.find("eia004",eia004);
  			if(line!=-1){ 
  				odin.ext.getCmp("gridresult").store.getAt(line).set('eia008',iaa1Lst[i].eia008);
  				if(iaa1Lst[i].eia008==0){ 					
  					odin.ext.getCmp("gridresult").store.remove(odin.ext.getCmp("gridresult").store.getAt(line));
  				}					 					
  				//odin.ext.getCmp("gridresult").store.getAt(line).set('aaa036',iaa1Lst[i].aaa036);
  			}  
  		}
  		var eia013=iaa1Lst[i].eia013;
  		if(eia013){
  			var el=document.getElementById(eia013);
  		}
  		if(el){
  			el.value=iaa1Lst[i].eia008;
  		}	*/		 						  			  			
  	}
  	odin.setSelectValue("eac048",document.all.eac048.value);
  	/*var griddataStore=Ext.getCmp("griddata").store;
  	var gridData=new Array();
  	for(var i=0;i<iaa1Lst.length;i++){
  		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.eia004=iaa1Lst[i].eia004;
 		gridData[i].data.eia005=iaa1Lst[i].eia005;
 		gridData[i].data.eia008=iaa1Lst[i].eia008;  			
  	}

	griddataStore.removeAll();
  	griddataStore.add(gridData);  */		
 	gridresultStore.removeAll(); 	
  	gridresultStore.add(gridresultData);  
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
  	
  	
  	var gridconStore=Ext.getCmp("gridcon").store;
  	var gridconData=new Array();
  	var j=0;
  	for(var i=0;i<iaa1Lst.length;i++){
  		if(iaa1Lst[i].aaa036==null || iaa1Lst[i].aaa036==""){	//条件列表
  				if((iaa1Lst[i].eia006==0)&& iaa1Lst[i].eia013=="[]"){
  					gridconData[j]=new Ext.data.Record({});
  					gridconData[j].data.eia004=iaa1Lst[i].eia004;
 					gridconData[j].data.eia005=iaa1Lst[i].eia005;
 					gridconData[j].data.eia008=iaa1Lst[i].eia008;
 					j++;
  				}
  		}			  			
  	}

	gridconStore.removeAll();
  	gridconStore.add(gridconData);
  	
  	
  	 		  					  			 			
  	document.all.iaa1data.value=odin.encode(iaa1Lst);//将计发规则存入隐藏字段中
  	if(document.all.eae027.value<0){
  		document.all.eae027.value=0;
  	}
	MonthToYM();	 	
  	canSave=true;
  	flag1=true;
  	//提示医保缴费年限
	YMDate(document.all.ekc002.value);
	document.all.ekc002y.value=year;
	document.all.ekc002m.value=month;
	document.all.eae033.value="0";
	//二次计发不提示医保年限
	var time=Number(new String(document.all.aic162.value).substr(0,4)+new String(document.all.aic162.value).substr(5,2)); 
	if(time>200806){	//200807后医保都25年
		if(document.all.eae032.value=="1"){
			if(document.all.ekc002.value>=25*12){
				document.all.eae033.value="1"; 
			}else{
				if(document.all.eie002.value=="0"){
					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件\n如果继续将终止其医保待遇")){
						odin.reset();
					}
				}
				document.all.eae033.value="0";
			}
		}
	}else{
		if(document.all.aac004.value=="1" && document.all.eae032.value=="1"  ){			//判断医保累计缴费月数能否享受
			if(document.all.ekc002.value>=30*12){
				document.all.eae033.value="1";
			}else{
				if(document.all.eie002.value=="0"){
					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件\n如果继续将终止其医保待遇")){
						odin.reset();
					}
				}
				document.all.eae033.value="0";
			}
		}else if(document.all.aac004.value=="2" && document.all.eae032.value=="1" ){
			if(document.all.ekc002.value>=25*12){
				document.all.eae033.value="1";
			}else{ 
				if(document.all.eie002.value=="0"){
					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件\n如果继续将终止其医保待遇")){
						odin.reset();
					}
				}
				document.all.eae033.value="0";
			}
		}
	}
}
/*
计算待遇失败
*/
function calFail(response){
	odin.showErrorMessage(response);
}
/*
待遇享受开始月数为退休时间加一个月
*/
function monthAdd(obj){
	var aic162 =document.all.aic162.value;  
	//alert(Date.addMonth(Date.parseDate(aic162,"Y-m-d"),1));
	if(aic162){
		document.all.eae007.value=Date.getYM(Date.addMonth(Date.parseDate(aic162,"Y-m-d"),1));
		/*var month=(new String(date)).substr(5,2);
		if(month==12){
		    alert(month);
	 		document.all.eae007.value=new String(parseInt(new String(date).substr(0,4))+1)+"01";		
			alert("hello"+document.all.eae007.value);
		}
		else{
			if(month<9){
				document.all.eae007.value=new String(date).substr(0,4)+"0"+new String(parseInt(new String(date).substr(5,2))+1);
			}
			else{
				document.all.eae007.value=new String(date).substr(0,4)+new String(parseInt(new String(date).substr(5,2))+1);
			}
		}*/
	}else{
		document.all.eae007.value="";
	}
	
	eae007Change();

}

function eae007Change(){
	canSave=false;
}
/*
显示计算过程参数
*/
  function beforeTabChange(tabPanel,newTab,currentTab){
       if(newTab.getId()=="tab2"){//计算过程参数
       	var aac001 = document.all.aac001.value;
	    if(aac001 != null && aac001 != ""){       
       		if(flag1){
   				var frame=document.frames["frame1"];
   				frame.display(iaa1Lst);
   				flag1 = false;
   			}	
	    }
       }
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
	}	
}
function YMDate(time){
	year=time/12;
	month=time%12;
	 if (year >= 0)
    {
        year = Math.floor(year); //返回值为小于等于其数值参数的最大整数值。
    }else
    {
        year = Math.ceil(year); //返回值为大于等于其数字参数的最小整数。
    }
    
}
function Months(y,m){
	month=Number(y)*12+Number(m);
}
function YMToMonth(){
	Months(document.all.aae200y.value,document.all.aae200m.value);
	document.all.aae200.value=month;
	Months(document.all.aac022y.value,document.all.aac022m.value);
	document.all.aac022.value=month;
	Months(document.all.aae203y.value,document.all.aae203m.value);
	document.all.aae203.value=month;
	Months(document.all.eac065y.value,document.all.eac065m.value);
	document.all.eac065.value=month;
	Months(document.all.aae204y.value,document.all.aae204m.value);
	document.all.aae204.value=month;
	Months(document.all.aae201y.value,document.all.aae201m.value);
	document.all.aae201.value=month;
	Months(document.all.eae027y.value,document.all.eae027m.value);
	document.all.eae027.value=month;	
}
function MonthToYM(){
	YMDate(document.all.aae204.value);
	document.all.aae204y.value=year;
	document.all.aae204m.value=month;	
	YMDate(document.all.aae203.value);
	document.all.aae203y.value=year;
	document.all.aae203m.value=month;
	YMDate(document.all.aac022.value);
	document.all.aac022y.value=year;
	document.all.aac022m.value=month;
	YMDate(document.all.eac065.value);
	document.all.eac065y.value=year;
	document.all.eac065m.value=month;
	YMDate(document.all.aae200.value);
	document.all.aae200y.value=year;
	document.all.aae200m.value=month;
	YMDate(document.all.aae201.value);
	document.all.aae201y.value=year;
	document.all.aae201m.value=month	
	YMDate(document.all.eae027.value);
	document.all.eae027y.value=year;
	document.all.eae027m.value=month		
}

function aac007Date(obj){
	var aac007=document.all.aac007.value;
	if(controlDate(obj,aac007.length)==false){
		document.all.aac007.value="";
	}	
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
function query(){}
function clear(){}
function compute(){
	cal();
}


	function findaae010(){
		var aae010=document.all.aae010.value;	
		searchaae010(aae010,searchSuccess,doFail);
	
	}
	function searchSuccess(){
	
	
	}
	
	
	

