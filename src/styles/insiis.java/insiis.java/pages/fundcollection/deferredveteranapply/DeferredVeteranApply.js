var documpute = false;

	//清空操作
	function reset(){
		odin.reset();
	}
	//获取个人信息
	function findPersonInfo(response){
    	var aac001 = response.aac001;
    	var aaz001 = document.all.aaz001.value;
    	if(aac001 != ""){
    		var grid1Store = Ext.getCmp("grid1").store;
    		grid1Store.removeAll();
    		var grid2Store = odin.ext.getCmp("grid2").store;
    		grid2Store.removeAll();
    		odin.ext.getCmp('mygroupBox1').hide();
    	    document.all.aac001.value = aac001;
    	    document.all.aac003.value = response.aac003;
    	    if(aaz001!=""){
    	    	getPersonnelInsuranceInfo(aac001,aaz001,searchSuccess,null);
    	    }
			// getOrg(aac001, getOrgSuccess, null);		//获取单位信息
    	}
	}
	
	function getUnits(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		if(aac001==null||aac001==''){
			alert('请输入人员！')
			return false;
		}
		getPersonnelInsuranceInfo(aac001,aaz001,searchSuccess,null);
		//getEab014(aaz001,getEab014Success,null);
	}
	
	//获取单位ID和单位名称
	function getOrgSuccess(response){
		if(response.data != null && response.data != ""){
			odin.reSetSelectData('aaz001',response.data);
			odin.setSelectValue('aaz001', response.data[0].key);	//如果有多个单位，默认为第一个单位
			var aac001 = document.all.aac001.value;
			var aaz001 = document.all.aaz001.value;
			getPersonnelInsuranceInfo(aac001,aaz001,searchSuccess,null);
			getEab014(aaz001,getEab014Success,null);
			
		}
		else{
			alert("该人员未与单位建立委托关系！");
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
	
	//查询个人参保信息
	function search(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		if(aac001!=null&&aaz001!=null&&aac001!=''&&aaz001!=''){
			getPersonnelInsuranceInfo(aac001,aaz001,searchSuccess,null);
			getEab014(aaz001,getEab014Success,null);
		}else{
			alert('请输入人员和单位！')
		}
	}
	//查询成功
	function searchSuccess(response){
		var grid1Store = odin.ext.getCmp("grid1").store;
		var grid1Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			grid1Data[i] = new odin.ext.data.Record({});
			grid1Data[i].data.check = false;
			grid1Data[i].data.aaz157 = response.data[i].aaz157;
			grid1Data[i].data.aaz159 = response.data[i].aaz159;
			grid1Data[i].data.aac003 = document.all.aac003.value;
			grid1Data[i].data.aae140 = response.data[i].aae140;
			grid1Data[i].data.aab033 = response.data[i].aab033;
			grid1Data[i].data.ezd001 = response.data[i].ezd001;
			grid1Data[i].data.aaz001 = response.data[i].aaz001;
			grid1Data[i].data.aac001 = response.data[i].aac001;
			grid1Data[i].data.aic020 = response.data[i].aic020;
			grid1Data[i].data.eaa048 = response.data[i].aic020;
			grid1Data[i].data.aaz289 = response.data[i].aaz289;
			grid1Data[i].data.eaz036 = document.all.eaz036.value;
			grid1Data[i].data.eaz037 = document.all.eaz037.value;
		}
		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function getEab014Success(response){
		if(response.data='0'){
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaz133',"2");
		}
		odin.setSelectValue('eaz133',"2");
	}
	
	//设置补缴起止年月
	function setDate(){
		var aac001 = document.all.aac001.value;
		var eaz036 = document.all.eaz036.value;
		var eaz037 = document.all.eaz037.value;
		
		if(Math.round(eaz036/100)==Math.round(SysParam.opym/100)){
			var strTemp = document.all.aaa121_combo.value;
 			j=strTemp.indexOf("本年"); 
			if (j==-1) {
		   		alert("本年补缴请选择对应的本年补缴类型！");
		   		odin.reset();
		   		return false;
			}
		}
		if(Math.round(eaz037/100)==Math.round(SysParam.opym/100)){
			var strTemp = document.all.aaa121_combo.value;
 			j=strTemp.indexOf("本年"); 
			if (j==-1) {
		   		alert("本年补缴请选择对应的本年补缴类型！");
		   		odin.reset();
		   		return false;
			}
		}
		var aaa121 = 'A21120';//document.all.aaa121.value;
		/*if(aaa121=='A21120'||aaa121=='A20095'||aaa121=='A20096'||aaa121=='A20097'||aaa121=='A20132')
		{
			if(Math.round(eaz036/100)<Math.round(SysParam.opym/100))
			{
				alert("本年度中断补缴应对应本年度！");
				return false;
			}
		}*/

		if(eaz036 == null){
			eaz036 = "";
		}
		if(eaz037 == null){
			eaz037 = "";
		}
		var grid1 = odin.ext.getCmp('grid1');
		for (var j = 0; j < grid1.store.getCount(); j++) {
			grid1.store.getAt(j).set('eaz036', eaz036);
			grid1.store.getAt(j).set('eaz037', eaz037);
			if(aaa121=='A20131' && eaz036<201501 &&grid1.store.getAt(j).get("aae140")=='20'){
				grid1.store.getAt(j).set('eaz036', '201501');
			}
		}
		if(eaz036!=null&&eaz036!=''&&eaz037!=null&&eaz037!='')
			isTreatment(aac001,eaz036,eaz037,isTreatmentSucc,null);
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
		var grid1 = odin.ext.getCmp('grid1');
		for (var j = 0; j < grid1.store.getCount(); j++) {
			grid1.store.getAt(j).set('aab033', aab033);
		}
	}
	
	//计算应补缴信息
	function Calculate(){
		var grid1data = odin.ext.getCmp('grid1').store.data;
		var flag = true;	//标志
		//判断是否输入补缴起始年月
		for(var i = 0; i < grid1data.length; i++){
			if(grid1data.itemAt(i).get('check') == true){
				if(grid1data.itemAt(i).get('eaz036') == null || grid1data.itemAt(i).get('eaz036') == ""){
					alert("请输入缴费起始年月");
					flag = false;
					break;
				}
				else if(grid1data.itemAt(i).get('eaz037') == null || grid1data.itemAt(i).get('eaz037') == ""){
					alert("请输入缴费结束年月");
					flag = false;
					break;
				}
				else if(grid1data.itemAt(i).get('eaz036') > grid1data.itemAt(i).get('eaz037')){
					alert("缴费起始年月不能大于缴费结束年月");
					flag = false;
					break;
				}
				if(grid1data.itemAt(i).get('ezd001')==null||grid1data.itemAt(i).get('ezd001')==''){
					alert("特殊标志不能为空！");
					flag = false;
					break;
				}
			}
		}
		//判断补缴年月是否重复
		for(var i = 0, j = 0; i < grid1data.length; i++){
			if(flag == false){
				break;
			}
			for(j = i + 1; j < grid1data.length; j++){
				//都被选择且险种一样是进行判断是否补缴年月重复
				if((grid1data.itemAt(i).get('check') == true) && (grid1data.itemAt(j).get('check') == true) && 
					(grid1data.itemAt(i).get('aae140') == grid1data.itemAt(j).get('aae140'))){
					//如果前一个结束年月在下一个起止年月之间或前一个开始年月在下一个起止年月之间
					//或者前一个开始年月小于后一个开始年月并且前一个起始年月大于后一个起始年月时提示补缴年月重复
					if(	(grid1data.itemAt(i).get('eaz037') >= grid1data.itemAt(j).get('eaz036') &&
						 grid1data.itemAt(i).get('eaz037') <= grid1data.itemAt(j).get('eaz037')) ||
					  	(grid1data.itemAt(i).get('eaz036') >= grid1data.itemAt(j).get('eaz036') &&
					  	 grid1data.itemAt(i).get('eaz036') <= grid1data.itemAt(j).get('eaz037')) ||
					  	(grid1data.itemAt(i).get('eaz036') <= grid1data.itemAt(j).get('eaz036') &&
					  	 grid1data.itemAt(i).get('eaz037') >= grid1data.itemAt(j).get('eaz037')) ){
						alert("缴费年月有重复！");
						flag = false;
						break;
					}
				}
			}
		}
		if(flag == true){
			//alert(flag);
			var grid = odin.getGridJsonData("grid1");
			
			/*var gridItemStore=Ext.getCmp("grid1").store;
			var grid1Data=new Array();
			var j=0;
	  		for(var i=0;i<gridItemStore.data.length;i++){
				if(gridItemStore.data.itemAt(i).get('check')){	
					grid1Data[j]={};
					for(k in gridItemStore.data.itemAt(i).data){
						grid1Data[j][k]=gridItemStore.data.itemAt(i).data[k];
					}
					j++;
				}		 
			}*/
			
			
			var aaa121 = 'A21120';//document.all.aaa1211.value;
			var aab033 = document.all.aab033.value;
			var aaa115 = document.all.aaa115.value;
			var eaz133 = document.all.eaz133.value;
			var eaa035 = document.all.eaa035.value;
			var eaz036 = document.all.eaz036.value;
			var eaz037 = document.all.eaz037.value;
			if(aaa121 == null || aaa121 == ""){
				alert("请输入补缴类型");
			}
			else if(eaz133 == null || eaz133 == ""){
				alert("请输入汇总方式");
			}
			else if(aab033 == null || aab033 == ""){
				alert("请输入征收方式");
			}
			else if(eaz036 == null || eaz036 == ""){
				alert("请输入入伍年月");
			}
			else if(eaz037 == null || eaz037 == ""){
				alert("请输入退伍年月");
			}
			else{
				//alert("gogogo!");要把grid按年份拆分
				
				
				calculate(grid, aaa121,aaa115,eaa035,eaz133, calculateSucc, null);
			}
		}
	}
	//计算成功
	function calculateSucc(response){
		//alert("!!!");
		var grid2Store = odin.ext.getCmp("grid2").store;
		var grid2Data=new Array(response.data.length);
		//var i=0;
		//var aae058_h=0;var aae058_sh=0;
		for(var i=0; i<response.data.length; i++){
			//alert(i+":"+response.data[i].aae022+"!!!");
			grid2Data[i]=new odin.ext.data.Record({});
			grid2Data[i].data.aae140=response.data[i].aae140;
			grid2Data[i].data.ezd001=response.data[i].ezd001;
			//grid2Data[i].data.aic020=response.data[i].aic020;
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
			//grid2Data[i].data.aic020_s=response.data[i].aic020/response.data[i].eac003;
			grid2Data[i].data.aic020=Math.round(response.data[i].aic020*12*100)/100;
			grid2Data[i].data.aic020_s=Math.round(response.data[i].aic020*100)/100;
			grid2Data[i].data.aae058=Math.round(response.data[i].aae026*response.data[i].eac003*100)/100;//每月730*月数
			//aae058_sh=aae058_sh+grid2Data[i].data.aae058_s;
			grid2Data[i].data.aae058_s=Math.round(response.data[i].aae022*response.data[i].eac003*100)/100;
			//aae058_h=aae058_h+grid2Data[i].data.aae058;
			//grid2Data[i].data.aae058_s=Math.round((response.data[i].aae021+response.data[i].aae023+response.data[i].aae025+response.data[i].aae027+response.data[i].aae029)*100)/100;
			//grid2Data[i].data.aae058=Math.round((response.data[i].aae020+response.data[i].aae022+response.data[i].aae024+response.data[i].aae026+response.data[i].aae028)*100)/100;
		}
		/*if(i>1){var ii=i+1;
			grid2Data[ii]=new odin.ext.data.Record({});
			grid2Data[ii].data.aae140=response.data[i].aae140;
			grid2Data[ii].data.ezd001=response.data[i].ezd001;
			grid2Data[ii].data.eaa048=response.data[i].eaa048;
			grid2Data[ii].data.aae020=response.data[i].aae020;
			grid2Data[ii].data.aae021=response.data[i].aae021;
			grid2Data[ii].data.aae022=response.data[i].aae022;
			grid2Data[ii].data.aae023=response.data[i].aae023;
			grid2Data[ii].data.aae024=response.data[i].aae024;
			grid2Data[ii].data.aae025=response.data[i].aae025;
			grid2Data[ii].data.aae026=response.data[i].aae026;
			grid2Data[ii].data.aae027=response.data[i].aae027;
			grid2Data[ii].data.aae028=response.data[i].aae028;
			grid2Data[ii].data.aae029=response.data[i].aae029;
			grid2Data[ii].data.eaz036=date.getFullYear().toString()+"01";
			grid2Data[ii].data.eaz037=date.getFullYear().toString()+"01";
			grid2Data[ii].data.eac003=1;
			grid2Data[ii].data.aic020=0;
			grid2Data[ii].data.aic020_s=0;
			grid2Data[ii].data.aae058_s=aae058_sh;
			grid2Data[ii].data.aae058=aae058_h;
		}*/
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
	
	//保存补缴申请
	function Save1(){
		odin.getGridJsonData("grid1");
		odin.submit(document.DeferredVeteranApplyForm, saveSuccess, null);
	}
	function Save(){
		odin.getGridJsonData("grid2");
		odin.submit(document.DeferredVeteranApplyForm, saveSuccess, null);
	}
	var sno=null;		
	//保存成功
	function saveSuccess(rm){
		sno=rm.data;
		//alert(sno);
    	//alert("保存成功！");
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	function doOtherSucc(btn)
	{
    	var grid2Data = odin.ext.getCmp("grid1").store.data;
    	var aae140_m=null;
    	var aae140_o=null;
    	var aaa121='A21120';//document.all.aaa121.value;
    	if(btn=="ok"){
    		odin.billPrint("JX11072211","","sno "+sno,true);
    	}
    	odin.reset();
	}
	//过滤业务类型，将参数‘bj’的业务类型过滤出来
	//function filterAaa121(){
	//	odin.loadDataForSelectStore('aaa121','AAA121','bj',null);
	//}
	
	//双击增加一行	
	function addrow(grid,rowIndex,e){
		var record=grid.store.data.itemAt(rowIndex);
		document.all.grid_aaz157.value = record.data.aaz157;
		document.all.grid_aaz159.value = record.data.aaz159;
		document.all.aac003.value = record.data.aac003;
		document.all.grid_aae140.value = record.data.aae140;
		document.all.grid_ezd001.value = record.data.ezd001;
		document.all.grid_aic020.value = record.data.aic020;
		document.all.grid_eaa048.value = record.data.eaa048;
		document.all.grid_aaz289.value = record.data.aaz289;
		document.all.grid_aab033.value = record.data.aab033;
		odin.confirm('是否增加一行',showResult,'提示');	//提示是否增加一行
	}
	
	function showResult(btn){
		if(btn == "ok"){
			var aaz001 = document.all.aaz001.value;
			var aac001 = document.all.aac001.value;
			var aaz157 = document.all.grid_aaz157.value;
			var aaz159 = document.all.grid_aaz159.value;
			var aac003 = document.all.aac003.value;
			var aae140 = document.all.grid_aae140.value;
			var ezd001 = document.all.grid_ezd001.value;
			var aic020 = document.all.grid_aic020.value;
			var eaa048 = document.all.grid_eaa048.value;
			var aaz289 = document.all.grid_aaz289.value;
			var aab033 = document.all.grid_aab033.value;
			//增加一行
			odin.addGridRowData('grid1',{check:true,aaz001:aaz001,aac001:aac001,aaz157:aaz157,aaz159:aaz159,aac003:aac003,aae140:aae140,ezd001:ezd001,aab033:aab033,aic020:aic020,eaa048:eaa048,aaz289:aaz289,eaz036:null,eaz037:null});
		}
	}
	/*
	function setEaa035(){
		if(document.all.aaa121.value == "A20057"){
			//document.all.eaa035.value = "0";
			odin.setSelectValue('eaa035', "2");
		}
	}*/
	
	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
		Calculate();
		documpute = true;
	}
	function save(){
		if(documpute != true){
			alert("请先计算后,再保存!");
			return false;
		}
		Save();
	}
	
//	function show(){
//		var aaa121 = document.all.aaa121.value;
//		if(aaa121 == "A20059" || aaa121 == "A20060" || aaa121 == "A20061"){
//			odin.setSelectValue('aab033', "0");
//			setAab033();
//		}
//		if(aaa121 == "A20057" || aaa121 == "A20058"){
//			odin.ext.getCmp('mygroupBox1').show();
//			//document.all.total.value = 66000;
//		}else{
//			odin.ext.getCmp('mygroupBox1').hide();
//		}
//	}
//	
 function checkChange(value, params, record,rowIndex,colIndex,ds){
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+rowIndex+")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+rowIndex+")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
}

function doRowDbClick(a,rowIndex){
	var record=odin.ext.getCmp('grid1').store.data.itemAt(rowIndex);
	if(record.data.check == true && record.data.aae140 == "20"){
		var grid1Store = odin.ext.getCmp('grid1').store 
		for(var i = 0; i < grid1Store.getCount(); i++){
			if(grid1Store.getAt(i).get("aae140") == "21"){
				grid1Store.getAt(i).set("check", true);
				break;
			}
		}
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
	var aaa121 = 'A21120';//document.all.aaa121.value;
	if(aaa121=="A20106" ){
		var grid1data = odin.ext.getCmp('grid1').store.data;
		for(var i = 0; i < grid1data.length; i++){
			if(grid1data.itemAt(i).get('aae140') == '10'){
				grid1data.itemAt(i).set('aic020', aic020);
			}
		}
	}
}



