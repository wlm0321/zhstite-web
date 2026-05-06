var documpute = false;
function query(){
	
}
function compute(){
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	var eaz036 = document.all.eaz036.value;
	var eaz037 = document.all.eaz037.value;
	
	if(aac001== null || aac001==""){
		alert("请输入人员再效验");
		return false;
	}
	if(aae140== null || aae140==""){
		alert("请选择险种再效验");
		return false;
	}
	if(eaz036== null || eaz036==""){
		alert("请输入开始时间再效验");
		return false;
	}
	if(eaz037== null || eaz037==""){
		alert("请输入结束时间再效验");
		return false;
	}
	isRepeatPayment(aac001,aae140,eaz036,eaz037,isRepeatPaymentSuccess,isRepeatPaymentFail);
}

function isRepeatPaymentSuccess(response){
	setDate();
	
}

function isRepeatPaymentFail(response){
	odin.showErrorMessage(response);
}
	//清空操作
	function reset(){
		odin.reset();
	}
	//获取个人信息
	function findPersonInfo(response){
    	var aac001 = response.aac001;
    	var aaz001 = document.all.aaz001.value;
    	if(aac001 != ""){
    	    document.all.aac001.value = aac001;
    	    document.all.aac003.value = response.aac003;
    	}
	}
	
	function getUnits(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		if(aac001==null||aac001==''){
			alert('请输入人员！')
			return false;
		}
	}
	
	function doRemoveAll(){
		odin.doFilterGridCueData(Ext.getCmp('grid1'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('grid1'));
	}
	
	
	function getEab014Success(response){
		if(response.data='0'){
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaz133',"2");
		}
		odin.setSelectValue('eaz133',"2");
	}
	
	
	
	function isTreatmentSucc(response){
		if(response.data==true){
			odin.confirm("该时间段内，享受失业待遇！是否继续？",goOn);
		}
	}
	function goOn(btn){
		if(btn!="ok"){
			odin.reset();	
		}else{
			return true;
		}
	}
	//设置征收方式
	function setAab033(){
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
	}
	
	
	function payfeedSucc(response){
		//alert(response.data);
		var grid2 = odin.ext.getCmp('grid2');
		var aae058 = grid2.store.getAt(0).get('aae058');		
		var total = Math.round(aae058);
		if(total > 66000){
			total = 66000
		}
		document.all.total.value = total;
		document.all.adjust.value = Math.round((total - aae058)*100)/100;
		document.all.reduce.value = Math.round(response.data*100)/100;
	}
	

	var sno=null;		
	//保存成功
	function saveSuccess(rm){
		sno=rm.data;
		//alert(sno);
		odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
//		odin.reset();
//    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	
	function doOtherSucc(btn)
	{
    	odin.billPrint("JX01010130","","aaz002 "+sno,true);
    	odin.billPrint("JX01010131","","aaz002 "+sno,true);
    	odin.billPrint("JX01010132","","aaz002 "+sno,true);
    	odin.reset();
	}
	
	function clear(){
		reset();
	}
	
	function save(){
		if(documpute){
			odin.submit(document.planwithinbackform, saveSuccess, null);			
		}else{
			alert("请先做效验，再保存");
			return false;
		}
	}
	

function getAab454Succ(response){
	document.all.aab454.value = response.data;
	if(response.data == "1" || response.data == "2"){
		odin.reSetSelectData('aab033',[{key:'3',value:'经办机构自收'},{key:'4',value:'税务征收(只发个人部分)'}]);
	}
	if(response.data == "0" || response.data == "3"){
		odin.reSetSelectData('aab033',[{key:'3',value:'经办机构自收'},{key:'2',value:'税务征收(全部社保发送)'}]);
	}
}

function setAic020(){
	var aic020 = document.all.aic020.value;
	var aaa121 = document.all.aaa121.value;
	if(aaa121=="A20106" ){
		var grid1data = odin.ext.getCmp('grid1').store.data;
		for(var i = 0; i < grid1data.length; i++){
			if(grid1data.itemAt(i).get('aae140') == '10'){
				grid1data.itemAt(i).set('aic020', aic020);
			}
		}
	}
}

//设置补缴起止年月
	function setDate(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == null || aaz001 == ""){
			alert("请输入单位");
			return false;
		}
		var eaz036 = document.all.eaz036.value;
		var eaz037 = document.all.eaz037.value;
		if(eaz037 < eaz036){
			alert("缴费结束时间不能小于开始时间");
			return false;
		}
		var eaz036year = Math.round(eaz036/100);
		var eaz037year = Math.round(eaz037/100);
		var eaz036month = Math.round(eaz036%100);
		var eaz037month = Math.round(eaz037%100);
		months = (eaz037year - eaz036year) * 12 + (eaz037month-eaz036month) + 1;
		var ys = Math.round(months);
		document.all.aae022.value = Math.round(ys*806.20*100)/100;
		documpute = true;
	}



