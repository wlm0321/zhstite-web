
	var canSave = false;
	var arrayStore = new Array(); 
	var fileNameSim = "退休人员基本档案信息查询";
	var sheetNameSim = "退休人员基本档案信息查询";
	var querySQLSim = "";
	
	function eae003Change(){
		arrayStore = new Array(); 
		document.all.aaa036.value ="";
		document.all.aaa037.value ="";	
	}
	
	function save(){
    	if(!canSave){
			odin.alert("请先“设定调整人员”！");
			return;
		}
		
//		var benefitListStore=Ext.getCmp("list").store;
//		var j=0;
//		var total = 0;
//		var total1 = 0;
//		var listData = new Array();
//			for(i=0;i<benefitListStore.data.length;i++){  
//					j++;
//  					total = parseFloat(total) + Math.round(parseFloat(benefitListStore.data.itemAt(i).get('txgz'))*100)/100;
//  					total1=parseFloat(total1) + Math.round(parseFloat(benefitListStore.data.itemAt(i).get('tcn'))*100)/100;
//			}
//		
//					total = Math.round(parseFloat(total)*100)/100;
//					total1 = Math.round(parseFloat(total1)*100)/100;
//		
//		
//			if(!confirm("本次调整共:"+j+"人,调整待遇金额:"+total+"元"+" 待遇金额(统筹内)"+total1+"元"+"\n" +"继续操作点 “确定”")){
//	      			return;
//	  		  }	
		
		if(document.all.flag.checked){
			document.all.eac163.value="1";
		}else{
			document.all.eac163.value="0";
		}
    	odin.submit(batchAdjustForm,doSuccess,null);			
    }
    
    function doSuccess(response){
  		odin.alert("保存成功",other);
    }	
    
    function other(){
    	odin.reset();
	}
    
    function openPolicyQuery(){
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/PolicyQuery.jsp",null,"help:no;status:no;dialogWidth:32;dialogHeight:22");
	
		if(rs){
			document.all.eae022.value = rs.eae022;
			document.all.eae023.value = rs.eae023;
		}
		
	}

	function eae022Change(){
		var eae022 = document.all.eae022.value;
		if(eae022==null||eae022==""){
			return;
		}
		loadPolicy(eae022,loadPolicySucc,loadPolicyFail);
	}
	
	function loadPolicySucc(response){
		document.all.eae022.value = response.data.eae022;
		document.all.eae023.value = response.data.eae023;
	}
	
	function loadPolicyFail(response){
		odin.showErrorMessage(response);
		document.all.eae022.value = "";
		document.all.eae023.value = "";
	}
	
	function openBenefitQuery(){
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”！");
			return;
		}
		
		var eae060 = document.all.eae060.value;
		if(eae060==null || eae060==""){
			odin.alert("请先选择“调整原因”！");
			return;
		}
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+eae003+"&eae060="+eae060,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");
	
		if(rs){
			document.all.aaa036.value = rs.aaa036;
			document.all.aaa037.value = rs.aaa037;
		}
		
	}
	
	function aaa036Change(){
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”");
			return;
		}
		
		var aaa036 = document.all.aaa036.value;
		if(aaa036==null || aaa036==""){
			return;
		}
		
		var dto={};
		dto.eae003 = eae003;
		dto.aaa036 = aaa036;
		
		loadAllBenefitItem(dto,loadAllBenefitItemSucc,loadAllBenefitItemFail);
	}
	
	function loadAllBenefitItemSucc(response){
    	document.all.aaa036.value = response.data[0].aaa036;
    	document.all.aaa037.value = response.data[0].aaa037;
	}
	
	function loadAllBenefitItemFail(response){
		odin.showErrorMessage(response);
    	document.all.aaa036.value = "";
    	document.all.aaa037.value = "";
	}
	


	function doQuery(){
		
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”");
			return;
		}
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003="+eae003,arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
    	if(rs == undefined){
    		return;
    	}    	
    	
		document.all.eae031.value = rs.eae031;
		arrayStore = rs.listData;
		
		var oweStore=Ext.getCmp("list1").store;
  		var listData=new Array(arrayStore.length);	
  		for(i=0;i<arrayStore.length;i++){
            listData[i] = new Ext.data.Record({});
            listData[i].data.lbrackrt=arrayStore[i].data.lbrackrt;
	  		listData[i].data.field=arrayStore[i].data.field;
	  		listData[i].data.operator=arrayStore[i].data.operator;
	  		listData[i].data.value=arrayStore[i].data.value;
	  		listData[i].data.values=arrayStore[i].data.values;
	  		listData[i].data.rbracket=arrayStore[i].data.rbracket;
	  		listData[i].data.logic=arrayStore[i].data.logic;	
	  		listData[i].data.aaa100=arrayStore[i].data.aaa100;	
        }
      
		oweStore.removeAll();
  		oweStore.add(listData);	
		
		var eae031 = document.all.eae031.value;
		var eae003 = document.all.eae003.value;
		odin.loadPageGridWithQueryParams("list",{searchText:eae031,eae003:eae003});  

		canSave = true;
		
		
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
	
    	
    	querySQLSim =" select ac01.eac001 社保编码,ac01.aac003 姓名,(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别 ,ac01.aae135 证件号码,ac01.aac006 出生日期,floor(nvl(ac01.aac007,0)/10000)||'-'||floor(mod(nvl(ac01.aac007,0),10000)/100)||'-'||mod(nvl(ac01.aac007,0),100) 参加工作日期,ab01.aab001 单位编码,ae10.aab004 单位名称,ac60.eae007 享受开始年月,ac61.txgz 退休工资 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='"+eae003+"' and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61, "
		
		if(eae003=="30"){
			querySQLSim = querySQLSim +" Lc01 lc01 where " ;
			querySQLSim = querySQLSim +"ac01.aac001=ac60.aac001 and ac60.aac001=lc01.aac001 and ac60.eae003='";
			querySQLSim = querySQLSim +eae003;
			querySQLSim = querySQLSim + " ' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ";
		}else if(eae003=="10" || eae003=="11" || eae003=="13" ||  eae003=="16"){	
			querySQLSim = querySQLSim +" Ic10 ic10 where ";		
			querySQLSim = querySQLSim +" ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='";
			querySQLSim = querySQLSim +eae003;
			querySQLSim = querySQLSim +"' and ac60.eae003='";
			querySQLSim = querySQLSim +eae003;
			querySQLSim = querySQLSim + "' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ";
		}else if(eae003=="12"){
			querySQLSim = querySQLSim +"Icn2 icn2 where ";
			querySQLSim = querySQLSim +" ac01.aac001=ac60.aac001 and ac60.aac001=icn2.aac001 and ac60.eae003='";
			querySQLSim = querySQLSim +eae003;
			querySQLSim = querySQLSim +"' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ";
		}else{
			querySQLSim = querySQLSim +" Ac62 ac62 where ";
			querySQLSim = querySQLSim +" ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001 and ac60.eae003='";
			querySQLSim = querySQLSim +eae003;
			querySQLSim = querySQLSim +"' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ";
		
			
		}
		if(eae031 != null && !eae031==""){
			querySQLSim = querySQLSim +" and ";
			querySQLSim = querySQLSim +(eae031);
		}
		querySQLSim = querySQLSim +" order by ab01.aab001,ac01.eac001";
		//odin.alert(querySQLSim);
		//document.all.aae041.value=querySQLSim;
		
	}
	
	function aae041Change(){
		var aae041 = document.all.aae041.value;
    	if(aae041.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae041.value = "";
    		return;
    	}
    	var aae042 = document.all.aae042.value;
    	if(aae042==null || aae042==""){
    		return;
    	}
    	if(aae042 < aae041){
    		odin.alert("“终止年月”不能早于“开始年月”！");
    		document.all.aae042.value = "";
    		return;
    	}
	}
	
	function eae060Change(){
		var eae060 = document.all.eae060.value;
    	if(eae060==null || eae060==""){
    		return;
    	}
    	
    	if(eae060=='3'){
    		document.all.aae041.value=SysParam.pyym;
    		document.all.aae042.value=SysParam.pyym;
    	}else{
    		document.all.aae041.value='';
    		document.all.aae042.value='';
    	}
    	
	}
	
	function aae042Change(){
		var aae042 = document.all.aae042.value;
    	if(aae042==null || aae042==""){
    		return;
    	}
    	if(aae042.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae042.value = "";
    		return;
    	}
    	var aae041 = document.all.aae041.value;
    	if(aae041==null || aae041==""){
    		return;
    	}
    	if(aae042 < aae041){
    		odin.alert("“终止年月”不能早于“开始年月”！");
    		document.all.aae042.value = "";
    		return;
    	}
	}
	function expPersonInfo(){
		
//		if(!canSave){
//			odin.alert("请先查询，再导出数据！");
//			return;
//		}

		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	


