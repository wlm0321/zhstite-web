  var canSave=false;
	var year;
	var month;
	var eac152;//人员类别
	var aac001;
	var aac007;
	var aae136;
   function checkEnterbenefitConfirm(response){//判断人员的状态
         	  aaz001=response.aaz001;
			  aac001=response.aac001; 
			  aae136=response.aae135;
			  document.all.aac001.value=response.aac001; 
			  document.all.aac007.value=response.aac007;
			  checkTreat(aac001);  			  
			checkOld(aac001,checkOldSuccess,fail);
			checkSame(aac001,checkSameSucc,checkSameFail);
	}
	function checkSameSucc(){
	return;
	}
	function checkSameFail(){
		alert("该人员已做过退休待遇核定");
	 	clear();
	}
	function checkOldSuccess(response){
		
		document.all.aaz001.value=response.data.aaz001;
		document.all.aaz159.value=response.data.aaz159;	
	    document.all.aab001.value=response.data.aab001;	
		document.all.aab004.value=response.data.aab004;
		
		document.all.eic037.value=response.data.eic037;
		//alert(response.data.aic162);
		document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		var aic162=document.all.aic162.value;
		if(aic162 != null || aic162 != ""){
			var temp = aic162.replace("-","");
			document.all.eae007.value = Date.addMonthYM(temp.substr(0,6),1);
		}		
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
			document.all.aae005.value=response.data.aae005;
		}
	}
	function doFail(response){				
		odin.showErrorMessage(response);	
		odin.reset();
	}
	function fail(response){				
		odin.showErrorMessage(response);	
		odin.reset();
	}
	
	function checkperson(){  //-----------------判断人员类型
		if(document.all.aac001.value==null || document.all.aac001.value==''){
			odin.alert("请先查找人员！")
			return ;
		}
	  	eac152=document.all.eac152.value;
		if(document.all.eac152.value==0){//老人
			checkPersonInfo(eac152,SuccessFind,null);
		}else if(document.all.eac152.value==1){//中人
		checkPersonInfo(eac152,SuccessFind,null);
		
		}
	}
	
	function SuccessFind(response){
		var griddataStore=Ext.getCmp("griddata").store;
  		var griddataData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){	
  					griddataData[i]=new Ext.data.Record(response.data[i]);					
  		}
		griddataStore.removeAll();
  		griddataStore.add(griddataData); 			
  		if(eac152==0){//老人

		    document.all.eic022.value=0;  document.all.eic022y.value=0; document.all.eic022m.value=0;  			
  			document.all.aae201.value=0;	document.all.aae201y.value=0;document.all.aae201m.value=0;			
  			document.all.aae200.value=0;	document.all.aae200y.value=0;document.all.aae200m.value=0; 
  			document.all.aic165.value=0.0;//人员不为中人的时候，个人账户都先默认为0
  	
  			var aic162_month=parseInt(document.all.aic162.value.substring(0,4)*12)+parseInt(document.all.aic162.value.substring(5,7));  //退休时间总月数
  	  		var aac007_month=parseInt(document.all.aac007.value.substring(0,4)*12)+parseInt(document.all.aac007.value.substring(4,6));//参加工作时间月数
  			document.all.eic027.value=aic162_month-aac007_month+1;
  			MonthToYM();
  			
  			document.getElementById("aaaa").style.display="none"; 
			document.getElementById("bbbb").style.display="none";
			document.getElementById("cccc").style.display="none";
					
  		}else if(eac152==1){//中人
  		   var aaz159=document.all.aaz159.value;
  		   document.getElementById("aaaa").style.display=""; 
			document.getElementById("bbbb").style.display="";
			document.getElementById("cccc").style.display="";
  				checkMonth(aac001,aaz159,checkMonthSuccess,SuccessFail);	
  		}
	}
	
	function checkMonthSuccess(response){ //--------------------取实际缴费年限，视同缴费年限 ，计算累计缴费年限
	
		if(response.data.aae201==null  || response.data.aae201==''){
			document.all.aae201.value=0;
		}
		if(response.data.aic001==null ||  response.data.aic001==""){
			document.all.aae200.value=0;
		}
		document.all.aae201.value = response.data.aae201;
		document.all.aae200.value = response.data.aic001;	
		document.all.aaaa11.value = response.data.aae254;	
    	document.all.eic022.value=parseInt(response.data.aae201)+parseInt(response.data.aic001);	//累积缴费年限
    	document.all.eic027.value=document.all.eic022.value;//中人的累计缴费年限等于工龄   	
		MonthToYM();
		document.all.aic165.value = response.data.aic165;//显示个人账户
		
		
		var grid =Ext.getCmp('griddata').store;
		for(var i=0;i<grid.data.length;i++){
			if(grid.data.itemAt(i).get('aaa036')==111012){
				grid.data.itemAt(i).set("aae019",Math.ceil((parseFloat(response.data.aic165)+parseFloat(document.all.aaaa11.value))/120));
				
			}			
		}				
	}
	function doChange1(e){//设定个人账户金额不可编辑		
				var grid = e.grid;
			    var value = e.value;
			    var row = e.row;
			     var field = e.field;
			    var column = e.column;
			    var rowData = grid.store.getAt(row);
		 if((rowData.get('aaa036')=='111012')&&field=='aae019')  {
			   	 e.cancel = true;
			   }else{
			   	 e.cancel = false;
			   }
   }
   function doChange2(){
   				canSave=false; //编辑后，需计算才能保存
   }
	
	
	function compute(){
		
		if(document.all.eae007.value==null || document.all.eae007.value==''){
			odin.alert("请输入待遇开始年月！")
			return ;
		}
		if(document.all.aac001.value==null || document.all.aac001.value==''){
			odin.alert("请先查找人员！")
			return ;
		}	
		if(document.all.eac152.value==null || document.all.eac152.value==''){
			odin.alert("请选定人员类别！")
			return ;
		}

    	var eae007=document.all.eae007.value;
		var Json = odin.getGridJsonData("griddata"); 	
		 cal(aac001,eae007,Json,calSuccess,calfail);
	
	}
	
	function calSuccess(response){
		var benefitListStore=Ext.getCmp("griddata").store;
    	var rs=new Array(response.data.length);
    	var eic009=0;
    	var eac063=0;
  		for(var i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);   	   				
    		eic009=parseFloat(benefitListStore.data.itemAt(i).get('aae019'))+parseFloat(eic009); 	   		
    	}
    	document.all.eic009.value=Math.ceil(eic009.toFixed(2));//计算核定养老金	  	
		benefitListStore.removeAll();
		benefitListStore.add(rs);
	  for(var j=0;j<response.data.length;j++){  				
    		eac063=parseFloat(benefitListStore.data.itemAt(j).get('eac063'))+parseFloat(eac063); 	
    	}	
			document.all.eac063.value=eac063.toFixed(2);//计算总补发金额 
		
		
		//计算补发月数	
		var time=SysParam.pjym;
		var eae007 =document.all.eae007.value;
		var time_month= parseInt(parseInt(parseInt(time)/100)*12)+parseInt(parseInt(time)%100);	
		var eae007_month=parseInt(parseInt(parseInt(eae007)/100)*12)+parseInt(parseInt(eae007)%100);	
		var eac062 = parseInt(time_month)-parseInt(eae007_month)+1;		
		document.all.eac062.value=eac062;//补发月数		
		canSave=true;	 
		
	}
	
	function calfail(response){
		odin.showErrorMessage(response);		
	}
	
	
	
	function MonthToYM(){  //--------------------------月数转年月
		YMDate(document.all.aae200.value);
		document.all.aae200y.value=year;
		document.all.aae200m.value=month;
		YMDate(document.all.aae201.value);
		document.all.aae201y.value=year;
		document.all.aae201m.value=month;
		YMDate(document.all.eic022.value);
		document.all.eic022y.value=year;
		document.all.eic022m.value=month;
	
		YMDate(document.all.eic027.value);
		document.all.eic027y.value=year;
		document.all.eic027m.value=month;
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
	
	function SuccessFail(){
		odin.showErrorMessage(response);		
	}
	
	function eae007Change(){
		canSave=false;
	}

	function refresh(){ 
		odin.reset();
		return;
	}
	function save(){  //-----------------------保存
	   if(!canSave){
		odin.alert("请先点击[计算]按钮计算待遇");
			return;
		}
		document.all.aac001.value=aac001;	
		YMToMonth();   //-------------年月转月
		var data=odin.getGridJsonData("griddata");
	
	
		findaae010();
 		//odin.submit(document.EnterpriseRegForm,doSuccess,null);
	
	}
		function YMToMonth(){ //-------------年月转月
		Months(document.all.eic027y.value,document.all.eic027m.value);
		document.all.eic027.value=month;
		Months(document.all.aae204y.value,document.all.aae204m.value);
		document.all.aae204.value=month;
		Months(document.all.aae201y.value,document.all.aae201m.value);
		document.all.aae201.value=month;
		Months(document.all.aae200y.value,document.all.aae200m.value);
		document.all.aae200.value=month;
		Months(document.all.eic022y.value,document.all.eic022m.value);
		document.all.eic022.value=month;

	
	}


	function Months(y,m){
		month=Number(y)*12+Number(m);
	}

	function doSuccess(response){
		var aaz002 = response.data;
		alert("退休待遇核定成功！");
		if(eac152==1){
				if(confirm("是否打印“事业中人退休个人账户养老金核定表”")){
				odin.billPrint("JX02030018","","YWRZID "+aaz002,true);
			}
		}
    	odin.reset();
	}

		/////////////添加////////////
 function doAdd(){		  
 		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+11,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
		if(rs){
			odin.addGridRowData('griddata',{aaa037:rs.aaa037,aaa036:rs.aaa036,aae019:0,eac062:0,eac063:0});
		}    
    	canSave=false;
 }
	/////////////////////减少一行银行账号////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
	showResult2 = function(btn){
		if(btn=="ok"){     
			var grid=Ext.getCmp('griddata').store;
    		var records = odin.ext.getCmp('griddata').getSelectionModel().getSelections();
		} 
		
		    var count = records.length;
	    	for(var i=0;i<count;i++){
		    grid.remove(records[i]);
		
	    	}		
	}	
	function query(){}
	function clear(){
	odin.reset();}

	function clearAll(){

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
	function aac054Date(obj){
		var aac054=document.all.aac054.value;
		if(controlDate(obj,aac054.length)==false){
			document.all.aac054.value="";
		}
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
   function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		return;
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
	function eae007Change(){
		canSave=false;
	}
	
	function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}

	function aaaa111(){
			var grid =Ext.getCmp('griddata').store;
			for(var i=0;i<grid.data.length;i++){
			if(grid.data.itemAt(i).get('aaa036')==111012){
				grid.data.itemAt(i).set("aae019",Math.ceil((parseFloat(document.all.aic165.value)+parseFloat(document.all.aaaa11.value)/120)));
				
			}			
		}
	}
	
	function findaae010(){
		var aae010=document.all.aae010.value;
		var aac001=document.all.aac001.value;	
		searchaae010(aae010,aac001,searchSuccess,findaae010Fail);
	
	}
	function searchSuccess(){
		odin.submit(document.EnterpriseRegForm,doSuccess,null);
	
	}
	function findaae010Fail(response){
		odin.showErrorMessage(response);
	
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
			sql="select AAE008,AAE010 from KC54 WHERE EAZ050=3 AND AAE100=1 AND AAC001='"+aac001+"'";
			query0(sql,query0Success,null);
		}else if(YHLX==1002){
			odin.setSelectValue("aae008","");
			document.all.aae010.value="";
			sql="select AAE008,AAE010 from KC54 WHERE EAZ050=2 AND AAE100=1 AND AAC001='"+aac001+"'";
			query0(sql,query0Success,null);
		}
	}
	function query0Success(response){
		//alert('aaa:'+response.data[0][0]);
		odin.setSelectValue("aae008",response.data[0][0]);
		document.all.aae010.value=response.data[0][1];
	}

