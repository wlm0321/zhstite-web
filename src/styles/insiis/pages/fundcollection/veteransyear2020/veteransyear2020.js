var documpute = false;

function getOrgInfo(record)
{
	document.all.aaz001.value=record.data.aaz001;
	document.all.aab001.value=record.data.aab001;
	
}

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

function query(){}


function doSelect(record){
	document.all.month.value='';
	document.all.eac003.value='';
	document.all.aic003.value='';
	document.all.aaz157.value='';
	document.all.aaz159.value='';
	//document.all.aab033.value='';
	odin.ext.getCmp("grid1").store.removeAll();
	odin.ext.getCmp("grid2").store.removeAll();
	
	var aac001 = record.aac001;
	document.all.aac001.value = aac001;
	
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
	    document.all.month.value = 240;
	    //tYear = '2020';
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
	   //     document.all.month.value = 300;
	    //}
	}
	else{
		odin.alert('该人员性别不确定,不能办理此业务!',doother);
		return false;
	}
	
	getOrg(aac001,getOrgSuccess,null);
	cheakyibao(aac001,cheakyibaoSucc,null);
}

function cheakyibaoSucc(response){
	if(response.data){
		alert(response.data);
	}
}
	
function getOrgSuccess(response){
	var aac001 = document.all.aac001.value;
	getMedicareMonth(aac001,getMonthSucc,getMonthFail);

}
function getMonthSucc(response)
{
	for(var i=0;i<response.data.length;i++)
	{
		if(response.data[i].aac155=='EKC002')
		{
			document.all.eac003.value=response.data[i].aac156;
		}
		if(response.data[i].aac155=='AIC003')
		{
			document.all.aic003.value=response.data[i].aac156;
		}
		if(response.data[i].aac155=='EIC022')
		{
			//document.all.eac003_old.value=response.data[i].aac156;
		}
	}
	
	//2020后补缴通过计算
	document.all.aic003.value=document.all.month.value-document.all.eac003.value;
	
	
	var eab009=document.all.eab009.value;
//	if(eab009!=null)
//	{
//		odin.setSelectValue('aab033', "3");
//	}
//	else{
//	    odin.setSelectValue('aab033', "2");
//	}
	var aac001 = document.all.aac001.value;
	getInsur(aac001,getInsurSucc,null);	
}
function getInsurSucc(response)
{
    document.all.aaz159.value = response.data.aaz159;
	document.all.aaz157.value = response.data.aaz157;
	var aac001=document.all.aac001.value ;
	getTy01(aac001,response.data.aaz159,getTy01Succ,null);	
}
function getTy01Succ(response)
{	
	document.all.aac030_fy.value = response .data.aac030_fy;//	服役开始时间
	document.all.aac031_fy.value = response.data.aac031_fy;//	服役结束时间
	document.all.month_fy.value = response.data.month_fy;//	服役月数
	document.all.month_az.value = response.data.month_az;//	安置月数
	
	document.all.ybkb.value = response.data.ybkb;
	odin.setSelectValue('aab301',response.data.aab301) ;
	if(response.data.aac030_az!=0){
		document.all.aac030_az.value = response.data.aac030_az;//	安置开始时间
	}
	if(response.data.aac031_az!=0){
		document.all.aac031_az.value = response.data.aac031_az;//	安置结束时间
	}
	document.all.tydjnx.value = response.data.tydjnx;//	医保断缴年限
	if(response.data.tydjnx<0){
		document.all.tydjnx.value=0;
	}
	document.all.tystnx.value = response.data.tystnx;//	医保折算视同年限
	var aic003= document.all.aic003.value;
	if(response.data.tybjnx>aic003){
		document.all.tybjnx.value = aic003;//	退役军人补缴年限
	}else{
		document.all.tybjnx.value = response.data.tybjnx;//	退役军人补缴年限
	}
	//alert("---111tybjnx"+response.data.tybjnx);
	if(response.data.tybjnx<0){
		//alert("---222tybjnx"+response.data.tybjnx);
		document.all.tybjnx.value = 0;//	退役军人补缴年限
	}
}



function getMonthFail()
{
	odin.alert("该人员未办理在职转退休！");
	return false;
}
function changeAic003()
{
	var eac003=document.all.eac003.value;
	var month=document.all.month.value;
	if((month-eac003)<0)
	{
		document.all.aic003.value=0;
		odin.alert('医保补缴月数不能大于政策规定月数！');
		
	}
	else{
		if(eac003<=0)
		{
			odin.alert('医保补缴月数不能小于或等于零！');
		}
		else
			document.all.aic003.value=(month-eac003);
	}
}

function changetybjnx()
{
	var eac003=document.all.eac003.value;
	var month=document.all.month.value;
	var month_fy=document.all.month_fy.value;
	var aic003=document.all.aic003.value;
	var tybjnx=document.all.tybjnx.value;
	if((month-tybjnx)<0)
	{
		document.all.tybjnx.value=0;
		odin.alert('医保补缴月数不能大于政策规定月数！');
		
	}
	if((month_fy-tybjnx)<0)
	{
		document.all.tybjnx.value=0;
		odin.alert('医保补缴月数不能大于服役月数！');
		
	}
	
	if((aic003-tybjnx)<0)
	{
		document.all.tybjnx.value=0;
		odin.alert('医保补缴月数不能大于服役月数！');
		
	}
	if(tybjnx<=0){
			odin.alert('医保补缴月数不能小于或等于零！');
			document.all.tybjnx.value=0;
	}
			
	
}
function getCalculate(){
	var aaa121 = document.all.aaa121.value;
	var eaz133 = document.all.eaz133.value;
	var aic003 = document.all.aic003.value;
	var aab033 = document.all.aab033.value;
	if(aaa121==null||aaa121==''){
		odin.alert('业务类型不能为空');
		return false;
	}
	if(aic003==null||aic003==''){
		odin.alert('补缴月数不能为空');
		return false;
	}
	if(aic003<=0){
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

  		documpute = true;
}

function setAab033(){
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033 == "0" || aab033 == "3" || aab033 == "1" ){
			odin.setSelectValue('eaa035', "2");
			odin.setSelectValue('eaz133', "2");
		}
		else if(aab033 == "2" || aab033 == "4"){
			odin.setSelectValue('eaa035', "1");
			odin.setSelectValue('eaz133', "1");
		}else{
			odin.setSelectValue('eaa035', "2");
			odin.setSelectValue('eaz133', "2");
		}	
		
	}

function save(){
	
	var aab033 = document.all.aab033.value;
	var tybjnx = document.all.tybjnx.value;
	if(tybjnx==null||tybjnx==''){
		odin.alert('补缴月数不能为空');
		return false;
	}
	if(aab033==null||aab033==''){
		odin.alert('征收方式不能为空');
		return false;
	}
	var aac001 = document.all.aac001.value;

	if(documpute != true){
		alert("请先计算后,再保存!");
		return false;
	}
	//odin.alert(aab033);
	odin.submit(document.Veteransyear2020Form,doSuccess,null);
} 
	function checkSucc(response){
		if(response.data == false){
			odin.submit(document.Veteransyear2020Form,doSuccess,null);
		}
		else{
			odin.confirm('该人员之前医保缴费有中断,是否继续？',function(btn){     
				if(btn=='ok') {
					odin.submit(document.Veteransyear2020Form,doSuccess,null);
				}
				else{
					return false;
				}    
			},'提示');
		}
	}
  	var sno=null;		
	function doSuccess(rm){

		sno=rm.data;
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
  	}
	function doOtherSucc(btn)
	{
    	if(btn=="ok"){
    		odin.billPrint("YB0000002","","sno "+sno,true);
    		odin.billPrint("YB0000003","","sno "+sno,true);
    		odin.billPrint("YB0000005","","sno "+sno,true);
    		odin.billPrint("YB0000004","","sno "+sno,true);
    	}
    	odin.reset();
	}
	
function doReset(){
	odin.reset();
	return true;
}
function compute(){
	//var eaz036 = SysParam.opym;
	//var eaz037 = SysParam.opym;
	////////////测试开始////////////
	var nd = document.all.nd.value;
	if(nd==""){
		alert("请先选择补缴年度!");
		return;
	}
	var eaz036 = nd+"01";
	var eaz037 = nd+"01";
	//alert (eaz036);
	////////////测试结束////////////
	var aaz157 = document.all.aaz157.value;
	var aaz159 = document.all.aaz159.value;
	var aac003 = document.all.aac003.value;
	var ezd001 = document.all.ezd001.value;
	var aae140 = '20';
	var aab033 = document.all.aab033.value;
	var eac003 = document.all.tybjnx.value;
	var grid1Store = odin.ext.getCmp("grid1").store;
	grid1Store.removeAll();
	odin.addGridRowData('grid1',{"aaz157":aaz157,"aaz159":aaz159,"aac003":aac003,"aae140":aae140,"ezd001":ezd001,"aic020":0.0,"eaa048":0.0,"aab033":aab033,"eaz036":eaz036,"eaz037":eaz036,"eac003":eac003});
	getCalculate();
}

function injoyyl(){
    var aac001=document.all.aac001.value;
    injoy(aac001,injoySuc,injoyFail);
}

function injoySuc(response){
	var aac001=document.all.aac001.value;
	getOrg(aac001,getOrgSuccess,null);
}

function injoyFail(response){
    alert(response.data);
}


