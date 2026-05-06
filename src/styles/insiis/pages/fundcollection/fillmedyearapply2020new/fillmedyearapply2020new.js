var documpute = false;

function validator(){
	var eac003_s = document.all.eac003_s.value;
	var month = document.all.month.value;
	if(eac003_s==0){
		odin.alert('补缴月数不能为零');
		focus();
		return false;
	}
	else{
		return true;
	}
}

function clear(){
	odin.reset();
}




function doSelect(record){	
	var aac001 = record.aac001;
	document.all.aac001.value = aac001;
	document.all.aac006.value = record.aac006;
	document.all.aac004.value = record.aac004;
	document.all.aac003.value = record.aac003;
	var aac004 = record.aac004;
	if(aac004=='1'){
		//document.all.month.value = 300;
		document.all.month.value = 240;
	}
	else if(aac004=='2'){
		var myDate = new Date();
	    var tYear = myDate.getFullYear();
	    //tYear = '2021';
	    document.all.month.value = 240;
	    //if(tYear < 2020){
	    //	document.all.month.value = 240;
	    //}else if(tYear == 2020){
	    //	document.all.month.value = 252;
	    //}else if(tYear == 2021){
	    //    document.all.month.value = 264;
	    //}else if(tYear == 2022){
	    //    document.all.month.value = 276;
	    //}else if(tYear == 2023){
	    //    document.all.month.value = 288;
	    //}else if(tYear >= 2024){
	    //    document.all.month.value = 300;
	    //}
	}
	else{
		odin.alert('该人员性别不确定,不能办理此业务!',doother);
		return false;
	}
	odin.reSetSelectData('aaz001',"");
    odin.setSelectValue('aaz001', "");
	//Ext.getCmp('aae030').reset();
	Ext.getCmp('eac003').reset();
	Ext.getCmp('aae200').reset();
	Ext.getCmp('eac003_s').reset();
	odin.setSelectValue('aab033','2');
	odin.setSelectValue('eaa035','1');
	odin.setSelectValue('eaz133', "1");
	getOrg(aac001,getOrgSuccess,null);
	cheakty(aac001,cheaktySucc,null);
	
	
}
function cheaktySucc(response){
	if(response.data){
		alert(response.data);
	}
}		
function getOrgSuccess(response){
	odin.reSetSelectData('aaz001',response.data);
	var aaz001= response.data[0].key;
	odin.setSelectValue('aaz001',aaz001);
	var ym = document.all.aac006.value.substring(0,6);
	var now = SysParam.opym;
	var aac004 = document.all.aac004.value;
	getEab014(aaz001,getEab014Success,null);
	var aae140 = 20;
	var aac001 = document.all.aac001.value;
	getInsur(aac001,aaz001,aae140,getInsurSuccess,null);
	
/**	if(aac004 == "2"){	//66000女要满55
		if(now-ym < 5500){
			alert("女未满55周岁,不应做医保补年限!");
		}
	}
	else if(aac004 == "1"){
		if(now-ym < 6000){
			alert("男未满60周岁,不应做医保补年限!");
		}
	}**/
}

function getSelect(){
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var aae140 = 20;
	if(aac001==null || aac001== ''){
		odin.alert('请选择人员');
		return false;
	}
	if(aaz001==null || aaz001== ''){
		odin.alert('请选择单位');
		return false;
	}
	getInsur(aac001,aaz001,aae140,getInsurSuccess,null);
	getEab014(aaz001,getEab014Success,null);
}



function getInsurSuccess(response){
	var aaz157 = response.data.aaz157;
	var aaz159 = response.data.aaz159;
	var aac031 = response.data.aac031;
	document.all.ezd001.value = response.data.ezd001;
	var aac001 = document.all.aac001.value;
	var eac070 = response.data.eac070;
	document.all.aaz159.value = response.data.aaz159;
	document.all.aaz157.value = response.data.aaz157;
	if(aaz159==null || aaz159==''){
		odin.alert('该人员已终止参保险种或未在此单位下参保，不能办理该业务！',doother);
		return false;
	}
	//getPaymentageLimit(aaz159,getgetPaymentageLimitSucc,null);
	//getAab454(document.all.aaz001.value, getAab454Succ, null);
	getMedicareMonth(aac001,getMonthSucc,getMonthFail);
}


function getMonthSucc(response)
{
	for(var i=0;i<response.data.length;i++)
	{
		if(response.data[i].aac155=='EKC002')//医保年限
		{
			document.all.eac003.value=response.data[i].aac156;
		}
		if(response.data[i].aac155=='AIC003')//医保应补缴年限
		{
			//document.all.eac003_s.value=response.data[i].aac156;
		}
		if(response.data[i].aac155=='EIC022')//养老年限
		{
			//document.all.eac003_old.value=response.data[i].aac156;
		}
		if(response.data[i].aac155=='TYBJNX')
		{   
			document.all.eac003.value=parseInt(document.all.eac003.value,10)+parseInt(response.data[i].aac156,10);
		}
		if(response.data[i].aac155=='TYSTNX')
		{
			document.all.eac003.value=parseInt(document.all.eac003.value,10)+parseInt(response.data[i].aac156,10);
		}
	}
	
	document.all.eac003_s.value=document.all.month.value-document.all.eac003.value;
	//alert("111"+month);
	//alert ("222"+document.all.aic003.value);
	//document.all.eac003_s.value = document.all.aic003.value; 补缴月数
	odin.ext.getCmp('eac003_s').enable();
	
}

function getMonthFail()
{
	odin.alert("该人员未办理在职转退休！");
	return false;
}

function getEab014Success(response){
		if(response.data='0'){
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaz133',"2");
		}
		odin.setSelectValue('eaz133',"1");
	}
	
function getgetPaymentageLimitSucc(response){
	var msg = response.data.msg;
	if(msg!=""){
		odin.confirm(msg+'是否继续办理该业务？',function(btn){     
				if(btn=='ok') {
					null;
				}else{
					odin.reset();
				}    
			},'提示');
	}
	document.all.eac003.value = response.data;
	var month = document.all.month.value;
	document.all.aae200.value = response.data.key;
	document.all.eac003.value = response.data.value;
	document.all.eac003_s.value = month-response.data.key-response.data.value;
	odin.ext.getCmp('eac003_s').enable();
}

function getAab454Succ(response){
	document.all.aab454.value = response.data;
	if(response.data == "1" || response.data == "2"){
		odin.reSetSelectData('aab033',[{key:'3',value:'经办机构自收'},{key:'1',value:'银行托收'},{key:'4',value:'税务征收(只发个人部分)'}]);
	}
	if(response.data == "0" || response.data == "3"){
		odin.reSetSelectData('aab033',[{key:'3',value:'经办机构自收'},{key:'1',value:'银行托收'},{key:'2',value:'税务征收(全部社保发送)'}]);
	}
}

function doother(){
	
}
function getCollectMonthsSuccess(response){
	if(response.data<0){
		odin.alert('该人员还未建立帐户,不能办理此业务!',doother);
		return false;
		//测试
		//document.all.eac003.value = 295;
		//var month = document.all.month.value;
		//var aae200 = document.all.aae200.value;
		//var eac003 = document.all.eac003.value;
		//document.all.eac003_s.value = month-aae200-eac003;
	}
	else{
		document.all.eac003.value = response.data;
		var month = document.all.month.value;
		var aae200 = document.all.aae200.value;
		var eac003 = document.all.eac003.value;
		document.all.eac003_s.value = month-aae200-eac003;
	}	
}

function getAae200AndAae030Success(response){
	document.all.aae200.value = response.data.value;
	document.all.aae030.value = response.data.key;
}

function getCalculate(){
	var aaa121 = document.all.aaa121.value;
	var eaz133 = document.all.eaz133.value;
	var eac003 = document.all.eac003_s.value;
	var aab033 = document.all.aab033.value;
	if(aaa121==null||aaa121==''){
		odin.alert('业务类型不能为空');
		return false;
	}
	if(eac003==null||eac003==''){
		odin.alert('补缴月数不能为空');
		return false;
	}
	if(eac003<=0){
		odin.alert('补缴月数必须大于零');
		return false;
	}
	if(aab033==null||aab033==''){
		odin.alert('征收方式不能为空');
		return false;
	}
	var eaa035 = document.all.eaa035.value;
	if(eaz133==null||eaz133==''){
		odin.alert('汇总结算方式不能为空');
		return false;
	}
	
    var grid = odin.getGridJsonData("grid1");
    calculate(grid,aaa121,'8',eaa035,eaz133,calculateSuccess,null);   
   
}


function calculateSuccess(response){
	var grid2Store = odin.ext.getCmp("grid2").store;
		var grid2Data=new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			grid2Data[i]=new odin.ext.data.Record({});
			grid2Data[i].data.aae140=response.data[i].aae140;
			grid2Data[i].data.ezd001=response.data[i].ezd001;
			grid2Data[i].data.aic020=response.data[i].aic020;
			grid2Data[i].data.eaa048=response.data[i].eaa048;
			grid2Data[i].data.aae020=response.data[i].aae020;
			grid2Data[i].data.aae021=response.data[i].aae021;
			grid2Data[i].data.aae022=response.data[i].aae022;
			grid2Data[i].data.aae023=response.data[i].aae023;
			grid2Data[i].data.aae024=response.data[i].aae024;
			grid2Data[i].data.aae025=response.data[i].aae025;
			grid2Data[i].data.aae026=response.data[i].aae026;
			grid2Data[i].data.aae027=response.data[i].aae027;
			grid2Data[i].data.aae028=response.data[i].aae028;
			grid2Data[i].data.aae029=response.data[i].aae029;
			grid2Data[i].data.eaz036=response.data[i].eaz036;
			grid2Data[i].data.eaz037=response.data[i].eaz037;
			grid2Data[i].data.eac003=response.data[i].eac003;
			grid2Data[i].data.aic020_s=response.data[i].aic020/response.data[i].eac003;
			grid2Data[i].data.aae058_s=Math.round((response.data[i].aae021+response.data[i].aae023+response.data[i].aae025+response.data[i].aae027+response.data[i].aae029)*100)/100;
			grid2Data[i].data.aae058=Math.round((response.data[i].aae020+response.data[i].aae022+response.data[i].aae024+response.data[i].aae026+response.data[i].aae028)*100)/100;
		}
		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  		/**if(document.all.aaa121.value == "A20057" || document.all.aaa121.value == "A20058"){
			var aac001 = document.all.aac001.value;
			var begin = document.all.aae030.value;
			var end = document.all.aae031.value;
			payfeedtotal(aac001, "10", begin, end, payfeedSucc, null); 		
  		}**/
  		documpute = true;
}

function setAab033(){
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
		}
		if(aab033 == "0" || aab033 == "3" || aab033 == "1" ){
			//odin.reSetSelectData('eaa035',[{key:'2',value:'个人身份缴费'}]);
			odin.setSelectValue('eaa035', "2");
			odin.setSelectValue('eaz133', "2");
		}
		else if(aab033 == "2" || aab033 == "4"){
			//odin.reSetSelectData('eaa035',[{key:'1',value:'随单位缴费(与月底应征一起发地税)'}]);
			odin.setSelectValue('eaa035', "1");
			odin.setSelectValue('eaz133', "1");
		}else{
			//odin.reSetSelectData('eaa035',[{key:'1',value:'随单位缴费(与月底应征一起发地税)'},{key:'2',value:'个人身份缴费'}]);
			odin.setSelectValue('eaa035', "2");
		}	
		
	}
var aac0012 = null;
function save(){
	
	var aab033 = document.all.aab033.value;
	var eac003 = document.all.eac003_s.value;
	if(eac003==null||eac003==''){
		odin.alert('补缴月数不能为空');
		return false;
	}
	if(aab033==null||aab033==''){
		odin.alert('征收方式不能为空');
		return false;
	}
	//odin.submit(document.fillMedYearApplyForm,doSuccess,null);
	var aac001 = document.all.aac001.value;
	aac0012 = aac001;
	/**var aae003 = document.all.aae003.value;
	if(aae003==null||aae003==''){
		odin.alert('退休日期不能为空');
		return false;
	}**/
	if(documpute != true){
		alert("请先计算后,再保存!");
		return false;
	}
	//checkContinue(aac001, Date.addMonthYM(aae003,-1), checkSucc, null);
	odin.submit(document.FillmedYearApply2020Form,doSuccess,null);
} 

function doSuccess(rm){
	alert("保存成功！");
	
	var aac001 = aac0012;
	var tabs=top.main.tabs;
	var aid="7FEE76C5B9DED2E38A0B477C537E84E2"; //模块编码，非子系统编码 	   
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("7FEE76C5B9DED2E38A0B477C537E84E2","/pages/medicalmgmt/medicalretirebenefit/Openmedicalretirebenefit1Action.do?aac001="+aac001+"",true,"");
	odin.reset();
}
	
	function checkSucc(response){
		if(response.data == false){
			odin.submit(document.fillmedYearApply2020Form,doSuccess,null);
		}
		else{
			//alert("该人员之前医保缴费有中断,请补齐中断月数后再做不年限!");
			odin.confirm('该人员之前医保缴费有中断,是否继续？',function(btn){     
				if(btn=='ok') {
					odin.submit(document.fillmedYearApply2020Form,doSuccess,null);
				}
				else{
					return false;
				}    
			},'提示');
		}
	}
  	var sno=null;		
	function doSuccess(rm){
		/**var eaa035 = document.all.eaa035.value;
		if(eaa035=='2'){
			if(confirm("是否打印医保托收单？")){
				odin.billPrint("YW01010015","","sno "+rm.data,true);
			}
		}**/
		sno=rm.data;
		//alert(sno);
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
  	}
	function doOtherSucc(btn)
	{
    	if(btn=="ok"){
    		odin.billPrint("JX01010061","","sno "+sno,true);
    		odin.billPrint("JX01010081","","sno "+sno,true);
    		odin.billPrint("JX01010082","","sno "+sno,true);
    	}
    	
    	var aac001 = aac0012;
	var tabs=top.main.tabs;
	var aid="7FEE76C5B9DED2E38A0B477C537E84E2"; //模块编码，非子系统编码 	   
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("7FEE76C5B9DED2E38A0B477C537E84E2","/pages/medicalmgmt/medicalretirebenefit/Openmedicalretirebenefit1Action.do?aac001="+aac001+"",true,"");
    	
    	odin.reset();
	}
	
function doReset(){
	odin.reset();
	return true;
}
function query(){}
function compute(){
	//var eaz036 = SysParam.opym;
	//var eaz037 = SysParam.opym;
	///////////测试开始///////////
	var eaz036 = 202101;
	var eaz037 = 202101;
	///////////测试结束///////////
	var aaz157 = document.all.aaz157.value;
	var aaz159 = document.all.aaz159.value;
	var aac003 = document.all.aac003.value;
	var ezd001 = document.all.ezd001.value;
	var eac003 = document.all.eac003_s.value;
	var aae140 = '20';
	var aab033 = document.all.aab033.value;
	var grid1Store = odin.ext.getCmp("grid1").store;
	grid1Store.removeAll();
	odin.addGridRowData('grid1',{"aaz157":aaz157,"aaz159":aaz159,"aac003":aac003,"aae140":aae140,"ezd001":ezd001,"aic020":0.0,"eaa048":0.0,"aab033":aab033,"eaz036":eaz036,"eaz037":eaz036,"eac003":eac003});
	getCalculate();
}

