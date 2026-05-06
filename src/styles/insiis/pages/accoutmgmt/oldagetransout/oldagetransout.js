	var calFlag = false;

	function checkPersonState(record){
		var aac001 = record.aac001;
		var aac003 = record.aac003;
		var eac001 = record.eac001;
		document.all.aac001.value = aac001;
		getCheckPerson(aac001,CheckPersonSuess,null);
	}
	
	function CheckPersonSuess(response){
		clearMoney();
		odin.reSetSelectData("aae140","");
		odin.setSelectValue("aae140","");
		odin.setSelectValue("eac071","");
		document.all.aae030.value=SysParam.opym;
		document.all.checked.checked=false;
		var eac165 = response.data.key;
		if(eac165==null||eac165=='')
			eac165 = '0';
		if(eac165=='0'){
			document.all.checked.checked=false;
		}
		else if(eac165=='1'){
			document.all.checked.checked=true;
		}
		if(response.data.value!=null&&response.data.value.length>0)
			odin.reSetSelectData("aae140",response.data.value);
		alert('请选择转出险种！');
	}
    
    function aae030Change(){
    	var aae030 = document.all.aae030.value;//终止年月
    	clearMoney();
    	if(aae030.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201001");
    		document.all.aae030.value = "";
    		return;
    	}
    	var opym = SysParam.opym;
    	if(aae030>opym){ 		
    		odin.alert("终止日期不能大于当前征缴业务期!");
    		document.all.aae030.value = opym;
    		return ;
    	}
    }
	
	function doCount(){
		var aac001 = document.all.aac001.value;
    	var aae140 = document.all.aae140.value;
    	var eac071 = document.all.eac071.value;
    	var eac165 = document.all.eac165.value;
    	var aae030 = document.all.aae030.value;
    	if(aac001==null||aac001==''){
    		alert('请选择人员！');
    		return false;
    	}
    	if(aae140==null||aae140==''){
    		alert('请选择险种！');
    		return false;
    	}
    	if(eac071==null||eac071==''){
    		alert('请选择转移类型！');
    		return false;
    	}
    	if(aae030==null||aae030==''){
    		alert('请选择终止年月！');
    		return false;
    	}
    	if(eac165==null||eac165=='')
    		eac165 = '0';
    	document.all.eac165.value = eac165;
    	calculateOldAgeTransOut(aac001,aae140,aae030,eac071,eac165,calculateOldAgeTransOutSuess,null);
	}
	
	function calculateOldAgeTransOutSuess(response){
		document.all.lastyearmoney.value = response.data.lastyearmoney;
		document.all.lastyearpersonmoney.value = response.data.lastyearpersonmoney;
		document.all.lastyearaccrual.value = response.data.lastyearaccrual;
		document.all.lastyearpersonaccrual.value =response.data.lastyearpersonaccrual;
		document.all.thisyearmoney.value = response.data.thisyearmoney;
		document.all.thisyearpersonmoney.value = response.data.thisyearpersonmoney;
		document.all.lateryearmoney.value = response.data.lateryearmoney;
		document.all.lateryearpersonmoney.value =response.data.lateryearpersonmoney;
		document.all.tcbf.value =response.data.tcbf;
		document.all.zyze.value = response.data.zyze;
		document.all.aic042.value = response.data.aic042;
		document.all.aic079.value = response.data.aic079;
		document.all.aic001.value =response.data.aic001;
		document.all.eac020.value = response.data.eac020;
		document.all.lasttime.value = response.data.lasttime;
		var grid3Store=Ext.getCmp("grid3").store;
		var grid3Data=new Array(); 
  	   for(var i=0;i<response.data.list.length;i++){
  			grid3Data[i]=new Ext.data.Record({});
  			grid3Data[i].data.aae001=response.data.list[i].aae001;//年度
            grid3Data[i].data.aic020=response.data.list[i].aic020;//实缴缴费基数和
            grid3Data[i].data.eac003=response.data.list[i].eac003;//缴费月数
            grid3Data[i].data.eac020=response.data.list[i].eac020;//缴费月数调整数
            grid3Data[i].data.eac013=response.data.list[i].eac013;//补缴历年缴费月数
            grid3Data[i].data.eac012=response.data.list[i].eac012;//补缴历年缴费基数和
            grid3Data[i].data.eae026=response.data.list[i].eae026;//省年平均工资
  	   }  		
  	   grid3Store.removeAll();
  	   grid3Store.add(grid3Data);  
	   calFlag = true;
	}
	
	function save(){
		if(!calFlag)
			alert('请先计算--');
		var aac001 = document.all.aac001.value;
    	var aae140 = document.all.aae140.value;
    	var eac071 = document.all.eac071.value;
    	var eac165 = document.all.eac165.value;
    	var aae030 = document.all.aae030.value;
    	if(aac001==null||aac001==''){
    		alert('请选择人员！');
    		return false;
    	}
    	if(aae140==null||aae140==''){
    		alert('请选择险种！');
    		return false;
    	}
    	if(eac071==null||eac071==''){
    		alert('请选择转移类型！');
    		return false;
    	}
    	if(aae030==null||aae030==''){
    		alert('请选择终止年月！');
    		return false;
    	}
    	if(eac165==null||eac165=='')
    		eac165 = '0';
    	document.all.eac165.value = eac165;
    	odin.submit(document.oldAgeTransOutForm,saveSuccess,null);
	}
	var aaz002;
	function saveSuccess(response){
		aaz002=response.data;
  		odin.confirm("保存成功,是否打印单据",doOther,"提示");	
	}
	
	function doOther(btn){
		var eac071 = document.all.eac071.value;
    	if(btn=="ok"){
    		if(eac071=='2'){
    			odin.billPrint("JX04210001","","aaz002 "+aaz002,true);
    			odin.billPrint("JX04210002","","aaz002 "+aaz002,true);
    		}else if(eac071=='3'){
    			odin.billPrint("JX04210005", "", "aaz002 "+aaz002,true);
				odin.billPrint("JX04210008", "", "aaz002 "+aaz002, true);
    		}
    	}
        odin.reset();
    }
    
	function eac071change(){
		var eac071 = document.all.eac071.value;
		if(eac071=="2")
    	 	odin.setSelectValue("aae160","62");
    	else if(eac071=="3")
    	    odin.setSelectValue("aae160","60");
		clearMoney();
	}
	
	
	
    function aae140change(){
    	var aac001 = document.all.aac001.value;
    	var aae140 = document.all.aae140.value;
    	if(aac001==null||aac001==''){
    		alert('请选择人员！');
    		return false;
    	}
    	if(aae140==null||aae140==''){
    		alert('请选择险种！');
    		return false;
    	}
    	checkPersonInsure(aac001,aae140,checkPersonInsureSuess,null);
    }
    
    function checkPersonInsureSuess(response){
    	document.all.aaz159.value= response.data;
    	clearMoney();
    	//------------------//
    	//var aac001 = document.all.aac001.value;
    	//var aae140 = document.all.aae140.value;
    	//alert(aac001);
    	//alert(aae140);
    	//getTransinformation(aac001,aae140,getTransinformationSuess,null);
    }
	function checkPP(){
		if(document.all.checked.checked==true){
		 	document.all.eac165.value='1';
		}else{
			document.all.eac165.value='0';
		}
		clearMoney();
	}
 
 
 
     ///////////////////校验数据的有效性///////////////////////// 
    function check(){
        var aac078=document.all.aac078.value;//对方银行帐号
        var aac079=document.all.aac079.value;//对方邮编
        if(aac079!=""){
		    if(IsNumeric(aac079)==false)
			{
			  alert("对方邮编必须输入数字！");
			  document.all.aac079.value="";
			  return false;
			} 
			if(aac079.length<6){
			  alert("对方邮编必须输入6位的数字！");
			  return false;
			}	           
        }                      
    }
    /////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
	
	function clearMoney(){
		var grid3Store=Ext.getCmp("grid3").store;
		grid3Store.removeAll();
		calFlag = false;
		document.all.lastyearmoney.value = 0;
		document.all.lastyearpersonmoney.value = 0;
		document.all.lastyearaccrual.value = 0;
		document.all.lastyearpersonaccrual.value = 0;
		document.all.thisyearmoney.value = 0;
		document.all.thisyearpersonmoney.value = 0;
		document.all.lateryearmoney.value = 0;
		document.all.lateryearpersonmoney.value = 0;
		document.all.tcbf.value = 0;
		document.all.zyze.value = 0;
		document.all.aic042.value = 0;
		document.all.aic079.value = 0;
		document.all.aic001.value = 0;
		document.all.eac020.value = 0;
		document.all.lasttime.value = '';
	}
	
	function getBankMsg(){
		var aac078 = document.all.aac078.value; //对方银行帐号
		//alert(aac078);
		if(aac078!=""){
			getTransinformation(aac078,null,getTransinformationSuess,null);
		}else{
			document.all.aac080.value="";
    		document.all.eac073.value="";
		}
	}
	
	function getTransinformationSuess(response){
		//alert("end");
		//加载银行信息
    	if(response.data.aac080!=""){
    		document.all.aac080.value=response.data.aac080;
    	}else{
    		document.all.aac080.value="";
    	}
    	if(response.data.eac073!=""){
    		document.all.eac073.value=response.data.eac073;
    	}else{
    		document.all.eac073.value="";
    	}
	}
	

